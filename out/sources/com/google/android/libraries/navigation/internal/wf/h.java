package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f38618a;

    public h(Context context) {
        this.f38618a = com.google.android.libraries.navigation.internal.aad.b.a(context);
    }

    public final synchronized File a(String str) {
        if (com.google.android.libraries.navigation.internal.ya.aq.c(str)) {
            return null;
        }
        try {
            File fileCreateTempFile = File.createTempFile("eventtrack", null, this.f38618a.getCacheDir());
            fileCreateTempFile.deleteOnExit();
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
                return fileCreateTempFile;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
