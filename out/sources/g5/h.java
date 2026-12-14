package g5;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
class h extends net.easyconn.carman.common.base.c implements f5.c {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static h f47715f0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f47716b = new StringBuilder();

    private h() {
    }

    public static synchronized h B() {
        try {
            if (f47715f0 == null) {
                f47715f0 = new h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47715f0;
    }

    public int C(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        return indexOf(str);
    }

    public synchronized void D() {
        try {
            for (String str : l2.i.e(x.a(), "sp_thirdapp_postiion", "blank").split(";")) {
                if (k5.f.i(str, x.a()) || "blank".equals(str)) {
                    if (!contains(str)) {
                        add(str);
                    }
                }
            }
            if (!contains("blank")) {
                super.add("blank");
            }
            L();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void E(int i7, List list, f.e eVar) {
        AppInfo appInfo;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext() && (appInfo = (AppInfo) it.next()) != null && !TextUtils.isEmpty(appInfo.getPackage_name())) {
            remove(appInfo.getPackage_name());
        }
    }

    public void F(int i7, AppInfo appInfo, f.e eVar) {
        if (appInfo == null || TextUtils.isEmpty(appInfo.getPackage_name())) {
            return;
        }
        remove(appInfo.getPackage_name());
    }

    public void G(int i7, List list, f.h hVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String package_name = ((AppInfo) it.next()).getPackage_name();
            if (i7 == size()) {
                add(package_name);
            } else {
                add(i7, package_name);
            }
            i7++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H(int i7, int i8, f.l lVar) {
        String str = (String) remove(i7);
        if (i7 < i8) {
            add(i8, str);
        } else if (i7 > i8) {
            add(i8, str);
        }
    }

    public synchronized void L() {
        try {
            int i7 = 0;
            if (this.f47716b.length() > 0) {
                StringBuilder sb = this.f47716b;
                sb.delete(0, sb.length() - 1);
            }
            while (i7 < size()) {
                String str = (String) get(i7);
                if (k5.f.i(str, x.a()) || "blank".equals(str)) {
                    this.f47716b.append(str);
                    this.f47716b.append(";");
                } else {
                    remove(str);
                    i7--;
                }
                i7++;
            }
            l2.i.f(x.a(), "sp_thirdapp_postiion", this.f47716b.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // f5.c
    public void b(int i7, AppInfo appInfo, f.h hVar) {
        if (appInfo == null || TextUtils.isEmpty(appInfo.getPackage_name())) {
            return;
        }
        String package_name = appInfo.getPackage_name();
        if (i7 == size()) {
            add(package_name);
        } else {
            add(i7, package_name);
        }
    }

    @Override // net.easyconn.carman.common.base.c
    public String n() {
        return "AppPositionHolder";
    }

    @Override // net.easyconn.carman.common.base.c
    public int o() {
        return 0;
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void add(int i7, String str) {
        if (!TextUtils.isEmpty(str) || contains(str)) {
            super.add(i7, str);
        }
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean add(String str) {
        if (!TextUtils.isEmpty(str) || contains(str)) {
            return super.add(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.common.base.c
    public void u(int i7, int i8) {
    }
}
