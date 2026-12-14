package com.google.android.libraries.navigation.internal.ku;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.kz.av;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f27852a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static boolean f27853b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f27855d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    static final AtomicBoolean f27854c = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f27856e = new AtomicBoolean();

    @Deprecated
    public static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fc A[Catch: NameNotFoundException -> 0x0109, TRY_ENTER, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x0109, blocks: (B:56:0x00b8, B:74:0x00fc), top: B:84:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0106 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0108 A[RETURN] */
    @Deprecated
    public static int b(Context context, int i7) {
        boolean z6;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        try {
            context.getResources().getString(R.integer.cpv_default_anim_steps);
        } catch (Throwable unused) {
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f27856e.get()) {
            synchronized (av.f28130a) {
                try {
                    if (!av.f28131b) {
                        av.f28131b = true;
                        try {
                            Bundle bundle = com.google.android.libraries.navigation.internal.lf.d.b(context).a(context.getPackageName(), 128).metaData;
                            if (bundle != null) {
                                bundle.getString("com.google.app.id");
                                av.f28132c = bundle.getInt("com.google.android.gms.version");
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i8 = av.f28132c;
            if (i8 == 0) {
                throw new ae();
            }
            if (i8 != 243125000) {
                throw new ac(i8);
            }
        }
        if (com.google.android.libraries.navigation.internal.ld.e.c(context)) {
            z6 = false;
        } else {
            if (com.google.android.libraries.navigation.internal.ld.e.f28262a == null) {
                com.google.android.libraries.navigation.internal.ld.e.f28262a = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (com.google.android.libraries.navigation.internal.ld.e.f28262a.booleanValue()) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        ba.a(true);
        context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z6) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused3) {
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            aj ajVarA = aj.a(context);
            if (ajVarA.b(packageInfo2, true)) {
                if (!z6) {
                    if (z6) {
                    }
                    if (com.google.android.libraries.navigation.internal.ld.f.a(packageInfo2.versionCode) < com.google.android.libraries.navigation.internal.ld.f.a(i7)) {
                        return 2;
                    }
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        return 0;
                    }
                    return 3;
                }
                ba.j(packageInfo);
                if (ajVarA.b(packageInfo, true)) {
                    if (z6 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        if (com.google.android.libraries.navigation.internal.ld.f.a(packageInfo2.versionCode) < com.google.android.libraries.navigation.internal.ld.f.a(i7)) {
                            return 2;
                        }
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                        }
                        if (applicationInfo.enabled) {
                            return 3;
                        }
                        return 0;
                    }
                }
            }
            return 9;
        } catch (PackageManager.NameNotFoundException unused4) {
            return 1;
        }
    }

    public static void c() {
        f27856e.set(true);
    }

    public static boolean d(Context context) {
        if (!f27853b) {
            try {
                PackageInfo packageInfoB = com.google.android.libraries.navigation.internal.lf.d.b(context).b("com.google.android.gms", 64);
                aj ajVarA = aj.a(context);
                if (packageInfoB == null || ajVarA.b(packageInfoB, false) || !ajVarA.b(packageInfoB, true)) {
                    f27852a = false;
                } else {
                    f27852a = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } finally {
                f27853b = true;
            }
        }
        return f27852a || !"user".equals(Build.TYPE);
    }
}
