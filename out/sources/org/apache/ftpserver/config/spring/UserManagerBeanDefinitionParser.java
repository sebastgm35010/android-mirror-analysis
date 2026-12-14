package org.apache.ftpserver.config.spring;

import org.apache.ftpserver.usermanager.ClearTextPasswordEncryptor;
import org.apache.ftpserver.usermanager.DbUserManagerFactory;
import org.apache.ftpserver.usermanager.Md5PasswordEncryptor;
import org.apache.ftpserver.usermanager.PropertiesUserManagerFactory;
import org.apache.ftpserver.usermanager.SaltedPasswordEncryptor;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.AbstractSingleBeanDefinitionParser;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.util.StringUtils;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class UserManagerBeanDefinitionParser extends AbstractSingleBeanDefinitionParser {
    private String getSql(Element element, String str) {
        return SpringUtil.getChildElementText(element, FtpServerNamespaceHandler.FTPSERVER_NS, str);
    }

    protected void doParse(Element element, ParserContext parserContext, BeanDefinitionBuilder beanDefinitionBuilder) {
        Class<DbUserManagerFactory> cls = element.getLocalName().equals("file-user-manager") ? PropertiesUserManagerFactory.class : DbUserManagerFactory.class;
        BeanDefinitionBuilder beanDefinitionBuilderGenericBeanDefinition = BeanDefinitionBuilder.genericBeanDefinition(cls);
        if (StringUtils.hasText(element.getAttribute("encrypt-passwords"))) {
            String attribute = element.getAttribute("encrypt-passwords");
            if (attribute.equals("true") || attribute.equals("md5")) {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("passwordEncryptor", new Md5PasswordEncryptor());
            } else if (attribute.equals("salted")) {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("passwordEncryptor", new SaltedPasswordEncryptor());
            } else {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("passwordEncryptor", new ClearTextPasswordEncryptor());
            }
        }
        if (cls == PropertiesUserManagerFactory.class) {
            if (StringUtils.hasText(element.getAttribute("file"))) {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("file", element.getAttribute("file"));
            }
            if (StringUtils.hasText(element.getAttribute("url"))) {
                beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("url", element.getAttribute("url"));
            }
        } else {
            Element childElement = SpringUtil.getChildElement(SpringUtil.getChildElement(element, FtpServerNamespaceHandler.FTPSERVER_NS, "data-source"), null, null);
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("dataSource", "bean".equals(childElement.getLocalName()) ? parserContext.getDelegate().parseBeanDefinitionElement(childElement, beanDefinitionBuilder.getBeanDefinition()) : parserContext.getDelegate().parsePropertySubElement(childElement, beanDefinitionBuilder.getBeanDefinition()));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserInsert", getSql(element, "insert-user"));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserUpdate", getSql(element, "update-user"));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserDelete", getSql(element, "delete-user"));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserSelect", getSql(element, "select-user"));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserSelectAll", getSql(element, "select-all-users"));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserAdmin", getSql(element, "is-admin"));
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("sqlUserAuthenticate", getSql(element, "authenticate"));
        }
        AbstractBeanDefinition beanDefinition = beanDefinitionBuilderGenericBeanDefinition.getBeanDefinition();
        String strGenerateBeanName = parserContext.getReaderContext().generateBeanName(beanDefinition);
        registerBeanDefinition(new BeanDefinitionHolder(beanDefinition, strGenerateBeanName), parserContext.getRegistry());
        beanDefinitionBuilder.getRawBeanDefinition().setFactoryBeanName(strGenerateBeanName);
        beanDefinitionBuilder.getRawBeanDefinition().setFactoryMethodName("createUserManager");
    }

    protected Class<?> getBeanClass(Element element) {
        return null;
    }
}
