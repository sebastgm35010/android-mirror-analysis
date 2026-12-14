package com.umeng.commonsdk.utils;

import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public interface FileLockCallback {
    boolean onFileLock(File file, int i7);

    boolean onFileLock(String str);

    boolean onFileLock(String str, Object obj);
}
