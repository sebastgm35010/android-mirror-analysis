package org.apache.mina.util;

import i6.c;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class Log4jXmlFormatter extends Formatter {
    private final int DEFAULT_SIZE = 256;
    private final int UPPER_LIMIT = 2048;
    private StringBuffer buf = new StringBuffer(256);
    private boolean locationInfo = false;
    private boolean properties = false;

    @Override // java.util.logging.Formatter
    public String format(LogRecord logRecord) {
        Map mapC;
        Set setKeySet;
        String[] throwableStrRep;
        if (this.buf.capacity() > 2048) {
            this.buf = new StringBuffer(256);
        } else {
            this.buf.setLength(0);
        }
        this.buf.append("<log4j:event logger=\"");
        this.buf.append(Transform.escapeTags(logRecord.getLoggerName()));
        this.buf.append("\" timestamp=\"");
        this.buf.append(logRecord.getMillis());
        this.buf.append("\" level=\"");
        this.buf.append(Transform.escapeTags(logRecord.getLevel().getName()));
        this.buf.append("\" thread=\"");
        this.buf.append(String.valueOf(logRecord.getThreadID()));
        this.buf.append("\">\r\n");
        this.buf.append("<log4j:message><![CDATA[");
        Transform.appendEscapingCDATA(this.buf, logRecord.getMessage());
        this.buf.append("]]></log4j:message>\r\n");
        if (logRecord.getThrown() != null && (throwableStrRep = Transform.getThrowableStrRep(logRecord.getThrown())) != null) {
            this.buf.append("<log4j:throwable><![CDATA[");
            for (String str : throwableStrRep) {
                Transform.appendEscapingCDATA(this.buf, str);
                this.buf.append(HttpProxyConstants.CRLF);
            }
            this.buf.append("]]></log4j:throwable>\r\n");
        }
        if (this.locationInfo) {
            this.buf.append("<log4j:locationInfo class=\"");
            this.buf.append(Transform.escapeTags(logRecord.getSourceClassName()));
            this.buf.append("\" method=\"");
            this.buf.append(Transform.escapeTags(logRecord.getSourceMethodName()));
            this.buf.append("\" file=\"?\" line=\"?\"/>\r\n");
        }
        if (this.properties && (mapC = c.c()) != null && (setKeySet = mapC.keySet()) != null && setKeySet.size() > 0) {
            this.buf.append("<log4j:properties>\r\n");
            Object[] array = setKeySet.toArray();
            Arrays.sort(array);
            int length = array.length;
            for (int i7 = 0; i7 < length; i7++) {
                Object obj = array[i7];
                String string = obj == null ? "" : obj.toString();
                Object obj2 = mapC.get(string);
                if (obj2 != null) {
                    this.buf.append("<log4j:data name=\"");
                    this.buf.append(Transform.escapeTags(string));
                    this.buf.append("\" value=\"");
                    this.buf.append(Transform.escapeTags(String.valueOf(obj2)));
                    this.buf.append("\"/>\r\n");
                }
            }
            this.buf.append("</log4j:properties>\r\n");
        }
        this.buf.append("</log4j:event>\r\n\r\n");
        return this.buf.toString();
    }

    public boolean getLocationInfo() {
        return this.locationInfo;
    }

    public boolean getProperties() {
        return this.properties;
    }

    public void setLocationInfo(boolean z6) {
        this.locationInfo = z6;
    }

    public void setProperties(boolean z6) {
        this.properties = z6;
    }
}
