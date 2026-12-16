package org.crp.flowable.springboot.sample.services.impl;

import java.util.ArrayList;
import java.util.Map;

import org.flowable.form.api.FormInfo;
import org.flowable.form.api.FormInstance;
import org.flowable.form.api.FormInstanceInfo;
import org.flowable.form.api.FormInstanceQuery;
import org.flowable.form.api.FormService;
import org.flowable.form.model.SimpleFormModel;

/**
 * FormService implementation for classpath backed forms (flowable:formKey). It resolves a
 * flowable:formKey to a FormInfo; the raw content of the matching classpath file
 * (e.g. src/main/resources/ExampleFormComponent.jsx for flowable:formKey="ExampleFormComponent.jsx")
 * is fetched where the REST response string is produced, see ClasspathFormHandlerRestApiInterceptor.
 * There is no form engine database behind this implementation, so form instance persistence
 * methods are no-ops and form instance queries return null.
 */
public class ClasspathFormService implements FormService {

    /**
     * Minimal FormInfo for a classpath backed form.
     */
    protected FormInfo getFormModel(String formKey) {
        SimpleFormModel formModel = new SimpleFormModel();
        formModel.setKey(formKey);
        formModel.setName(formKey);
        formModel.setFields(new ArrayList<>());

        FormInfo formInfo = new FormInfo();
        formInfo.setKey(formKey);
        formInfo.setName(formKey);
        formInfo.setFormModel(formModel);
        return formInfo;
    }

    @Override
    public void validateFormFields(String elementId, String elementType, String scopeId, String scopeDefinitionId,
            String scopeType, FormInfo formInfo, Map<String, Object> values) {
        // no form field validation without a form engine
    }

    @Override
    public Map<String, Object> getVariablesFromFormSubmission(String elementId, String elementType, String scopeId,
            String scopeDefinitionId, String scopeType, FormInfo formInfo, Map<String, Object> values, String outcome) {
        return values;
    }

    @Override
    public FormInfo getFormModelWithVariablesById(String formDefinitionId, String taskId, Map<String, Object> variables) {
        return getFormModel(formDefinitionId);
    }

    @Override
    public FormInfo getFormModelWithVariablesById(String formDefinitionId, String taskId, Map<String, Object> variables,
            String tenantId, boolean fallbackToDefaultTenant) {
        return getFormModel(formDefinitionId);
    }

    @Override
    public FormInfo getFormModelWithVariablesByKey(String formDefinitionKey, String taskId, Map<String, Object> variables) {
        return getFormModel(formDefinitionKey);
    }

    @Override
    public FormInfo getFormModelWithVariablesByKey(String formDefinitionKey, String taskId, Map<String, Object> variables,
            String tenantId, boolean fallbackToDefaultTenant) {
        return getFormModel(formDefinitionKey);
    }

    @Override
    public FormInfo getFormModelWithVariablesByKeyAndParentDeploymentId(String formDefinitionKey, String parentDeploymentId,
            String taskId, Map<String, Object> variables) {
        return getFormModel(formDefinitionKey);
    }

    @Override
    public FormInfo getFormModelWithVariablesByKeyAndParentDeploymentId(String formDefinitionKey, String parentDeploymentId,
            String taskId, Map<String, Object> variables, String tenantId, boolean fallbackToDefaultTenant) {
        return getFormModel(formDefinitionKey);
    }

    @Override
    public FormInstance createFormInstance(Map<String, Object> variables, FormInfo formInfo, String taskId,
            String processInstanceId, String processDefinitionId, String tenantId, String outcome) {
        return null;
    }

    @Override
    public FormInstance saveFormInstance(Map<String, Object> variables, FormInfo formInfo, String taskId,
            String processInstanceId, String processDefinitionId, String tenantId, String outcome) {
        return null;
    }

    @Override
    public FormInstance saveFormInstanceByFormDefinitionId(Map<String, Object> variables, String formDefinitionId,
            String taskId, String processInstanceId, String processDefinitionId, String tenantId, String outcome) {
        return null;
    }

    @Override
    public FormInstance createFormInstanceWithScopeId(Map<String, Object> variables, FormInfo formInfo, String taskId,
            String scopeId, String scopeType, String scopeDefinitionId, String tenantId, String outcome) {
        return null;
    }

    @Override
    public FormInstance saveFormInstanceWithScopeId(Map<String, Object> variables, FormInfo formInfo, String taskId,
            String scopeId, String scopeType, String scopeDefinitionId, String tenantId, String outcome) {
        return null;
    }

    @Override
    public FormInstance saveFormInstanceWithScopeId(Map<String, Object> variables, String formDefinitionId, String taskId,
            String scopeId, String scopeType, String scopeDefinitionId, String tenantId, String outcome) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelById(String formInstanceId, Map<String, Object> variables) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelById(String formDefinitionId, String taskId, String processInstanceId,
            Map<String, Object> variables) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelById(String formDefinitionId, String taskId, String processInstanceId,
            Map<String, Object> variables, String tenantId, boolean fallbackToDefaultTenant) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKey(String formDefinitionKey, String taskId, String processInstanceId,
            Map<String, Object> variables) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKey(String formDefinitionKey, String taskId, String processInstanceId,
            Map<String, Object> variables, String tenantId, boolean fallbackToDefaultTenant) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKeyAndParentDeploymentId(String formDefinitionKey, String parentDeploymentId,
            String taskId, String processInstanceId, Map<String, Object> variables) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKeyAndParentDeploymentId(String formDefinitionKey, String parentDeploymentId,
            String taskId, String processInstanceId, Map<String, Object> variables, String tenantId, boolean fallbackToDefaultTenant) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKeyAndScopeId(String formDefinitionKey, String scopeId, String scopeType,
            Map<String, Object> variables) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKeyAndScopeId(String formDefinitionKey, String scopeId, String scopeType,
            Map<String, Object> variables, String tenantId, boolean fallbackToDefaultTenant) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKeyAndParentDeploymentIdAndScopeId(String formDefinitionKey,
            String parentDeploymentId, String scopeId, String scopeType, Map<String, Object> variables) {
        return null;
    }

    @Override
    public FormInstanceInfo getFormInstanceModelByKeyAndParentDeploymentIdAndScopeId(String formDefinitionKey,
            String parentDeploymentId, String scopeId, String scopeType, Map<String, Object> variables, String tenantId,
            boolean fallbackToDefaultTenant) {
        return null;
    }

    @Override
    public FormInstanceQuery createFormInstanceQuery() {
        return null;
    }

    @Override
    public byte[] getFormInstanceValues(String formInstanceId) {
        return null;
    }

    @Override
    public void deleteFormInstance(String formInstanceId) {
        // no form instances are stored
    }

    @Override
    public void deleteFormInstancesByFormDefinition(String formDefinitionId) {
        // no form instances are stored
    }

    @Override
    public void deleteFormInstancesByProcessDefinition(String processDefinitionId) {
        // no form instances are stored
    }

    @Override
    public void deleteFormInstancesByScopeDefinition(String scopeDefinitionId) {
        // no form instances are stored
    }
}
