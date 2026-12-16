package org.crp.flowable.springboot.sample;

import org.crp.flowable.springboot.sample.config.ClasspathFormEngineConfigurationApi;
import org.crp.flowable.springboot.sample.config.ClasspathFormHandlerRestApiInterceptor;
import org.crp.flowable.springboot.sample.services.ContractService;
import org.crp.flowable.springboot.sample.services.InsuranceEventService;
import org.crp.flowable.springboot.sample.services.MoneyService;
import org.crp.flowable.springboot.sample.services.ReportService;
import org.crp.flowable.springboot.sample.services.impl.DefaultContractService;
import org.crp.flowable.springboot.sample.services.impl.DefaultInsuranceEventService;
import org.crp.flowable.springboot.sample.services.impl.DefaultMoneyService;
import org.crp.flowable.springboot.sample.services.impl.DefaultReportService;
import org.flowable.common.engine.impl.interceptor.EngineConfigurationConstants;
import org.flowable.engine.ProcessEngine;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AcmeAppConfiguration {

    @Bean
    ClasspathFormEngineConfigurationApi classpathFormEngineConfigurationApi() {
        return new ClasspathFormEngineConfigurationApi();
    }

    @Bean
    ClasspathFormHandlerRestApiInterceptor classpathFormHandlerRestApiInterceptor() {
        return new ClasspathFormHandlerRestApiInterceptor();
    }

    /**
     * Registers the classpath backed FormEngineConfigurationApi in the process engine once it is built.
     * The registration has to happen after the engine is built: when the app engine is present, the engine
     * configurators run before the process engine configuration gets the final engine configurations map.
     */
    @Bean
    InitializingBean classpathFormEngineConfigurationRegistrar(ProcessEngine processEngine,
            ClasspathFormEngineConfigurationApi formEngineConfigurationApi) {
        return () -> processEngine.getProcessEngineConfiguration()
                .getEngineConfigurations()
                .put(EngineConfigurationConstants.KEY_FORM_ENGINE_CONFIG, formEngineConfigurationApi);
    }

    @Bean
    ContractService contractService() {
        return new DefaultContractService();
    }

    @Bean
    MoneyService moneyService() {
        return new DefaultMoneyService();
    }

    @Bean
    ReportService reportService() {
        return new DefaultReportService();
    }

    @Bean
    InsuranceEventService insuranceEventService() {
        return new DefaultInsuranceEventService();
    }
}
