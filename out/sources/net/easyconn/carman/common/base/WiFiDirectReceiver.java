package net.easyconn.carman.common.base;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pDeviceList;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import android.text.TextUtils;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import net.easyconn.carman.bridge.BleBridge;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WifiHotspotUtils;

/* JADX INFO: loaded from: classes7.dex */
public class WiFiDirectReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f54174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f54175d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WifiP2pManager f54176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r2 f54177b;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f54178b = 10;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ WifiP2pGroup f54179f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ WifiP2pInfo f54180g0;

        a(WifiP2pGroup wifiP2pGroup, WifiP2pInfo wifiP2pInfo) {
            this.f54179f0 = wifiP2pGroup;
            this.f54180g0 = wifiP2pInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i7 = this.f54178b;
            this.f54178b = i7 - 1;
            if (i7 > 0) {
                WifiP2pGroup wifiP2pGroup = this.f54179f0;
                if (WiFiDirectReceiver.e(this.f54180g0.groupOwnerAddress, wifiP2pGroup == null ? null : wifiP2pGroup.getInterface())) {
                    return;
                }
                net.easyconn.carman.j.i().g(this, 1000);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f54181b = 10;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ String f54182f0;

        b(String str) {
            this.f54182f0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i7 = this.f54181b;
            this.f54181b = i7 - 1;
            if (i7 < 0) {
                return;
            }
            String strA = new net.easyconn.carman.sdk_communication.s0().a(this.f54182f0);
            if (TextUtils.isEmpty(strA)) {
                net.easyconn.carman.j.i().g(this, 200);
                return;
            }
            try {
                L.i("WifiDirectReceiver", "execRarp:" + strA);
                InetAddress byName = InetAddress.getByName(strA);
                L.i("WifiDirectReceiver", "inetAddress:" + byName);
                if (WiFiDirectReceiver.e(byName, this.f54182f0)) {
                    return;
                }
                net.easyconn.carman.j.i().g(this, 1000);
            } catch (UnknownHostException e7) {
                L.e("WifiDirectReceiver", e7);
            }
        }
    }

    public WiFiDirectReceiver(Context context, r2 r2Var) {
        this.f54177b = r2Var;
        this.f54176a = (WifiP2pManager) context.getSystemService("wifip2p");
    }

    static void b(WifiP2pInfo wifiP2pInfo, WifiP2pGroup wifiP2pGroup) {
        if (BuildConfigBridge.getImpl().isLHU()) {
            return;
        }
        if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
            L.d("WifiDirectReceiver", "pxc is connecting");
            return;
        }
        if (wifiP2pInfo == null) {
            L.w("WifiDirectReceiver", "info is null");
            return;
        }
        if (wifiP2pInfo.groupOwnerAddress == null) {
            L.w("WifiDirectReceiver", "info.groupOwnerAddress is null");
            return;
        }
        net.easyconn.carman.sdk_communication.s.D().z();
        if (x.a().getPackageName().equals("net.easyconn.carman.qr")) {
            L.w("WifiDirectReceiver", "return wait MDNSClient Service Resolved");
            return;
        }
        if (!wifiP2pInfo.isGroupOwner) {
            L.d("WifiDirectReceiver", "I'm the member Group owner is:" + wifiP2pInfo.groupOwnerAddress.getHostAddress());
            net.easyconn.carman.j.i().g(new a(wifiP2pGroup, wifiP2pInfo), 400);
            return;
        }
        L.d("WifiDirectReceiver", "I'm the host " + wifiP2pInfo.groupOwnerAddress.getHostAddress());
        if (wifiP2pGroup != null) {
            h(wifiP2pGroup.getInterface());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:16:0x007a  */
    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x004c, please report this as an issue */
    static void d(WifiP2pGroup wifiP2pGroup, boolean z6) {
        WifiP2pDevice owner;
        Application applicationA;
        g2 g2VarV;
        L.cd("WifiDirectReceiver", "saveConnectInfo() wifiP2pGroup\n " + wifiP2pGroup + "\n\n showLoading:" + z6);
        if (wifiP2pGroup != null) {
            if (wifiP2pGroup.isGroupOwner()) {
                Iterator<WifiP2pDevice> it = wifiP2pGroup.getClientList().iterator();
                if (it.hasNext()) {
                    owner = it.next();
                }
            } else {
                owner = wifiP2pGroup.getOwner();
            }
            applicationA = x.a();
            if (owner != null) {
                l2.j(applicationA).l();
                y2.q(applicationA).w(owner);
                L.i("WifiDirectReceiver", "connected device:" + owner.deviceName);
                a3.f54190d = owner.deviceName;
                ClientVerify.mConnectedAddress = owner.deviceAddress;
                if (z6) {
                    if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
                        L.d("WifiDirectReceiver", "pxc is connecting, not show dialog");
                    } else {
                        u2.x(applicationA).J(owner.deviceAddress);
                    }
                }
                g2VarV = u2.x(applicationA).v();
                if (g2VarV != null) {
                    g2VarV.i(true);
                }
            } else {
                L.w("WifiDirectReceiver", "connectedDevice is null");
            }
            SpUtil.put(applicationA, "WIFI_DIRECT_CONNECT_USE", Boolean.TRUE);
        }
        L.w("WifiDirectReceiver", "wifiP2pGroup is null");
        owner = null;
        applicationA = x.a();
        if (owner != null) {
            l2.j(applicationA).l();
            y2.q(applicationA).w(owner);
            L.i("WifiDirectReceiver", "connected device:" + owner.deviceName);
            a3.f54190d = owner.deviceName;
            ClientVerify.mConnectedAddress = owner.deviceAddress;
            if (z6) {
                if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
                    L.d("WifiDirectReceiver", "pxc is connecting, not show dialog");
                } else {
                    u2.x(applicationA).J(owner.deviceAddress);
                }
            }
            g2VarV = u2.x(applicationA).v();
            if (g2VarV != null) {
                g2VarV.i(true);
            }
        } else {
            L.w("WifiDirectReceiver", "connectedDevice is null");
        }
        SpUtil.put(applicationA, "WIFI_DIRECT_CONNECT_USE", Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(InetAddress inetAddress, String str) {
        return net.easyconn.carman.sdk_communication.s.D().x(inetAddress, 10930, str);
    }

    public static void g(WifiP2pGroup wifiP2pGroup) {
        if (wifiP2pGroup == null) {
            f54174c = 0;
            f54175d = null;
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                f54174c = wifiP2pGroup.getFrequency();
            }
            f54175d = Boolean.valueOf(wifiP2pGroup.isGroupOwner());
        }
    }

    private static void h(String str) {
        L.i("WifiDirectReceiver", "intf:" + str);
        net.easyconn.carman.j.i().g(new b(str), 1000);
    }

    public void c(String str) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.p2p.STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.p2p.PEERS_CHANGED");
        intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.p2p.THIS_DEVICE_CHANGED");
        intentFilter.addAction("android.net.wifi.p2p.DISCOVERY_STATE_CHANGE");
        intentFilter.addAction("android.net.conn.TETHER_STATE_CHANGED");
        x.a().registerReceiver(this, intentFilter);
        L.d("WifiDirectReceiver", "register from: " + str);
    }

    public void f(String str) {
        x.a().unregisterReceiver(this);
        L.d("WifiDirectReceiver", "unregister from: " + str);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        WifiP2pDeviceList wifiP2pDeviceList;
        r2 r2Var;
        String passphrase;
        r2 r2Var2;
        String action = intent.getAction();
        if ("android.net.wifi.p2p.STATE_CHANGED".equals(action)) {
            if (intent.getIntExtra("wifi_p2p_state", 1) == 2) {
                L.cd("WifiDirectReceiver", "WiFi Direct enabled");
                if (u2.x(context).A()) {
                    L.d("WifiDirectReceiver", "wifi direct is connecting");
                } else if (!a3.f54187a) {
                    L.d("WifiDirectReceiver", "wifi direct state change clear DeviceList!");
                    y2.q(context).j();
                    net.easyconn.carman.sdk_communication.s.D().v();
                }
                a3.f54187a = true;
                if (net.easyconn.carman.sdk_communication.b0.d1() && b3.b() && (r2Var2 = this.f54177b) != null) {
                    r2Var2.u();
                }
            } else {
                L.cd("WifiDirectReceiver", "WiFi Direct not enabled");
                a3.f54187a = false;
                r2 r2Var3 = this.f54177b;
                if (r2Var3 != null) {
                    r2Var3.w();
                }
                u2.x(context).F();
            }
            a3.f54189c = true;
            return;
        }
        if (!"android.net.wifi.p2p.CONNECTION_STATE_CHANGE".equals(action)) {
            if ("android.net.wifi.p2p.THIS_DEVICE_CHANGED".equals(action)) {
                L.d("WifiDirectReceiver", "this device changed " + ((WifiP2pDevice) intent.getParcelableExtra("wifiP2pDevice")));
                return;
            }
            if ("android.net.wifi.p2p.PEERS_CHANGED".equals(action)) {
                if (a3.f54189c || (wifiP2pDeviceList = (WifiP2pDeviceList) intent.getParcelableExtra("wifiP2pDeviceList")) == null) {
                    return;
                }
                y2.q(context).t(wifiP2pDeviceList.getDeviceList());
                return;
            }
            if ("android.net.wifi.p2p.DISCOVERY_STATE_CHANGE".equals(action)) {
                boolean z6 = intent.getIntExtra("discoveryState", 1) == 1;
                a3.f54189c = z6;
                if (z6) {
                    L.i("WifiDirectReceiver", "discovery state is stopped");
                    return;
                } else {
                    L.i("WifiDirectReceiver", "discovery state is started");
                    return;
                }
            }
            if ("android.net.conn.TETHER_STATE_CHANGED".equals(action)) {
                intent.getStringArrayListExtra("availableArray");
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tetherArray");
                if (stringArrayListExtra != null) {
                    L.d("WifiDirectReceiver", "active: " + Arrays.toString(stringArrayListExtra.toArray()));
                    if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
                        return;
                    }
                    net.easyconn.carman.sdk_communication.s.D().z();
                    return;
                }
                return;
            }
            return;
        }
        L.d("WifiDirectReceiver", "Connection state changed");
        if (this.f54176a == null) {
            return;
        }
        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
        String networkName = "";
        if (networkInfo == null || !networkInfo.isConnected()) {
            L.cd("WifiDirectReceiver", "Disconnected");
            a3.f54188b = false;
            a3.f54190d = "";
            ClientVerify.mConnectedAddress = null;
            g2 g2VarV = u2.x(context).v();
            if (g2VarV != null) {
                g2VarV.i(false);
            }
            if (net.easyconn.carman.sdk_communication.b0.d1() && b3.b() && (r2Var = this.f54177b) != null) {
                r2Var.r();
            }
            net.easyconn.carman.sdk_communication.s.D().z();
            g(null);
            return;
        }
        L.cd("WifiDirectReceiver", "Connected");
        WifiP2pGroup wifiP2pGroup = (WifiP2pGroup) intent.getParcelableExtra("p2pGroupInfo");
        WifiP2pInfo wifiP2pInfo = (WifiP2pInfo) intent.getParcelableExtra("wifiP2pInfo");
        boolean zE = q1.c().e();
        boolean z7 = net.easyconn.carman.ble_net.a.n().r() && net.easyconn.carman.ble_net.a.n().s();
        L.cd("WifiDirectReceiver", "wifiP2pGroup = " + GsonUtils.toJson(wifiP2pGroup));
        L.d("WifiDirectReceiver", "isBleNetPhoneAP = " + net.easyconn.carman.ble_net.a.n().r() + "  isIsScanBle:" + net.easyconn.carman.ble_net.a.n().s() + "  isSdpAp:" + zE);
        if (!zE && !z7) {
            if (wifiP2pGroup != null) {
                if (wifiP2pGroup.isGroupOwner()) {
                    a3.f54188b = !wifiP2pGroup.getClientList().isEmpty();
                } else {
                    a3.f54188b = true;
                }
            }
            f2.b.e().P("connectToDevice_WifiP2pDevice_connect", Long.valueOf(System.currentTimeMillis()));
            net.easyconn.carman.sdk_communication.s.D().v();
            g2 g2VarV2 = u2.x(context).v();
            if (g2VarV2 != null) {
                g2VarV2.b();
            }
            u2.x(context).m(false);
            u2.x(context).F();
            u2.x(context).D();
            L.d("WifiDirectReceiver", "wifiP2pInfo = " + GsonUtils.toJson(wifiP2pInfo));
            b(wifiP2pInfo, wifiP2pGroup);
            d(wifiP2pGroup, true);
            g(wifiP2pGroup);
            return;
        }
        String hostAddress = wifiP2pInfo != null ? wifiP2pInfo.groupOwnerAddress.getHostAddress() : null;
        if (wifiP2pGroup == null || !wifiP2pGroup.getClientList().isEmpty()) {
            BleBridge.getImpl().onCreteGroupSuccess();
            if (wifiP2pGroup != null) {
                networkName = wifiP2pGroup.getNetworkName();
                passphrase = wifiP2pGroup.getPassphrase();
            } else {
                passphrase = "";
            }
            q1.c().g();
            net.easyconn.carman.ble_net.a.n().F(networkName, passphrase);
            net.easyconn.carman.sdk_communication.s.D().I();
            return;
        }
        L.d("WifiDirectReceiver", "wifiP2pGroup.getClientList().size() < 1");
        if (WifiHotspotUtils.isQType()) {
            WifiHotspotUtils.setSsid(wifiP2pGroup.getNetworkName());
            WifiHotspotUtils.setPwd(wifiP2pGroup.getPassphrase());
        }
        L.d("WifiDirectReceiver", "WifiHotspotUtils.getSupportIP() = " + WifiHotspotUtils.getSupportIP() + ", ip = " + hostAddress);
        WifiHotspotUtils.clearWaitSendHotsSport();
        q1.c().i();
        if (z7) {
            if (!WifiHotspotUtils.getSupportIP() || hostAddress == null) {
                BleBridge.getImpl().sendHotspot2Car(wifiP2pGroup.getNetworkName(), wifiP2pGroup.getPassphrase(), WifiHotspotUtils.getAuth(), "");
            } else {
                BleBridge.getImpl().sendHotspot2Car(wifiP2pGroup.getNetworkName(), wifiP2pGroup.getPassphrase(), WifiHotspotUtils.getAuth(), "", hostAddress);
            }
        }
    }
}
