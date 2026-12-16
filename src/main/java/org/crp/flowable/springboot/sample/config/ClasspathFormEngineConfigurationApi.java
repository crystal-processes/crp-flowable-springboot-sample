package org.crp.flowable.springboot.sample.config;

import java.io.InputStream;

import org.crp.flowable.springboot.sample.services.impl.ClasspathFormService;
import org.flowable.common.engine.impl.AbstractEngineConfiguration;
import org.flowable.common.engine.impl.db.SchemaManager;
import org.flowable.common.engine.impl.interceptor.CommandInterceptor;
import org.flowable.common.engine.impl.interceptor.EngineConfigurationConstants;
import org.flowable.form.api.FormEngineConfigurationApi;
import org.flowable.form.api.FormManagementService;
import org.flowable.form.api.FormRepositoryService;
import org.flowable.form.api.FormService;

/**
 * FormEngineConfigurationApi backed by classpath form content files instead of the form engine
 * database. Registered in the process engine configurations under
 * {@link EngineConfigurationConstants#KEY_FORM_ENGINE_CONFIG} so that form lookups by
 * flowable:formKey (e.g. "ExampleFormComponent.jsx") resolve to the matching classpath resource.
 * This configuration is only an api provider, it is never built into a form engine.
 */
public class ClasspathFormEngineConfigurationApi extends AbstractEngineConfiguration implements FormEngineConfigurationApi {

    @Override
    public FormManagementService getFormManagementService() {
        return null;
    }

    @Override
    public FormRepositoryService getFormRepositoryService() {
        return null;
    }

    @Override
    public FormService getFormService() {
        return new ClasspathFormService();
    }

    @Override
    protected SchemaManager createEngineSchemaManager() {
        return null;
    }

    @Override
    public String getEngineCfgKey() {
        return EngineConfigurationConstants.KEY_FORM_ENGINE_CONFIG;
    }

    @Override
    public String getEngineScopeType() {
        return "form";
    }

    @Override
    public CommandInterceptor createTransactionInterceptor() {
        return null;
    }

    @Override
    protected void initDbSqlSessionFactoryEntitySettings() {
        // no database behind this configuration
    }

    @Override
    public InputStream getMyBatisXmlConfigurationStream() {
        return null;
    }

    @Override
    public String getEngineName() {
        return "classpath-form-engine";
    }
}
