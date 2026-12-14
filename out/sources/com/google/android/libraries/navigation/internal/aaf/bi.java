package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.os.Build;
import android.os.DropBoxManager;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.maps.api.android.lib6.common.apiexception.ApiExpectedException;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class bi {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6328b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f6329c = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    static volatile Context f6327a = null;

    public static void a(@NonNull Throwable th) {
        b(f6327a, th, null, bh.f6325a);
    }

    @VisibleForTesting(otherwise = 2)
    static void b(@Nullable Context context, @NonNull Throwable th, @Nullable com.google.android.libraries.navigation.internal.aad.ah ahVar, @NonNull bh bhVar) {
        long j7;
        if (context == null) {
            com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
            return;
        }
        if (com.google.android.libraries.navigation.internal.aeo.a.f18210a.a().b()) {
            ThreadLocal threadLocal = f6329c;
            Throwable th2 = (Throwable) threadLocal.get();
            if (th == th2) {
                return;
            }
            if (th2 != null && th.getCause() == th2) {
                return;
            } else {
                threadLocal.set(th);
            }
        }
        com.google.android.libraries.navigation.internal.aeo.ak.e();
        if (th instanceof ApiExpectedException) {
            com.google.android.libraries.navigation.internal.aeo.y yVar = com.google.android.libraries.navigation.internal.aeo.y.f18287a;
            yVar.a().b();
            if (!yVar.a().a()) {
                com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
                return;
            }
        }
        com.google.android.libraries.navigation.internal.nl.d.e(context.getFilesDir().getAbsolutePath());
        com.google.android.libraries.navigation.internal.nl.a.b((int) com.google.android.libraries.navigation.internal.aeo.a.b());
        com.google.android.libraries.navigation.internal.nl.a.a(context);
        if (th instanceof SecurityException) {
            com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
            return;
        }
        if (th instanceof RuntimeRemoteException) {
            com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
            return;
        }
        if (ahVar != null && Looper.getMainLooper() != Looper.myLooper()) {
            com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
            return;
        }
        com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
        if (bhVar.f6326b == null) {
            bhVar.f6326b = (DropBoxManager) context.getApplicationContext().getSystemService("dropbox");
        }
        DropBoxManager dropBoxManager = bhVar.f6326b;
        if (dropBoxManager == null || !dropBoxManager.isTagEnabled("system_app_crash")) {
            return;
        }
        DropBoxManager dropBoxManager2 = bhVar.f6326b;
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        Object[] objArr = new Object[6];
        objArr[0] = context.getPackageName();
        objArr[1] = "com.google.android.libraries.navigation";
        try {
            Iterator it = com.google.android.libraries.navigation.internal.ya.bj.b('.').g("6.0.2").iterator();
            j7 = 0;
            while (it.hasNext()) {
                j7 = (j7 * 100) + ((long) Integer.parseInt((String) it.next()));
            }
        } catch (NumberFormatException unused) {
            j7 = -1;
        }
        objArr[2] = Long.valueOf(j7);
        objArr[3] = "6.0.2";
        objArr[4] = Build.FINGERPRINT;
        objArr[5] = Log.getStackTraceString(th);
        sb.append(String.format(locale, "Process: %s\nPackage: %s v%d (%s)\nBuild: %s\n\n%s", objArr));
        dropBoxManager2.addText("system_app_crash", sb.toString());
    }

    public static void c(@NonNull Throwable th) {
        com.google.android.libraries.navigation.internal.aad.p.f("CrashUtils", 6);
        b(f6327a, th, com.google.android.libraries.navigation.internal.aad.ah.f6075c, bh.f6325a);
    }
}
