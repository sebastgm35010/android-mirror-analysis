package org.apache.ftpserver.config.spring;

import org.apache.ftpserver.command.CommandFactory;
import org.apache.ftpserver.command.CommandFactoryFactory;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.ManagedMap;
import org.springframework.beans.factory.xml.AbstractSingleBeanDefinitionParser;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.util.StringUtils;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class CommandFactoryBeanDefinitionParser extends AbstractSingleBeanDefinitionParser {
    protected void doParse(Element element, ParserContext parserContext, BeanDefinitionBuilder beanDefinitionBuilder) {
        BeanDefinitionBuilder beanDefinitionBuilderGenericBeanDefinition = BeanDefinitionBuilder.genericBeanDefinition(CommandFactoryFactory.class);
        ManagedMap managedMap = new ManagedMap();
        for (Element element2 : SpringUtil.getChildElements(element)) {
            managedMap.put(element2.getAttribute("name"), SpringUtil.parseSpringChildElement(element2, parserContext, beanDefinitionBuilder));
        }
        beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("commandMap", managedMap);
        if (StringUtils.hasText(element.getAttribute("use-default"))) {
            beanDefinitionBuilderGenericBeanDefinition.addPropertyValue("useDefaultCommands", Boolean.valueOf(element.getAttribute("use-default")));
        }
        AbstractBeanDefinition beanDefinition = beanDefinitionBuilderGenericBeanDefinition.getBeanDefinition();
        String strGenerateBeanName = parserContext.getReaderContext().generateBeanName(beanDefinition);
        registerBeanDefinition(new BeanDefinitionHolder(beanDefinition, strGenerateBeanName), parserContext.getRegistry());
        beanDefinitionBuilder.getRawBeanDefinition().setFactoryBeanName(strGenerateBeanName);
        beanDefinitionBuilder.getRawBeanDefinition().setFactoryMethodName("createCommandFactory");
    }

    protected Class<? extends CommandFactory> getBeanClass(Element element) {
        return null;
    }
}
