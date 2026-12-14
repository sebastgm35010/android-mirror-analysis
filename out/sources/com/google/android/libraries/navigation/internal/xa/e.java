package com.google.android.libraries.navigation.internal.xa;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static File a(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            SystemClock.sleep(100L);
            filesDir = context.getFilesDir();
            if (filesDir == null) {
                throw new IllegalStateException("getFilesDir returned null twice.");
            }
        }
        return filesDir;
    }
}
