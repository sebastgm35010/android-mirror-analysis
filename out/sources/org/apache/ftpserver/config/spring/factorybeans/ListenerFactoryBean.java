package org.apache.ftpserver.config.spring.factorybeans;

import org.apache.ftpserver.listener.Listener;
import org.apache.ftpserver.listener.ListenerFactory;
import org.springframework.beans.factory.FactoryBean;

/* JADX INFO: loaded from: classes8.dex */
public class ListenerFactoryBean extends ListenerFactory implements FactoryBean {
    public Object getObject() throws Exception {
        return createListener();
    }

    public Class<?> getObjectType() {
        return Listener.class;
    }

    public boolean isSingleton() {
        return false;
    }
}
