package org.crp.flowable.springboot.sample.services.impl;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.flowable.form.api.FormDefinition;
import org.flowable.form.api.FormDefinitionQuery;
import org.flowable.form.api.FormDeploymentBuilder;
import org.flowable.form.api.FormDeploymentQuery;
import org.flowable.form.api.FormInfo;
import org.flowable.form.api.FormRepositoryService;
import org.flowable.form.api.NativeFormDefinitionQuery;
import org.flowable.form.api.NativeFormDeploymentQuery;
import org.flowable.form.model.SimpleFormModel;

/**
 * FormRepositoryService implementation for classpath backed forms (flowable:formKey). Only the
 * form model lookup methods are implemented: they resolve a flowable:formKey (e.g. the formKey of
 * a start event or user task) to a FormInfo carrying that key. The raw content of the matching
 * classpath file is fetched where the REST response string is produced, see
 * ClasspathFormHandlerRestApiInterceptor. There is no form engine database behind this
 * implementation, so deployment/definition management methods are no-ops.
 */
public class ClasspathFormRepositoryService implements FormRepositoryService {

    /**
     * Minimal FormInfo for a classpath backed form.
     */
    protected FormInfo getFormInfo(String formKey) {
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
    public FormInfo getFormModelById(String formDefinitionId) {
        return getFormInfo(formDefinitionId);
    }

    @Override
    public FormInfo getFormModelByKey(String formDefinitionKey) {
        return getFormInfo(formDefinitionKey);
    }

    @Override
    public FormInfo getFormModelByKey(String formDefinitionKey, String tenantId, boolean fallbackToDefaultTenant) {
        return getFormInfo(formDefinitionKey);
    }

    @Override
    public FormInfo getFormModelByKeyAndParentDeploymentId(String formDefinitionKey, String parentDeploymentId) {
        return getFormInfo(formDefinitionKey);
    }

    @Override
    public FormInfo getFormModelByKeyAndParentDeploymentId(String formDefinitionKey, String parentDeploymentId,
            String tenantId, boolean fallbackToDefaultTenant) {
        return getFormInfo(formDefinitionKey);
    }

    @Override
    public FormDeploymentBuilder createDeployment() {
        throw new UnsupportedOperationException("No form engine database behind this implementation");
    }

    @Override
    public void deleteDeployment(String deploymentId) {
        // no deployments are stored
    }

    @Override
    public void deleteDeployment(String deploymentId, boolean cascade) {
        // no deployments are stored
    }

    @Override
    public FormDefinitionQuery createFormDefinitionQuery() {
        return null;
    }

    @Override
    public NativeFormDefinitionQuery createNativeFormDefinitionQuery() {
        return null;
    }

    @Override
    public void setDeploymentCategory(String deploymentId, String category) {
        // no deployments are stored
    }

    @Override
    public void setDeploymentTenantId(String deploymentId, String tenantId) {
        // no deployments are stored
    }

    @Override
    public void changeDeploymentParentDeploymentId(String deploymentId, String newParentDeploymentId) {
        // no deployments are stored
    }

    @Override
    public List<String> getDeploymentResourceNames(String deploymentId) {
        return List.of();
    }

    @Override
    public InputStream getResourceAsStream(String deploymentId, String resourceName) {
        return null;
    }

    @Override
    public FormDeploymentQuery createDeploymentQuery() {
        return null;
    }

    @Override
    public NativeFormDeploymentQuery createNativeDeploymentQuery() {
        return null;
    }

    @Override
    public FormDefinition getFormDefinition(String formDefinitionId) {
        return null;
    }

    @Override
    public InputStream getFormDefinitionResource(String formDefinitionId) {
        return null;
    }

    @Override
    public void setFormDefinitionCategory(String formDefinitionId, String category) {
        // no form definitions are stored
    }
}
