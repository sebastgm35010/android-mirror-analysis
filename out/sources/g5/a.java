package g5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
class a extends net.easyconn.carman.common.base.c implements f5.c {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static String f47674f0 = "a";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static a f47675g0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    AppInfo f47676b;

    private a() {
        if (this.f47676b == null) {
            AppInfo appInfo = new AppInfo();
            this.f47676b = appInfo;
            appInfo.setPackage_name("blank");
            add(this.f47676b);
        }
    }

    private void B() {
        AppInfo appInfoF;
        List listG = G();
        for (int i7 = 0; i7 < listG.size(); i7++) {
            if (!l2.i.a(x.a(), (String) listG.get(i7), false) && (appInfoF = k5.f.f(x.a(), (String) listG.get(i7))) != null && !contains(appInfoF)) {
                add(appInfoF);
                l2.i.f(x.a(), (String) listG.get(i7), Boolean.TRUE);
                e5.a.g().a(appInfoF);
            }
        }
    }

    private void C(int i7, List list) {
        int iMin = Math.min(size(), Math.max(i7, 0));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            if (appInfo != null && appInfo.getPackage_name() != null) {
                if (contains(appInfo)) {
                    super.remove(appInfo);
                    appInfo.setPosition(iMin);
                    super.add(size() - 1, appInfo);
                } else {
                    appInfo.setPosition(iMin);
                    super.add(iMin, appInfo);
                }
                iMin++;
            }
        }
        S(0, true);
    }

    public static synchronized a F() {
        try {
            if (f47675g0 == null) {
                f47675g0 = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47675g0;
    }

    private void R() {
        S(0, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void S(int i7, boolean z6) {
        while (i7 < size()) {
            ((AppInfo) get(i7)).setPosition(z6 ? i7 : i7 - 1);
            i7++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppInfo D(int i7) {
        if (i7 >= size() || i7 < 0) {
            return null;
        }
        return (AppInfo) get(i7);
    }

    public AppInfo E(String str) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            if (appInfo != null && appInfo.getPackage_name() != null && appInfo.getPackage_name().equals(str)) {
                return appInfo;
            }
        }
        return null;
    }

    public List G() {
        return new ArrayList();
    }

    public void L() {
        try {
            addAll(e5.a.g().h());
            B();
        } catch (Exception e7) {
            L.e(f47674f0, e7);
        }
    }

    public void M(int i7, List list, f.e eVar) {
        if (list == null) {
            return;
        }
        removeAll(list);
        R();
        int iC = e5.a.g().c(list);
        L.d(f47674f0, "deleteAll() ret: " + iC);
    }

    public void N(int i7, AppInfo appInfo, f.e eVar) {
        if (appInfo == null) {
            return;
        }
        Q(appInfo);
        e5.a.g().d(x.a(), appInfo);
    }

    public void O(int i7, List list, f.h hVar) {
        if (list == null) {
            return;
        }
        C(i7, list);
        e5.a.g().b(list);
    }

    public void P() {
        h hVarB = h.B();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            int position = appInfo.getPosition();
            int iC = hVarB.C(appInfo.getPackage_name());
            if (position != iC && iC != -1) {
                appInfo.setPosition(iC);
            }
        }
    }

    public boolean Q(AppInfo appInfo) {
        if (appInfo == null) {
            return false;
        }
        int position = appInfo.getPosition();
        S(position < 0 ? 0 : Math.min(position, size() - 1), false);
        return super.remove(appInfo);
    }

    @Override // f5.c
    public void b(int i7, AppInfo appInfo, f.h hVar) {
        if (appInfo == null) {
            return;
        }
        add(appInfo);
        e5.a.g().a(appInfo);
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        this.f47676b.setPosition(0);
        add(this.f47676b);
    }

    @Override // net.easyconn.carman.common.base.c
    public String n() {
        return "AppInfoHolder";
    }

    @Override // net.easyconn.carman.common.base.c
    public int o() {
        return 0;
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void add(int i7, AppInfo appInfo) {
        if (appInfo != null && size() <= 50) {
            if (!contains(appInfo)) {
                if (i7 >= size()) {
                    appInfo.setPosition(size());
                    super.add(appInfo);
                    return;
                } else {
                    appInfo.setPosition(i7);
                    super.add(i7, appInfo);
                    S(i7, true);
                    return;
                }
            }
            int iIndexOf = indexOf(appInfo);
            super.remove(appInfo);
            if (i7 < iIndexOf) {
                appInfo.setPosition(i7);
                super.add(i7, appInfo);
                S(i7, true);
                return;
            }
            int i8 = i7 - 1;
            if (i8 >= size()) {
                appInfo.setPosition(size());
                super.add(appInfo);
            } else {
                appInfo.setPosition(i8);
                super.add(i8, appInfo);
                S(i8, true);
            }
        }
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean add(AppInfo appInfo) {
        int iMax;
        if (appInfo == null || appInfo.getPackage_name() == null || size() > 50) {
            return false;
        }
        if (appInfo.equals(this.f47676b)) {
            if (contains(appInfo)) {
                Q(appInfo);
                return add(appInfo);
            }
            appInfo.setPosition(size());
            return super.add(appInfo);
        }
        if (contains(appInfo)) {
            super.remove(appInfo);
            iMax = Math.max(indexOf(this.f47676b), 0);
            appInfo.setPosition(iMax);
            super.add(size() - 1, appInfo);
        } else {
            iMax = Math.max(indexOf(this.f47676b), 0);
            appInfo.setPosition(iMax);
            super.add(iMax, appInfo);
        }
        S(iMax, true);
        return true;
    }

    @Override // net.easyconn.carman.common.base.c
    public void u(int i7, int i8) {
    }
}
