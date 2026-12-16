package org.crp.flowable.springboot.sample.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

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
}
