package org.apache.ftpserver.command.impl.listing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpFile;

/* JADX INFO: loaded from: classes8.dex */
public class DirectoryLister {
    private String traverseFiles(List<? extends FtpFile> list, FileFilter fileFilter, FileFormater fileFormater) {
        return traverseFiles(list, fileFilter, fileFormater, true) + traverseFiles(list, fileFilter, fileFormater, false);
    }

    public String listFiles(ListArgument listArgument, FileSystemView fileSystemView, FileFormater fileFormater) throws IOException {
        StringBuilder sb = new StringBuilder();
        List<? extends FtpFile> listListFiles = listFiles(fileSystemView, listArgument.getFile());
        if (listListFiles != null) {
            FileFilter visibleFileFilter = !listArgument.hasOption('a') ? new VisibleFileFilter() : null;
            if (listArgument.getPattern() != null) {
                visibleFileFilter = new RegexFileFilter(listArgument.getPattern(), visibleFileFilter);
            }
            sb.append(traverseFiles(listListFiles, visibleFileFilter, fileFormater));
        }
        return sb.toString();
    }

    private String traverseFiles(List<? extends FtpFile> list, FileFilter fileFilter, FileFormater fileFormater, boolean z6) {
        StringBuilder sb = new StringBuilder();
        for (FtpFile ftpFile : list) {
            if (ftpFile != null && (fileFilter == null || fileFilter.accept(ftpFile))) {
                if (ftpFile.isDirectory() == z6) {
                    sb.append(fileFormater.format(ftpFile));
                }
            }
        }
        return sb.toString();
    }

    private List<? extends FtpFile> listFiles(FileSystemView fileSystemView, String str) {
        List<? extends FtpFile> listListFiles;
        try {
            FtpFile file = fileSystemView.getFile(str);
            if (file.isFile()) {
                listListFiles = new ArrayList<>();
                listListFiles.add(file);
            } else {
                listListFiles = file.listFiles();
            }
            return listListFiles;
        } catch (FtpException unused) {
            return null;
        }
    }
}
