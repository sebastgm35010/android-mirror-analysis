package org.apache.ftpserver;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class Version {
    public static String getVersion() {
        Properties properties = new Properties();
        InputStream resourceAsStream = null;
        try {
            try {
                resourceAsStream = Version.class.getClassLoader().getResourceAsStream("org/apache/ftpserver/ftpserver.properties");
                properties.load(resourceAsStream);
                String property = properties.getProperty("ftpserver.version");
                IoUtils.close(resourceAsStream);
                return property;
            } catch (IOException e7) {
                throw new RuntimeException("Failed to read version", e7);
            }
        } catch (Throwable th) {
            IoUtils.close(resourceAsStream);
            throw th;
        }
    }
}
