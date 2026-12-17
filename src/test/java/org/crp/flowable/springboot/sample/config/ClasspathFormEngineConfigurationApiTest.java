package org.crp.flowable.springboot.sample.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.crp.flowable.springboot.sample.services.impl.ClasspathFormRepositoryService;
import org.crp.flowable.springboot.sample.services.impl.ClasspathFormService;
import org.flowable.form.api.FormInfo;
import org.flowable.form.api.FormRepositoryService;
import org.flowable.form.api.FormService;
import org.junit.jupiter.api.Test;

class ClasspathFormEngineConfigurationApiTest {

    private final ClasspathFormEngineConfigurationApi configurationApi = new ClasspathFormEngineConfigurationApi();

    @Test
    void managementServiceIsNullAndRepositoryServiceIsClasspathBacked() {
        assertThat(configurationApi.getFormManagementService()).isNull();
        assertThat(configurationApi.getFormRepositoryService()).isInstanceOf(ClasspathFormRepositoryService.class);
    }

    @Test
    void repositoryServiceResolvesFormKeyToFormInfo() {
        FormRepositoryService repositoryService = configurationApi.getFormRepositoryService();

        FormInfo formInfo = repositoryService.getFormModelByKeyAndParentDeploymentId(
                "ExampleFormComponent.jsx", "deploymentId", "tenantId", true);

        assertThat(formInfo).isNotNull();
        assertThat(formInfo.getKey()).isEqualTo("ExampleFormComponent.jsx");
        assertThat(repositoryService.getFormModelByKey("ExampleFormComponent.jsx", "tenantId", true).getKey())
                .isEqualTo("ExampleFormComponent.jsx");
    }

    @Test
    void formServiceReturnsNewClasspathFormService() {
        FormService formService = configurationApi.getFormService();

        assertThat(formService).isInstanceOf(ClasspathFormService.class);
        assertThat(configurationApi.getFormService()).isNotSameAs(formService);
    }

    @Test
    void formKeyModelMethodsReturnFormInfoWithKey() {
        FormService formService = configurationApi.getFormService();

        FormInfo formInfo = formService.getFormModelWithVariablesByKeyAndParentDeploymentId(
                "ExampleFormComponent.jsx", null, "taskId", Map.of(), "tenantId", true);

        assertThat(formInfo).isNotNull();
        assertThat(formInfo.getKey()).isEqualTo("ExampleFormComponent.jsx");
        assertThat(formService.getFormModelWithVariablesByKey("ExampleFormComponent.jsx", "taskId", Map.of()).getKey())
                .isEqualTo("ExampleFormComponent.jsx");
        assertThat(formService.getFormModelWithVariablesByKey("ExampleFormComponent.jsx", "taskId", Map.of(), "tenantId", true).getKey())
                .isEqualTo("ExampleFormComponent.jsx");
        assertThat(formService.getFormModelWithVariablesByKeyAndParentDeploymentId("ExampleFormComponent.jsx", "deploymentId", "taskId", Map.of()).getKey())
                .isEqualTo("ExampleFormComponent.jsx");
    }
}
