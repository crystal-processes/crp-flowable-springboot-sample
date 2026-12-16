package org.crp.flowable.springboot.sample.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.flowable.common.engine.api.FlowableException;
import org.flowable.common.engine.api.FlowableIllegalArgumentException;
import org.flowable.common.engine.api.FlowableObjectNotFoundException;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.form.api.FormInfo;
import org.flowable.rest.service.api.FormHandlerRestApiInterceptor;
import org.flowable.task.api.Task;
import org.flowable.task.api.history.HistoricTaskInstance;

/**
 * Serves the raw content of classpath form files as the response of the form endpoints.
 * TaskResource returns the result of convertTaskFormInfo/convertStartFormInfo instead of
 * restResponseFactory.getFormModelString(...), so GET /process-api/runtime/tasks/{taskId}/form
 * returns the raw form file (e.g. src/main/resources/ExampleFormComponent.jsx for
 * flowable:formKey="ExampleFormComponent.jsx") that the frontend form engine of crp-flowable-ui
 * loads as a JavaScript module.
 */
public class ClasspathFormHandlerRestApiInterceptor implements FormHandlerRestApiInterceptor {

    @Override
    public String convertStartFormInfo(FormInfo formInfo, ProcessDefinition processDefinition) {
        return getFormContent(formInfo.getKey());
    }

    @Override
    public String convertTaskFormInfo(FormInfo formInfo, Task task) {
        return getFormContent(task.getFormKey());
    }

    @Override
    public String convertHistoricTaskFormInfo(FormInfo formInfo, HistoricTaskInstance task) {
        return getFormContent(task.getFormKey());
    }

    /**
     * Returns the raw content of the classpath resource matching the given flowable:formKey.
     *
     * @param formKey the form key, e.g. "ExampleFormComponent.jsx"
     * @return the raw content of the matching classpath resource
     */
    protected String getFormContent(String formKey) {
        if (formKey == null || formKey.isBlank()) {
            throw new FlowableIllegalArgumentException("formKey must not be empty");
        }
        String resourcePath = formKey.startsWith("/") ? formKey : "/" + formKey;
        try (InputStream inputStream = getClass().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new FlowableObjectNotFoundException("No form content found on the classpath for formKey '" + formKey + "'");
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FlowableException("Unable to read form content for formKey '" + formKey + "'", e);
        }
    }
}
