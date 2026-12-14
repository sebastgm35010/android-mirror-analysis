package org.apache.ftpserver.config.spring.factorybeans;

import org.apache.ftpserver.ssl.SslConfiguration;
import org.apache.ftpserver.ssl.SslConfigurationFactory;
import org.springframework.beans.factory.FactoryBean;

/* JADX INFO: loaded from: classes8.dex */
public class SslConfigurationFactoryBean extends SslConfigurationFactory implements FactoryBean {
    public Object getObject() throws Exception {
        return createSslConfiguration();
    }

    public Class<?> getObjectType() {
        return SslConfiguration.class;
    }

    public boolean isSingleton() {
        return false;
    }
}
