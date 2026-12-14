package net.easyconn.carman.view;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Message;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.adapter.WifiDirectDeviceAdapter;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.b3;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.fragment.HWQrFragment;
import net.easyconn.carman.mirror.k3;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationUtils;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.WeakReferenceHandler;
import net.easyconn.carman.utils.WifiUtls;

/* JADX INFO: loaded from: classes8.dex */
public class WLanConnectView extends RecyclerView implements WifiDirectDeviceAdapter.h, net.easyconn.carman.mirror.d.InterfaceC0289d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private y2 f58175f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final List f58176g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private WifiDirectDeviceAdapter f58177h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Activity f58178i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f58179j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private b f58180k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private LinearLayoutManager f58181l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final BroadcastReceiver f58182m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Runnable f58183n0;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"android.net.wifi.WIFI_STATE_CHANGED".equalsIgnoreCase(intent.getAction())) {
                return;
            }
            WLanConnectView.this.z(false);
        }
    }

    private static class b extends WeakReferenceHandler {
        b(WLanConnectView wLanConnectView) {
            super(wLanConnectView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WLanConnectView wLanConnectView = (WLanConnectView) this.mWeakReferenceInstance.get();
            if (wLanConnectView == null) {
                return;
            }
            wLanConnectView.f58179j0 = false;
            boolean zIsEmpty = wLanConnectView.f58176g0.isEmpty();
            L.d("WLanConnectView", "handleMessage() isEmpty: " + zIsEmpty);
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (!wLanConnectView.G()) {
                wLanConnectView.f58177h0.k(applicationA.getString(R.string.scan_error_hint_wifi_disable));
                return;
            }
            if (WifiUtls.isWifiApOpen(net.easyconn.carman.common.base.x.a())) {
                wLanConnectView.f58177h0.k(applicationA.getString(R.string.scan_error_hint_ap));
                return;
            }
            if (!zIsEmpty) {
                wLanConnectView.f58177h0.l(false);
                return;
            }
            if (wLanConnectView.f58175f0.p()) {
                wLanConnectView.f58177h0.k(GeneralUtil.getFormatString(applicationA.getString(R.string.scan_error_hint_time_out)));
            } else if (!LocationUtils.hasLocationPermission(applicationA)) {
                wLanConnectView.f58177h0.k(applicationA.getString(R.string.scan_error_hint_location));
            } else if (LocationUtils.isLocationEnabled(applicationA)) {
                L.e("WLanConnectView", "discoverPeers failed, unknow error");
            } else {
                wLanConnectView.f58177h0.k(applicationA.getString(R.string.scan_error_hint_gps));
            }
        }
    }

    public WLanConnectView(Context context) {
        this(context, null);
    }

    private void A(Context context, net.easyconn.carman.common.base.n2 n2Var) {
        net.easyconn.carman.common.base.u2.x(context).r(context, n2Var.d(), true);
    }

    private void B() {
        this.f58175f0.z(new y2.g() { // from class: net.easyconn.carman.view.s2
            @Override // net.easyconn.carman.common.base.y2.g
            public final void a() {
                this.f58379a.L();
            }
        });
    }

    private void C() {
        a3.f54191e = true;
        this.f58178i0 = (Activity) getContext();
        this.f58175f0 = y2.q(getContext());
        this.f58180k0 = new b(this);
    }

    private void D() {
        if (this.f58178i0 != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            this.f58178i0.registerReceiver(this.f58182m0, intentFilter);
        }
    }

    private void E() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f58181l0 = linearLayoutManager;
        setLayoutManager(linearLayoutManager);
        WifiDirectDeviceAdapter wifiDirectDeviceAdapter = new WifiDirectDeviceAdapter(this.f58176g0);
        this.f58177h0 = wifiDirectDeviceAdapter;
        wifiDirectDeviceAdapter.p(this);
        setAdapter(this.f58177h0);
    }

    private boolean F(List list) {
        if (list.size() != this.f58176g0.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!this.f58176g0.contains((net.easyconn.carman.common.base.n2) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G() {
        WifiManager wifiManager;
        Context context = getContext();
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Context context) {
        this.f58177h0.k(context.getString(R.string.scan_error_hint_wifi_disable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        this.f58177h0.k(getContext().getString(R.string.scan_error_hint_ap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Context context) {
        this.f58177h0.k(context.getString(R.string.scan_error_hint_5g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(boolean z6, Context context) {
        if (z6) {
            this.f58177h0.j(context.getString(R.string.scan_error_hint_no_device));
        } else {
            this.f58177h0.j("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        if (!G()) {
            this.f58177h0.k(getContext().getString(R.string.scan_error_hint_wifi_disable));
            return;
        }
        List listO = this.f58175f0.o();
        if (F(listO)) {
            L.d("WLanConnectView", "skip refresh when List is same!");
            return;
        }
        int size = this.f58176g0.size();
        this.f58176g0.clear();
        this.f58176g0.addAll(listO);
        U(this.f58176g0);
        if (this.f58177h0 != null) {
            int size2 = this.f58176g0.size();
            if (size == size2) {
                this.f58177h0.notifyItemRangeChanged(3, size2, "change_device");
            } else if (size < size2) {
                this.f58177h0.notifyItemRangeInserted(size + 3, size2 - size);
                this.f58177h0.notifyItemRangeChanged(3, size2, "change_device");
            } else {
                this.f58177h0.notifyItemRangeRemoved(size2 + 3, size - size2);
                this.f58177h0.notifyItemRangeChanged(3, size2, "change_device");
            }
        }
        final Application applicationA = net.easyconn.carman.common.base.x.a();
        final boolean zIsEmpty = this.f58176g0.isEmpty();
        L.d("WLanConnectView", "onWifiDirectDeviceChange() mDeviceList: " + this.f58176g0.size());
        postDelayed(new Runnable() { // from class: net.easyconn.carman.view.k2
            @Override // java.lang.Runnable
            public final void run() {
                this.f58332b.K(zIsEmpty, applicationA);
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(boolean z6) {
        if (z6) {
            V();
        } else {
            L.w("WLanConnectView", "checkScan() permission not granted");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        ArrayList arrayList = new ArrayList();
        net.easyconn.carman.permission.e eVarD = net.easyconn.carman.permission.f.d(getContext(), 13);
        net.easyconn.carman.permission.e.a aVarF = eVarD.f();
        net.easyconn.carman.permission.e.a aVar = net.easyconn.carman.permission.e.a.STATE_GRANT;
        if (aVarF != aVar) {
            arrayList.add(eVarD);
            L.d("WLanConnectView", "checkScan() permissionFront");
        }
        net.easyconn.carman.permission.e eVarD2 = net.easyconn.carman.permission.f.d(getContext(), 12);
        if (eVarD2.f() != aVar) {
            arrayList.add(eVarD2);
            L.d("WLanConnectView", "checkScan() permissionBluetooth");
        }
        PermissionCheck.checkEasyConnPermissions(arrayList, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.view.u2
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                this.f58386b.M(z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(net.easyconn.carman.common.base.n2 n2Var) {
        A(this.f58178i0, n2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        if (this.f58176g0.isEmpty()) {
            return;
        }
        this.f58177h0.j("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(boolean z6) {
        Fragment fragmentG0 = ((BaseActivity) this.f58178i0).g0();
        if (!z6 || (fragmentG0 instanceof HWQrFragment)) {
            L.w("WLanConnectView", "checkScan() permission not granted");
        } else {
            L.d("WLanConnectView", "checkScan() permission granted");
            ((BaseActivity) this.f58178i0).R(new HWQrFragment(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R(WifiManager wifiManager) {
        if (wifiManager.setWifiEnabled(true)) {
            return;
        }
        L.d("WLanConnectView", "cannot open wifi");
        net.easyconn.carman.common.base.mirror.v.e(R.string.cannot_open_wifi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int S(net.easyconn.carman.common.base.n2 n2Var, net.easyconn.carman.common.base.n2 n2Var2) {
        return Collator.getInstance().compare(n2Var.b(), n2Var2.b());
    }

    private void T() {
        final WifiManager wifiManager;
        Context context = getContext();
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.view.t2
            @Override // java.lang.Runnable
            public final void run() {
                WLanConnectView.R(wifiManager);
            }
        });
    }

    private void U(List list) {
        list.sort(new Comparator() { // from class: net.easyconn.carman.view.l2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WLanConnectView.S((net.easyconn.carman.common.base.n2) obj, (net.easyconn.carman.common.base.n2) obj2);
            }
        });
    }

    private void V() {
        if (G()) {
            L.d("WLanConnectView", "startScan()");
            if (this.f58179j0) {
                return;
            }
            y2 y2Var = this.f58175f0;
            if (y2Var != null) {
                y2Var.B(true);
                this.f58179j0 = true;
                this.f58177h0.l(true);
                L.d("WLanConnectView", "startScan() isEmpty: " + this.f58175f0.o().isEmpty());
            }
            b bVar = this.f58180k0;
            if (bVar != null) {
                bVar.removeCallbacksAndMessages(null);
                this.f58180k0.sendEmptyMessageDelayed(0, WorkRequest.MIN_BACKOFF_MILLIS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(boolean z6) {
        final Application applicationA = net.easyconn.carman.common.base.x.a();
        if (!G()) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.view.o2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58350b.H(applicationA);
                }
            }, 500L);
            if (z6) {
                T();
                return;
            }
            return;
        }
        if (WifiUtls.isWifiApOpen(getContext())) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.view.p2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58356b.I();
                }
            }, 500L);
            return;
        }
        if (!b3.b()) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.view.q2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58371b.J(applicationA);
                }
            }, 500L);
        } else {
            if (getContext() == null) {
                return;
            }
            net.easyconn.carman.j.i().n(this.f58183n0);
            net.easyconn.carman.j.i().g(this.f58183n0, 100);
        }
    }

    @Override // net.easyconn.carman.adapter.WifiDirectDeviceAdapter.h
    public void a() {
        if (this.f58178i0 instanceof BaseActivity) {
            if (!G()) {
                this.f58177h0.k(getContext().getString(R.string.scan_error_hint_wifi_disable));
                T();
                return;
            }
            ArrayList arrayList = new ArrayList();
            net.easyconn.carman.permission.e eVarD = net.easyconn.carman.permission.f.d(getContext(), 13);
            net.easyconn.carman.permission.e.a aVarF = eVarD.f();
            net.easyconn.carman.permission.e.a aVar = net.easyconn.carman.permission.e.a.STATE_GRANT;
            if (aVarF != aVar) {
                arrayList.add(eVarD);
                L.d("WLanConnectView", "checkScan() permissionFront");
            }
            net.easyconn.carman.permission.e eVarD2 = net.easyconn.carman.permission.f.d(getContext(), 12);
            if (eVarD2.f() != aVar) {
                arrayList.add(eVarD2);
                L.d("WLanConnectView", "checkScan() permissionBluetooth");
            }
            net.easyconn.carman.permission.e eVarD3 = net.easyconn.carman.permission.f.d(getContext(), 9);
            if (eVarD3.f() != aVar) {
                arrayList.add(eVarD3);
                L.d("WLanConnectView", "checkScan() permissionCamera");
            }
            PermissionCheck.checkEasyConnPermissions(arrayList, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.view.j2
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f58328b.Q(z6);
                }
            });
        }
    }

    @Override // net.easyconn.carman.adapter.WifiDirectDeviceAdapter.h
    public void e() {
        net.easyconn.carman.common.base.mirror.h.f().a(new k3());
    }

    @Override // net.easyconn.carman.adapter.WifiDirectDeviceAdapter.h
    public void f() {
        z(true);
    }

    @Override // net.easyconn.carman.mirror.d.InterfaceC0289d
    public void h() {
        z(true);
        this.f58176g0.clear();
        this.f58176g0.addAll(this.f58175f0.o());
        setAdapter(this.f58177h0);
        postDelayed(new Runnable() { // from class: net.easyconn.carman.view.r2
            @Override // java.lang.Runnable
            public final void run() {
                this.f58376b.P();
            }
        }, 50L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f58175f0.z(null);
        Activity activity = this.f58178i0;
        if (activity != null) {
            try {
                activity.unregisterReceiver(this.f58182m0);
            } catch (Exception e7) {
                L.e("WLanConnectView", e7);
            }
        }
    }

    @Override // net.easyconn.carman.adapter.WifiDirectDeviceAdapter.h
    public void onItemClick(int i7) {
        if (i7 < 0 || i7 >= this.f58176g0.size()) {
            L.e("WLanConnectView", "IndexOutOfBoundsException:" + i7);
            return;
        }
        Activity activity = this.f58178i0;
        if (activity == null) {
            return;
        }
        try {
            net.easyconn.carman.common.base.u2 u2VarX = net.easyconn.carman.common.base.u2.x(activity);
            if (u2VarX.A()) {
                L.d("WLanConnectView", "current is doing connecting");
                u2VarX.I(this.f58178i0);
                return;
            }
            final net.easyconn.carman.common.base.n2 n2Var = (net.easyconn.carman.common.base.n2) this.f58176g0.get(i7);
            if (n2Var.d().status == 0) {
                net.easyconn.carman.common.base.mirror.v.e(R.string.toast_wifi_direct_connected);
                return;
            }
            if (!a3.f54188b) {
                A(this.f58178i0, n2Var);
                return;
            }
            L.d("WLanConnectView", a3.f54190d + " is connected, try disconnect it");
            a3.e(getContext());
            postDelayed(new Runnable() { // from class: net.easyconn.carman.view.n2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58346b.O(n2Var);
                }
            }, 100L);
        } catch (Exception e7) {
            L.e("WLanConnectView", e7);
        }
    }

    public WLanConnectView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WLanConnectView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f58176g0 = new ArrayList();
        this.f58182m0 = new a();
        this.f58183n0 = new Runnable() { // from class: net.easyconn.carman.view.m2
            @Override // java.lang.Runnable
            public final void run() {
                this.f58342b.N();
            }
        };
        C();
        B();
        E();
        D();
    }
}
