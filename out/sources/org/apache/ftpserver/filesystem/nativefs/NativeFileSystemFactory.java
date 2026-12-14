package org.apache.ftpserver.filesystem.nativefs;

import i6.a;
import i6.b;
import java.io.File;
import org.apache.ftpserver.filesystem.nativefs.impl.NativeFileSystemView;
import org.apache.ftpserver.ftplet.FileSystemFactory;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.User;

/* JADX INFO: loaded from: classes8.dex */
public class NativeFileSystemFactory implements FileSystemFactory {
    private final a LOG = b.i(NativeFileSystemFactory.class);
    private boolean caseInsensitive;
    private boolean createHome;

    @Override // org.apache.ftpserver.ftplet.FileSystemFactory
    public FileSystemView createFileSystemView(User user) throws FtpException {
        NativeFileSystemView nativeFileSystemView;
        synchronized (user) {
            try {
                if (this.createHome) {
                    String homeDirectory = user.getHomeDirectory();
                    File file = new File(homeDirectory);
                    if (file.isFile()) {
                        this.LOG.w("Not a directory :: " + homeDirectory);
                        throw new FtpException("Not a directory :: " + homeDirectory);
                    }
                    if (!file.exists() && !file.mkdirs()) {
                        this.LOG.w("Cannot create user home :: " + homeDirectory);
                        throw new FtpException("Cannot create user home :: " + homeDirectory);
                    }
                }
                nativeFileSystemView = new NativeFileSystemView(user, this.caseInsensitive);
            } catch (Throwable th) {
                throw th;
            }
        }
        return nativeFileSystemView;
    }

    public boolean isCaseInsensitive() {
        return this.caseInsensitive;
    }

    public boolean isCreateHome() {
        return this.createHome;
    }

    public void setCaseInsensitive(boolean z6) {
        this.caseInsensitive = z6;
    }

    public void setCreateHome(boolean z6) {
        this.createHome = z6;
    }
}
