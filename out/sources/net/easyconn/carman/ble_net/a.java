package net.easyconn.carman.ble_net;

import android.content.IntentFilter;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.zi.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.bridge.BleBridge;
import net.easyconn.carman.bridge.BleRespBridge;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.j;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.sdk_communication.s;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WifiHotspotUtils;
import net.easyconn.carman.utils.WifiUtls;
import p1.c;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static a f53912m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f53914b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f53919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f53920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f53921i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WifiStatusChangeReceiver f53924l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f53915c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53916d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53917e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f53918f = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f53922j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53923k = 0;

    class b implements WifiStatusChangeReceiver.a {

        /* JADX INFO: renamed from: net.easyconn.carman.ble_net.a$b$a, reason: collision with other inner class name */
        class RunnableC0274a implements Runnable {
            RunnableC0274a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l2.j(x.a()).C();
                y2.q(x.a()).D(new c(a.this));
            }
        }

        /* JADX INFO: renamed from: net.easyconn.carman.ble_net.a$b$b, reason: collision with other inner class name */
        class RunnableC0275b implements Runnable {
            RunnableC0275b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l2.j(x.a()).C();
                y2.q(x.a()).D(new c(a.this));
            }
        }

        b() {
        }

        @Override // net.easyconn.carman.ble_net.WifiStatusChangeReceiver.a
        public void a(boolean z6) {
            L.e("BleNetHelper", "onStatusChange（） isOpen " + z6);
            if (WifiHotspotUtils.needOpenWifi()) {
                if (!z6) {
                    WifiHotspotUtils.clearApInfo();
                    return;
                }
                if ((a.this.f53913a == 1 && BleBridge.getImpl().isAutoConnectByBle() && a.this.f53916d) || (a.this.t() && BleBridge.getImpl().isAutoConnectByBle())) {
                    BleBridge.getImpl().hideDialog();
                    j.q(new RunnableC0274a(), 3000L);
                    return;
                }
                return;
            }
            if (z6) {
                WifiHotspotUtils.clearApInfo();
                return;
            }
            if ((a.this.f53913a == 1 && BleBridge.getImpl().isAutoConnectByBle() && a.this.f53916d) || (a.this.t() && BleBridge.getImpl().isAutoConnectByBle())) {
                BleBridge.getImpl().hideDialog();
                j.q(new RunnableC0275b(), 3000L);
            }
        }
    }

    private a() {
        this.f53914b = false;
        this.f53919g = false;
        String string = SpUtil.getString(x.a(), SPConstant.SP_BLE_NET_BUILD_AP_INFO, "");
        if (TextUtils.isEmpty(string)) {
            L.e("BleNetHelper", "preApInfo is null");
        } else {
            this.f53919g = true;
            this.f53914b = true;
            Map map = GsonUtils.parseMap(string);
            this.f53920h = (String) map.get("ssid");
            this.f53921i = (String) map.get("pwd");
        }
        int i7 = SpUtil.getInt(x.a(), SPConstant.SP_BLE_PHONE_AP_FREQUENCY, 0);
        boolean z6 = SpUtil.getBoolean(x.a(), SPConstant.SP_BLE_SUPPORT_IP, false);
        L.d("BleNetHelper", "phoneApFrequency = " + i7 + "  supportIP = " + z6);
        WifiHotspotUtils.setPhoneApFrequency(i7);
        WifiHotspotUtils.setSupportIP(z6);
    }

    private void A() {
        synchronized (this.f53922j) {
            try {
                Iterator it = this.f53922j.iterator();
                while (it.hasNext()) {
                    q.a(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a n() {
        if (f53912m == null) {
            synchronized (a.class) {
                try {
                    if (f53912m == null) {
                        f53912m = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53912m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (!WifiHotspotUtils.validSsid()) {
            WifiHotspotUtils.createHotspot(new C0273a());
            return;
        }
        L.d("BleNetHelper", "WifiHotspotUtils.validSsid() == " + WifiHotspotUtils.validSsid() + "   WifiConfiguration  ： " + WifiHotspotUtils.getWifiConfiguration() + "   HotspotReservation ：" + WifiHotspotUtils.getHotspotReservation());
        y(true);
        H(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        WifiHotspotUtils.checkConnectionInfo(new Runnable() { // from class: p1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f59831b.u();
            }
        });
    }

    private void x() {
        synchronized (this.f53922j) {
            try {
                Iterator it = this.f53922j.iterator();
                while (it.hasNext()) {
                    q.a(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(boolean z6) {
        synchronized (this.f53922j) {
            try {
                Iterator it = this.f53922j.iterator();
                while (it.hasNext()) {
                    q.a(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(int i7) {
        synchronized (this.f53922j) {
            try {
                Iterator it = this.f53922j.iterator();
                while (it.hasNext()) {
                    q.a(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void B() {
        L();
    }

    public void C() {
        this.f53916d = true;
    }

    public void D() {
        L.d("BleNetHelper", "onDeviceDisconnected: ");
        this.f53916d = false;
        this.f53915c = false;
    }

    public void E() {
        L.d("BleNetHelper", "registerWifiReceiver()");
        if (this.f53924l == null) {
            this.f53924l = new WifiStatusChangeReceiver(new b());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            x.a().registerReceiver(this.f53924l, intentFilter);
        }
    }

    public void F(String str, String str2) {
        if (!this.f53919g) {
            L.w("BleNetHelper", "savePreApInfo not need save");
            return;
        }
        if (str != null) {
            str = str.trim();
        }
        if (str2 != null) {
            str2 = str2.trim();
        }
        if (!TextUtils.isEmpty(WifiHotspotUtils.getWifiHotspotSsid())) {
            str = WifiHotspotUtils.getWifiHotspotSsid();
        }
        if (!TextUtils.isEmpty(WifiHotspotUtils.getWifiHotspotPwd())) {
            str2 = WifiHotspotUtils.getWifiHotspotPwd();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            L.ps("BleNetHelper", "error empty ssid or pwd ");
            return;
        }
        HashMap map = new HashMap();
        map.put("ssid", str);
        map.put("pwd", str2);
        L.d("BleNetHelper", "savePreApInfo map = " + GsonUtils.toJson(map));
        SpUtil.put(x.a(), SPConstant.SP_BLE_NET_BUILD_AP_INFO, GsonUtils.toJson(map));
        this.f53920h = str;
        this.f53921i = str2;
    }

    public void G() {
        L.d("BleNetHelper", "sendBuildNetRequest()");
        if (!BuildConfigBridge.getImpl().isMotoOrEasyRide() && !BleBridge.getImpl().isAutoSendBuildNetByBle()) {
            L.e("BleNetHelper", "sdk skip send request when not scan");
        } else if (h0.k(x.a()).m().n()) {
            L.e("BleNetHelper", "skip send request when pxc is connecting");
        } else {
            BleRespBridge.getImpl().sendBuildNetRequest();
        }
    }

    public void H(boolean z6) {
        if (z6) {
            BleBridge.getImpl().startWaitApConnectTimer();
        }
        String wifiHotspotSsid = WifiHotspotUtils.getWifiHotspotSsid();
        String wifiHotspotPwd = WifiHotspotUtils.getWifiHotspotPwd();
        String auth = WifiHotspotUtils.getAuth();
        String wifiHotspotIp = WifiHotspotUtils.getWifiHotspotIp();
        L.d("BleNetHelper", String.format("sendHotspot2Car ssid:%s、pwd:%s、auth:%s、mac:%s、ip:%s", wifiHotspotSsid, wifiHotspotPwd, auth, "", wifiHotspotIp));
        if (TextUtils.isEmpty(wifiHotspotIp)) {
            BleRespBridge.getImpl().sendHotspot2Car(wifiHotspotSsid, wifiHotspotPwd, auth, "");
        } else {
            BleRespBridge.getImpl().sendHotspot2Car(wifiHotspotSsid, wifiHotspotPwd, auth, "", wifiHotspotIp);
        }
    }

    public void I(boolean z6) {
        this.f53914b = z6;
    }

    public void J(boolean z6) {
        this.f53919g = z6;
    }

    public void K() {
    }

    public void L() {
        if (this.f53924l != null) {
            x.a().unregisterReceiver(this.f53924l);
            this.f53924l = null;
        }
    }

    public void g() {
        K();
    }

    public void h() {
        G();
    }

    public void i(String str) {
        this.f53913a = 2;
        if (!WifiUtls.isWifiTurnedOn(x.a())) {
            BleBridge.getImpl().showOpenWifiDialog();
        } else {
            q.a(GsonUtils.fromJson(str, q1.a.class));
            K();
            throw null;
        }
    }

    public void j() {
        K();
        s.D().I();
    }

    public void k() {
        if (!BuildConfigBridge.getImpl().isMotoOrEasyRide() && !BleBridge.getImpl().isAutoConnectByBle()) {
            L.d("BleNetHelper", "skip auto connect when is not ble connect!");
            return;
        }
        this.f53913a = 1;
        this.f53915c = true;
        BleBridge.getImpl().setNeedScanWhenDisconnectEC(false);
        K();
        WifiHotspotUtils.initCreateApType();
        if (WifiHotspotUtils.needOpenWifi() && !WifiUtls.isWifiTurnedOn(x.a())) {
            L.e("BleNetHelper", "isWifiTurnedOff");
            A();
            BleBridge.getImpl().showOpenWifiDialog();
        } else {
            if (WifiHotspotUtils.needOpenWifi() || !WifiUtls.isWifiTurnedOn(x.a())) {
                WifiHotspotUtils.initCreateApInfo(new Runnable() { // from class: p1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59830b.v();
                    }
                });
                return;
            }
            L.e("BleNetHelper", "isWifiTurnedOn");
            x();
            BleBridge.getImpl().showCloseWifiDialog();
        }
    }

    public void l() {
        this.f53920h = null;
        this.f53921i = null;
        SpUtil.remove(x.a(), SPConstant.SP_BLE_NET_BUILD_AP_INFO);
        this.f53919g = false;
        this.f53914b = false;
    }

    public void m(boolean z6) {
        L.d("BleNetHelper", "commandClientInfo: supportBuildNet = " + z6);
        if (!z6 || h0.k(x.a()).m().n()) {
            return;
        }
        BleRespBridge.getImpl().sendBuildNetRequest();
    }

    public String o() {
        L.d("BleNetHelper", "getPreApPwd return " + this.f53921i);
        return this.f53921i;
    }

    public String p() {
        L.d("BleNetHelper", "getPreApSsid return " + this.f53920h);
        return this.f53920h;
    }

    public boolean q() {
        L.d("BleNetHelper", "isBleNet = " + this.f53914b);
        return this.f53914b;
    }

    public boolean r() {
        return this.f53915c;
    }

    public boolean s() {
        return this.f53918f;
    }

    public boolean t() {
        return this.f53919g;
    }

    public void w(String str) {
        q.a(GsonUtils.fromJson(str, q1.b.class));
        L.ps("BleNetHelper", "commandNotifyCarNetInfo()");
        L.e("BleNetHelper", "arNetInfo == null");
    }

    /* JADX INFO: renamed from: net.easyconn.carman.ble_net.a$a, reason: collision with other inner class name */
    class C0273a implements WifiHotspotUtils.StatusCallback {
        C0273a() {
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void createFailed() {
            a.this.y(false);
            BleBridge.getImpl().stopWaitApConnectTimer();
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void createSuccess() {
            a.this.y(true);
            a.this.H(true);
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void onlyCallBackSuccess() {
            a.this.y(true);
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void createFailed(int i7) {
            a.this.z(i7);
            BleBridge.getImpl().stopWaitApConnectTimer();
        }
    }
}
