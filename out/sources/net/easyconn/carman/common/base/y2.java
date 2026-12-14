package net.easyconn.carman.common.base;

import android.content.Context;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pDeviceList;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;
import android.net.wifi.p2p.nsd.WifiP2pDnsSdServiceRequest;
import android.text.TextUtils;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WifiUtls;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class y2 implements WifiP2pManager.PeerListListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static y2 f54752l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f54753m = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WifiP2pManager f54754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiP2pManager.Channel f54755b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f54757d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n4.a f54761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f54762i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WifiP2pDnsSdServiceRequest f54756c = WifiP2pDnsSdServiceRequest.newInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f54758e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f54759f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f54760g = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AtomicBoolean f54763j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Comparator f54764k = new a(this);

    class a implements Comparator {
        a(y2 y2Var) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(n2 n2Var, n2 n2Var2) {
            if (n2Var == null || n2Var2 == null) {
                return 0;
            }
            return Long.compare(n2Var2.c(), n2Var.c());
        }
    }

    class b implements WifiP2pManager.ActionListener {
        b() {
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.w("WifiDirectScanner", "discoverPeers fail:" + i7);
            if (i7 != 2) {
                y2.this.f54760g = false;
            }
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.i("WifiDirectScanner", "discoverPeers success");
            y2.this.f54760g = true;
        }
    }

    class c implements WifiP2pManager.ActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f54766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f54767b;

        c(long j7, Runnable runnable) {
            this.f54766a = j7;
            this.f54767b = runnable;
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.w("WifiDirectScanner", "stopPeerDiscovery fail:" + i7);
            Runnable runnable = this.f54767b;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.d("WifiDirectScanner", "stopPeerDiscovery success cost: " + (System.currentTimeMillis() - this.f54766a));
            a3.f54189c = true;
            y2.this.j();
            Runnable runnable = this.f54767b;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    class d implements WifiP2pManager.ActionListener {
        d(y2 y2Var) {
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.w("WifiDirectScanner", "removeServiceRequest fail:" + i7);
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.i("WifiDirectScanner", "removeServiceRequest success");
        }
    }

    class e implements WifiP2pManager.PeerListListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f54770b;

        class a implements WifiP2pManager.GroupInfoListener {
            a() {
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
            public void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
                L.d("WifiDirectScanner", "requestGroupInfo() wifiP2pGroup\n " + wifiP2pGroup);
                if (y2.this.n() != null) {
                    u2.x(y2.this.n()).J(ClientVerify.mConnectedAddress);
                }
                WiFiDirectReceiver.g(wifiP2pGroup);
            }
        }

        e(Runnable runnable, long j7) {
            this.f54769a = runnable;
            this.f54770b = j7;
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.PeerListListener
        public void onPeersAvailable(WifiP2pDeviceList wifiP2pDeviceList) {
            if (wifiP2pDeviceList == null) {
                L.w("WifiDirectScanner", "peers is null");
                return;
            }
            if (wifiP2pDeviceList.getDeviceList() == null) {
                L.i("WifiDirectScanner", "peers.getDeviceList() is null");
                return;
            }
            L.d("WifiDirectScanner", "onPeersAvailable \n" + y2.k(wifiP2pDeviceList.getDeviceList()));
            for (WifiP2pDevice wifiP2pDevice : wifiP2pDeviceList.getDeviceList()) {
                if (wifiP2pDevice.status == 0) {
                    a3.f54190d = wifiP2pDevice.deviceName;
                    ClientVerify.mConnectedAddress = wifiP2pDevice.deviceAddress;
                    L.i("WifiDirectScanner", "wifi direct is connected : " + wifiP2pDevice.deviceName);
                    Runnable runnable = this.f54769a;
                    if (runnable != null) {
                        runnable.run();
                    }
                    a3.f54188b = true;
                    L.e("WifiDirectScanner", "setWifiDirectConnected true");
                    y2.this.f54754a.requestGroupInfo(y2.this.f54755b, new a());
                    L.i("WifiDirectScanner", "getWifiP2pConnectState cost:" + (System.currentTimeMillis() - this.f54770b));
                }
            }
            L.i("WifiDirectScanner", "getWifiP2pConnectState wifi direct not connected");
            L.i("WifiDirectScanner", "getWifiP2pConnectState cost:" + (System.currentTimeMillis() - this.f54770b));
        }
    }

    private static class f implements WifiP2pManager.ChannelListener {
        private f() {
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ChannelListener
        public void onChannelDisconnected() {
            L.d("WifiDirectScanner", "wifiDirect channel disconnected !");
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    public interface g {
        void a();
    }

    private y2(Context context) {
        WifiP2pManager wifiP2pManager = (WifiP2pManager) context.getSystemService("wifip2p");
        this.f54754a = wifiP2pManager;
        if (wifiP2pManager == null || WifiUtls.isWifiApOpen(context)) {
            return;
        }
        try {
            this.f54755b = wifiP2pManager.initialize(context.getApplicationContext(), context.getMainLooper(), new f(null));
        } catch (Exception e7) {
            L.e("WifiDirectScanner", e7.getMessage());
        }
    }

    private void A() {
        if (this.f54759f.isEmpty()) {
            return;
        }
        Collections.sort(this.f54759f, this.f54764k);
    }

    private void E(Collection collection) {
        if (n() == null) {
            L.w("WifiDirectScanner", "context is null");
            return;
        }
        List listO = q(n()).o();
        if (collection == null || collection.isEmpty()) {
            listO.clear();
        } else {
            Iterator it = listO.iterator();
            boolean z6 = false;
            while (it.hasNext()) {
                n2 n2Var = (n2) it.next();
                Iterator it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        it.remove();
                        z6 = true;
                        break;
                    } else {
                        WifiP2pDevice wifiP2pDevice = (WifiP2pDevice) it2.next();
                        if (TextUtils.equals(wifiP2pDevice.deviceAddress, n2Var.d().deviceAddress)) {
                            n2Var.h(wifiP2pDevice);
                            break;
                        }
                    }
                }
            }
            if (!z6) {
                return;
            }
        }
        g gVar = this.f54757d;
        if (gVar != null) {
            gVar.a();
        }
    }

    private void F(Collection collection) {
        if (n() == null) {
            L.w("WifiDirectScanner", "context is null");
            return;
        }
        if (this.f54763j.get()) {
            L.v("WifiDirectScanner", "skip updatePeersList when auto connect");
            return;
        }
        String string = SpUtil.getString(n(), ClientVerify.SP_KEY_WIFI_DIRECT_MAC, null);
        String strK = l2.j(n()).k();
        L.d("WifiDirectScanner", "updatePeersList() saved mac address is:" + string + ", qrDeviceName:" + strK + " peersList:\n" + k(collection));
        this.f54758e.clear();
        synchronized (this.f54759f) {
            try {
                this.f54759f.clear();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    WifiP2pDevice wifiP2pDevice = (WifiP2pDevice) it.next();
                    if (TextUtils.isEmpty(wifiP2pDevice.deviceName)) {
                        L.w("WifiDirectScanner", "p2p name is empty, skip this device: " + wifiP2pDevice.deviceAddress);
                    } else {
                        n2 n2Var = new n2();
                        n2Var.e(wifiP2pDevice.deviceAddress);
                        n2Var.f(wifiP2pDevice.deviceName);
                        if (TextUtils.equals(wifiP2pDevice.deviceName, strK)) {
                            L.d("WifiDirectScanner", "find cloud connect device, name: " + wifiP2pDevice.deviceName + ", address: " + wifiP2pDevice.deviceAddress);
                            if (wifiP2pDevice.status == 0) {
                                L.d("WifiDirectScanner", "device is connected");
                                string = null;
                            } else {
                                string = wifiP2pDevice.deviceAddress;
                            }
                        }
                        n2Var.h(wifiP2pDevice);
                        y(n2Var);
                        this.f54758e.put(wifiP2pDevice.deviceAddress, n2Var);
                        this.f54759f.add(n2Var);
                        if (wifiP2pDevice.status != 3) {
                            L.d("WifiDirectScanner", "p2p device:" + wifiP2pDevice.deviceName + ",mac:" + wifiP2pDevice.deviceAddress + ",status:" + a3.f(wifiP2pDevice.status));
                        }
                        h(wifiP2pDevice, string);
                        u2.x(n()).o(wifiP2pDevice);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        A();
        g gVar = this.f54757d;
        if (gVar != null) {
            gVar.a();
        }
        g2 g2VarV = u2.x(n()).v();
        if (g2VarV != null) {
            g2VarV.d();
        }
    }

    private void g(final WifiP2pDevice wifiP2pDevice) {
        if (this.f54763j.get()) {
            return;
        }
        if (!a3.f54192f) {
            L.i("WifiDirectScanner", "do not auto connect");
            return;
        }
        if (b3.b()) {
            if (n() == null) {
                L.w("WifiDirectScanner", "context is null");
                return;
            }
            if (a3.f54188b || net.easyconn.carman.sdk_communication.h0.k(n()).m().n()) {
                return;
            }
            if (this.f54762i != null) {
                L.d("WifiDirectScanner", "autoConnect: removeExecuteDelay mConnectToDeviceRunnable=" + this.f54762i);
                net.easyconn.carman.j.i().n(this.f54762i);
            }
            this.f54762i = new Runnable() { // from class: net.easyconn.carman.common.base.w2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54731b.v(wifiP2pDevice);
                }
            };
            L.d("WifiDirectScanner", "autoConnect: executeDelay 600ms mConnectToDeviceRunnable=" + this.f54762i);
            this.f54763j.set(true);
            net.easyconn.carman.j.i().g(this.f54762i, 600);
        }
    }

    private void h(WifiP2pDevice wifiP2pDevice, String str) {
        n4.a.C0269a c0269aA;
        if (a3.g(wifiP2pDevice.deviceAddress, str)) {
            g(wifiP2pDevice);
            return;
        }
        n4.a aVar = this.f54761h;
        if (aVar == null || (c0269aA = aVar.a()) == null || !wifiP2pDevice.deviceName.equalsIgnoreCase(c0269aA.e()) || !wifiP2pDevice.deviceAddress.equalsIgnoreCase(c0269aA.c())) {
            return;
        }
        a3.f54192f = true;
        g(wifiP2pDevice);
    }

    private void i(WifiP2pManager.ActionListener actionListener) {
        L.i("WifiDirectScanner", "discoverPeers, discover stop is: " + a3.f54189c + " mDiscoverPeersResult:" + this.f54760g);
        WifiP2pManager wifiP2pManager = this.f54754a;
        if (wifiP2pManager != null) {
            wifiP2pManager.discoverPeers(this.f54755b, actionListener);
        }
    }

    static String k(Collection collection) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                WifiP2pDevice wifiP2pDevice = (WifiP2pDevice) it.next();
                jSONArray.put(wifiP2pDevice.deviceAddress + SearchAddress.SEPARATOR + wifiP2pDevice.deviceName + SearchAddress.SEPARATOR + l(wifiP2pDevice.status));
            }
            return jSONArray.toString(2);
        } catch (JSONException e7) {
            e7.printStackTrace();
            return "";
        }
    }

    private static String l(int i7) {
        if (i7 == 0) {
            return "CONNECTED";
        }
        if (i7 == 1) {
            return "INVITED";
        }
        if (i7 != 2) {
            return i7 != 3 ? "UNAVAILABLE" : "AVAILABLE";
        }
        return "FAILED";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context n() {
        return x.a();
    }

    public static y2 q(Context context) {
        if (f54752l == null) {
            synchronized (y2.class) {
                try {
                    if (f54752l == null) {
                        f54752l = new y2(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54752l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.f54763j.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(WifiP2pDevice wifiP2pDevice) {
        net.easyconn.carman.j.i().g(new Runnable() { // from class: net.easyconn.carman.common.base.x2
            @Override // java.lang.Runnable
            public final void run() {
                this.f54747b.u();
            }
        }, 500);
        L.d("WifiDirectScanner", "autoConnect: mConnectToDeviceRunnable run: " + this);
        if (a3.f54188b) {
            return;
        }
        if (a3.f54189c) {
            L.d("WifiDirectScanner", "skip autoConnect because discover state is stop");
        } else {
            u2.x(n()).r(n(), wifiP2pDevice, false);
        }
    }

    private void y(n2 n2Var) {
        if (n() == null) {
            L.w("WifiDirectScanner", "context is null");
        } else if (TextUtils.equals(SpUtil.getString(n(), ClientVerify.SP_KEY_WIFI_DIRECT_MAC, null), n2Var.a())) {
            n2Var.g(System.currentTimeMillis());
        }
    }

    public void B(boolean z6) {
        l2.j(x.a()).E();
    }

    public void C(boolean z6, boolean z7) {
        if (b3.b()) {
            if (this.f54754a == null) {
                L.w("WifiDirectScanner", "wifi manager is null");
                return;
            }
            if (WifiUtls.isWifiApOpen(x.a())) {
                L.d("WifiDirectScanner", "wifi ap is open, not scan");
                return;
            }
            if (n() == null) {
                L.w("WifiDirectScanner", "context is null");
                return;
            }
            if (z7 && u2.x(n()).A()) {
                L.d("WifiDirectScanner", "current is doing connecting, not scan");
                return;
            }
            if (!z6 && a3.f54188b) {
                L.i("WifiDirectScanner", "background scanner, wifi direct is connected");
                return;
            }
            L.i("WifiDirectScanner", "start scanning from view:" + z6);
            if (this.f54755b == null) {
                this.f54755b = this.f54754a.initialize(n(), n().getMainLooper(), null);
            }
            i(new b());
        }
    }

    public void D(Runnable runnable) {
        if (this.f54763j.get()) {
            L.d("WifiDirectScanner", "skip stopPeerDiscovery when mAutoConnecting is true");
            return;
        }
        L.d("WifiDirectScanner", "stopPeerDiscovery");
        if (this.f54762i != null) {
            L.d("WifiDirectScanner", "stopPeerDiscovery: removeExecuteDelay mConnectToDeviceRunnable=" + this.f54762i);
            net.easyconn.carman.j.i().n(this.f54762i);
        }
        if (this.f54754a == null) {
            L.w("WifiDirectScanner", "wifi manager is null");
            return;
        }
        if (n() == null) {
            L.w("WifiDirectScanner", "context is null");
            return;
        }
        if (this.f54755b == null) {
            this.f54755b = this.f54754a.initialize(n(), n().getMainLooper(), new f(null));
            L.d("WifiDirectScanner", "channel is null, initialize new one");
        }
        this.f54754a.stopPeerDiscovery(this.f54755b, new c(System.currentTimeMillis(), runnable));
        if (f54753m) {
            this.f54754a.removeServiceRequest(this.f54755b, this.f54756c, new d(this));
        }
    }

    public void j() {
        this.f54758e.clear();
        this.f54759f.clear();
    }

    public WifiP2pManager.Channel m() {
        return this.f54755b;
    }

    public List o() {
        return new ArrayList(this.f54759f);
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.PeerListListener
    public void onPeersAvailable(WifiP2pDeviceList wifiP2pDeviceList) {
    }

    public boolean p() {
        return this.f54760g;
    }

    public void r(Runnable runnable) {
        if (a3.f54188b) {
            L.i("WifiDirectScanner", "getWifiP2pConnectState wifi direct is connected");
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (this.f54754a == null || this.f54755b == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        L.d("WifiDirectScanner", "getWifiP2pConnectState");
        this.f54754a.requestPeers(this.f54755b, new e(runnable, jCurrentTimeMillis));
    }

    WifiP2pManager s() {
        return this.f54754a;
    }

    void t(Collection collection) {
        if (collection == null) {
            return;
        }
        if (collection.isEmpty()) {
            L.i("WifiDirectScanner", "wifi direct device list is null");
        }
        if (f54753m) {
            E(collection);
        } else {
            F(collection);
        }
    }

    void w(WifiP2pDevice wifiP2pDevice) {
        L.d("WifiDirectScanner", "onConnected:" + wifiP2pDevice + ", mBluetoothP2pDevice:" + this.f54761h);
        n4.a aVar = this.f54761h;
        if (aVar != null) {
            n4.m.y(aVar.b());
            this.f54761h = null;
        }
    }

    public void x(n4.a aVar) {
        this.f54761h = aVar;
    }

    public void z(g gVar) {
        this.f54757d = gVar;
    }
}
