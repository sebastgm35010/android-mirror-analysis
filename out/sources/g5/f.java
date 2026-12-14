package g5;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.b2;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.mirror.MirrorGoogleCard;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.thirdapp.IAppAction;
import net.easyconn.carman.thirdapp.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.present.EcAppInfoActionService;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PageSetting;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class f implements f5.c, f5.d {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static f f47680r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final List f47681s0 = new ArrayList();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private q f47689l0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private g5.o f47692o0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private b f47694q0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g5.h f47682b = g5.h.B();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final g5.a f47683f0 = g5.a.F();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final g5.j f47684g0 = g5.j.D();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f47685h0 = false;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f47686i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f47687j0 = true;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f47688k0 = true;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final List f47690m0 = new ArrayList();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f47691n0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ServiceConnection f47693p0 = new a();

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f.this.f47692o0 = new g5.o(IAppAction.Stub.asInterface(iBinder));
            g5.j.D().L(f.this.f47692o0);
            f.this.f47691n0 = true;
            f.this.U();
            L.d("AppInfoManager", "onServiceConnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f.this.f47691n0 = false;
            g5.j.D().L(null);
            L.d("AppInfoManager", "onServiceDisconnected");
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f47696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f47697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f47698c = -1;

        public b() {
        }

        public int a() {
            return this.f47698c;
        }

        public boolean b() {
            return this.f47696a;
        }

        public boolean c() {
            return this.f47697b;
        }

        public void d(boolean z6) {
            this.f47696a = z6;
        }

        public void e(int i7) {
            this.f47698c = i7;
        }

        public void f(boolean z6) {
            this.f47697b = z6;
        }
    }

    private static class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47700b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final List f47701f0;

        public c(int i7, List list) {
            this.f47700b = i7;
            this.f47701f0 = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    Iterator it = fVarD.f47690m0.iterator();
                    while (it.hasNext()) {
                        ((f5.b) it.next()).onDeleteAction(this.f47700b, this.f47701f0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47702b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final String f47703f0;

        public d(int i7, String str) {
            this.f47702b = i7;
            this.f47703f0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    Iterator it = fVarD.f47690m0.iterator();
                    while (it.hasNext()) {
                        ((f5.b) it.next()).onDeleteAction(this.f47702b, this.f47703f0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface e {
        void a();
    }

    /* JADX INFO: renamed from: g5.f$f, reason: collision with other inner class name */
    private static class C0212f extends b2 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final o f47704f0;

        public C0212f(o oVar) {
            super("initAppInfoData");
            this.f47704f0 = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    if (!fVarD.f47685h0) {
                        fVarD.f47682b.D();
                        L.p("AppInfoManager", fVarD.f47682b.toString());
                        fVarD.f47683f0.L();
                        L.p("AppInfoManager", fVarD.f47683f0.toString());
                        fVarD.f47689l0.b();
                        L.p("AppInfoManager", fVarD.f47683f0.toString());
                        fVarD.f47685h0 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            o oVar = this.f47704f0;
            if (oVar != null) {
                oVar.onRefreshThirdApp();
            }
        }
    }

    private static class g extends b2 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final n f47705f0;

        public g(n nVar) {
            super("initLocalListData");
            this.f47705f0 = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    if (!fVarD.f47686i0) {
                        fVarD.f47684g0.E();
                        fVarD.f47684g0.I(fVarD.f47683f0);
                        fVarD.f47686i0 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            n nVar = this.f47705f0;
            if (nVar != null) {
                nVar.A();
            }
        }
    }

    public interface h {
        void a();
    }

    private static class i implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47706b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final List f47707f0;

        public i(int i7, List list) {
            this.f47706b = i7;
            this.f47707f0 = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    Iterator it = fVarD.f47690m0.iterator();
                    while (it.hasNext()) {
                        ((f5.b) it.next()).onInsertAction(this.f47706b, this.f47707f0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class j implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47708b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final String f47709f0;

        public j(int i7, String str) {
            this.f47708b = i7;
            this.f47709f0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    Iterator it = fVarD.f47690m0.iterator();
                    while (it.hasNext()) {
                        ((f5.b) it.next()).onInsertAction(this.f47708b, this.f47709f0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class k implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47710b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f47711f0;

        public k(int i7, int i8) {
            this.f47710b = i7;
            this.f47711f0 = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarD = f.D();
            synchronized (f.class) {
                try {
                    Iterator it = fVarD.f47690m0.iterator();
                    while (it.hasNext()) {
                        ((f5.b) it.next()).onMoveAction(this.f47710b, this.f47711f0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface l {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface m {
        void a();
    }

    public interface n {
        void A();
    }

    public interface o {
        void onRefreshThirdApp();
    }

    private static class p implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g5.j f47712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AppInfo f47713b;

        public p(g5.j jVar, AppInfo appInfo) {
            this.f47712a = jVar;
            this.f47713b = appInfo;
        }

        @Override // g5.f.e
        public void a() {
            this.f47712a.K(this.f47713b);
        }
    }

    private class q {
        private q() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            boolean z6 = false;
            for (AppInfo appInfo : f.this.f47683f0) {
                if (appInfo != null && !TextUtils.isEmpty(appInfo.getPackage_name())) {
                    int iC = f.this.f47682b.C(appInfo.getPackage_name());
                    if (iC != -1) {
                        appInfo.setPosition(iC);
                    } else {
                        int iMax = Math.max(f.this.f47682b.C("blank"), 0);
                        f.this.f47682b.add(iMax, appInfo.getPackage_name());
                        appInfo.setPosition(iMax);
                        f.this.f47683f0.f47676b.setPosition(iMax + 1);
                        z6 = true;
                    }
                }
            }
            f fVar = f.this;
            fVar.k0(fVar.f47683f0);
            if (z6) {
                c();
            }
        }

        private void c() {
            f.this.f47682b.clear();
            int i7 = 0;
            for (AppInfo appInfo : f.this.f47683f0) {
                f.this.f47682b.add(appInfo.getPackage_name());
                if (i7 != appInfo.getPosition()) {
                    appInfo.setPosition(i7);
                }
                i7++;
            }
            f.this.f47682b.L();
        }

        /* synthetic */ q(f fVar, a aVar) {
            this();
        }
    }

    private f() {
        if (this.f47689l0 == null) {
            this.f47689l0 = new q(this, null);
        }
        if (this.f47694q0 == null) {
            this.f47694q0 = new b();
        }
        K();
        InstallAppBroadcastReceiver.h(this);
    }

    public static f D() {
        if (f47680r0 == null) {
            synchronized (f.class) {
                try {
                    if (f47680r0 == null) {
                        f47680r0 = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47680r0;
    }

    private void K() {
        this.f47687j0 = SpUtil.getInt(x.a(), "sp_thirdapp_open", 1) == 1;
        this.f47688k0 = true;
        L.d("AppInfoManager", "init supportApp = " + this.f47687j0);
    }

    private boolean N(AppInfo appInfo) {
        return appInfo == null || TextUtils.isEmpty(appInfo.getPackage_name());
    }

    private boolean O(List list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (N((AppInfo) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(n nVar) {
        if (nVar != null) {
            nVar.A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R(o oVar) {
        net.easyconn.carman.j.i().f(new C0212f(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S(n nVar) {
        net.easyconn.carman.j.i().f(new g(nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int T(AppInfo appInfo, AppInfo appInfo2) {
        return appInfo.getPosition() - appInfo2.getPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        List<m> list = f47681s0;
        synchronized (list) {
            for (m mVar : list) {
                if (mVar != null) {
                    try {
                        mVar.a();
                    } catch (Exception e7) {
                        L.e("AppInfoManager", "notifyBindSuccess error: " + e7);
                    }
                }
            }
            f47681s0.clear();
        }
    }

    private void V(int i7, String str) {
        net.easyconn.carman.j.p(new d(i7, str));
    }

    private void W(int i7, List list) {
        net.easyconn.carman.j.p(new c(i7, list));
    }

    private void X(int i7, String str) {
        net.easyconn.carman.j.p(new j(i7, str));
    }

    private void Y(int i7, List list) {
        net.easyconn.carman.j.p(new i(i7, list));
    }

    private void Z(int i7, int i8) {
        net.easyconn.carman.j.p(new k(i7, i8));
    }

    private boolean g0(int i7) {
        return this.f47682b.isEmpty() || i7 < 0 || i7 >= this.f47682b.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(List list) {
        Collections.sort(list, new Comparator() { // from class: g5.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.T((AppInfo) obj, (AppInfo) obj2);
            }
        });
    }

    private void u(m mVar) {
        if (mVar != null) {
            List list = f47681s0;
            synchronized (list) {
                try {
                    if (!list.contains(mVar)) {
                        list.add(mVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public AppInfo A(int i7) {
        return this.f47683f0.D(i7);
    }

    public AppInfo B(String str) {
        return this.f47683f0.E(str);
    }

    public b C() {
        return this.f47694q0;
    }

    public synchronized List E() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (AppInfo appInfo : this.f47684g0) {
            if (appInfo != null && appInfo.isVisible()) {
                arrayList.add(appInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int F(String str) {
        for (int i7 = 0; i7 < this.f47683f0.size(); i7++) {
            AppInfo appInfo = (AppInfo) this.f47683f0.get(i7);
            if (!TextUtils.isEmpty(appInfo.getPackage_name()) && appInfo.getPackage_name().equals(str)) {
                return i7;
            }
        }
        return this.f47682b.C(str);
    }

    public int G() {
        int iCeil;
        int i7;
        if (this.f47683f0.size() % 4 != 0) {
            iCeil = (int) Math.ceil((((double) this.f47683f0.size()) * 1.0d) / 4.0d);
            i7 = PageSetting.T_BEGIN;
        } else {
            if ((this.f47683f0.size() / 4) + PageSetting.T_BEGIN > 5) {
                return 5;
            }
            iCeil = this.f47683f0.size() / 4;
            i7 = PageSetting.T_BEGIN;
        }
        return iCeil + i7;
    }

    public boolean H() {
        return h0.k(x.a()).m().k0();
    }

    public void I(Context context, final n nVar) {
        if (!this.f47691n0) {
            context.bindService(new Intent(context, (Class<?>) EcAppInfoActionService.class), this.f47693p0, 1);
            u(new m() { // from class: g5.b
                @Override // g5.f.m
                public final void a() {
                    f.Q(nVar);
                }
            });
        } else if (nVar != null) {
            nVar.A();
        }
    }

    public void J(final o oVar) {
        if (this.f47691n0) {
            net.easyconn.carman.j.i().f(new C0212f(oVar));
        } else {
            u(new m() { // from class: g5.e
                @Override // g5.f.m
                public final void a() {
                    f.R(oVar);
                }
            });
        }
    }

    public void L(final n nVar) {
        if (this.f47691n0) {
            net.easyconn.carman.j.i().f(new g(nVar));
        } else {
            u(new m() { // from class: g5.c
                @Override // g5.f.m
                public final void a() {
                    f.S(nVar);
                }
            });
        }
    }

    public boolean M() {
        return this.f47685h0;
    }

    public boolean P() {
        L.d("AppInfoManager", "isSupportApp: " + m2.e.h().Q() + SearchAddress.SEPARATOR + this.f47687j0);
        if (Config.isSdk()) {
            return this.f47687j0 && m2.e.h().Q();
        }
        return this.f47687j0;
    }

    public void a0(int i7, List list, e eVar) {
        L.d("AppInfoManager", "onDeleteAction index = " + i7 + "  appInfos =" + list);
        if (list == null) {
            return;
        }
        this.f47682b.E(i7, list, eVar);
        this.f47683f0.M(i7, list, eVar);
        e0();
        g5.j.D().G(list);
        if (eVar != null) {
            eVar.a();
        }
        W(i7, list);
    }

    @Override // f5.c
    public synchronized void b(int i7, AppInfo appInfo, h hVar) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onInsertAction index = ");
            sb.append(i7);
            sb.append(" appInfo =");
            sb.append(appInfo == null ? BuildConfig.TRAVIS : appInfo.toString());
            L.d("AppInfoManager", sb.toString());
            if (!N(appInfo) && !g0(i7)) {
                this.f47682b.b(i7, appInfo, hVar);
                this.f47683f0.b(i7, appInfo, hVar);
                e0();
                g5.j.D().H(appInfo);
                if (hVar != null) {
                    hVar.a();
                }
                if (appInfo.getPackage_name() != null) {
                    X(appInfo.getPosition(), appInfo.getPackage_name());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b0(int i7, AppInfo appInfo, e eVar) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onDeleteAction index = ");
            sb.append(i7);
            sb.append(" appInfo =");
            sb.append(appInfo == null ? BuildConfig.TRAVIS : appInfo.toString());
            L.d("AppInfoManager", sb.toString());
            if (!N(appInfo) && !g0(i7)) {
                this.f47682b.F(i7, appInfo, eVar);
                this.f47683f0.N(i7, appInfo, eVar);
                e0();
                g5.j.D().F(appInfo);
                if (eVar != null) {
                    eVar.a();
                }
                V(appInfo.getPosition(), appInfo.getPackage_name());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void c0(int i7, List list, h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("onInsertAction index = ");
        sb.append(i7);
        sb.append("appInfo =");
        sb.append(list == null ? BuildConfig.TRAVIS : list.toString());
        L.d("AppInfoManager", sb.toString());
        if (O(list) || g0(i7)) {
            return;
        }
        this.f47682b.G(i7, list, hVar);
        this.f47683f0.O(i7, list, hVar);
        e0();
        g5.j.D().I(list);
        if (hVar != null) {
            hVar.a();
        }
        if (list != null) {
            Y(i7, list);
        }
    }

    public synchronized void d0(int i7, int i8, l lVar) {
        try {
            L.d("AppInfoManager", "onMoveAction begin = " + i7 + ", end = " + i8);
            if (!g0(i7) && !g0(i8) && i7 != i8) {
                this.f47682b.H(i7, i8, lVar);
                e0();
                if (lVar != null) {
                    lVar.a();
                }
                Z(i7, i8);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e0() {
        this.f47682b.L();
        this.f47683f0.P();
        k0(this.f47683f0);
    }

    public boolean f0() {
        return this.f47683f0.size() >= 51;
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 0;
    }

    public synchronized void h0(f5.b bVar) {
        if (bVar != null) {
            this.f47690m0.remove(bVar);
        }
    }

    public void j0() {
        g5.o oVar = this.f47692o0;
        if (oVar != null) {
            oVar.setNeedUpdate(true);
        }
    }

    public void l0() {
        Application applicationA = x.a();
        this.f47687j0 = SpUtil.getInt(applicationA, "sp_thirdapp_open", 1) == 1;
        AppInfo appInfoB = B(MirrorGoogleCard.PACKAGE_NAME);
        if (appInfoB == null || SpUtil.getBoolean(applicationA, "sp_auto_set_google_map_land", false)) {
            return;
        }
        boolean zIsForceLandscape = OverSeaHelper.isForceLandscape(applicationA);
        L.d("AppInfoManager", "set google map land: " + zIsForceLandscape);
        g5.i.a().c(appInfoB, zIsForceLandscape ? 2 : 1);
        SpUtil.put(applicationA, "sp_auto_set_google_map_land", Boolean.TRUE);
    }

    @Override // f5.d
    public synchronized void onPackageAdd(AppInfo appInfo) {
        if (appInfo == null) {
            return;
        }
        try {
            if (appInfo.getPackage_name() == null) {
                return;
            }
            if (1 == appInfo.getType() || !f0()) {
                this.f47684g0.J(appInfo);
            } else {
                v.e(R.string.no_availabe_empty_position);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // f5.d
    public synchronized void onPackageRemove(AppInfo appInfo) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onPackageRemove appInfo = ");
            sb.append(appInfo == null ? BuildConfig.TRAVIS : appInfo.toString());
            L.d("AppInfoManager", sb.toString());
            if (appInfo == null) {
                L.d("AppInfoManager", "onPackageRemove appInfo = null");
                return;
            }
            String package_name = appInfo.getPackage_name();
            if (package_name == null) {
                return;
            }
            int iC = this.f47682b.C(package_name);
            if (iC == -1) {
                this.f47684g0.K(appInfo);
            } else {
                b0(iC, appInfo, new p(this.f47684g0, appInfo));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(f5.b bVar) {
        if (bVar != null) {
            if (!this.f47690m0.contains(bVar)) {
                this.f47690m0.add(bVar);
            }
        }
    }

    public void v(boolean z6) {
        this.f47684g0.B();
    }

    public synchronized int x() {
        return this.f47683f0.size();
    }

    public synchronized List y() {
        return new ArrayList(this.f47683f0);
    }

    public List z() {
        return this.f47684g0.C();
    }

    public void w() {
    }

    public void i0(boolean z6, boolean z7) {
    }
}
