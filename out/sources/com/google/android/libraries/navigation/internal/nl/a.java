package com.google.android.libraries.navigation.internal.nl;

import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f29329a = new AtomicInteger(2);

    public static synchronized void a(Context context) {
        int i7;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        String[] list = new File(absolutePath).list(new FilenameFilter() { // from class: com.google.android.libraries.navigation.internal.nl.b
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.startsWith("_google_maps_sdk_crash_count_");
            }
        });
        int i8 = 0;
        if (list != null) {
            int i9 = 0;
            for (String str : list) {
                try {
                    i7 = Integer.parseInt(str.substring(str.lastIndexOf("_") + 1));
                } catch (NumberFormatException unused) {
                    i7 = 0;
                }
                if (i7 > i9) {
                    i9 = i7;
                }
            }
            i8 = i9;
        }
        int i10 = i8 + 1;
        String strB = com.google.android.libraries.navigation.internal.b.b.b(i8, "_google_maps_sdk_crash_count_");
        if (i10 >= f29329a.get()) {
            if (d.d(absolutePath, "_google_maps_sdk_recovery_needed_")) {
                d.b(absolutePath, strB);
            }
        } else if (d.d(absolutePath, com.google.android.libraries.navigation.internal.b.b.b(i10, "_google_maps_sdk_crash_count_")) && i10 > 1) {
            d.b(absolutePath, strB);
        }
    }

    public static void b(int i7) {
        f29329a.set(i7);
    }
}
