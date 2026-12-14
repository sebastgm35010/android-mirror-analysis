package org.apache.ftpserver.message.impl;

import i6.a;
import i6.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.apache.ftpserver.FtpServerConfigurationException;
import org.apache.ftpserver.message.MessageResource;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultMessageResource implements MessageResource {
    private static final String RESOURCE_PATH = "org/apache/ftpserver/message/";
    private final a LOG = b.i(DefaultMessageResource.class);
    private final List<String> languages;
    private final Map<String, PropertiesPair> messages;

    private static class PropertiesPair {
        public Properties customProperties;
        public Properties defaultProperties;

        private PropertiesPair() {
            this.defaultProperties = new Properties();
            this.customProperties = new Properties();
        }
    }

    public DefaultMessageResource(List<String> list, File file) throws Throwable {
        if (list != null) {
            this.languages = Collections.unmodifiableList(list);
        } else {
            this.languages = null;
        }
        this.messages = new HashMap();
        if (list != null) {
            for (String str : list) {
                this.messages.put(str, createPropertiesPair(str, file));
            }
        }
        this.messages.put(null, createPropertiesPair(null, file));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [org.apache.ftpserver.message.impl.DefaultMessageResource$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private PropertiesPair createPropertiesPair(String str, File file) throws Throwable {
        String str2;
        File file2;
        ?? r6 = 0;
        FileInputStream fileInputStream = null;
        fileInputStream = null;
        FileInputStream fileInputStream2 = null;
        PropertiesPair propertiesPair = new PropertiesPair();
        if (str == null) {
            str2 = "org/apache/ftpserver/message/FtpStatus.properties";
        } else {
            str2 = "org/apache/ftpserver/message/FtpStatus_" + str + ".properties";
        }
        try {
            InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream(str2);
            try {
                if (resourceAsStream == null) {
                    throw new FtpServerConfigurationException("Failed to load messages from \"" + str2 + "\", file not found in classpath");
                }
                try {
                    propertiesPair.defaultProperties.load(resourceAsStream);
                    IoUtils.close(resourceAsStream);
                    if (str == null) {
                        file2 = new File(file, "FtpStatus.gen");
                    } else {
                        file2 = new File(file, "FtpStatus_" + str + ".gen");
                    }
                    try {
                        try {
                            if (file2.exists()) {
                                FileInputStream fileInputStream3 = new FileInputStream(file2);
                                try {
                                    propertiesPair.customProperties.load(fileInputStream3);
                                    fileInputStream = fileInputStream3;
                                } catch (Exception e7) {
                                    e = e7;
                                    fileInputStream2 = fileInputStream3;
                                    this.LOG.f("MessageResourceImpl.createPropertiesPair()", e);
                                    throw new FtpServerConfigurationException("MessageResourceImpl.createPropertiesPair()", e);
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream2 = fileInputStream3;
                                    IoUtils.close(fileInputStream2);
                                    throw th;
                                }
                            }
                            IoUtils.close(fileInputStream);
                            return propertiesPair;
                        } catch (Exception e8) {
                            e = e8;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException unused) {
                    throw new FtpServerConfigurationException("Failed to load messages from \"" + str2 + "\", file not found in classpath");
                }
            } catch (Throwable th3) {
                th = th3;
                r6 = resourceAsStream;
                IoUtils.close((InputStream) r6);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public void dispose() {
        Iterator<String> it = this.messages.keySet().iterator();
        while (it.hasNext()) {
            PropertiesPair propertiesPair = this.messages.get(it.next());
            propertiesPair.customProperties.clear();
            propertiesPair.defaultProperties.clear();
        }
        this.messages.clear();
    }

    @Override // org.apache.ftpserver.message.MessageResource
    public List<String> getAvailableLanguages() {
        List<String> list = this.languages;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // org.apache.ftpserver.message.MessageResource
    public String getMessage(int i7, String str, String str2) {
        String property;
        PropertiesPair propertiesPair;
        String strValueOf = String.valueOf(i7);
        if (str != null) {
            strValueOf = strValueOf + '.' + str;
        }
        if (str2 != null) {
            PropertiesPair propertiesPair2 = this.messages.get(str2.toLowerCase());
            if (propertiesPair2 != null) {
                property = propertiesPair2.customProperties.getProperty(strValueOf);
                if (property == null) {
                    property = propertiesPair2.defaultProperties.getProperty(strValueOf);
                }
            } else {
                property = null;
            }
        } else {
            property = null;
        }
        if (property != null || (propertiesPair = this.messages.get(null)) == null) {
            return property;
        }
        String property2 = propertiesPair.customProperties.getProperty(strValueOf);
        return property2 == null ? propertiesPair.defaultProperties.getProperty(strValueOf) : property2;
    }

    @Override // org.apache.ftpserver.message.MessageResource
    public Map<String, String> getMessages(String str) {
        Properties properties = new Properties();
        PropertiesPair propertiesPair = this.messages.get(null);
        if (propertiesPair != null) {
            properties.putAll(propertiesPair.defaultProperties);
            properties.putAll(propertiesPair.customProperties);
        }
        if (str != null) {
            PropertiesPair propertiesPair2 = this.messages.get(str.toLowerCase());
            if (propertiesPair2 != null) {
                properties.putAll(propertiesPair2.defaultProperties);
                properties.putAll(propertiesPair2.customProperties);
            }
        }
        HashMap map = new HashMap();
        for (Object obj : properties.keySet()) {
            map.put(obj.toString(), properties.getProperty(obj.toString()));
        }
        return Collections.unmodifiableMap(map);
    }
}
