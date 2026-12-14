package org.apache.ftpserver.filesystem.nativefs.impl;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes8.dex */
public class NameEqualsFileFilter implements FileFilter {
    private final boolean caseInsensitive;
    private final String nameToMatch;

    public NameEqualsFileFilter(String str, boolean z6) {
        this.nameToMatch = str;
        this.caseInsensitive = z6;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return this.caseInsensitive ? file.getName().equalsIgnoreCase(this.nameToMatch) : file.getName().equals(this.nameToMatch);
    }
}
