package top.canyie.cloudpine;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f60264a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f60265b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f60266c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f60267d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f60268e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f60269f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f60270g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f60271h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f60272i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Pine.LibLoader f60273j = new Pine.LibLoader() { // from class: top.canyie.cloudpine.a
        @Override // top.canyie.cloudpine.Pine.LibLoader
        public final void loadLib() {
            b.c();
        }
    };

    static {
        int i7 = Build.VERSION.SDK_INT;
        f60264a = i7;
        if (i7 == 34 && b("VanillaIceCream")) {
            f60264a = 35;
        }
    }

    private static boolean b(String str) {
        String str2 = Build.VERSION.CODENAME;
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        return !"REL".equals(upperCase) && upperCase.compareTo(str.toUpperCase(locale)) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
        try {
            System.loadLibrary("pi_ne");
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
        }
    }
}
