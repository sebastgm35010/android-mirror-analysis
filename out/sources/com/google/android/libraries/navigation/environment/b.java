package com.google.android.libraries.navigation.environment;

import android.content.Context;
import android.os.Build;
import android.os.DropBoxManager;
import android.util.Log;
import com.google.android.libraries.navigation.internal.aef.dr;
import com.google.maps.api.android.lib6.common.apiexception.ApiExpectedException;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f5787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f5788b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f5789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f5790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f5791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f5792f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private File f5793g = null;

    public b(Context context, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.p003if.h hVar) {
        this.f5790d = context;
        this.f5791e = aVar;
        this.f5789c = hVar;
    }

    public static void c(Throwable th) {
        b bVar = f5787a;
        if (bVar != null) {
            if (((dr) bVar.f5789c.b()).f16707e) {
                ThreadLocal threadLocal = f5788b;
                if (th == ((Throwable) threadLocal.get())) {
                    return;
                } else {
                    threadLocal.set(th);
                }
            }
            if (th instanceof ApiExpectedException) {
                bVar.d(th);
                com.google.android.libraries.navigation.internal.nl.d.d(bVar.b(), "_google_maps_sdk_developer_exception_");
            } else {
                bVar.d(th);
                try {
                    ((com.google.android.libraries.navigation.internal.jp.n) bVar.f5791e.a()).o(th);
                } catch (Throwable unused) {
                }
                com.google.android.libraries.navigation.internal.nl.a.a(bVar.f5790d);
                com.google.android.libraries.navigation.internal.nl.d.e(bVar.a());
            }
        }
    }

    private final void d(Throwable th) {
        DropBoxManager dropBoxManager = (DropBoxManager) this.f5790d.getSystemService("dropbox");
        if (dropBoxManager == null || !dropBoxManager.isTagEnabled("system_app_crash")) {
            return;
        }
        StringBuilder sb = new StringBuilder(1024);
        long j7 = 0;
        for (String str : "6.0.2".split("\\.")) {
            j7 = (j7 * 100) + ((long) Integer.parseInt(str));
        }
        String strValueOf = String.valueOf(j7);
        sb.append("Process: ");
        sb.append(this.f5790d.getPackageName());
        sb.append("\nPackage: com.google.android.libraries.navigation v");
        sb.append(strValueOf);
        sb.append(" (6.0.2)\nBuild: ");
        sb.append(Build.FINGERPRINT);
        sb.append("\n\n");
        sb.append(Log.getStackTraceString(th));
        dropBoxManager.addText("system_app_crash", sb.toString());
    }

    public final String a() {
        String absolutePath;
        synchronized (this) {
            try {
                if (this.f5792f == null) {
                    File file = new File(this.f5790d.getFilesDir(), "nav_crash_breadcrumb");
                    this.f5792f = file;
                    file.mkdir();
                }
                absolutePath = this.f5792f.getAbsolutePath();
            } catch (Throwable th) {
                throw th;
            }
        }
        return absolutePath;
    }

    public final String b() {
        String absolutePath;
        synchronized (this) {
            try {
                if (this.f5793g == null) {
                    File file = new File(this.f5790d.getFilesDir(), "nav_expected_exception_breadcrumb");
                    this.f5793g = file;
                    file.mkdir();
                }
                absolutePath = this.f5793g.getAbsolutePath();
            } catch (Throwable th) {
                throw th;
            }
        }
        return absolutePath;
    }
}
