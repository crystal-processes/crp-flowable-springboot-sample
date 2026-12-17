package org.crp.flowable.springboot.sample.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.form.api.FormInfo;
import org.flowable.task.api.Task;
import org.junit.jupiter.api.Test;

class ClasspathFormHandlerRestApiInterceptorTest {

    private final ClasspathFormHandlerRestApiInterceptor interceptor = new ClasspathFormHandlerRestApiInterceptor();

    @Test
    void taskFormInfoReturnsRawClasspathContentFile() throws Exception {
        Task task = mock(Task.class);
        when(task.getFormKey()).thenReturn("ExampleFormComponent.jsx");

        String content = interceptor.convertTaskFormInfo(null, task);

        String expectedContent;
        try (InputStream inputStream = getClass().getResourceAsStream("/ExampleFormComponent.jsx")) {
            assertThat(inputStream).as("ExampleFormComponent.jsx must be on the classpath").isNotNull();
            expectedContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
        assertThat(content).isEqualTo(expectedContent);
    }

    @Test
    void startFormInfoReturnsRawClasspathContentFile() throws Exception {
        FormInfo formInfo = mock(FormInfo.class);
        when(formInfo.getKey()).thenReturn("ExampleStartFormComponent.jsx");
        ProcessDefinition processDefinition = mock(ProcessDefinition.class);

        String content = interceptor.convertStartFormInfo(formInfo, processDefinition);

        String expectedContent;
        try (InputStream inputStream = getClass().getResourceAsStream("/ExampleStartFormComponent.jsx")) {
            assertThat(inputStream).as("ExampleStartFormComponent.jsx must be on the classpath").isNotNull();
            expectedContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
        assertThat(content).isEqualTo(expectedContent);
    }
}
