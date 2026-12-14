package org.apache.ftpserver.command.impl.listing;

import org.apache.ftpserver.ftplet.FtpFile;

/* JADX INFO: loaded from: classes8.dex */
public class VisibleFileFilter implements FileFilter {
    private final FileFilter wrappedFilter;

    public VisibleFileFilter() {
        this(null);
    }

    @Override // org.apache.ftpserver.command.impl.listing.FileFilter
    public boolean accept(FtpFile ftpFile) {
        FileFilter fileFilter = this.wrappedFilter;
        if (fileFilter == null || fileFilter.accept(ftpFile)) {
            return !ftpFile.isHidden();
        }
        return false;
    }

    public VisibleFileFilter(FileFilter fileFilter) {
        this.wrappedFilter = fileFilter;
    }
}
