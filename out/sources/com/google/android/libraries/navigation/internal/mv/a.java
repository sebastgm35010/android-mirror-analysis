package com.google.android.libraries.navigation.internal.mv;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Process;
import android.os.UserManager;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @GuardedBy("DirectBootUtils.class")
    private static UserManager f29105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f29106b = !c();

    private a() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0048 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0025, B:31:0x0048, B:32:0x004a, B:22:0x002b, B:24:0x0031, B:27:0x003d, B:29:0x0044), top: B:38:0x0009, inners: #0 }] */
    @RequiresApi(24)
    @TargetApi(24)
    public static boolean a(Context context) {
        if (f29106b) {
            return true;
        }
        synchronized (a.class) {
            try {
                if (f29106b) {
                    return true;
                }
                int i7 = 1;
                while (true) {
                    boolean z6 = false;
                    if (i7 <= 2) {
                        if (f29105a == null) {
                            f29105a = (UserManager) context.getSystemService(UserManager.class);
                        }
                        UserManager userManager = f29105a;
                        if (userManager == null) {
                            z6 = true;
                        } else {
                            try {
                                if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                    z6 = true;
                                }
                            } catch (NullPointerException unused) {
                                f29105a = null;
                                i7++;
                            }
                        }
                        if (z6) {
                            f29106b = true;
                        }
                        return z6;
                    }
                    if (z6) {
                        f29105a = null;
                    }
                    if (z6) {
                        f29106b = true;
                    }
                    return z6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean b(Context context) {
        return c() && !a(context);
    }

    @ChecksSdkIntAtLeast(api = 24)
    public static boolean c() {
        return true;
    }
}
