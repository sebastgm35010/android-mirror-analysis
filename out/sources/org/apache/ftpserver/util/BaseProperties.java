package org.apache.ftpserver.util;

import j$.util.DesugarTimeZone;
import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.TimeZone;
import org.apache.ftpserver.ftplet.FtpException;

/* JADX INFO: loaded from: classes8.dex */
public class BaseProperties extends Properties {
    private static final long serialVersionUID = 5572645129592131953L;

    public BaseProperties() {
    }

    public boolean getBoolean(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            return property.toLowerCase().equals("true");
        }
        throw new FtpException(str + " not found");
    }

    public Class<?> getClass(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            try {
                return Class.forName(property);
            } catch (ClassNotFoundException e7) {
                throw new FtpException("BaseProperties.getClass()", e7);
            }
        }
        throw new FtpException(str + " not found");
    }

    public Date getDate(String str, DateFormat dateFormat) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            try {
                return dateFormat.parse(property);
            } catch (ParseException e7) {
                throw new FtpException("BaseProperties.getdate()", e7);
            }
        }
        throw new FtpException(str + " not found");
    }

    public SimpleDateFormat getDateFormat(String str) throws FtpException {
        String property = getProperty(str);
        if (property == null) {
            throw new FtpException(str + " not found");
        }
        try {
            return new SimpleDateFormat(property);
        } catch (IllegalArgumentException e7) {
            throw new FtpException("Date format was incorrect: " + property, e7);
        }
    }

    public double getDouble(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            try {
                return Double.parseDouble(property);
            } catch (NumberFormatException e7) {
                throw new FtpException("BaseProperties.getDouble()", e7);
            }
        }
        throw new FtpException(str + " not found");
    }

    public File getFile(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            return new File(property);
        }
        throw new FtpException(str + " not found");
    }

    public InetAddress getInetAddress(String str) throws FtpException {
        String property = getProperty(str);
        if (property == null) {
            throw new FtpException(str + " not found");
        }
        try {
            return InetAddress.getByName(property);
        } catch (UnknownHostException unused) {
            throw new FtpException("Host " + property + " not found");
        }
    }

    public int getInteger(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException e7) {
                throw new FtpException("BaseProperties.getInteger()", e7);
            }
        }
        throw new FtpException(str + " not found");
    }

    public long getLong(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            try {
                return Long.parseLong(property);
            } catch (NumberFormatException e7) {
                throw new FtpException("BaseProperties.getLong()", e7);
            }
        }
        throw new FtpException(str + " not found");
    }

    public String getString(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            return property;
        }
        throw new FtpException(str + " not found");
    }

    public TimeZone getTimeZone(String str) throws FtpException {
        String property = getProperty(str);
        if (property != null) {
            return DesugarTimeZone.getTimeZone(property);
        }
        throw new FtpException(str + " not found");
    }

    public void setInetAddress(String str, InetAddress inetAddress) {
        setProperty(str, inetAddress.getHostAddress());
    }

    public void setProperty(String str, boolean z6) {
        setProperty(str, String.valueOf(z6));
    }

    public BaseProperties(Properties properties) {
        super(properties);
    }

    public void setProperty(String str, int i7) {
        setProperty(str, String.valueOf(i7));
    }

    public String getString(String str, String str2) {
        try {
            return getString(str);
        } catch (FtpException unused) {
            return str2;
        }
    }

    public void setProperty(String str, double d7) {
        setProperty(str, String.valueOf(d7));
    }

    public boolean getBoolean(String str, boolean z6) {
        try {
            return getBoolean(str);
        } catch (FtpException unused) {
            return z6;
        }
    }

    public File getFile(String str, File file) {
        try {
            return getFile(str);
        } catch (FtpException unused) {
            return file;
        }
    }

    public TimeZone getTimeZone(String str, TimeZone timeZone) {
        try {
            return getTimeZone(str);
        } catch (FtpException unused) {
            return timeZone;
        }
    }

    public void setProperty(String str, float f7) {
        setProperty(str, String.valueOf(f7));
    }

    public Class<?> getClass(String str, Class<?> cls) {
        try {
            return getClass(str);
        } catch (FtpException unused) {
            return cls;
        }
    }

    public Date getDate(String str, DateFormat dateFormat, Date date) {
        try {
            return getDate(str, dateFormat);
        } catch (FtpException unused) {
            return date;
        }
    }

    public SimpleDateFormat getDateFormat(String str, SimpleDateFormat simpleDateFormat) {
        try {
            return getDateFormat(str);
        } catch (FtpException unused) {
            return simpleDateFormat;
        }
    }

    public double getDouble(String str, double d7) {
        try {
            return getDouble(str);
        } catch (FtpException unused) {
            return d7;
        }
    }

    public int getInteger(String str, int i7) {
        try {
            return getInteger(str);
        } catch (FtpException unused) {
            return i7;
        }
    }

    public long getLong(String str, long j7) {
        try {
            return getLong(str);
        } catch (FtpException unused) {
            return j7;
        }
    }

    public void setProperty(String str, long j7) {
        setProperty(str, String.valueOf(j7));
    }

    public InetAddress getInetAddress(String str, InetAddress inetAddress) {
        try {
            return getInetAddress(str);
        } catch (FtpException unused) {
            return inetAddress;
        }
    }

    public void setProperty(String str, File file) {
        setProperty(str, file.getAbsolutePath());
    }

    public void setProperty(String str, SimpleDateFormat simpleDateFormat) {
        setProperty(str, simpleDateFormat.toPattern());
    }

    public void setProperty(String str, TimeZone timeZone) {
        setProperty(str, timeZone.getID());
    }

    public void setProperty(String str, Date date, DateFormat dateFormat) {
        setProperty(str, dateFormat.format(date));
    }

    public void setProperty(String str, Class<?> cls) {
        setProperty(str, cls.getName());
    }
}
