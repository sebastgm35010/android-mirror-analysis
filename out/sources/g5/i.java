package g5;

import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f47717a;

    private i() {
    }

    public static synchronized i a() {
        try {
            if (f47717a == null) {
                f47717a = new i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47717a;
    }

    public boolean b(String str) {
        AppInfo appInfoE = a.F().E(str);
        return appInfoE != null && 2 == appInfoE.getIs_landscape_srceen();
    }

    public void c(AppInfo appInfo, int i7) {
        d(appInfo, i7, true);
    }

    public void d(AppInfo appInfo, int i7, boolean z6) {
        if (appInfo == null) {
            return;
        }
        appInfo.setIs_landscape_srceen(i7);
        e5.a.g().i("is_landscape_srceen", appInfo.getIs_landscape_srceen(), "packageName", appInfo.getPackage_name());
    }
}
