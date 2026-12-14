package org.apache.ftpserver.filesystem.nativefs.impl;

import i6.a;
import i6.b;
import java.io.File;
import java.util.StringTokenizer;
import net.easyconn.carman.utils.FileUtils;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.User;

/* JADX INFO: loaded from: classes8.dex */
public class NativeFileSystemView implements FileSystemView {
    private final a LOG;
    private final boolean caseInsensitive;
    private String currDir;
    private String rootDir;
    private final User user;

    protected NativeFileSystemView(User user) throws FtpException {
        this(user, false);
    }

    private String appendSlash(String str) {
        if (str.charAt(str.length() - 1) == '/') {
            return str;
        }
        return str + '/';
    }

    private String normalize(String str, String str2) {
        if (str == null || str.trim().length() == 0) {
            str = str2;
        }
        return prependSlash(appendSlash(normalizeSeparateChar(str)));
    }

    private String normalizeSeparateChar(String str) {
        return str.replace(File.separatorChar, '/').replace('\\', '/');
    }

    private String prependSlash(String str) {
        if (str.charAt(0) == '/') {
            return str;
        }
        return '/' + str;
    }

    private String trimTrailingSlash(String str) {
        return str.charAt(str.length() + (-1)) == '/' ? str.substring(0, str.length() - 1) : str;
    }

    @Override // org.apache.ftpserver.ftplet.FileSystemView
    public boolean changeWorkingDirectory(String str) {
        String physicalName = getPhysicalName(this.rootDir, this.currDir, str, this.caseInsensitive);
        if (!new File(physicalName).isDirectory()) {
            return false;
        }
        String strSubstring = physicalName.substring(this.rootDir.length() - 1);
        if (strSubstring.charAt(strSubstring.length() - 1) != '/') {
            strSubstring = strSubstring + '/';
        }
        this.currDir = strSubstring;
        return true;
    }

    @Override // org.apache.ftpserver.ftplet.FileSystemView
    public void dispose() {
    }

    @Override // org.apache.ftpserver.ftplet.FileSystemView
    public FtpFile getFile(String str) {
        String physicalName = getPhysicalName(this.rootDir, this.currDir, str, this.caseInsensitive);
        return new NativeFtpFile(physicalName.substring(this.rootDir.length() - 1), new File(physicalName), this.user);
    }

    @Override // org.apache.ftpserver.ftplet.FileSystemView
    public FtpFile getHomeDirectory() {
        return new NativeFtpFile("/", new File(this.rootDir), this.user);
    }

    protected String getPhysicalName(String str, String str2, String str3, boolean z6) {
        String str4;
        int iLastIndexOf;
        File[] fileArrListFiles;
        String strAppendSlash = appendSlash(normalizeSeparateChar(str));
        String strNormalizeSeparateChar = normalizeSeparateChar(str3);
        if (strNormalizeSeparateChar.charAt(0) != '/') {
            str4 = strAppendSlash + normalize(str2, "/").substring(1);
        } else {
            str4 = strAppendSlash;
        }
        String strTrimTrailingSlash = trimTrailingSlash(str4);
        StringTokenizer stringTokenizer = new StringTokenizer(strNormalizeSeparateChar, "/");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (!strNextToken.equals(FileUtils.FILE_EXTENSION_SEPARATOR)) {
                if (strNextToken.equals("..")) {
                    if (strTrimTrailingSlash.startsWith(strAppendSlash) && (iLastIndexOf = strTrimTrailingSlash.lastIndexOf(47)) != -1) {
                        strTrimTrailingSlash = strTrimTrailingSlash.substring(0, iLastIndexOf);
                    }
                } else if (strNextToken.equals("~")) {
                    strTrimTrailingSlash = trimTrailingSlash(strAppendSlash);
                } else {
                    if (z6 && (fileArrListFiles = new File(strTrimTrailingSlash).listFiles(new NameEqualsFileFilter(strNextToken, true))) != null && fileArrListFiles.length > 0) {
                        strNextToken = fileArrListFiles[0].getName();
                    }
                    strTrimTrailingSlash = strTrimTrailingSlash + '/' + strNextToken;
                }
            }
        }
        if (strTrimTrailingSlash.length() + 1 == strAppendSlash.length()) {
            strTrimTrailingSlash = strTrimTrailingSlash + '/';
        }
        return !strTrimTrailingSlash.startsWith(strAppendSlash) ? strAppendSlash : strTrimTrailingSlash;
    }

    @Override // org.apache.ftpserver.ftplet.FileSystemView
    public FtpFile getWorkingDirectory() {
        if (this.currDir.equals("/")) {
            return new NativeFtpFile("/", new File(this.rootDir), this.user);
        }
        return new NativeFtpFile(this.currDir, new File(this.rootDir, this.currDir.substring(1)), this.user);
    }

    @Override // org.apache.ftpserver.ftplet.FileSystemView
    public boolean isRandomAccessible() {
        return true;
    }

    public NativeFileSystemView(User user, boolean z6) throws FtpException {
        a aVarI = b.i(NativeFileSystemView.class);
        this.LOG = aVarI;
        if (user == null) {
            throw new IllegalArgumentException("user can not be null");
        }
        if (user.getHomeDirectory() == null) {
            throw new IllegalArgumentException("User home directory can not be null");
        }
        this.caseInsensitive = z6;
        String strAppendSlash = appendSlash(normalizeSeparateChar(user.getHomeDirectory()));
        aVarI.a("Native filesystem view created for user \"{}\" with root \"{}\"", user.getName(), strAppendSlash);
        this.rootDir = strAppendSlash;
        this.user = user;
        this.currDir = "/";
    }
}
