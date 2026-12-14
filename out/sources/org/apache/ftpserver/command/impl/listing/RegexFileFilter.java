package org.apache.ftpserver.command.impl.listing;

import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.util.RegularExpr;

/* JADX INFO: loaded from: classes8.dex */
public class RegexFileFilter implements FileFilter {
    private final RegularExpr regex;
    private final FileFilter wrappedFilter;

    public RegexFileFilter(String str) {
        this(str, null);
    }

    @Override // org.apache.ftpserver.command.impl.listing.FileFilter
    public boolean accept(FtpFile ftpFile) {
        FileFilter fileFilter = this.wrappedFilter;
        if (fileFilter == null || fileFilter.accept(ftpFile)) {
            return this.regex.isMatch(ftpFile.getName());
        }
        return false;
    }

    public RegexFileFilter(String str, FileFilter fileFilter) {
        this.regex = new RegularExpr(str);
        this.wrappedFilter = fileFilter;
    }
}
