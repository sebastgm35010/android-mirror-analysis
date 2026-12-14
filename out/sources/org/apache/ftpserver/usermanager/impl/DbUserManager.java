package org.apache.ftpserver.usermanager.impl;

import i6.a;
import i6.b;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import javax.sql.DataSource;
import org.apache.ftpserver.FtpServerConfigurationException;
import org.apache.ftpserver.ftplet.Authentication;
import org.apache.ftpserver.ftplet.AuthenticationFailedException;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.User;
import org.apache.ftpserver.usermanager.AnonymousAuthentication;
import org.apache.ftpserver.usermanager.PasswordEncryptor;
import org.apache.ftpserver.usermanager.UsernamePasswordAuthentication;
import org.apache.ftpserver.util.StringUtils;

/* JADX INFO: loaded from: classes8.dex */
public class DbUserManager extends AbstractUserManager {
    private final a LOG;
    private String authenticateStmt;
    private DataSource dataSource;
    private String deleteUserStmt;
    private String insertUserStmt;
    private String isAdminStmt;
    private String selectAllStmt;
    private String selectUserStmt;
    private String updateUserStmt;

    public DbUserManager(DataSource dataSource, String str, String str2, String str3, String str4, String str5, String str6, String str7, PasswordEncryptor passwordEncryptor, String str8) {
        super(str8, passwordEncryptor);
        a aVarI = b.i(DbUserManager.class);
        this.LOG = aVarI;
        this.dataSource = dataSource;
        this.selectAllStmt = str;
        this.selectUserStmt = str2;
        this.insertUserStmt = str3;
        this.updateUserStmt = str4;
        this.deleteUserStmt = str5;
        this.authenticateStmt = str6;
        this.isAdminStmt = str7;
        Connection connectionCreateConnection = null;
        try {
            try {
                connectionCreateConnection = createConnection();
                aVarI.n("Database connection opened.");
                closeQuitely(connectionCreateConnection);
            } catch (SQLException e7) {
                this.LOG.error("Failed to open connection to user database", e7);
                throw new FtpServerConfigurationException("Failed to open connection to user database", e7);
            }
        } catch (Throwable th) {
            closeQuitely(connectionCreateConnection);
            throw th;
        }
    }

    private void closeQuitely(Statement statement) {
        Connection connection;
        if (statement != null) {
            try {
                connection = statement.getConnection();
            } catch (Exception unused) {
                connection = null;
            }
            try {
                statement.close();
            } catch (SQLException unused2) {
            }
            closeQuitely(connection);
        }
    }

    private String escapeString(String str) {
        if (str == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        int i7 = 0;
        while (i7 < sb.length()) {
            char cCharAt = sb.charAt(i7);
            if (cCharAt == '\'' || cCharAt == '\\' || cCharAt == '$' || cCharAt == '^' || cCharAt == '[' || cCharAt == ']' || cCharAt == '{' || cCharAt == '}') {
                sb.insert(i7, '\\');
                i7++;
            }
            i7++;
        }
        return sb.toString();
    }

    private BaseUser selectUserByName(String str) throws Throwable {
        Statement statementCreateStatement;
        Throwable th;
        ResultSet resultSetExecuteQuery;
        HashMap map = new HashMap();
        map.put(AbstractUserManager.ATTR_LOGIN, escapeString(str));
        String strReplaceString = StringUtils.replaceString(this.selectUserStmt, map);
        this.LOG.n(strReplaceString);
        BaseUser baseUser = null;
        try {
            statementCreateStatement = createConnection().createStatement();
            try {
                resultSetExecuteQuery = statementCreateStatement.executeQuery(strReplaceString);
                try {
                    if (resultSetExecuteQuery.next()) {
                        baseUser = new BaseUser();
                        baseUser.setName(resultSetExecuteQuery.getString(AbstractUserManager.ATTR_LOGIN));
                        baseUser.setPassword(resultSetExecuteQuery.getString(AbstractUserManager.ATTR_PASSWORD));
                        baseUser.setHomeDirectory(resultSetExecuteQuery.getString(AbstractUserManager.ATTR_HOME));
                        baseUser.setEnabled(resultSetExecuteQuery.getBoolean(AbstractUserManager.ATTR_ENABLE));
                        baseUser.setMaxIdleTime(resultSetExecuteQuery.getInt(AbstractUserManager.ATTR_MAX_IDLE_TIME));
                        ArrayList arrayList = new ArrayList();
                        if (resultSetExecuteQuery.getBoolean(AbstractUserManager.ATTR_WRITE_PERM)) {
                            arrayList.add(new WritePermission());
                        }
                        arrayList.add(new ConcurrentLoginPermission(resultSetExecuteQuery.getInt(AbstractUserManager.ATTR_MAX_LOGIN_NUMBER), resultSetExecuteQuery.getInt(AbstractUserManager.ATTR_MAX_LOGIN_PER_IP)));
                        arrayList.add(new TransferRatePermission(resultSetExecuteQuery.getInt(AbstractUserManager.ATTR_MAX_DOWNLOAD_RATE), resultSetExecuteQuery.getInt(AbstractUserManager.ATTR_MAX_UPLOAD_RATE)));
                        baseUser.setAuthorities(arrayList);
                    }
                    closeQuitely(resultSetExecuteQuery);
                    closeQuitely(statementCreateStatement);
                    return baseUser;
                } catch (Throwable th2) {
                    th = th2;
                    closeQuitely(resultSetExecuteQuery);
                    closeQuitely(statementCreateStatement);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                resultSetExecuteQuery = null;
            }
        } catch (Throwable th4) {
            statementCreateStatement = null;
            th = th4;
            resultSetExecuteQuery = null;
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public User authenticate(Authentication authentication) throws Throwable {
        Statement statementCreateStatement;
        if (!(authentication instanceof UsernamePasswordAuthentication)) {
            if (!(authentication instanceof AnonymousAuthentication)) {
                throw new IllegalArgumentException("Authentication not supported by this user manager");
            }
            try {
                if (doesExist("anonymous")) {
                    return getUserByName("anonymous");
                }
                throw new AuthenticationFailedException("Authentication failed");
            } catch (AuthenticationFailedException e7) {
                throw e7;
            } catch (FtpException e8) {
                throw new AuthenticationFailedException("Authentication failed", e8);
            }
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
        ResultSet resultSet = null;
        resultSet = null;
        Statement statement = null;
        try {
            HashMap map = new HashMap();
            map.put(AbstractUserManager.ATTR_LOGIN, escapeString(username));
            String strReplaceString = StringUtils.replaceString(this.authenticateStmt, map);
            this.LOG.n(strReplaceString);
            statementCreateStatement = createConnection().createStatement();
            try {
                ResultSet resultSetExecuteQuery = statementCreateStatement.executeQuery(strReplaceString);
                if (!resultSetExecuteQuery.next()) {
                    throw new AuthenticationFailedException("Authentication failed");
                }
                try {
                    if (!getPasswordEncryptor().matches(password, resultSetExecuteQuery.getString(AbstractUserManager.ATTR_PASSWORD))) {
                        throw new AuthenticationFailedException("Authentication failed");
                    }
                    User userByName = getUserByName(username);
                    closeQuitely(resultSetExecuteQuery);
                    closeQuitely(statementCreateStatement);
                    return userByName;
                } catch (FtpException e9) {
                    throw new AuthenticationFailedException("Authentication failed", e9);
                }
            } catch (SQLException e10) {
                e = e10;
                statement = statementCreateStatement;
                try {
                    this.LOG.error("DbUserManager.authenticate()", e);
                    throw new AuthenticationFailedException("Authentication failed", e);
                } catch (Throwable th) {
                    th = th;
                    statementCreateStatement = statement;
                    resultSet = null;
                    closeQuitely(resultSet);
                    closeQuitely(statementCreateStatement);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeQuitely(resultSet);
                closeQuitely(statementCreateStatement);
                throw th;
            }
        } catch (SQLException e11) {
            e = e11;
        } catch (Throwable th3) {
            th = th3;
            statementCreateStatement = null;
        }
    }

    protected Connection createConnection() throws SQLException {
        Connection connection = this.dataSource.getConnection();
        connection.setAutoCommit(true);
        return connection;
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public void delete(String str) throws FtpException {
        HashMap map = new HashMap();
        map.put(AbstractUserManager.ATTR_LOGIN, escapeString(str));
        String strReplaceString = StringUtils.replaceString(this.deleteUserStmt, map);
        this.LOG.n(strReplaceString);
        Statement statementCreateStatement = null;
        try {
            try {
                statementCreateStatement = createConnection().createStatement();
                statementCreateStatement.executeUpdate(strReplaceString);
                closeQuitely(statementCreateStatement);
            } catch (SQLException e7) {
                this.LOG.error("DbUserManager.delete()", e7);
                throw new FtpException("DbUserManager.delete()", e7);
            }
        } catch (Throwable th) {
            closeQuitely(statementCreateStatement);
            throw th;
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public boolean doesExist(String str) throws Throwable {
        Statement statementCreateStatement;
        ResultSet resultSet;
        ResultSet resultSetExecuteQuery = null;
        resultSetExecuteQuery = null;
        resultSetExecuteQuery = null;
        Statement statement = null;
        try {
            HashMap map = new HashMap();
            map.put(AbstractUserManager.ATTR_LOGIN, escapeString(str));
            String strReplaceString = StringUtils.replaceString(this.selectUserStmt, map);
            this.LOG.n(strReplaceString);
            statementCreateStatement = createConnection().createStatement();
            try {
                resultSetExecuteQuery = statementCreateStatement.executeQuery(strReplaceString);
                boolean next = resultSetExecuteQuery.next();
                closeQuitely(resultSetExecuteQuery);
                closeQuitely(statementCreateStatement);
                return next;
            } catch (SQLException e7) {
                e = e7;
                resultSet = resultSetExecuteQuery;
                statement = statementCreateStatement;
                try {
                    this.LOG.error("DbUserManager.doesExist()", e);
                    throw new FtpException("DbUserManager.doesExist()", e);
                } catch (Throwable th) {
                    th = th;
                    ResultSet resultSet2 = resultSet;
                    statementCreateStatement = statement;
                    resultSetExecuteQuery = resultSet2;
                    closeQuitely(resultSetExecuteQuery);
                    closeQuitely(statementCreateStatement);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeQuitely(resultSetExecuteQuery);
                closeQuitely(statementCreateStatement);
                throw th;
            }
        } catch (SQLException e8) {
            e = e8;
            resultSet = null;
        } catch (Throwable th3) {
            th = th3;
            statementCreateStatement = null;
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public String[] getAllUserNames() throws Throwable {
        Statement statementCreateStatement;
        SQLException sQLException;
        ResultSet resultSet;
        ResultSet resultSetExecuteQuery = null;
        resultSetExecuteQuery = null;
        resultSetExecuteQuery = null;
        Statement statement = null;
        try {
            String str = this.selectAllStmt;
            this.LOG.n(str);
            statementCreateStatement = createConnection().createStatement();
            try {
                resultSetExecuteQuery = statementCreateStatement.executeQuery(str);
                ArrayList arrayList = new ArrayList();
                while (resultSetExecuteQuery.next()) {
                    arrayList.add(resultSetExecuteQuery.getString(AbstractUserManager.ATTR_LOGIN));
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                closeQuitely(resultSetExecuteQuery);
                closeQuitely(statementCreateStatement);
                return strArr;
            } catch (SQLException e7) {
                resultSet = resultSetExecuteQuery;
                statement = statementCreateStatement;
                sQLException = e7;
                try {
                    this.LOG.error("DbUserManager.getAllUserNames()", sQLException);
                    throw new FtpException("DbUserManager.getAllUserNames()", sQLException);
                } catch (Throwable th) {
                    th = th;
                    statementCreateStatement = statement;
                    resultSetExecuteQuery = resultSet;
                    closeQuitely(resultSetExecuteQuery);
                    closeQuitely(statementCreateStatement);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeQuitely(resultSetExecuteQuery);
                closeQuitely(statementCreateStatement);
                throw th;
            }
        } catch (SQLException e8) {
            sQLException = e8;
            resultSet = null;
        } catch (Throwable th3) {
            th = th3;
            statementCreateStatement = null;
        }
    }

    public DataSource getDataSource() {
        return this.dataSource;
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

    @Override // org.apache.ftpserver.ftplet.UserManager
    public User getUserByName(String str) throws FtpException {
        try {
            try {
                BaseUser baseUserSelectUserByName = selectUserByName(str);
                if (baseUserSelectUserByName != null) {
                    baseUserSelectUserByName.setPassword(null);
                }
                closeQuitely((ResultSet) null);
                closeQuitely((Statement) null);
                return baseUserSelectUserByName;
            } catch (SQLException e7) {
                this.LOG.error("DbUserManager.getUserByName()", e7);
                throw new FtpException("DbUserManager.getUserByName()", e7);
            }
        } catch (Throwable th) {
            closeQuitely((ResultSet) null);
            closeQuitely((Statement) null);
            throw th;
        }
    }

    @Override // org.apache.ftpserver.usermanager.impl.AbstractUserManager, org.apache.ftpserver.ftplet.UserManager
    public boolean isAdmin(String str) throws Throwable {
        Statement statementCreateStatement;
        ResultSet resultSet;
        if (str == null) {
            return false;
        }
        ResultSet resultSetExecuteQuery = null;
        resultSetExecuteQuery = null;
        resultSetExecuteQuery = null;
        Statement statement = null;
        try {
            HashMap map = new HashMap();
            map.put(AbstractUserManager.ATTR_LOGIN, escapeString(str));
            String strReplaceString = StringUtils.replaceString(this.isAdminStmt, map);
            this.LOG.n(strReplaceString);
            statementCreateStatement = createConnection().createStatement();
            try {
                resultSetExecuteQuery = statementCreateStatement.executeQuery(strReplaceString);
                boolean next = resultSetExecuteQuery.next();
                closeQuitely(resultSetExecuteQuery);
                closeQuitely(statementCreateStatement);
                return next;
            } catch (SQLException e7) {
                e = e7;
                resultSet = resultSetExecuteQuery;
                statement = statementCreateStatement;
                try {
                    this.LOG.error("DbUserManager.isAdmin()", e);
                    throw new FtpException("DbUserManager.isAdmin()", e);
                } catch (Throwable th) {
                    th = th;
                    ResultSet resultSet2 = resultSet;
                    statementCreateStatement = statement;
                    resultSetExecuteQuery = resultSet2;
                    closeQuitely(resultSetExecuteQuery);
                    closeQuitely(statementCreateStatement);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeQuitely(resultSetExecuteQuery);
                closeQuitely(statementCreateStatement);
                throw th;
            }
        } catch (SQLException e8) {
            e = e8;
            resultSet = null;
        } catch (Throwable th3) {
            th = th3;
            statementCreateStatement = null;
        }
    }

    @Override // org.apache.ftpserver.ftplet.UserManager
    public void save(User user) throws FtpException {
        String password;
        if (user.getName() == null) {
            throw new NullPointerException("User name is null.");
        }
        try {
            try {
                HashMap map = new HashMap();
                map.put(AbstractUserManager.ATTR_LOGIN, escapeString(user.getName()));
                if (user.getPassword() != null) {
                    password = getPasswordEncryptor().encrypt(user.getPassword());
                } else {
                    try {
                        BaseUser baseUserSelectUserByName = selectUserByName(user.getName());
                        password = baseUserSelectUserByName != null ? baseUserSelectUserByName.getPassword() : null;
                        closeQuitely((ResultSet) null);
                    } catch (Throwable th) {
                        closeQuitely((ResultSet) null);
                        throw th;
                    }
                }
                map.put(AbstractUserManager.ATTR_PASSWORD, escapeString(password));
                String homeDirectory = user.getHomeDirectory();
                if (homeDirectory == null) {
                    homeDirectory = "/";
                }
                map.put(AbstractUserManager.ATTR_HOME, escapeString(homeDirectory));
                map.put(AbstractUserManager.ATTR_ENABLE, String.valueOf(user.getEnabled()));
                map.put(AbstractUserManager.ATTR_WRITE_PERM, String.valueOf(user.authorize(new WriteRequest()) != null));
                map.put(AbstractUserManager.ATTR_MAX_IDLE_TIME, Integer.valueOf(user.getMaxIdleTime()));
                TransferRateRequest transferRateRequest = (TransferRateRequest) user.authorize(new TransferRateRequest());
                if (transferRateRequest != null) {
                    map.put(AbstractUserManager.ATTR_MAX_UPLOAD_RATE, Integer.valueOf(transferRateRequest.getMaxUploadRate()));
                    map.put(AbstractUserManager.ATTR_MAX_DOWNLOAD_RATE, Integer.valueOf(transferRateRequest.getMaxDownloadRate()));
                } else {
                    map.put(AbstractUserManager.ATTR_MAX_UPLOAD_RATE, 0);
                    map.put(AbstractUserManager.ATTR_MAX_DOWNLOAD_RATE, 0);
                }
                ConcurrentLoginRequest concurrentLoginRequest = (ConcurrentLoginRequest) user.authorize(new ConcurrentLoginRequest(0, 0));
                if (concurrentLoginRequest != null) {
                    map.put(AbstractUserManager.ATTR_MAX_LOGIN_NUMBER, Integer.valueOf(concurrentLoginRequest.getMaxConcurrentLogins()));
                    map.put(AbstractUserManager.ATTR_MAX_LOGIN_PER_IP, Integer.valueOf(concurrentLoginRequest.getMaxConcurrentLoginsPerIP()));
                } else {
                    map.put(AbstractUserManager.ATTR_MAX_LOGIN_NUMBER, 0);
                    map.put(AbstractUserManager.ATTR_MAX_LOGIN_PER_IP, 0);
                }
                String strReplaceString = !doesExist(user.getName()) ? StringUtils.replaceString(this.insertUserStmt, map) : StringUtils.replaceString(this.updateUserStmt, map);
                this.LOG.n(strReplaceString);
                Statement statementCreateStatement = createConnection().createStatement();
                statementCreateStatement.executeUpdate(strReplaceString);
                closeQuitely(statementCreateStatement);
            } catch (SQLException e7) {
                this.LOG.error("DbUserManager.save()", e7);
                throw new FtpException("DbUserManager.save()", e7);
            }
        } catch (Throwable th2) {
            closeQuitely((Statement) null);
            throw th2;
        }
    }

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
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

    private void closeQuitely(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException unused) {
            }
        }
    }

    protected void closeQuitely(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException unused) {
            }
        }
    }
}
