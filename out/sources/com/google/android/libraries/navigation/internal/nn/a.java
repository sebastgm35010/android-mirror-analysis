package com.google.android.libraries.navigation.internal.nn;

import android.content.Context;
import com.google.android.libraries.navigation.internal.nl.d;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final synchronized boolean a(Context context, er erVar) {
        try {
            String absolutePath = context.getFilesDir().getAbsolutePath();
            if (!new File(absolutePath, "_google_maps_sdk_recovery_needed_").exists()) {
                return false;
            }
            try {
                nk it = erVar.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).a(context);
                }
                d.b(absolutePath, "_google_maps_sdk_recovery_needed_");
                for (String str : new File(absolutePath).list(new FilenameFilter() { // from class: com.google.android.libraries.navigation.internal.nl.c
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str2) {
                        return str2.startsWith("_google_maps_sdk_crash_count_");
                    }
                })) {
                    d.b(absolutePath, str);
                }
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
