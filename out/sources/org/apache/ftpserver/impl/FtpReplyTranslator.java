package org.apache.ftpserver.impl;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.FtpStatistics;
import org.apache.ftpserver.message.MessageResource;
import org.apache.ftpserver.util.DateUtils;

/* JADX INFO: loaded from: classes8.dex */
public class FtpReplyTranslator {
    public static final String CLIENT_ACCESS_TIME = "client.access.time";
    public static final String CLIENT_CON_TIME = "client.con.time";
    public static final String CLIENT_DIR = "client.dir";
    public static final String CLIENT_HOME = "client.home";
    public static final String CLIENT_IP = "client.ip";
    public static final String CLIENT_LOGIN_NAME = "client.login.name";
    public static final String CLIENT_LOGIN_TIME = "client.login.time";
    public static final String OUTPUT_CODE = "output.code";
    public static final String OUTPUT_MSG = "output.msg";
    public static final String REQUEST_ARG = "request.arg";
    public static final String REQUEST_CMD = "request.cmd";
    public static final String REQUEST_LINE = "request.line";
    public static final String SERVER_IP = "server.ip";
    public static final String SERVER_PORT = "server.port";
    public static final String STAT_CON_CURR = "stat.con.curr";
    public static final String STAT_CON_TOTAL = "stat.con.total";
    public static final String STAT_DIR_CREATE_COUNT = "stat.dir.create.count";
    public static final String STAT_DIR_DELETE_COUNT = "stat.dir.delete.count";
    public static final String STAT_FILE_DELETE_COUNT = "stat.file.delete.count";
    public static final String STAT_FILE_DOWNLOAD_BYTES = "stat.file.download.bytes";
    public static final String STAT_FILE_DOWNLOAD_COUNT = "stat.file.download.count";
    public static final String STAT_FILE_UPLOAD_BYTES = "stat.file.upload.bytes";
    public static final String STAT_FILE_UPLOAD_COUNT = "stat.file.upload.count";
    public static final String STAT_LOGIN_ANON_CURR = "stat.login.anon.curr";
    public static final String STAT_LOGIN_ANON_TOTAL = "stat.login.anon.total";
    public static final String STAT_LOGIN_CURR = "stat.login.curr";
    public static final String STAT_LOGIN_TOTAL = "stat.login.total";
    public static final String STAT_START_TIME = "stat.start.time";

    private static String getClientVariableValue(FtpIoSession ftpIoSession, String str) {
        FileSystemView fileSystemView;
        if (str.equals(CLIENT_IP)) {
            if (ftpIoSession.getRemoteAddress() instanceof InetSocketAddress) {
                return ((InetSocketAddress) ftpIoSession.getRemoteAddress()).getAddress().getHostAddress();
            }
        } else {
            if (str.equals(CLIENT_CON_TIME)) {
                return DateUtils.getISO8601Date(ftpIoSession.getCreationTime());
            }
            if (str.equals(CLIENT_LOGIN_NAME)) {
                if (ftpIoSession.getUser() != null) {
                    return ftpIoSession.getUser().getName();
                }
            } else {
                if (str.equals(CLIENT_LOGIN_TIME)) {
                    return DateUtils.getISO8601Date(ftpIoSession.getLoginTime().getTime());
                }
                if (str.equals(CLIENT_ACCESS_TIME)) {
                    return DateUtils.getISO8601Date(ftpIoSession.getLastAccessTime().getTime());
                }
                if (str.equals(CLIENT_HOME)) {
                    return ftpIoSession.getUser().getHomeDirectory();
                }
                if (str.equals(CLIENT_DIR) && (fileSystemView = ftpIoSession.getFileSystemView()) != null) {
                    try {
                        return fileSystemView.getWorkingDirectory().getAbsolutePath();
                    } catch (Exception unused) {
                        return "";
                    }
                }
            }
        }
        return null;
    }

    private static String getOutputVariableValue(FtpIoSession ftpIoSession, int i7, String str, String str2) {
        if (str2.equals(OUTPUT_CODE)) {
            return String.valueOf(i7);
        }
        if (str2.equals(OUTPUT_MSG)) {
            return str;
        }
        return null;
    }

    private static String getRequestVariableValue(FtpIoSession ftpIoSession, FtpRequest ftpRequest, String str) {
        if (ftpRequest == null) {
            return "";
        }
        if (str.equals(REQUEST_LINE)) {
            return ftpRequest.getRequestLine();
        }
        if (str.equals(REQUEST_CMD)) {
            return ftpRequest.getCommand();
        }
        if (str.equals(REQUEST_ARG)) {
            return ftpRequest.getArgument();
        }
        return null;
    }

    private static String getServerVariableValue(FtpIoSession ftpIoSession, String str) {
        SocketAddress localAddress = ftpIoSession.getLocalAddress();
        if (!(localAddress instanceof InetSocketAddress)) {
            return null;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) localAddress;
        if (!str.equals(SERVER_IP)) {
            if (str.equals(SERVER_PORT)) {
                return String.valueOf(inetSocketAddress.getPort());
            }
            return null;
        }
        InetAddress address = inetSocketAddress.getAddress();
        if (address != null) {
            return address.getHostAddress();
        }
        return null;
    }

    private static String getStatisticalConnectionVariableValue(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, String str) {
        FtpStatistics ftpStatistics = ftpServerContext.getFtpStatistics();
        if (str.equals(STAT_CON_TOTAL)) {
            return String.valueOf(ftpStatistics.getTotalConnectionNumber());
        }
        if (str.equals(STAT_CON_CURR)) {
            return String.valueOf(ftpStatistics.getCurrentConnectionNumber());
        }
        return null;
    }

    private static String getStatisticalDirectoryVariableValue(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, String str) {
        FtpStatistics ftpStatistics = ftpServerContext.getFtpStatistics();
        if (str.equals(STAT_DIR_CREATE_COUNT)) {
            return String.valueOf(ftpStatistics.getTotalDirectoryCreated());
        }
        if (str.equals(STAT_DIR_DELETE_COUNT)) {
            return String.valueOf(ftpStatistics.getTotalDirectoryRemoved());
        }
        return null;
    }

    private static String getStatisticalFileVariableValue(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, String str) {
        FtpStatistics ftpStatistics = ftpServerContext.getFtpStatistics();
        if (str.equals(STAT_FILE_UPLOAD_COUNT)) {
            return String.valueOf(ftpStatistics.getTotalUploadNumber());
        }
        if (str.equals(STAT_FILE_UPLOAD_BYTES)) {
            return String.valueOf(ftpStatistics.getTotalUploadSize());
        }
        if (str.equals(STAT_FILE_DOWNLOAD_COUNT)) {
            return String.valueOf(ftpStatistics.getTotalDownloadNumber());
        }
        if (str.equals(STAT_FILE_DOWNLOAD_BYTES)) {
            return String.valueOf(ftpStatistics.getTotalDownloadSize());
        }
        if (str.equals(STAT_FILE_DELETE_COUNT)) {
            return String.valueOf(ftpStatistics.getTotalDeleteNumber());
        }
        return null;
    }

    private static String getStatisticalLoginVariableValue(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, String str) {
        FtpStatistics ftpStatistics = ftpServerContext.getFtpStatistics();
        if (str.equals(STAT_LOGIN_TOTAL)) {
            return String.valueOf(ftpStatistics.getTotalLoginNumber());
        }
        if (str.equals(STAT_LOGIN_CURR)) {
            return String.valueOf(ftpStatistics.getCurrentLoginNumber());
        }
        if (str.equals(STAT_LOGIN_ANON_TOTAL)) {
            return String.valueOf(ftpStatistics.getTotalAnonymousLoginNumber());
        }
        if (str.equals(STAT_LOGIN_ANON_CURR)) {
            return String.valueOf(ftpStatistics.getCurrentAnonymousLoginNumber());
        }
        return null;
    }

    private static String getStatisticalVariableValue(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, String str) {
        FtpStatistics ftpStatistics = ftpServerContext.getFtpStatistics();
        if (str.equals(STAT_START_TIME)) {
            return DateUtils.getISO8601Date(ftpStatistics.getStartTime().getTime());
        }
        if (str.startsWith("stat.con")) {
            return getStatisticalConnectionVariableValue(ftpIoSession, ftpServerContext, str);
        }
        if (str.startsWith("stat.login.")) {
            return getStatisticalLoginVariableValue(ftpIoSession, ftpServerContext, str);
        }
        if (str.startsWith("stat.file")) {
            return getStatisticalFileVariableValue(ftpIoSession, ftpServerContext, str);
        }
        if (str.startsWith("stat.dir.")) {
            return getStatisticalDirectoryVariableValue(ftpIoSession, ftpServerContext, str);
        }
        return null;
    }

    private static String getVariableValue(FtpIoSession ftpIoSession, FtpRequest ftpRequest, FtpServerContext ftpServerContext, int i7, String str, String str2) {
        String clientVariableValue;
        if (str2.startsWith("output.")) {
            clientVariableValue = getOutputVariableValue(ftpIoSession, i7, str, str2);
        } else if (str2.startsWith("server.")) {
            clientVariableValue = getServerVariableValue(ftpIoSession, str2);
        } else if (str2.startsWith("request.")) {
            clientVariableValue = getRequestVariableValue(ftpIoSession, ftpRequest, str2);
        } else if (str2.startsWith("stat.")) {
            clientVariableValue = getStatisticalVariableValue(ftpIoSession, ftpServerContext, str2);
        } else {
            clientVariableValue = str2.startsWith("client.") ? getClientVariableValue(ftpIoSession, str2) : null;
        }
        return clientVariableValue == null ? "" : clientVariableValue;
    }

    private static String replaceVariables(FtpIoSession ftpIoSession, FtpRequest ftpRequest, FtpServerContext ftpServerContext, int i7, String str, String str2) {
        int iIndexOf;
        int iIndexOf2 = str2.indexOf(123, 0);
        if (iIndexOf2 == -1 || (iIndexOf = str2.indexOf(125, 0)) == -1 || iIndexOf2 > iIndexOf) {
            return str2;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append(str2.substring(0, iIndexOf2));
        while (true) {
            sb.append(getVariableValue(ftpIoSession, ftpRequest, ftpServerContext, i7, str, str2.substring(iIndexOf2 + 1, iIndexOf)));
            int i8 = iIndexOf + 1;
            iIndexOf2 = str2.indexOf(123, i8);
            if (iIndexOf2 == -1) {
                sb.append(str2.substring(i8));
                break;
            }
            int iIndexOf3 = str2.indexOf(125, i8);
            if (iIndexOf3 == -1 || iIndexOf2 > iIndexOf3) {
                sb.append(str2.substring(i8));
                break;
            }
            sb.append(str2.substring(i8, iIndexOf2));
            iIndexOf = iIndexOf3;
        }
        return sb.toString();
    }

    public static String translateMessage(FtpIoSession ftpIoSession, FtpRequest ftpRequest, FtpServerContext ftpServerContext, int i7, String str, String str2) {
        MessageResource messageResource = ftpServerContext.getMessageResource();
        String message = messageResource != null ? messageResource.getMessage(i7, str, ftpIoSession.getLanguage()) : null;
        if (message == null) {
            message = "";
        }
        return replaceVariables(ftpIoSession, ftpRequest, ftpServerContext, i7, str2, message);
    }
}
