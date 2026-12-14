package org.apache.ftpserver.usermanager.impl;

import i6.a;
import i6.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import org.apache.ftpserver.FtpServerConfigurationException;
import org.apache.ftpserver.ftplet.Authentication;
import org.apache.ftpserver.ftplet.AuthenticationFailedException;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.User;
import org.apache.ftpserver.usermanager.AnonymousAuthentication;
import org.apache.ftpserver.usermanager.PasswordEncryptor;
import org.apache.ftpserver.usermanager.UsernamePasswordAuthentication;
import org.apache.ftpserver.util.BaseProperties;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class PropertiesUserManager extends AbstractUserManager {
    private static final String PREFIX = "ftpserver.user.";
    private final a LOG;
    private File userDataFile;
    private BaseProperties userDataProp;
    private URL userUrl;

    public PropertiesUserManager(PasswordEncryptor passwordEncryptor, File file, String str) throws Throwable {
        super(str, passwordEncryptor);
        this.LOG = b.i(PropertiesUserManager.class);
        loadFromFile(file);
    }

    private String getPassword(User user) {
        String name = user.getName();
        String password = user.getPassword();
        if (password != null) {
            return getPasswordEncryptor().encrypt(password);
        }
        String strEncrypt = getPasswordEncryptor().encrypt("");
        if (!doesExist(name)) {
            return strEncrypt;
        }
        return this.userDataProp.getProperty(PREFIX + name + '.' + AbstractUserManager.ATTR_PASSWORD, strEncrypt);
    }

    private void loadFromFile(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            this.userDataProp = new BaseProperties();
            if (file == null) {
                return;
            }
            this.LOG.debug("File configured, will try loading");
            if (!file.exists()) {
                this.LOG.debug("File not found on file system, try loading from classpath");
                InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream(file.getPath());
                if (resourceAsStream != null) {
                    try {
                        this.userDataProp.load(resourceAsStream);
                        return;
                    } finally {
                        IoUtils.close(resourceAsStream);
                    }
                } else {
                    throw new FtpServerConfigurationException("User data file specified but could not be located, neither on the file system or in the classpath: " + file.getPath());
                }
            }
            this.userDataFile = file;
            this.LOG.debug("File found on file system");
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    this.userDataProp.load(fileInputStream);
                    IoUtils.close(fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    IoUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                fileInputStream = null;
                th = th3;
            }
        } catch (IOException e7) {
            throw new FtpServerConfigurationException("Error loading user data file : " + file, e7);
        }
    }

    private void loadFromUrl(URL url) {
        try {
            this.userDataProp = new BaseProperties();
            if (url != null) {
                this.LOG.debug("URL configured, will try loading");
                this.userUrl = url;
                InputStream inputStreamOpenStream = url.openStream();
                try {
                    this.userDataProp.load(inputStreamOpenStream);
                } finally {
                    IoUtils.close(inputStreamOpenStream);
                }
            }
        } catch (IOException e7) {
            throw new FtpServerConfigurationException("Error loading user data resource : " + url, e7);
        }
    }

    private void saveUserData() throws Throwable {
        FileOutputStream fileOutputStream;
        IOException e7;
        File file = this.userDataFile;
        if (file == null) {
            return;
        }
        File parentFile = file.getAbsoluteFile().getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new FtpServerConfigurationException("Cannot create directory for user data file : " + parentFile.getAbsolutePath());
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(this.userDataFile);
            try {
                try {
                    this.userDataProp.store(fileOutputStream, "Generated file - don't edit (please)");
                    IoUtils.close(fileOutputStream);
                } catch (IOException e8) {
                    e7 = e8;
                    this.LOG.error("Failed saving user data", e7);
                    throw new FtpException("Failed saving user data", e7);
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                IoUtils.close(fileOutputStream2);
                throw th;
            }
        } catch (IOException e9) {
            fileOutputStream = null;
            e7 = e9;
        } catch (Throwable th2) {
            th = th2;
            IoUtils.close(fileOutputStream2);
            throw th;
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public User authenticate(Authentication authentication) throws AuthenticationFailedException {
        if (!(authentication instanceof UsernamePasswordAuthentication)) {
            if (!(authentication instanceof AnonymousAuthentication)) {
                throw new IllegalArgumentException("Authentication not supported by this user manager");
            }
            if (doesExist("anonymous")) {
                return getUserByName("anonymous");
            }
            throw new AuthenticationFailedException("Authentication failed");
        }
        UsernamePasswordAuthentication usernamePasswordAuthentication = (UsernamePasswordAuthentication) authentication;
        String username = usernamePasswordAuthentication.getUsername();
        String password = usernamePasswordAuthentication.getPassword();
        if (username == null) {
            throw new AuthenticationFailedException("Authentication failed");
        }
        if (password == null) {
            password = "";
        }
        String property = this.userDataProp.getProperty(PREFIX + username + '.' + AbstractUserManager.ATTR_PASSWORD);
        if (property == null) {
            throw new AuthenticationFailedException("Authentication failed");
        }
        if (getPasswordEncryptor().matches(password, property)) {
            return getUserByName(username);
        }
        throw new AuthenticationFailedException("Authentication failed");
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public void delete(String str) throws Throwable {
        String str2 = PREFIX + str + '.';
        Enumeration<?> enumerationPropertyNames = this.userDataProp.propertyNames();
        ArrayList arrayList = new ArrayList();
        while (enumerationPropertyNames.hasMoreElements()) {
            String string = enumerationPropertyNames.nextElement().toString();
            if (string.startsWith(str2)) {
                arrayList.add(string);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.userDataProp.remove(it.next());
        }
        saveUserData();
    }

    public synchronized void dispose() {
        BaseProperties baseProperties = this.userDataProp;
        if (baseProperties != null) {
            baseProperties.clear();
            this.userDataProp = null;
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public boolean doesExist(String str) {
        return this.userDataProp.containsKey(PREFIX + str + '.' + AbstractUserManager.ATTR_HOME);
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public String[] getAllUserNames() {
        ArrayList arrayList = new ArrayList();
        Enumeration<?> enumerationPropertyNames = this.userDataProp.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str = (String) enumerationPropertyNames.nextElement();
            if (str.endsWith(".homedirectory")) {
                String strSubstring = str.substring(15);
                arrayList.add(strSubstring.substring(0, strSubstring.length() - 14));
            }
        }
        Collections.sort(arrayList);
        return (String[]) arrayList.toArray(new String[0]);
    }

    public File getFile() {
        return this.userDataFile;
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public User getUserByName(String str) {
        if (!doesExist(str)) {
            return null;
        }
        String str2 = PREFIX + str + '.';
        BaseUser baseUser = new BaseUser();
        baseUser.setName(str);
        baseUser.setEnabled(this.userDataProp.getBoolean(str2 + AbstractUserManager.ATTR_ENABLE, true));
        baseUser.setHomeDirectory(this.userDataProp.getProperty(str2 + AbstractUserManager.ATTR_HOME, "/"));
        ArrayList arrayList = new ArrayList();
        if (this.userDataProp.getBoolean(str2 + AbstractUserManager.ATTR_WRITE_PERM, false)) {
            arrayList.add(new WritePermission());
        }
        arrayList.add(new ConcurrentLoginPermission(this.userDataProp.getInteger(str2 + AbstractUserManager.ATTR_MAX_LOGIN_NUMBER, 0), this.userDataProp.getInteger(str2 + AbstractUserManager.ATTR_MAX_LOGIN_PER_IP, 0)));
        arrayList.add(new TransferRatePermission(this.userDataProp.getInteger(str2 + AbstractUserManager.ATTR_MAX_DOWNLOAD_RATE, 0), this.userDataProp.getInteger(str2 + AbstractUserManager.ATTR_MAX_UPLOAD_RATE, 0)));
        baseUser.setAuthorities(arrayList);
        baseUser.setMaxIdleTime(this.userDataProp.getInteger(str2 + AbstractUserManager.ATTR_MAX_IDLE_TIME, 0));
        return baseUser;
    }

    public void refresh() {
        synchronized (this.userDataProp) {
            try {
                if (this.userDataFile != null) {
                    this.LOG.debug("Refreshing user manager using file: " + this.userDataFile.getAbsolutePath());
                    loadFromFile(this.userDataFile);
                } else {
                    this.LOG.debug("Refreshing user manager using URL: " + this.userUrl.toString());
                    loadFromUrl(this.userUrl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public synchronized void save(User user) throws FtpException {
        try {
            if (user.getName() == null) {
                throw new NullPointerException("User name is null.");
            }
            String str = PREFIX + user.getName() + '.';
            this.userDataProp.setProperty(str + AbstractUserManager.ATTR_PASSWORD, getPassword(user));
            String homeDirectory = user.getHomeDirectory();
            if (homeDirectory == null) {
                homeDirectory = "/";
            }
            this.userDataProp.setProperty(str + AbstractUserManager.ATTR_HOME, homeDirectory);
            this.userDataProp.setProperty(str + AbstractUserManager.ATTR_ENABLE, user.getEnabled());
            this.userDataProp.setProperty(str + AbstractUserManager.ATTR_WRITE_PERM, user.authorize(new WriteRequest()) != null);
            this.userDataProp.setProperty(str + AbstractUserManager.ATTR_MAX_IDLE_TIME, user.getMaxIdleTime());
            TransferRateRequest transferRateRequest = (TransferRateRequest) user.authorize(new TransferRateRequest());
            if (transferRateRequest != null) {
                this.userDataProp.setProperty(str + AbstractUserManager.ATTR_MAX_UPLOAD_RATE, transferRateRequest.getMaxUploadRate());
                this.userDataProp.setProperty(str + AbstractUserManager.ATTR_MAX_DOWNLOAD_RATE, transferRateRequest.getMaxDownloadRate());
            } else {
                this.userDataProp.remove(str + AbstractUserManager.ATTR_MAX_UPLOAD_RATE);
                this.userDataProp.remove(str + AbstractUserManager.ATTR_MAX_DOWNLOAD_RATE);
            }
            ConcurrentLoginRequest concurrentLoginRequest = (ConcurrentLoginRequest) user.authorize(new ConcurrentLoginRequest(0, 0));
            if (concurrentLoginRequest != null) {
                this.userDataProp.setProperty(str + AbstractUserManager.ATTR_MAX_LOGIN_NUMBER, concurrentLoginRequest.getMaxConcurrentLogins());
                this.userDataProp.setProperty(str + AbstractUserManager.ATTR_MAX_LOGIN_PER_IP, concurrentLoginRequest.getMaxConcurrentLoginsPerIP());
            } else {
                this.userDataProp.remove(str + AbstractUserManager.ATTR_MAX_LOGIN_NUMBER);
                this.userDataProp.remove(str + AbstractUserManager.ATTR_MAX_LOGIN_PER_IP);
            }
            saveUserData();
        } catch (Throwable th) {
            throw th;
        }
    }

    public PropertiesUserManager(PasswordEncryptor passwordEncryptor, URL url, String str) {
        super(str, passwordEncryptor);
        this.LOG = b.i(PropertiesUserManager.class);
        loadFromUrl(url);
    }
}
