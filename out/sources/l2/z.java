package l2;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static PowerManager.WakeLock f53320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static KeyguardManager f53321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a0 f53322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static PowerManager f53323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static BaseActivity f53324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a0.c f53325f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f53326g = false;

    class a implements a0.c {
        a() {
        }

        @Override // l2.a0.c
        public void a() {
            z.r(z.f53324e);
        }

        @Override // l2.a0.c
        public void b() {
            z.t(z.f53324e);
        }

        @Override // l2.a0.c
        public void c() {
            z.s(z.f53324e);
        }
    }

    public static void e() {
        PowerManager.WakeLock wakeLock = f53320a;
        if (wakeLock != null) {
            wakeLock.acquire();
            L.e("ScreenBrightnessUtils", "light screen");
        }
    }

    public static void f() {
        if (j()) {
            f53325f.c();
        } else {
            f53325f.a();
        }
    }

    public static void g(BaseActivity baseActivity) {
        if (f53322c == null) {
            f53322c = new a0(baseActivity);
        }
        f53324e = baseActivity;
        f53322c.b(f53325f);
    }

    public static void h(Context context) {
        PowerManager.WakeLock wakeLockNewWakeLock;
        if (f53320a == null) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            f53323d = powerManager;
            if (powerManager != null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(805306394, context.getPackageCodePath() + "_wake");
            } else {
                wakeLockNewWakeLock = null;
            }
            f53320a = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
            f53321b = (KeyguardManager) context.getSystemService("keyguard");
        }
    }

    public static boolean i() {
        KeyguardManager keyguardManager = f53321b;
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    public static boolean j() {
        try {
            if (f53323d == null) {
                return false;
            }
            PowerManager powerManager = f53323d;
            return powerManager == null || !powerManager.isInteractive();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean k() {
        return j() || i();
    }

    public static void l() {
        PowerManager.WakeLock wakeLock = f53320a;
        if (wakeLock == null || wakeLock.isHeld()) {
            return;
        }
        f53320a.acquire();
        L.e("ScreenBrightnessUtils", "wakeup screen and release");
        f53320a.release();
    }

    public static void m() {
        if (f53320a != null) {
            f53320a = null;
        }
        a0 a0Var = f53322c;
        if (a0Var != null) {
            a0Var.d();
            f53322c = null;
        }
    }

    public static void n() {
        PowerManager.WakeLock wakeLock = f53320a;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        L.e("ScreenBrightnessUtils", "releaseScreenLight");
        f53320a.release();
    }

    public static void p(Activity activity) {
        KeyguardManager keyguardManager = f53321b;
        if (keyguardManager != null) {
            keyguardManager.requestDismissKeyguard(activity, null);
        }
    }

    public static void q() {
        PowerManager.WakeLock wakeLock = f53320a;
        if (wakeLock == null || wakeLock.isHeld()) {
            return;
        }
        f53320a.acquire();
        L.e("ScreenBrightnessUtils", "screen wakeup");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(BaseActivity baseActivity) {
        if (f53326g) {
            L.e("ScreenBrightnessUtils", " press power key, screen on ");
            f53326g = false;
            baseActivity.S0();
            ScreenBrightnessUtils.dispatchScreenEvent();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(BaseActivity baseActivity) {
        if (f53326g) {
            return;
        }
        L.e("ScreenBrightnessUtils", " press power key screen off");
        f53326g = true;
        baseActivity.T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(BaseActivity baseActivity) {
        L.d("ScreenBrightnessUtils", " press power key user present");
        baseActivity.U0();
    }

    public static void o() {
    }
}
