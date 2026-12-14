package net.easyconn.carman.sdk_communication;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.work.WorkRequest;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.search.result.SearchAddress;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.jmdns.JmDNS;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.ServiceListener;
import javax.jmdns.impl.DNSTaskStarter;
import javax.jmdns.impl.JmDNSImpl;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.c2;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WifiUtls;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class s {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static s f57023v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f57038o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Network f57039p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f57024a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c2 f57025b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f57026c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f57027d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f57028e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f57029f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f57030g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f57031h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f57032i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private WifiManager.MulticastLock f57033j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private NetworkInfo.State f57034k = NetworkInfo.State.UNKNOWN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BroadcastReceiver f57035l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b0 f57036m = h0.k(y()).m();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f57037n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f57040q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57041r = 30000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f57042s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Handler f57043t = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Runnable f57044u = new c();

    class a implements c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f57045b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private int f57046f0 = 10;

        a() {
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void f(Integer num) {
            this.f57046f0 = num.intValue();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f57045b) {
                return;
            }
            this.f57045b = true;
            int i7 = this.f57046f0;
            this.f57046f0 = i7 - 1;
            if (i7 > 0 && !s.this.J()) {
                s.this.f57038o.postDelayed(this, 1500L);
            }
            this.f57045b = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!s.this.f57036m.n() && !s.this.f57036m.Z()) {
                    ArrayList arrayList = new ArrayList(s.this.f57030g);
                    if (arrayList.isEmpty()) {
                        L.w("MDNSClient", "mConnectServerRunnable: serverInfos.size==0");
                    } else {
                        L.d("MDNSClient", "serverInfos " + arrayList);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            h hVar = (h) it.next();
                            if (s.this.P(hVar, "mConnectServerRunnable")) {
                                L.v("MDNSClient", "connectServer cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                try {
                                    Thread.sleep(300L);
                                    break;
                                } catch (InterruptedException e7) {
                                    L.e("MDNSClient", e7);
                                    break;
                                }
                            }
                            L.v("MDNSClient", "connectServer failure remove serverInfo:" + hVar + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            it.remove();
                        }
                    }
                }
                if (s.this.f57036m.n() || s.this.f57036m.Z()) {
                    L.v("MDNSClient", "check connect c2p:" + s.this.f57036m.n() + ", p2c:" + s.this.f57036m.Z());
                } else if (s.this.f57024a.isEmpty()) {
                    L.w("MDNSClient", "mConnectServerRunnable: mdnsServices.size == 0");
                } else {
                    synchronized (s.this.f57024a) {
                        try {
                            for (JmDNS jmDNS : s.this.f57024a.keySet()) {
                                ServiceListener serviceListener = (ServiceListener) s.this.f57024a.get(jmDNS);
                                jmDNS.removeServiceListener("_EasyConn._tcp.local.", serviceListener);
                                jmDNS.addServiceListener("_EasyConn._tcp.local.", serviceListener);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (s.this.f57038o != null) {
                    long jE = s.this.E();
                    s.this.f57038o.removeCallbacksAndMessages(null);
                    s.this.f57038o.postDelayed(this, jE);
                    L.v("MDNSClient", "ConnectServerRunnable scanDelayTime:" + jE);
                }
            } catch (Throwable th2) {
                L.e("MDNSClient", th2);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.f57042s += 1000;
            s.this.f57043t.postDelayed(s.this.f57044u, 1000L);
            if (s.this.f57042s >= s.this.f57041r) {
                L.d("MDNSClient", "MDNS discovery TIME_OUT");
                s.this.N();
                s.this.L();
            }
        }
    }

    class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            boolean z6 = false;
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(action)) {
                L.d("MDNSClient", "onWifiStateChanged wifiState:" + intent.getIntExtra("wifi_state", 0));
                return;
            }
            if (!"android.net.wifi.STATE_CHANGE".equals(action)) {
                int intExtra = intent.getIntExtra("wifi_state", -1);
                boolean booleanExtra = intent.getBooleanExtra("connected", false);
                L.d("MDNSClient", "restart discovery! when " + intent.getAction() + " ,wifiApState:" + intExtra + " ,connected:" + booleanExtra);
                if (intExtra == 13 || booleanExtra) {
                    s.this.z();
                    return;
                }
                return;
            }
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo != null) {
                NetworkInfo.State state = networkInfo.getState();
                L.i("MDNSClient", "NETWORK_STATE_CHANGED_ACTION: From: " + s.this.f57034k + " TO: " + state);
                if (state == NetworkInfo.State.CONNECTED && s.this.f57034k != state) {
                    z6 = true;
                }
                s.this.f57034k = state;
                if (!z6 || net.easyconn.carman.common.base.x.a().getPackageName().equals("net.easyconn.carman.qr")) {
                    return;
                }
                s.this.z();
            }
        }
    }

    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            L.d("MDNSClient", "handleMessage: " + message.what);
            int i7 = message.what;
            if (i7 == 2) {
                s.this.M();
                s.this.f57025b.f(10);
                s.this.f57025b.run();
            } else if (i7 == 3) {
                s.this.J();
            } else {
                if (i7 != 4) {
                    return;
                }
                s.this.M();
            }
        }
    }

    public static final class f extends x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f57052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f57053b;

        public f(Context context) {
            super(context);
        }

        public final boolean a() {
            return this.f57053b;
        }

        public final void b(String str) {
            this.f57052a = str;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public int getCMD() {
            return 1879048208;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public int onResponse() {
            if (this.mCmdResp.d() > 0 && this.mCmdResp.c() != null) {
                try {
                    String strOptString = new JSONObject(new String(this.mCmdResp.c(), 0, this.mCmdResp.d(), StandardCharsets.UTF_8)).optString("status");
                    if (kotlin.text.m.v("true", strOptString, true)) {
                        this.f57053b = true;
                    }
                    L.d(x0.TAG, "find:" + this.f57052a + " :" + strOptString);
                } catch (JSONException e7) {
                    L.e(x0.TAG, e7);
                }
            }
            return 0;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        protected int preRequest() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("phoneType", AnalyticsConstants.SDK_TYPE);
                jSONObject.put("packageName", s.y().getPackageName());
            } catch (JSONException e7) {
                L.e(x0.TAG, e7);
            }
            this.mCmdBaseReq.j(jSONObject.toString().getBytes(Charsets.UTF_8));
            return 0;
        }
    }

    public final class g implements ServiceListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JmDNS f57054b;

        public g(JmDNS jmDNS) {
            this.f57054b = jmDNS;
        }

        private String a(ServiceEvent serviceEvent) {
            String hostName = serviceEvent.getDNS().getHostName();
            try {
                hostName = hostName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + serviceEvent.getDNS().getInetAddress();
            } catch (IOException e7) {
                L.e("MDNSClient", e7);
            }
            return "serviceEvent=" + serviceEvent + " ,getDNS=" + hostName;
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceAdded(ServiceEvent serviceEvent) {
            L.v("MDNSClient", "serviceAdded: " + a(serviceEvent));
            if (kotlin.text.m.q("EasyConn", new Regex(" \\(\\d+\\)").e(serviceEvent.getName(), ""), true) == 0) {
                this.f57054b.requestServiceInfo("_EasyConn._tcp.local.", serviceEvent.getName());
            }
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceRemoved(ServiceEvent serviceEvent) {
            L.e("MDNSClient", "serviceRemoved: " + a(serviceEvent));
            synchronized (s.this.f57030g) {
                s.this.f57030g.remove(new h(this.f57054b.getName(), serviceEvent.getInfo()));
            }
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceResolved(ServiceEvent serviceEvent) {
            L.e("MDNSClient", "serviceResolved: " + a(serviceEvent));
            if (kotlin.text.m.q("EasyConn", new Regex(" \\(\\d+\\)").e(serviceEvent.getName(), ""), true) == 0) {
                try {
                    h hVar = new h(this.f57054b.getName(), serviceEvent.getInfo());
                    hVar.f57057b = serviceEvent.getDNS().getInetAddress();
                    synchronized (s.this.f57030g) {
                        s.this.f57030g.clear();
                        s.this.f57030g.add(hVar);
                    }
                } catch (Exception e7) {
                    L.e("MDNSClient", e7);
                }
            } else {
                L.e("MDNSClient", "skip service:" + serviceEvent.getName());
            }
            if (s.this.f57038o != null) {
                s.this.f57038o.removeCallbacksAndMessages(null);
                s.this.f57038o.postDelayed(s.this.f57026c, 600L);
            }
        }
    }

    private s() {
        HandlerThread handlerThread = new HandlerThread("MDNS-Connect");
        handlerThread.start();
        this.f57038o = new e(handlerThread.getLooper());
    }

    public static HashMap A(boolean z6) {
        ArrayList<NetworkInterface> arrayList;
        HashMap map = new HashMap();
        try {
            arrayList = Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (SocketException e7) {
            L.e("MDNSClient", "findValidInterface " + e7);
            arrayList = new ArrayList();
        }
        for (NetworkInterface networkInterface : arrayList) {
            String displayName = networkInterface.getDisplayName();
            for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                if (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress() || !(inetAddress instanceof Inet4Address)) {
                    if (z6) {
                        L.v("MDNSClient", "skip " + displayName + SearchAddress.SEPARATOR + inetAddress);
                    }
                } else if (!kotlin.text.m.G(displayName, "oem", true) && !kotlin.text.m.G(displayName, "nm_", true) && !kotlin.text.m.G(displayName, "qcom_", true) && !kotlin.text.m.G(displayName, "dummy", true) && !kotlin.text.m.G(displayName, "lo", true) && !kotlin.text.m.G(displayName, "ifb", true) && !kotlin.text.m.G(displayName, "sit", true) && !kotlin.text.m.G(displayName, "usb", true) && !kotlin.text.m.G(displayName, "tunl", true) && !kotlin.text.m.G(displayName, "bond", true) && !kotlin.text.m.G(displayName, "ccmni", true) && !StringsKt__StringsKt.L(displayName, "rmnet", true)) {
                    map.put(displayName, inetAddress);
                } else if (z6) {
                    L.i("MDNSClient", "skip " + displayName + SearchAddress.SEPARATOR + inetAddress);
                }
            }
        }
        if (z6) {
            for (Map.Entry entry : map.entrySet()) {
                L.d("MDNSClient", "Find --->>> " + ((String) entry.getKey()) + SearchAddress.SEPARATOR + entry.getValue());
            }
        }
        return map;
    }

    public static InetAddress B(String str) {
        for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            String displayName = networkInterface.getDisplayName();
            if (displayName != null) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress() && (inetAddress instanceof Inet4Address) && displayName.contentEquals(str)) {
                        return inetAddress;
                    }
                }
            }
        }
        return null;
    }

    public static boolean C() {
        ArrayList<NetworkInterface> arrayList;
        try {
            arrayList = Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (SocketException e7) {
            L.e("MDNSClient", "findValidInterface " + e7);
            arrayList = new ArrayList();
        }
        for (NetworkInterface networkInterface : arrayList) {
            String displayName = networkInterface.getDisplayName();
            for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress() && (inetAddress instanceof Inet4Address) && (displayName.startsWith("wlan") || displayName.startsWith("p2p"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static synchronized s D() {
        try {
            if (f57023v == null) {
                f57023v = new s();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f57023v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long E() {
        if (this.f57036m.n() || this.f57036m.Z() || System.currentTimeMillis() - this.f57027d >= 120000) {
            return WorkRequest.MIN_BACKOFF_MILLIS;
        }
        return 2000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean J() {
        String str;
        String str2;
        InetAddress inetAddress;
        if (BuildConfigBridge.getImpl().isLHU()) {
            return true;
        }
        if (this.f57028e) {
            L.e("MDNSClient", "skip by discovering");
            return true;
        }
        if (this.f57036m.n()) {
            L.e("MDNSClient", "skip discover when pxcforcar p2c connecting!!");
            return false;
        }
        if (this.f57036m.Z()) {
            L.e("MDNSClient", "skip discover when pxcforcar c2p connected!!");
            return false;
        }
        try {
            if (h0.k(y()).l().n()) {
                L.e("MDNSClient", "skip discover when auto testing!!");
                return false;
            }
            try {
                L.cd("MDNSClient", "startDiscoveryInternal()---------");
                this.f57028e = true;
                K();
                this.f57027d = System.currentTimeMillis();
                synchronized (this.f57024a) {
                    try {
                        WifiManager wifiManager = (WifiManager) y().getApplicationContext().getSystemService("wifi");
                        if (wifiManager != null) {
                            WifiManager.MulticastLock multicastLock = this.f57033j;
                            if (multicastLock != null) {
                                multicastLock.release();
                            }
                            WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("MDNSClient");
                            this.f57033j = multicastLockCreateMulticastLock;
                            if (multicastLockCreateMulticastLock != null) {
                                multicastLockCreateMulticastLock.setReferenceCounted(true);
                                this.f57033j.acquire();
                            }
                        }
                        HashMap mapA = A(true);
                        if (ChannelUtil.isYQHQ02Channel() && mapA.containsKey("wlan0")) {
                            int connectedWifiFrenquenfy = WifiUtls.getConnectedWifiFrenquenfy(y().getApplicationContext());
                            L.d("MDNSClient", "startDiscovery: wlan0 " + connectedWifiFrenquenfy);
                            if (connectedWifiFrenquenfy > 2000 && connectedWifiFrenquenfy < 5000) {
                                mapA.remove("wlan0");
                            }
                        }
                        if (!this.f57029f.get()) {
                            for (Map.Entry entry : mapA.entrySet()) {
                                String str3 = (String) entry.getKey();
                                InetAddress inetAddress2 = (InetAddress) entry.getValue();
                                Iterator it = this.f57024a.keySet().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        JmDNS jmDNSCreate = JmDNS.create(inetAddress2, str3);
                                        g gVar = new g(jmDNSCreate);
                                        jmDNSCreate.addServiceListener("_EasyConn._tcp.local.", gVar);
                                        L.d("MDNSClient", "JMDNSLife startDiscovery() addServiceListener    -> @" + jmDNSCreate.hashCode() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jmDNSCreate.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jmDNSCreate.getInetAddress());
                                        this.f57024a.put(jmDNSCreate, gVar);
                                        break;
                                    }
                                    JmDNS jmDNS = (JmDNS) it.next();
                                    if (jmDNS != null && (inetAddress = jmDNS.getInetAddress()) != null && inetAddress.equals(inetAddress2)) {
                                        L.d("MDNSClient", "find old jmdns: " + entry);
                                        break;
                                    }
                                }
                            }
                        } else {
                            this.f57029f.set(false);
                            for (String str4 : mapA.keySet()) {
                                JmDNS jmDNSCreate2 = JmDNS.create((InetAddress) mapA.get(str4), str4);
                                g gVar2 = new g(jmDNSCreate2);
                                jmDNSCreate2.addServiceListener("_EasyConn._tcp.local.", gVar2);
                                this.f57024a.put(jmDNSCreate2, gVar2);
                                L.d("MDNSClient", "JMDNSLife startDiscovery() first addServiceListener    -> @" + jmDNSCreate2.hashCode() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jmDNSCreate2.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jmDNSCreate2.getInetAddress());
                            }
                            for (Map.Entry entry2 : this.f57024a.entrySet()) {
                                JmDNS jmDNS2 = (JmDNS) entry2.getKey();
                                g gVar3 = (g) entry2.getValue();
                                if (jmDNS2 != null) {
                                    jmDNS2.removeServiceListener("_EasyConn._tcp.local.", gVar3);
                                    if (jmDNS2 instanceof JmDNSImpl) {
                                        JmDNSImpl jmDNSImpl = (JmDNSImpl) jmDNS2;
                                        if (jmDNSImpl.cancelState()) {
                                            L.e("MDNSClient", "JMDNSLife close @" + jmDNS2.hashCode());
                                            jmDNSImpl.close();
                                        } else {
                                            L.e("MDNSClient", "JMDNSLife cancelState not ready! @" + jmDNS2.hashCode() + " isClosing = " + jmDNSImpl.isClosing());
                                            if (!jmDNSImpl.isClosing()) {
                                                jmDNSImpl.cancelTimer();
                                                jmDNSImpl.cancelStateTimer();
                                                DNSTaskStarter.Factory.getInstance().disposeStarter(jmDNSImpl);
                                            }
                                        }
                                        jmDNSImpl.closeWhenNotCanceled();
                                        jmDNS2.unregisterAllServices();
                                    }
                                    L.d("MDNSClient", "JMDNSLife startDiscovery() first removeServiceListener -> @" + jmDNS2.hashCode() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((JmDNS) entry2.getKey()).getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((JmDNS) entry2.getKey()).getInetAddress());
                                }
                            }
                            this.f57024a.clear();
                            for (String str5 : mapA.keySet()) {
                                JmDNS jmDNSCreate3 = JmDNS.create((InetAddress) mapA.get(str5), str5);
                                g gVar4 = new g(jmDNSCreate3);
                                jmDNSCreate3.addServiceListener("_EasyConn._tcp.local.", gVar4);
                                L.d("MDNSClient", "JMDNSLife startDiscovery() addServiceListener    -> @" + jmDNSCreate3.hashCode() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jmDNSCreate3.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jmDNSCreate3.getInetAddress());
                                this.f57024a.put(jmDNSCreate3, gVar4);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f57024a.isEmpty()) {
                    this.f57028e = false;
                    str = "startDiscovery() cost:" + (System.currentTimeMillis() - this.f57027d);
                    str2 = "MDNSClient";
                    L.d(str2, str);
                    return false;
                }
                this.f57038o.removeCallbacksAndMessages(null);
                this.f57038o.postDelayed(this.f57026c, E());
                this.f57028e = false;
                L.d("MDNSClient", "startDiscovery() cost:" + (System.currentTimeMillis() - this.f57027d));
                return true;
            } catch (Exception e7) {
                L.e("MDNSClient", e7);
                this.f57028e = false;
                str = "startDiscovery() cost:" + (System.currentTimeMillis() - this.f57027d);
                str2 = "MDNSClient";
            }
        } catch (Throwable th2) {
            this.f57028e = false;
            L.d("MDNSClient", "startDiscovery() cost:" + (System.currentTimeMillis() - this.f57027d));
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void M() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f57030g) {
                this.f57030g.clear();
            }
            synchronized (this.f57024a) {
                try {
                    for (JmDNS jmDNS : this.f57024a.keySet()) {
                        try {
                            jmDNS.removeServiceListener("_EasyConn._tcp.local.", (g) this.f57024a.get(jmDNS));
                            JmDNSImpl jmDNSImpl = (JmDNSImpl) jmDNS;
                            if (jmDNSImpl.cancelState()) {
                                jmDNSImpl.close();
                                L.d("MDNSClient", "JMDNSLife close @" + jmDNS.hashCode());
                            } else {
                                L.e("MDNSClient", "JMDNSLife cancelState not ready! @" + jmDNS.hashCode() + ", isClosing = " + jmDNSImpl.isClosing());
                                if (!jmDNSImpl.isClosing()) {
                                    jmDNSImpl.cancelTimer();
                                    jmDNSImpl.cancelStateTimer();
                                    DNSTaskStarter.Factory.getInstance().disposeStarter(jmDNSImpl);
                                }
                            }
                            jmDNSImpl.closeWhenNotCanceled();
                            jmDNS.unregisterAllServices();
                        } catch (Exception e7) {
                            L.e("MDNSClient", e7);
                        }
                    }
                    this.f57024a.clear();
                    DNSTaskStarter.Factory.getInstance().getCache().clear();
                    WifiManager.MulticastLock multicastLock = this.f57033j;
                    if (multicastLock != null) {
                        multicastLock.release();
                        this.f57033j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            L.d("MDNSClient", "stopDiscoveryInternal() cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(h hVar, String str) {
        L.cd("MDNSClient", "from " + str + " tryConnectToServer() " + hVar);
        InetAddress[] inetAddressArr = hVar.f57058c;
        if (inetAddressArr.length == 0) {
            L.d("MDNSClient", "hosts is empty");
            return false;
        }
        if (A(false).isEmpty()) {
            L.e("MDNSClient", "Not Valid Interface!!");
            return false;
        }
        if (this.f57036m.n()) {
            L.e("MDNSClient", "skip when pxc P2C connecting!!");
            return false;
        }
        if (this.f57036m.Z()) {
            L.e("MDNSClient", "skip when pxc C2P connected!!");
            return false;
        }
        if (h0.k(y()).l().n()) {
            L.e("MDNSClient", "skip when auto testing!!");
            return false;
        }
        String str2 = hVar.f57062g;
        if (str2 != null && !str2.isEmpty() && ClientVerify.isInRefuseList(str2)) {
            L.e("MDNSClient", "skip by in refuseList:" + str2);
            return false;
        }
        if (!this.f57036m.f57155m.p()) {
            L.d("MDNSClient", "skip connect when mdns is not ready");
            return false;
        }
        try {
            if (t(hVar.f57060e, hVar.f57063h, hVar.f57064i)) {
                if (hVar.f57056a.startsWith("wlan")) {
                    l2.j(net.easyconn.carman.common.base.x.a()).x(hVar.f57061f);
                } else if (hVar.f57056a.startsWith("p2p")) {
                    l2.j(net.easyconn.carman.common.base.x.a()).w(hVar.f57061f, "tryConnectToServer");
                }
                for (InetAddress inetAddress : inetAddressArr) {
                    int i7 = 3;
                    while (true) {
                        int iQ = Q(inetAddress, hVar.f57059d, hVar.f57057b, 500);
                        if (iQ == 1) {
                            return true;
                        }
                        if (iQ == -1) {
                            break;
                        }
                        int i8 = i7 - 1;
                        if (i7 <= 0) {
                            break;
                        }
                        i7 = i8;
                    }
                }
            }
        } catch (Exception e7) {
            L.e("MDNSClient", e7);
        }
        return false;
    }

    private int Q(InetAddress inetAddress, int i7, InetAddress inetAddress2, int i8) {
        L.cd("MDNSClient", "tryConnectToServer: serverAddress=" + inetAddress + " ,localHostAddress=" + inetAddress2 + " ,timeOut=" + i8);
        String hostAddress = inetAddress.getHostAddress();
        if (this.f57031h.contains(hostAddress)) {
            L.w("MDNSClient", "skip by in refuse IP list:" + hostAddress);
        } else if (this.f57032i.contains(hostAddress)) {
            L.w("MDNSClient", "skip by in car exit refuse IP list:" + hostAddress);
        } else {
            if (this.f57037n.get()) {
                L.e("MDNSClient", "return because onTryConnectToServer");
                return -1;
            }
            this.f57037n.set(true);
            String str = "connect to " + hostAddress + ':' + i7;
            Socket socket = new Socket();
            try {
                if (inetAddress2 != null) {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress2, 0);
                    try {
                        socket.bind(inetSocketAddress);
                    } catch (Throwable th) {
                        L.e("MDNSClient", th);
                    }
                    str = ((Object) str) + " bind to " + inetSocketAddress;
                }
                Network network = this.f57039p;
                if (network != null) {
                    network.bindSocket(socket);
                }
                socket.connect(new InetSocketAddress(inetAddress, i7), i8);
                socket.setSoTimeout(i8);
                OutputStream outputStream = socket.getOutputStream();
                f fVar = new f(y());
                fVar.sendCmd(outputStream);
                a1 a1VarWaitResponse = fVar.waitResponse(socket.getInputStream());
                L.cd("MDNSClient", ((Object) str) + " respone:" + a1VarWaitResponse);
                if (a1VarWaitResponse != a1.OK) {
                    return 0;
                }
                int responseCmdType = fVar.getResponseCmdType();
                fVar.b(hostAddress);
                if (responseCmdType != fVar.getCMD() + 1) {
                    return 0;
                }
                fVar.onResponse();
                if (!fVar.a()) {
                    return 0;
                }
                this.f57036m.f57155m.j();
                return 1;
            } catch (IOException e7) {
                L.cd("MDNSClient", "==>" + e7.getMessage() + "," + inetAddress.getHostAddress() + ":" + i7);
                return 0;
            } catch (Exception e8) {
                L.e("MDNSClient", "tryConnectToServer: " + e8);
            } finally {
                this.f57037n.set(false);
                if (!socket.isClosed()) {
                    try {
                        socket.close();
                    } catch (IOException e9) {
                        L.e("MDNSClient", e9);
                    }
                }
            }
        }
        return -1;
    }

    public static boolean t(String str, String str2, String str3) {
        if (BuildConfigBridge.getImpl().isPipeSdk() || BuildConfigBridge.getImpl().isSdk() || BuildConfigBridge.getImpl().isVivo() || BuildConfigBridge.getImpl().isMotoTool()) {
            return true;
        }
        String packageName = y().getPackageName();
        if (packageName == null || packageName.length() <= 0) {
            L.e("MDNSClient", "canConnect return false currentPackageName:" + packageName);
            return false;
        }
        if ("net.easyconn.carman.qr".equals(packageName) || kotlin.text.m.v(packageName, str, true) || kotlin.text.m.v("net.easyconn.carman.neutral", str, true)) {
            return true;
        }
        L.d("MDNSClient", "canBuildNetwork() servicePackageName:" + str + ", currentPackageName: " + packageName + ", flavor: " + str3 + ", channel: " + str2);
        return ECP_C2P_CLIENT_INFO.k(str3, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Context y() {
        return net.easyconn.carman.common.base.x.a().getApplicationContext();
    }

    public final boolean F() {
        return !this.f57031h.isEmpty();
    }

    public final synchronized void G(Context context) {
        if (this.f57035l != null) {
            return;
        }
        L.ps("MDNSClient", "init() context: " + context + ", context(): " + y());
        this.f57034k = NetworkInfo.State.UNKNOWN;
        this.f57035l = new d();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.supplicant.CONNECTION_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_AP_STATE_CHANGED");
        y().registerReceiver(this.f57035l, intentFilter);
    }

    public void H(Network network) {
        L.d("MDNSClient", "setApNetwork: " + network);
        this.f57039p = network;
    }

    public void I() {
        this.f57038o.removeMessages(3);
        this.f57038o.sendEmptyMessageDelayed(3, 500L);
    }

    public void K() {
        if (!this.f57040q || this.f57042s > 0) {
            return;
        }
        this.f57043t.post(this.f57044u);
    }

    public final synchronized void L() {
        L.cd("MDNSClient", "stop() ");
        if (this.f57038o != null) {
            this.f57025b.f(0);
            this.f57038o.removeCallbacksAndMessages(null);
            this.f57038o.sendEmptyMessageDelayed(4, 500L);
        }
    }

    public void N() {
        L.d("MDNSClient", "stopTimer()  timeout");
        this.f57042s = 0;
        this.f57043t.removeCallbacks(this.f57044u);
    }

    public final boolean O(InetAddress inetAddress, int i7, InetAddress inetAddress2) {
        return Q(inetAddress, i7, inetAddress2, 3000) != 1;
    }

    public final void s(String str) {
        synchronized (this.f57031h) {
            try {
                if (!this.f57031h.contains(str)) {
                    this.f57031h.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f57030g) {
            this.f57030g.clear();
        }
    }

    public final void u() {
        synchronized (this.f57032i) {
            this.f57032i.clear();
        }
    }

    public final void v() {
        synchronized (this.f57031h) {
            this.f57031h.clear();
        }
    }

    public final boolean w(InetAddress inetAddress, int i7, String str) {
        try {
            h hVar = new h("ap", new InetAddress[]{inetAddress}, i7, "", "ap", "", "", "", "");
            if (str != null) {
                hVar.f57057b = B(str);
            }
            synchronized (this.f57030g) {
                this.f57030g.clear();
                this.f57030g.add(hVar);
            }
            L.d("MDNSClient", "connectByAp() mConnectHandler:" + this.f57038o + SearchAddress.SEPARATOR + hVar);
            e eVar = this.f57038o;
            if (eVar == null) {
                return P(hVar, "connectByAp");
            }
            eVar.removeCallbacksAndMessages(null);
            this.f57038o.post(this.f57026c);
            return true;
        } catch (IOException e7) {
            L.e("MDNSClient", e7);
            return false;
        }
    }

    public final boolean x(InetAddress inetAddress, int i7, String str) {
        try {
            h hVar = new h("p2p", new InetAddress[]{inetAddress}, i7, "", "p2p", "", "", "", "");
            if (str != null) {
                hVar.f57057b = B(str);
            }
            synchronized (this.f57030g) {
                this.f57030g.clear();
                this.f57030g.add(hVar);
            }
            L.d("MDNSClient", "connectnByWiFiDirect() mConnectHandler:" + this.f57038o + SearchAddress.SEPARATOR + hVar);
            e eVar = this.f57038o;
            if (eVar == null) {
                return P(hVar, "connectnByWiFiDirect");
            }
            eVar.removeCallbacksAndMessages(null);
            this.f57038o.post(this.f57026c);
            return true;
        } catch (IOException e7) {
            L.e("MDNSClient", e7);
            return false;
        }
    }

    public void z() {
        L.ps("MDNSClient", "executeDiscoverDelay()");
        this.f57038o.removeMessages(2);
        this.f57038o.removeMessages(3);
        this.f57038o.removeMessages(4);
        this.f57038o.sendEmptyMessageDelayed(2, 500L);
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f57056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InetAddress f57057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InetAddress[] f57058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f57059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f57060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f57061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f57062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f57063h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f57064i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f57065j;

        public h(String str, InetAddress[] inetAddressArr, int i7, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f57056a = str;
            this.f57058c = inetAddressArr;
            this.f57059d = i7;
            this.f57060e = str2;
            this.f57061f = str3;
            this.f57062g = str4;
            this.f57063h = str5;
            this.f57064i = str6;
            this.f57065j = str7;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            InetAddress[] inetAddressArr = hVar.f57058c;
            if (inetAddressArr.length != this.f57058c.length) {
                return false;
            }
            int length = inetAddressArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                if (!hVar.f57058c[i7].equals(this.f57058c[i7])) {
                    return false;
                }
            }
            return hVar.f57059d == this.f57059d;
        }

        public String toString() {
            return "ServerInfo{localHostName=" + this.f57056a + "localAddress=" + this.f57057b + ", addresses=" + Arrays.toString(this.f57058c) + ", port=" + this.f57059d + ", packageName='" + this.f57060e + "', ecName='" + this.f57061f + "', huid='" + this.f57062g + "', channel='" + this.f57063h + "', flavor='" + this.f57064i + "'}";
        }

        public h(String str, ServiceInfo serviceInfo) {
            this(str, serviceInfo.getInetAddresses(), serviceInfo.getPort(), serviceInfo.getPropertyString("packagename"), serviceInfo.getPropertyString("ec_name"), serviceInfo.getPropertyString("huid"), serviceInfo.getPropertyString("channel"), serviceInfo.getPropertyString("flavor"), serviceInfo.getPropertyString("huname"));
        }
    }
}
