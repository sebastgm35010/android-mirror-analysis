package net.easyconn.carman.utils;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d0 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return file.isDirectory();
    }
}
