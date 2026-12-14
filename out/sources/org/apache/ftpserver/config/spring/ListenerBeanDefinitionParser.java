package org.apache.ftpserver.config.spring;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.common.location.LiveTrackingClientAccuracyCategory;
import i6.a;
import i6.b;
import java.net.UnknownHostException;
import org.apache.ftpserver.DataConnectionConfiguration;
import org.apache.ftpserver.DataConnectionConfigurationFactory;
import org.apache.ftpserver.FtpServerConfigurationException;
import org.apache.ftpserver.ipfilter.IpFilterType;
import org.apache.ftpserver.ipfilter.RemoteIpFilter;
import org.apache.ftpserver.listener.ListenerFactory;
import org.apache.ftpserver.ssl.SslConfiguration;
import org.apache.ftpserver.ssl.SslConfigurationFactory;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.AbstractSingleBeanDefinitionParser;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.util.StringUtils;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class ListenerBeanDefinitionParser extends AbstractSingleBeanDefinitionParser {
    private final a LOG = b.i(ListenerBeanDefinitionParser.class);

    private DataConnectionConfiguration parseDataConnection(Element element, SslConfiguration sslConfiguration) {
        DataConnectionConfigurationFactory dataConnectionConfigurationFactory = new DataConnectionConfigurationFactory();
        if (element != null) {
            dataConnectionConfigurationFactory.setImplicitSsl(SpringUtil.parseBoolean(element, "implicit-ssl", false));
            SslConfiguration ssl = parseSsl(element);
            if (ssl != null) {
                this.LOG.debug("SSL configuration found for the data connection");
                dataConnectionConfigurationFactory.setSslConfiguration(ssl);
            }
            dataConnectionConfigurationFactory.setIdleTime(SpringUtil.parseInt(element, "idle-timeout", dataConnectionConfigurationFactory.getIdleTime()));
            Element childElement = SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, "active");
            if (childElement != null) {
                dataConnectionConfigurationFactory.setActiveEnabled(SpringUtil.parseBoolean(childElement, "enabled", true));
                dataConnectionConfigurationFactory.setActiveIpCheck(SpringUtil.parseBoolean(childElement, "ip-check", false));
                dataConnectionConfigurationFactory.setActiveLocalPort(SpringUtil.parseInt(childElement, "local-port", 0));
                String stringFromInetAddress = SpringUtil.parseStringFromInetAddress(childElement, "local-address");
                if (stringFromInetAddress != null) {
                    dataConnectionConfigurationFactory.setActiveLocalAddress(stringFromInetAddress);
                }
            }
            Element childElement2 = SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, LiveTrackingClientAccuracyCategory.PASSIVE);
            if (childElement2 != null) {
                String stringFromInetAddress2 = SpringUtil.parseStringFromInetAddress(childElement2, "address");
                if (stringFromInetAddress2 != null) {
                    dataConnectionConfigurationFactory.setPassiveAddress(stringFromInetAddress2);
                }
                String stringFromInetAddress3 = SpringUtil.parseStringFromInetAddress(childElement2, "external-address");
                if (stringFromInetAddress3 != null) {
                    dataConnectionConfigurationFactory.setPassiveExternalAddress(stringFromInetAddress3);
                }
                String string = SpringUtil.parseString(childElement2, "ports");
                if (string != null) {
                    dataConnectionConfigurationFactory.setPassivePorts(string);
                }
                dataConnectionConfigurationFactory.setPassiveIpCheck(SpringUtil.parseBoolean(childElement2, "ip-check", false));
            }
        } else if (sslConfiguration != null) {
            this.LOG.debug("SSL configuration found for the listener, falling back for that for the data connection");
            dataConnectionConfigurationFactory.setSslConfiguration(sslConfiguration);
        }
        return dataConnectionConfigurationFactory.createDataConnectionConfiguration();
    }

    private SslConfiguration parseSsl(Element element) {
        Element childElement = SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, "ssl");
        if (childElement == null) {
            return null;
        }
        SslConfigurationFactory sslConfigurationFactory = new SslConfigurationFactory();
        Element childElement2 = SpringUtil.getChildElement(childElement, FtpServerNamespaceHandler.FTPSERVER_NS, "keystore");
        if (childElement2 != null) {
            sslConfigurationFactory.setKeystoreFile(SpringUtil.parseFile(childElement2, "file"));
            sslConfigurationFactory.setKeystorePassword(SpringUtil.parseString(childElement2, "password"));
            String string = SpringUtil.parseString(childElement2, "type");
            if (string != null) {
                sslConfigurationFactory.setKeystoreType(string);
            }
            String string2 = SpringUtil.parseString(childElement2, "key-alias");
            if (string2 != null) {
                sslConfigurationFactory.setKeyAlias(string2);
            }
            String string3 = SpringUtil.parseString(childElement2, "key-password");
            if (string3 != null) {
                sslConfigurationFactory.setKeyPassword(string3);
            }
            String string4 = SpringUtil.parseString(childElement2, "algorithm");
            if (string4 != null) {
                sslConfigurationFactory.setKeystoreAlgorithm(string4);
            }
        }
        Element childElement3 = SpringUtil.getChildElement(childElement, FtpServerNamespaceHandler.FTPSERVER_NS, "truststore");
        if (childElement3 != null) {
            sslConfigurationFactory.setTruststoreFile(SpringUtil.parseFile(childElement3, "file"));
            sslConfigurationFactory.setTruststorePassword(SpringUtil.parseString(childElement3, "password"));
            String string5 = SpringUtil.parseString(childElement3, "type");
            if (string5 != null) {
                sslConfigurationFactory.setTruststoreType(string5);
            }
            String string6 = SpringUtil.parseString(childElement3, "algorithm");
            if (string6 != null) {
                sslConfigurationFactory.setTruststoreAlgorithm(string6);
            }
        }
        String string7 = SpringUtil.parseString(childElement, "client-authentication");
        if (string7 != null) {
            sslConfigurationFactory.setClientAuthentication(string7);
        }
        String string8 = SpringUtil.parseString(childElement, "enabled-ciphersuites");
        if (string8 != null) {
            sslConfigurationFactory.setEnabledCipherSuites(string8.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
        }
        String string9 = SpringUtil.parseString(childElement, "protocol");
        if (string9 != null) {
            sslConfigurationFactory.setSslProtocol(string9);
        }
        return sslConfigurationFactory.createSslConfiguration();
    }

    protected void doParse(Element element, ParserContext parserContext, BeanDefinitionBuilder beanDefinitionBuilder) {
        BeanDefinitionBuilder beanDefinitionBuilderGenericBeanDefinition = BeanDefinitionBuilder.genericBeanDefinition(ListenerFactory.class);
        if (StringUtils.hasText(element.getAttribute("port"))) {
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("port", Integer.valueOf(element.getAttribute("port")));
        }
        SslConfiguration ssl = parseSsl(element);
        if (ssl != null) {
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sslConfiguration", ssl);
        }
        beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("dataConnectionConfiguration", parseDataConnection(SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, "data-connection"), ssl));
        if (StringUtils.hasText(element.getAttribute("idle-timeout"))) {
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("idleTimeout", Integer.valueOf(SpringUtil.parseInt(element, "idle-timeout", 300)));
        }
        String stringFromInetAddress = SpringUtil.parseStringFromInetAddress(element, "local-address");
        if (stringFromInetAddress != null) {
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("serverAddress", stringFromInetAddress);
        }
        beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("implicitSsl", Boolean.valueOf(SpringUtil.parseBoolean(element, "implicit-ssl", false)));
        Element childElement = SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, "blacklist");
        if (childElement != null) {
            this.LOG.w("Element 'blacklist' is deprecated, and may be removed in a future release. Please use 'remote-ip-filter' instead. ");
            try {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sessionFilter", new RemoteIpFilter(IpFilterType.DENY, childElement.getTextContent()));
            } catch (UnknownHostException e7) {
                throw new IllegalArgumentException("Invalid IP address or subnet in the 'blacklist' element", e7);
            }
        }
        Element childElement2 = SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, "remote-ip-filter");
        if (childElement2 != null) {
            if (childElement != null) {
                throw new FtpServerConfigurationException("Element 'remote-ip-filter' may not be used when 'blacklist' element is specified. ");
            }
            try {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sessionFilter", new RemoteIpFilter(IpFilterType.parse(childElement2.getAttribute("type")), childElement2.getTextContent()));
            } catch (UnknownHostException unused) {
                throw new IllegalArgumentException("Invalid IP address or subnet in the 'remote-ip-filter' element");
            }
        }
        AbstractBeanDefinition beanDefinition = beanDefinitionBuilderGenericBeanDefinition.getBeanDefinition();
        String strGenerateBeanName = parserContext.getReaderContext().generateBeanName(beanDefinition);
        registerBeanDefinition(new BeanDefinitionHolder(beanDefinition, strGenerateBeanName), parserContext.getRegistry());
        beanDefinitionBuilder.getRawBeanDefinition().setFactoryBeanName(strGenerateBeanName);
        beanDefinitionBuilder.getRawBeanDefinition().setFactoryMethodName("createListener");
    }

    protected Class<?> getBeanClass(Element element) {
        return null;
    }
}
