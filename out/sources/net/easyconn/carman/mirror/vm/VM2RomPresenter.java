package net.easyconn.carman.mirror.vm;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class VM2RomPresenter implements g.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final VM2RomPresenter f56034i = new VM2RomPresenter();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f56037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f56038d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedBlockingQueue f56036b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f5.d f56039e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final VM2Bridge.CarboxConnectListener f56040f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final VM2Bridge.ActionCallback f56041g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final VM2Bridge.VmSwitchStatusCallback f56042h = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f56035a = new CopyOnWriteArrayList();

    class a implements f5.d {
        a() {
        }

        @Override // f5.d
        public int getInstallActionOrder() {
            return 2;
        }

        @Override // f5.d
        public void onPackageAdd(AppInfo appInfo) {
        }

        @Override // f5.d
        public void onPackageRemove(AppInfo appInfo) {
            L.d("VM2RomPresenter", "onPackageRemove() appInfo:" + appInfo);
            List<PackageInfo> installedPackageList = VM2Bridge.getImpl().getInstalledPackageList();
            if (installedPackageList != null) {
                for (PackageInfo packageInfo : installedPackageList) {
                    if (appInfo.getPackage_name() != null && packageInfo.packageName.equals(appInfo.getPackage_name())) {
                        L.d("VM2RomPresenter", "onPackageRemove() uninstallApp():" + appInfo);
                        VM2Bridge.getImpl().uninstallApp(appInfo.getPackage_name());
                        return;
                    }
                }
            }
        }
    }

    class b implements VM2Bridge.CarboxConnectListener {
        b() {
        }

        @Override // net.easyconn.carman.bridge.VM2Bridge.CarboxConnectListener
        public void connected() {
            VM2RomPresenter.this.j(null);
            Iterator it = VM2RomPresenter.this.f56035a.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c();
            }
        }

        @Override // net.easyconn.carman.bridge.VM2Bridge.CarboxConnectListener
        public void disconnected() {
            VM2RomPresenter.this.j(null);
            Iterator it = VM2RomPresenter.this.f56035a.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b();
            }
            if (VM2RomPresenter.this.f56037c != null) {
                VM2RomPresenter.this.f56037c.a();
                VM2RomPresenter.this.f56037c = null;
            }
        }
    }

    class c implements VM2Bridge.ActionCallback {
        c() {
        }

        @Override // net.easyconn.carman.bridge.VM2Bridge.ActionCallback
        public void requestCallerAppBackToForeground() {
            L.d("VM2RomPresenter", "requestCallerAppBackToForeground:");
            l2.g.q("requestCallerAppBackToForeground");
        }

        @Override // net.easyconn.carman.bridge.VM2Bridge.ActionCallback
        public boolean supportCarInput() {
            boolean zS0 = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().S0();
            L.d("VM2RomPresenter", "supportCarInput: " + zS0);
            return zS0;
        }
    }

    class d implements VM2Bridge.VmSwitchStatusCallback {
        d() {
        }

        @Override // net.easyconn.carman.bridge.VM2Bridge.VmSwitchStatusCallback
        public void refreshSupportVmSwitch() {
        }
    }

    private VM2RomPresenter() {
        ArrayList arrayList = new ArrayList();
        this.f56038d = arrayList;
        String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_recent_list", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        arrayList.addAll((List) GsonUtils.fromJson(string, new TypeToken<List<String>>() { // from class: net.easyconn.carman.mirror.vm.VM2RomPresenter.1
        }.getType()));
    }

    @Override // net.easyconn.carman.mirror.vm.g.a
    public void a(String str, boolean z6) {
        Iterator it = this.f56035a.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(str, z6);
        }
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f56037c == null) {
            g gVar = new g(this.f56036b, this);
            this.f56037c = gVar;
            gVar.start();
        }
        try {
            this.f56036b.put(str);
        } catch (InterruptedException e7) {
            L.e("VM2RomPresenter", e7);
        }
    }

    public boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return VM2Bridge.getImpl().isInstallApp(str);
    }

    public boolean g() {
        boolean zIsCarboxAppConnected = VM2Bridge.getImpl().isCarboxAppConnected();
        L.d("VM2RomPresenter", "isBootCompleted: " + zIsCarboxAppConnected);
        return zIsCarboxAppConnected;
    }

    public boolean h() {
        boolean zIsCarboxAppHasUpdate = VM2Bridge.getImpl().isCarboxAppHasUpdate();
        L.d("VM2RomPresenter", "isRomHasUpdate: " + zIsCarboxAppHasUpdate);
        return zIsCarboxAppHasUpdate;
    }

    public boolean i() {
        boolean zIsCarboxAppInstalled = VM2Bridge.getImpl().isCarboxAppInstalled(net.easyconn.carman.common.base.x.a());
        L.d("VM2RomPresenter", "isRomInstalled: " + zIsCarboxAppInstalled);
        return zIsCarboxAppInstalled;
    }

    public void j(String str) {
        L.ps("VM2RomPresenter", "killApp: " + str);
        v3.x.L0();
        VM2Bridge.getImpl().hideInSurface();
        VM2Bridge.getImpl().killApp(str);
    }

    public void k(f fVar) {
        if (this.f56035a.contains(fVar)) {
            L.w("VM2RomPresenter", "registerVM2StatusCallback: return: " + fVar);
            return;
        }
        this.f56035a.add(fVar);
        L.d("VM2RomPresenter", "registerVM2StatusCallback: add: " + fVar);
    }

    public void l(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f56038d);
        if (arrayList.contains(str)) {
            if (TextUtils.equals((CharSequence) arrayList.get(0), str)) {
                L.d("VM2RomPresenter", "click last opened app: " + str);
                return;
            }
            arrayList.remove(str);
        }
        arrayList.add(0, str);
        this.f56038d.clear();
        this.f56038d.addAll(arrayList.subList(0, Math.min(arrayList.size(), 3)));
        String json = GsonUtils.toJson(this.f56038d);
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_recent_list", json);
        L.d("VM2RomPresenter", "saveOpenApp: " + str + " , jsonStr= " + json);
    }

    public void m(Application application) {
        L.ps("VM2RomPresenter", "shutdownAll: ");
        VM2Bridge.getImpl().shutdownAll(application);
    }

    public void n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j(str);
        VM2Bridge.getImpl().uninstallApp(str);
    }

    public void o(f fVar) {
        this.f56035a.remove(fVar);
        L.d("VM2RomPresenter", "unregisterVM2StatusCallback: remove: " + fVar);
    }
}
