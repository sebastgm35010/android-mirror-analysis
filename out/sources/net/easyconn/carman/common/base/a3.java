package net.easyconn.carman.common.base;

import android.content.Context;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pManager;
import android.text.TextUtils;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f54187a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f54188b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f54189c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f54190d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f54191e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f54192f = true;

    class a implements WifiP2pManager.ActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WifiP2pDevice f54194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WifiP2pManager.ActionListener f54195c;

        a(Context context, WifiP2pDevice wifiP2pDevice, WifiP2pManager.ActionListener actionListener) {
            this.f54193a = context;
            this.f54194b = wifiP2pDevice;
            this.f54195c = actionListener;
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.e("WifiDirectService", "cancelConnect onFailure :" + i7);
            WifiP2pManager.ActionListener actionListener = this.f54195c;
            if (actionListener != null) {
                actionListener.onFailure(i7);
            }
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.d("WifiDirectService", " cancel connect success");
            net.easyconn.carman.j jVarI = net.easyconn.carman.j.i();
            final Context context = this.f54193a;
            final WifiP2pDevice wifiP2pDevice = this.f54194b;
            final WifiP2pManager.ActionListener actionListener = this.f54195c;
            jVarI.g(new Runnable() { // from class: net.easyconn.carman.common.base.z2
                @Override // java.lang.Runnable
                public final void run() {
                    a3.a(context, wifiP2pDevice, actionListener);
                }
            }, 500);
        }
    }

    class b implements WifiP2pManager.ActionListener {
        b() {
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.i("WifiDirectService", "remove group fail:" + i7);
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.i("WifiDirectService", "disconnect success");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(Context context, WifiP2pDevice wifiP2pDevice, WifiP2pManager.ActionListener actionListener) {
        c(context, wifiP2pDevice, actionListener);
    }

    public static void b(Context context, WifiP2pManager.ActionListener actionListener) {
        y2 y2VarQ = y2.q(context);
        WifiP2pManager wifiP2pManagerS = y2VarQ.s();
        if (wifiP2pManagerS == null) {
            L.w("WifiDirectService", "wifi manager is null");
            return;
        }
        WifiP2pManager.Channel channelM = y2VarQ.m();
        if (channelM == null) {
            L.w("WifiDirectService", "channel is null");
        } else {
            wifiP2pManagerS.cancelConnect(channelM, actionListener);
            L.d("WifiDirectService", "cancelConnect");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, WifiP2pDevice wifiP2pDevice, WifiP2pManager.ActionListener actionListener) {
        y2 y2VarQ = y2.q(context);
        WifiP2pManager wifiP2pManagerS = y2VarQ.s();
        if (wifiP2pManagerS == null) {
            L.w("WifiDirectService", "wifi manager is null");
            return;
        }
        WifiP2pManager.Channel channelM = y2VarQ.m();
        if (channelM == null) {
            L.w("WifiDirectService", "channel is null");
            return;
        }
        WifiP2pConfig wifiP2pConfig = new WifiP2pConfig();
        wifiP2pConfig.deviceAddress = wifiP2pDevice.deviceAddress;
        if (f2.b.e().d()) {
            wifiP2pConfig.groupOwnerIntent = f2.b.e().h();
        } else {
            wifiP2pConfig.groupOwnerIntent = -1;
        }
        if (wifiP2pDevice.wpsPbcSupported()) {
            wifiP2pConfig.wps.setup = 0;
        } else if (wifiP2pDevice.wpsKeypadSupported()) {
            wifiP2pConfig.wps.setup = 2;
        } else if (wifiP2pDevice.wpsDisplaySupported()) {
            wifiP2pConfig.wps.setup = 1;
        } else {
            L.d("WifiDirectService", "not to set WpsInfo");
        }
        L.d("WifiDirectService", "connecting to " + wifiP2pDevice + "\nWifiP2pConfig:" + wifiP2pConfig);
        wifiP2pManagerS.connect(channelM, wifiP2pConfig, actionListener);
    }

    public static void d(Context context, WifiP2pDevice wifiP2pDevice, WifiP2pManager.ActionListener actionListener) {
        if (net.easyconn.carman.sdk_communication.h0.k(context).m().n()) {
            L.i("WifiDirectService", "pxc is connecting, skip connectToDevice");
            u2.x(context).F();
            u2.x(context).D();
        } else if (y2.q(context).s() == null) {
            L.w("WifiDirectService", "wifi manager is null");
        } else {
            j(context, wifiP2pDevice, actionListener);
        }
    }

    public static void e(Context context) {
        L.d("WifiDirectService", "do disconnect operation");
        y2 y2VarQ = y2.q(context);
        WifiP2pManager wifiP2pManagerS = y2VarQ.s();
        if (wifiP2pManagerS == null) {
            L.w("WifiDirectService", "wifi manager is null");
            return;
        }
        WifiP2pManager.Channel channelM = y2VarQ.m();
        if (channelM == null) {
            L.w("WifiDirectService", "channel is null");
        } else {
            wifiP2pManagerS.removeGroup(channelM, new b());
        }
    }

    public static String f(int i7) {
        if (i7 == 0) {
            return "CONNECTED";
        }
        if (i7 == 1) {
            return "INVITED";
        }
        if (i7 == 2) {
            return "FAILED";
        }
        if (i7 != 3) {
            return i7 != 4 ? "UNKONWN" : "UNAVAILABLE";
        }
        return "AVAILABLE";
    }

    static boolean g(String str, String str2) {
        if (f54188b) {
            return false;
        }
        return TextUtils.equals(str2, str);
    }

    public static void h(Context context) {
        SpUtil.put(context, ClientVerify.SP_KEY_WIFI_DIRECT_MAC, null);
    }

    public static void i(boolean z6, String str) {
        f54192f = z6;
        L.c("WifiDirectService", "setAutoConnect:" + z6 + " from:" + str);
    }

    private static void j(Context context, WifiP2pDevice wifiP2pDevice, WifiP2pManager.ActionListener actionListener) {
        y2 y2VarQ = y2.q(context);
        WifiP2pManager wifiP2pManagerS = y2VarQ.s();
        if (wifiP2pManagerS == null) {
            L.w("WifiDirectService", "wifi manager is null");
            return;
        }
        WifiP2pManager.Channel channelM = y2VarQ.m();
        if (channelM == null) {
            L.w("WifiDirectService", "channel is null");
            return;
        }
        L.d("WifiDirectService", "tryConnect to " + wifiP2pDevice.deviceName + ",status:" + f(wifiP2pDevice.status));
        int i7 = wifiP2pDevice.status;
        if (i7 == 1) {
            wifiP2pManagerS.cancelConnect(channelM, new a(context, wifiP2pDevice, actionListener));
            return;
        }
        if (i7 == 3) {
            c(context, wifiP2pDevice, actionListener);
            return;
        }
        if (i7 != 0) {
            if (i7 == 2) {
                c(context, wifiP2pDevice, actionListener);
                return;
            } else {
                c(context, wifiP2pDevice, actionListener);
                return;
            }
        }
        L.i("WifiDirectService", "device is connected, isGroupOwner:" + wifiP2pDevice.isGroupOwner());
        if (wifiP2pDevice.isGroupOwner()) {
            c(context, wifiP2pDevice, actionListener);
        } else if (actionListener != null) {
            actionListener.onFailure(0);
        } else {
            L.e("WifiDirectService", " listener is null ");
        }
    }
}
