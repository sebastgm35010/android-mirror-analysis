package org.apache.ftpserver.config.spring.factorybeans;

import org.apache.ftpserver.FtpServer;
import org.apache.ftpserver.FtpServerFactory;
import org.springframework.beans.factory.FactoryBean;

/* JADX INFO: loaded from: classes8.dex */
public class FtpServerFactoryBean extends FtpServerFactory implements FactoryBean {
    public Object getObject() throws Exception {
        return createServer();
    }

    public Class<?> getObjectType() {
        return FtpServer.class;
    }

    public boolean isSingleton() {
        return false;
    }
}
