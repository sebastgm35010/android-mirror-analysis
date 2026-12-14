package g5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
class j extends net.easyconn.carman.common.base.c {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static volatile j f47718h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final List f47719i0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47720b = "LocalListAppHolder";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f47721f0 = 1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private o f47722g0;

    static {
        ArrayList arrayList = new ArrayList();
        f47719i0 = arrayList;
        arrayList.add("net.easyconn.carman");
        arrayList.add("com.baidu.carlife");
        arrayList.add("net.easyconn.carman.neutral");
        arrayList.add("net.easyconn.carman.hzsc");
        arrayList.add("com.huawei.vassistant");
        arrayList.add("com.kugou.android");
        arrayList.add("net.easyconn.motofun.wws");
        arrayList.add("net.easyconn.easyride.wws");
        arrayList.add("net.easyconn.carman.wws");
    }

    private j() {
    }

    public static synchronized j D() {
        try {
            if (f47718h0 == null) {
                f47718h0 = new j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47718h0;
    }

    private void M() {
        o oVar = this.f47722g0;
        if (oVar != null) {
            oVar.sortList(this);
        }
    }

    public void B() {
        L.p(this.f47720b, toString());
        for (int size = size() - 1; size >= 0; size--) {
            AppInfo appInfo = (AppInfo) get(size);
            L.p(this.f47720b, "i = " + size + ",appInfo = " + appInfo);
            if (appInfo == null || !k5.f.h(appInfo.getPackage_name(), x.a())) {
                remove(appInfo);
            }
        }
    }

    protected synchronized List C() {
        o oVar = this.f47722g0;
        if (oVar == null) {
            return null;
        }
        return oVar.getAllLauncherPackage();
    }

    public void E() {
        try {
            if (!isEmpty()) {
                clear();
            }
            o oVar = this.f47722g0;
            if (oVar != null) {
                addAll(oVar.getInstalledApps());
            }
            L.d(this.f47720b, "all apps = " + this);
        } catch (Exception e7) {
            L.e(this.f47720b, e7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void F(AppInfo appInfo) {
        if (appInfo != null) {
            try {
                appInfo.setIs_landscape_srceen(this.f47721f0);
                int iIndexOf = indexOf(appInfo);
                if (iIndexOf == -1) {
                    appInfo.setVisible(true);
                    add(appInfo);
                } else {
                    ((AppInfo) get(iIndexOf)).setVisible(true);
                }
                M();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void G(List list) {
        if (list == null) {
            return;
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                if (appInfo != null) {
                    appInfo.setIs_landscape_srceen(this.f47721f0);
                    int iIndexOf = indexOf(appInfo);
                    if (iIndexOf == -1) {
                        appInfo.setVisible(true);
                        add(appInfo);
                    } else {
                        ((AppInfo) get(iIndexOf)).setVisible(true);
                    }
                }
            }
            M();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void H(AppInfo appInfo) {
        try {
            int iIndexOf = indexOf(appInfo);
            if (iIndexOf == -1) {
                appInfo.setVisible(false);
                add(appInfo);
                M();
            } else {
                ((AppInfo) get(iIndexOf)).setVisible(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void I(List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                int iIndexOf = indexOf(appInfo);
                if (iIndexOf == -1) {
                    appInfo.setVisible(false);
                    add(appInfo);
                } else {
                    ((AppInfo) get(iIndexOf)).setVisible(false);
                }
            }
            M();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void J(AppInfo appInfo) {
        if (appInfo != null) {
            if (f47719i0.contains(appInfo.getPackage_name())) {
                L.e(this.f47720b, "skip onInstall = " + appInfo);
                return;
            }
            appInfo.setVisible(1 == appInfo.getType());
            int iIndexOf = indexOf(appInfo);
            if (iIndexOf == -1) {
                add(appInfo);
                M();
            } else {
                ((AppInfo) get(iIndexOf)).setVisible(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void K(AppInfo appInfo) {
        if (appInfo != null) {
            int iIndexOf = indexOf(appInfo);
            if (iIndexOf != -1) {
                ((AppInfo) get(iIndexOf)).setVisible(false);
            }
        }
    }

    public void L(o oVar) {
        this.f47722g0 = oVar;
    }

    @Override // net.easyconn.carman.common.base.c
    public String n() {
        return this.f47720b;
    }

    @Override // net.easyconn.carman.common.base.c
    public int o() {
        return 0;
    }

    @Override // net.easyconn.carman.common.base.c
    public void u(int i7, int i8) {
    }
}
