package org.apache.ftpserver.usermanager;

import javax.sql.DataSource;
import org.apache.ftpserver.FtpServerConfigurationException;
import org.apache.ftpserver.ftplet.UserManager;
import org.apache.ftpserver.usermanager.impl.DbUserManager;

/* JADX INFO: loaded from: classes8.dex */
public class DbUserManagerFactory implements UserManagerFactory {
    private String authenticateStmt;
    private DataSource dataSource;
    private String deleteUserStmt;
    private String insertUserStmt;
    private String isAdminStmt;
    private String selectAllStmt;
    private String selectUserStmt;
    private String updateUserStmt;
    private String adminName = "admin";
    private PasswordEncryptor passwordEncryptor = new Md5PasswordEncryptor();

    @Override // org.apache.ftpserver.usermanager.UserManagerFactory
    public UserManager createUserManager() {
        DataSource dataSource = this.dataSource;
        if (dataSource == null) {
            throw new FtpServerConfigurationException("Required data source not provided");
        }
        String str = this.insertUserStmt;
        if (str == null) {
            throw new FtpServerConfigurationException("Required insert user SQL statement not provided");
        }
        String str2 = this.updateUserStmt;
        if (str2 == null) {
            throw new FtpServerConfigurationException("Required update user SQL statement not provided");
        }
        String str3 = this.deleteUserStmt;
        if (str3 == null) {
            throw new FtpServerConfigurationException("Required delete user SQL statement not provided");
        }
        String str4 = this.selectUserStmt;
        if (str4 == null) {
            throw new FtpServerConfigurationException("Required select user SQL statement not provided");
        }
        String str5 = this.selectAllStmt;
        if (str5 == null) {
            throw new FtpServerConfigurationException("Required select all users SQL statement not provided");
        }
        String str6 = this.isAdminStmt;
        if (str6 == null) {
            throw new FtpServerConfigurationException("Required is admin user SQL statement not provided");
        }
        String str7 = this.authenticateStmt;
        if (str7 != null) {
            return new DbUserManager(dataSource, str5, str4, str, str2, str3, str7, str6, this.passwordEncryptor, this.adminName);
        }
        throw new FtpServerConfigurationException("Required authenticate user SQL statement not provided");
    }

    public String getAdminName() {
        return this.adminName;
    }

    public DataSource getDataSource() {
        return this.dataSource;
    }

    public PasswordEncryptor getPasswordEncryptor() {
        return this.passwordEncryptor;
    }

    public String getSqlUserAdmin() {
        return this.isAdminStmt;
    }

    public String getSqlUserAuthenticate() {
        return this.authenticateStmt;
    }

    public String getSqlUserDelete() {
        return this.deleteUserStmt;
    }

    public String getSqlUserInsert() {
        return this.insertUserStmt;
    }

    public String getSqlUserSelect() {
        return this.selectUserStmt;
    }

    public String getSqlUserSelectAll() {
        return this.selectAllStmt;
    }

    public String getSqlUserUpdate() {
        return this.updateUserStmt;
    }

    public void setAdminName(String str) {
        this.adminName = str;
    }

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setPasswordEncryptor(PasswordEncryptor passwordEncryptor) {
        this.passwordEncryptor = passwordEncryptor;
    }

    public void setSqlUserAdmin(String str) {
        this.isAdminStmt = str;
    }

    public void setSqlUserAuthenticate(String str) {
        this.authenticateStmt = str;
    }

    public void setSqlUserDelete(String str) {
        this.deleteUserStmt = str;
    }

    public void setSqlUserInsert(String str) {
        this.insertUserStmt = str;
    }

    public void setSqlUserSelect(String str) {
        this.selectUserStmt = str;
    }

    public void setSqlUserSelectAll(String str) {
        this.selectAllStmt = str;
    }

    public void setSqlUserUpdate(String str) {
        this.updateUserStmt = str;
    }
}
