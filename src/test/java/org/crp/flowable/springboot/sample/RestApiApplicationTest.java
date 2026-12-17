package org.crp.flowable.springboot.sample;

import org.jspecify.annotations.NonNull;
import tools.jackson.databind.JsonNode;
import org.flowable.common.rest.api.DataResponse;
import org.flowable.dmn.rest.service.api.repository.DmnDeploymentResponse;
import org.flowable.rest.service.api.identity.GroupResponse;
import org.flowable.rest.service.api.repository.ProcessDefinitionResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.json.BasicJsonTester;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.webclient.test.autoconfigure.AutoConfigureWebClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@AcmeApplicationTest
@AutoConfigureWebClient
@AutoConfigureTestRestTemplate
public class RestApiApplicationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @LocalServerPort
    private int serverPort;

    @Test
    public void testRestApiIntegration() {
        String processDefinitionsUrl = "http://localhost:" + serverPort + "/process-api/repository/process-definitions";

        ResponseEntity<DataResponse<ProcessDefinitionResponse>> response = templateWithBasicAuth()
            .exchange(processDefinitionsUrl, HttpMethod.GET, null, new ParameterizedTypeReference<>() {
			});

        assertThat(response.getStatusCode())
            .as("Status code")
            .isEqualTo(HttpStatus.OK);
        DataResponse<ProcessDefinitionResponse> processDefinitions = response.getBody();
        assertThat(processDefinitions).extracting(DataResponse::getTotal).isEqualTo(7L);
        assert processDefinitions != null;
        assertThat(processDefinitions.getData()).as("Deployed process definitions must contain exactly one Hello World process")
                .extracting(ProcessDefinitionResponse::getKey)
                .containsExactlyInAnyOrder( "A001-migration", "P001-helloWorld", "P002-processInsuranceEvent",
                        "P003-jpaProcessInsuranceEvent", "P004-jpaServicesProcessInsuranceEvent",
                        "P030-processInsuranceEvent", "P005-aiMessageInputHandler");
    }

    @Test
    @WithMockUser("admin")
    public void testCmmnRestApiIntegrationNotFound() {
        String processDefinitionsUrl = "http://localhost:" + serverPort + "/cmmn-api/cmmn-repository/case-definitions/does-not-exist";

        ResponseEntity<String> response = templateWithBasicAuth().getForEntity(processDefinitionsUrl, String.class);

        BasicJsonTester jsonTester = new BasicJsonTester(getClass());

        assertThat(jsonTester.from(response.getBody())).isEqualToJson("{"
            + "\"message\": \"Not found\","
            + "\"exception\": \"no deployed case definition found with id 'does-not-exist'\""
            + "}");
        assertThat(response.getStatusCode())
            .as("Status code")
            .isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @WithMockUser("admin")
    public void testDmnRestApiIntegration() {
        String processDefinitionsUrl = "http://localhost:" + serverPort + "/dmn-api/dmn-repository/deployments";

        ResponseEntity<DataResponse<DmnDeploymentResponse>> response = templateWithBasicAuth()
            .exchange(processDefinitionsUrl, HttpMethod.GET, null, new ParameterizedTypeReference<>() {
			});

        assertThat(response.getStatusCode())
            .as("Status code")
            .isEqualTo(HttpStatus.OK);
        DataResponse<DmnDeploymentResponse> deployments = response.getBody();
        assertThat(deployments).isNotNull();
        assertThat(deployments.getData())
            .isEmpty();
        assertThat(deployments.getTotal()).isZero();
    }

    @Test
    @WithMockUser("admin")
    public void testIdmRestApiIntegration() {
        String processDefinitionsUrl = "http://localhost:" + serverPort + "/idm-api/groups";

        ResponseEntity<DataResponse<GroupResponse>> response = templateWithBasicAuth()
            .exchange(processDefinitionsUrl, HttpMethod.GET, null, new ParameterizedTypeReference<>() {
			});

        assertThat(response.getStatusCode())
            .as("Status code")
            .isEqualTo(HttpStatus.OK);
        DataResponse<GroupResponse> groups = response.getBody();
        assertThat(groups).isNotNull();
        assertThat(groups.getData())
            .extracting(GroupResponse::getId, GroupResponse::getType, GroupResponse::getName, GroupResponse::getUrl)
            .containsExactly(
                tuple("user", "security-role", "users", null)
            );
        assertThat(groups.getTotal()).isEqualTo(1);
    }

    @Test
    public void testProcessDefinitionStartForm() throws Exception {
        String processDefinitionsUrl = "http://localhost:" + serverPort + "/process-api/repository/process-definitions";

        ResponseEntity<DataResponse<ProcessDefinitionResponse>> definitionsResponse = templateWithBasicAuth()
            .exchange(processDefinitionsUrl, HttpMethod.GET, null, new ParameterizedTypeReference<>() {
			});

        assertThat(definitionsResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        DataResponse<ProcessDefinitionResponse> definitions = definitionsResponse.getBody();
        assertThat(definitions).isNotNull();
        ProcessDefinitionResponse helloWorld = definitions.getData().stream()
            .filter(definition -> "P001-helloWorld".equals(definition.getKey()))
            .findFirst()
            .orElseThrow(() -> new AssertionError("P001-helloWorld process definition not found"));

        String startFormUrl = "http://localhost:" + serverPort
            + "/process-api/repository/process-definitions/" + helloWorld.getId() + "/start-form";

        ResponseEntity<String> startFormResponse = templateWithBasicAuth().getForEntity(startFormUrl, String.class);

        assertThat(startFormResponse.getStatusCode()).as("Status code").isEqualTo(HttpStatus.OK);
        String expectedContent;
        try (java.io.InputStream inputStream = getClass().getResourceAsStream("/ExampleStartFormComponent.jsx")) {
            assertThat(inputStream).as("ExampleStartFormComponent.jsx must be on the classpath").isNotNull();
            expectedContent = new String(inputStream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
        }
        assertThat(startFormResponse.getBody()).isEqualTo(expectedContent);
    }

    @Test
    public void spaRoutesAreServedOnPageReload() {
        // A full browser reload of an SPA route must return index.html (200), not 404,
        // so the React app boots and renders the requested route client side.
        for (String path : new String[]{"/app?tab=tasks", "/login"}) {
            ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + serverPort + path, String.class);

            assertThat(response.getStatusCode()).as("Status code for " + path).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).as("Body for " + path).contains("<div id=\"root\">");
        }
    }

    private @NonNull TestRestTemplate templateWithBasicAuth() {
        return restTemplate
                .withBasicAuth("admin", "test");
    }

    @Test
    public void testExternalJobRestApiIntegration() {
        String url = "http://localhost:" + serverPort + "/external-job-api/jobs";

        ResponseEntity<DataResponse<JsonNode>> response = templateWithBasicAuth()
                .exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<>() {
				});

        assertThat(response.getStatusCode())
                .as("Status code")
                .isEqualTo(HttpStatus.OK);
        DataResponse<JsonNode> jobs = response.getBody();
        assertThat(jobs).isNotNull();
        assertThat(jobs.getTotal()).isZero();
        assertThat(jobs.getData()).isEmpty();
    }

    @Test
    public void testExternalJobRestApiIntegrationNotFound() {
        String url = "http://localhost:" + serverPort + "/external-job-api/jobs/does-not-exist";

        ResponseEntity<String> response = templateWithBasicAuth().getForEntity(url, String.class);

        BasicJsonTester jsonTester = new BasicJsonTester(getClass());

        assertThat(jsonTester.from(response.getBody())).isEqualToJson("{"
                + "\"message\": \"Not found\","
                + "\"exception\": \"Could not find external worker job with id 'does-not-exist'.\""
                + "}");
        assertThat(response.getStatusCode())
                .as("Status code")
                .isEqualTo(HttpStatus.NOT_FOUND);
    }
}
