package n4;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.net.wifi.p2p.WifiP2pDevice;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.common.base.n2;
import net.easyconn.carman.common.base.q1;
import net.easyconn.carman.common.base.u2;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.sdk_communication.a1;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.sdk_communication.s;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WifiHotspotUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static BluetoothSocket f53608d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f53605a = UUID.fromString("9f03b326-5d75-46f1-9a39-b71f144d1d97");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n4.b f53606b = n4.b.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f53607c = new d(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f53609e = 5;

    class a implements q1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f53610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OutputStream f53611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f53612c;

        a(InputStream inputStream, OutputStream outputStream, Context context) {
            this.f53610a = inputStream;
            this.f53611b = outputStream;
            this.f53612c = context;
        }

        @Override // net.easyconn.carman.common.base.q1.b
        public void a() {
            L.d("SdpBluetoothUtil", "joinGroupSuccess");
            net.easyconn.carman.ble_net.a.n().J(true);
            m.x(this.f53612c, this.f53610a, this.f53611b);
        }

        @Override // net.easyconn.carman.common.base.q1.b
        public void b() {
            L.d("SdpBluetoothUtil", "onCreateApSuccess");
            m.u(this.f53610a, this.f53611b, this.f53612c);
        }

        @Override // net.easyconn.carman.common.base.q1.b
        public void c(int i7) {
            L.d("SdpBluetoothUtil", "onCreateApFail");
            m.w(this.f53612c, String.valueOf(i7), this.f53611b);
        }
    }

    class b extends x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f53613a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(context);
            this.f53613a = str;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public int getCMD() {
            return -2147483616;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        protected int preRequest() {
            String str = this.f53613a;
            if (str != null) {
                this.mCmdBaseReq.j(str.getBytes());
            }
            return super.preRequest();
        }
    }

    class c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConnectivityManager f53614a;

        c(ConnectivityManager connectivityManager) {
            this.f53614a = connectivityManager;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            this.f53614a.bindProcessToNetwork(network);
            L.e("SdpBluetoothUtil", "bindProcessToNetwork " + network);
        }
    }

    private static class d implements BluetoothProfile.ServiceListener {
        private d() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i7, BluetoothProfile bluetoothProfile) {
            BluetoothAdapter defaultBluetoothAdapter;
            if (i7 == 2 || i7 == 1) {
                try {
                    if (m.f53606b.b()) {
                        L.w("SdpBluetoothUtil", "onServiceConnected() running");
                        if (defaultBluetoothAdapter != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
                    if (connectedDevices != null) {
                        Iterator<BluetoothDevice> it = connectedDevices.iterator();
                        while (it.hasNext()) {
                            L.d("SdpBluetoothUtil", String.format("onServiceConnected() profile:%s, device:%s", Integer.valueOf(i7), BluetoothUtil.toStr(it.next())));
                        }
                        m.f53606b.c(connectedDevices);
                        m.f53606b.e();
                    }
                } finally {
                    defaultBluetoothAdapter = BluetoothUtil.getDefaultBluetoothAdapter();
                    if (defaultBluetoothAdapter != null) {
                        defaultBluetoothAdapter.closeProfileProxy(i7, bluetoothProfile);
                    }
                }
            }
        }

        /* synthetic */ d(l lVar) {
            this();
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i7) {
        }
    }

    private static a1 A(Context context, InputStream inputStream, OutputStream outputStream, String str, String str2, String str3) throws Exception {
        ArrayList<NetworkInterface> arrayList;
        o4.b bVar = new o4.b(context);
        bVar.c(str);
        bVar.d(str2);
        bVar.b(str3);
        try {
            arrayList = Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (SocketException e7) {
            L.e("SdpBluetoothUtil", "findValidInterface " + e7);
            arrayList = new ArrayList();
        }
        for (NetworkInterface networkInterface : arrayList) {
            String displayName = networkInterface.getDisplayName();
            for (InterfaceAddress interfaceAddress : networkInterface.getInterfaceAddresses()) {
                InetAddress address = interfaceAddress.getAddress();
                if (address.isLoopbackAddress() || address.isAnyLocalAddress() || !(address instanceof Inet4Address)) {
                    L.v("SdpBluetoothUtil", "network name: " + displayName + " address: " + address);
                } else if (!kotlin.text.m.G(displayName, "oem", true) && !kotlin.text.m.G(displayName, "nm_", true) && !kotlin.text.m.G(displayName, "tun", true) && !kotlin.text.m.G(displayName, "qcom_", true) && !kotlin.text.m.G(displayName, "dummy", true) && !kotlin.text.m.G(displayName, "lo", true) && !kotlin.text.m.G(displayName, "ifb", true) && !kotlin.text.m.G(displayName, "sit", true) && !kotlin.text.m.G(displayName, "usb", true) && !kotlin.text.m.G(displayName, "tunl", true) && !kotlin.text.m.G(displayName, "bond", true) && !kotlin.text.m.G(displayName, "ccmni", true) && !StringsKt__StringsKt.L(displayName, "rmnet", true)) {
                    L.d("SdpBluetoothUtil", "network name: " + displayName + " address: " + address + " --- valid");
                    o4.b.a aVar = new o4.b.a();
                    aVar.f(displayName);
                    aVar.d(address.getHostAddress());
                    int networkPrefixLength = (-1) << (32 - interfaceAddress.getNetworkPrefixLength());
                    aVar.e((((byte) (((-16777216) & networkPrefixLength) >> 24)) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + (((byte) ((16711680 & networkPrefixLength) >> 16)) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + (((byte) ((65280 & networkPrefixLength) >> 8)) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + (((byte) (networkPrefixLength & 255)) & 255));
                    bVar.a(aVar);
                }
            }
        }
        bVar.sendCmd(outputStream);
        return bVar.waitResponse(inputStream);
    }

    private static void B() {
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
            L.d("SdpBluetoothUtil", "sleep interrupted");
        }
    }

    public static void i(final int i7, final InputStream inputStream, final OutputStream outputStream) {
        final Application applicationA = x.a();
        WifiHotspotUtils.checkConnectionInfo(new Runnable() { // from class: n4.k
            @Override // java.lang.Runnable
            public final void run() {
                m.n(inputStream, outputStream, applicationA, i7);
            }
        });
    }

    private static void j() {
        try {
            BluetoothSocket bluetoothSocket = f53608d;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
                f53608d = null;
                L.d("SdpBluetoothUtil", "closeSocket");
            }
        } catch (Exception e7) {
            L.e("SdpBluetoothUtil", e7);
        }
    }

    static synchronized JSONObject k(Context context, BluetoothDevice bluetoothDevice, String str, String str2, String str3) {
        a1 a1Var;
        if (bluetoothDevice.getBondState() != 12) {
            return null;
        }
        if (h0.k(context).m().n()) {
            return null;
        }
        BluetoothAdapter defaultBluetoothAdapter = BluetoothUtil.getDefaultBluetoothAdapter();
        if (defaultBluetoothAdapter == null) {
            return null;
        }
        if (!defaultBluetoothAdapter.isEnabled()) {
            return null;
        }
        L.d("SdpBluetoothUtil", "createRfcommSocketToServiceRecord() name:" + bluetoothDevice.getName() + ", mac:" + bluetoothDevice.getAddress());
        try {
            f53608d = bluetoothDevice.createRfcommSocketToServiceRecord(f53605a);
            L.d("SdpBluetoothUtil", "createRfcommSocketToServiceRecord() success");
            try {
                f53608d.connect();
                L.d("SdpBluetoothUtil", "socket connect success()");
            } catch (IOException unused) {
                L.d("SdpBluetoothUtil", "socket.connect() fail! ");
            }
            L.d("SdpBluetoothUtil", "getStream()");
            InputStream inputStream = f53608d.getInputStream();
            OutputStream outputStream = f53608d.getOutputStream();
            if (inputStream != null && outputStream != null) {
                int i7 = 3;
                a1 a1Var2 = null;
                while (true) {
                    a1Var = a1.OK;
                    if (a1Var2 == a1Var || i7 <= 0) {
                        break;
                    }
                    L.d("SdpBluetoothUtil", "Status : " + a1Var2);
                    o4.a aVar = new o4.a(context);
                    aVar.sendCmd(outputStream);
                    L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) wait response", Integer.valueOf(aVar.getCMD())));
                    a1 a1VarWaitResponse = aVar.waitResponse(inputStream);
                    if (a1VarWaitResponse != a1Var) {
                        L.e("SdpBluetoothUtil", "EBT_CONN_TYPE_P2C response " + a1VarWaitResponse);
                    }
                    L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> resp:%s", Integer.valueOf(aVar.getCMD()), a1VarWaitResponse));
                    BluetoothSocket bluetoothSocket = f53608d;
                    if (bluetoothSocket == null || !bluetoothSocket.isConnected()) {
                        L.d("SdpBluetoothUtil", "socket is not connected");
                        j();
                        return null;
                    }
                    B();
                    i7--;
                    a1Var2 = a1VarWaitResponse;
                }
                a1 a1VarA = A(context, inputStream, outputStream, str, str2, str3);
                if (a1VarA == a1Var) {
                    return t(context, inputStream, outputStream);
                }
                L.e("SdpBluetoothUtil", "EBT_P2C_CLIENT_INFO response " + a1VarA);
                j();
                return null;
            }
            L.d("SdpBluetoothUtil", "getStream() fail");
            j();
            return null;
        } catch (Exception e7) {
            j();
            L.e("SdpBluetoothUtil", e7);
            return null;
        }
    }

    public static boolean l(Context context, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m(context, str, str2);
        }
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.SSID = String.format("\"%s\"", str);
        wifiConfiguration.preSharedKey = String.format("\"%s\"", str2);
        str3.hashCode();
        if (str3.equals("WPA")) {
            wifiConfiguration.allowedKeyManagement.set(1);
        } else if (str3.equals("WPA2")) {
            wifiConfiguration.allowedKeyManagement.set(2);
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        int iAddNetwork = wifiManager.addNetwork(wifiConfiguration);
        wifiManager.disconnect();
        wifiManager.enableNetwork(iAddNetwork, true);
        wifiManager.reconnect();
        return true;
    }

    private static boolean m(Context context, String str, String str2) {
        WifiNetworkSpecifier.Builder builderA = n4.c.a();
        builderA.setSsid(str);
        builderA.setWpa2Passphrase(str2);
        WifiNetworkSpecifier wifiNetworkSpecifierBuild = builderA.build();
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1);
        builder.removeCapability(12);
        builder.setNetworkSpecifier(wifiNetworkSpecifierBuild);
        NetworkRequest networkRequestBuild = builder.build();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        connectivityManager.requestNetwork(networkRequestBuild, new c(connectivityManager));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(InputStream inputStream, OutputStream outputStream, Context context, int i7) {
        if (WifiHotspotUtils.validSsid()) {
            u(inputStream, outputStream, context);
        } else {
            q1.c().b(i7, new a(inputStream, outputStream, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Context context) {
        l2.j(context).D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(InputStream inputStream, OutputStream outputStream, Context context, int i7) {
        if (WifiHotspotUtils.validSsid()) {
            u(inputStream, outputStream, context);
        } else {
            i(i7, inputStream, outputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(BluetoothDevice bluetoothDevice, n4.a.C0269a c0269a) {
        n4.a aVar = new n4.a(bluetoothDevice, c0269a);
        L.d("SdpBluetoothUtil", "bluetoothP2pDevice: " + aVar);
        final Application applicationA = x.a();
        y2.q(applicationA).x(aVar);
        a3.h(applicationA);
        h0.k(applicationA).m().f57155m.r0(true);
        List<n2> listO = y2.q(applicationA).o();
        if (listO != null && !listO.isEmpty()) {
            for (n2 n2Var : listO) {
                String strE = c0269a.e();
                if (strE != null && strE.equalsIgnoreCase(n2Var.b())) {
                    String strC = c0269a.c();
                    WifiP2pDevice wifiP2pDeviceD = n2Var.d();
                    if (strC == null || strC.isEmpty()) {
                        u2.x(applicationA).r(applicationA, wifiP2pDeviceD, false);
                        return;
                    } else if (strC.equalsIgnoreCase(wifiP2pDeviceD.deviceAddress)) {
                        u2.x(applicationA).r(applicationA, wifiP2pDeviceD, false);
                        return;
                    } else {
                        L.e("SdpBluetoothUtil", "name is same ,but mac is different!");
                        return;
                    }
                }
            }
        }
        L.e("SdpBluetoothUtil", "not find connecting device, startP2pScan");
        BuildConfigBridge.getImpl().runOnP2PScanPermissionGrant(new Runnable() { // from class: n4.j
            @Override // java.lang.Runnable
            public final void run() {
                m.o(applicationA);
            }
        });
    }

    static void s(Context context, final BluetoothDevice bluetoothDevice, JSONObject jSONObject) {
        if (jSONObject == null) {
            L.e("SdpBluetoothUtil", "onReceiveWifiInfoFromSdp() wifiJsonInfo null");
            return;
        }
        if (jSONObject.optInt("status", -100) != 1) {
            return;
        }
        final n4.a.C0269a c0269aA = n4.a.C0269a.a(jSONObject.optJSONObject("carNetDeviceInfo"));
        L.d("SdpBluetoothUtil", "carNetDeviceInfo: " + c0269aA);
        if (c0269aA == null) {
            L.d("SdpBluetoothUtil", "carNetDeviceInfo null");
            return;
        }
        if (s.t(jSONObject.optString("packagename"), jSONObject.optString("channel"), Integer.toString(jSONObject.optInt("flavor")))) {
            ClientVerify.agree(context, jSONObject.optString("HUName"), jSONObject.optString(BaseCoverLayout.ADD_COVER_FROM_HUID));
            int iD = c0269aA.d();
            if (iD == 8) {
                net.easyconn.carman.j.p(new Runnable() { // from class: n4.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.r(bluetoothDevice, c0269aA);
                    }
                });
            } else if (iD == 1 || iD == 2) {
                l(context, c0269aA.g(), c0269aA.f(), c0269aA.b());
            }
        }
    }

    private static JSONObject t(final Context context, final InputStream inputStream, final OutputStream outputStream) throws Exception {
        while (true) {
            o4.e eVar = new o4.e(context);
            eVar.sendCmd(outputStream);
            a1 a1VarWaitResponse = eVar.waitResponse(inputStream);
            L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> resp:%s", Integer.valueOf(eVar.getCMD()), a1VarWaitResponse));
            if (a1VarWaitResponse != a1.OK) {
                L.e("SdpBluetoothUtil", "EBT_P2C_CLIENT_INFO response " + a1VarWaitResponse);
                return null;
            }
            String strA = eVar.a();
            L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "receive (0x%08X) <<<<<<<<<<<<<<<<<<<<<< resp:%s", Integer.valueOf(eVar.getCMD()), strA));
            if (strA == null || strA.isEmpty()) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(strA);
                int iOptInt = jSONObject.optInt("status", -100);
                final int iOptInt2 = jSONObject.optInt("phoneApFrequency", 0);
                if (iOptInt != -1) {
                    if (iOptInt == 2) {
                        try {
                            q1 q1VarC = q1.c();
                            if (!q1VarC.f()) {
                                q1.c().d();
                                WifiHotspotUtils.initCreateApType();
                                L.d("SdpBluetoothUtil", "SdpApManager initialized");
                            }
                            q1VarC.a();
                            if (q1VarC.e()) {
                                if (h0.k(x.a()).m().n()) {
                                    return null;
                                }
                                WifiHotspotUtils.initCreateApInfo(new Runnable() { // from class: n4.i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        m.q(inputStream, outputStream, context, iOptInt2);
                                    }
                                }, true, iOptInt2);
                            }
                            Thread.sleep(2000L);
                        } catch (Throwable th) {
                            L.e("SdpBluetoothUtil", "buildNetUsePhoneAp error:" + th.getMessage());
                            v(context, th.getMessage(), outputStream);
                        }
                    } else {
                        if (iOptInt == 1 || iOptInt == 0) {
                            return jSONObject;
                        }
                        L.e("SdpBluetoothUtil", "unknow status:" + iOptInt);
                    }
                    return null;
                }
                Thread.sleep(1000L);
            } catch (JSONException e7) {
                L.d("SdpBluetoothUtil", "processRequestBuildNet error:" + e7.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(InputStream inputStream, OutputStream outputStream, Context context) {
        try {
            String wifiHotspotSsid = WifiHotspotUtils.getWifiHotspotSsid();
            String wifiHotspotPwd = WifiHotspotUtils.getWifiHotspotPwd();
            String auth = WifiHotspotUtils.getAuth();
            String wifiHotspotIp = WifiHotspotUtils.getWifiHotspotIp();
            o4.c cVar = new o4.c(context);
            cVar.d(wifiHotspotSsid);
            cVar.c(wifiHotspotPwd);
            cVar.a(auth);
            cVar.b(wifiHotspotIp);
            cVar.sendCmd(outputStream);
            L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> resp:%s", Integer.valueOf(cVar.getCMD()), cVar));
            a1 a1VarWaitResponse = cVar.waitResponse(inputStream);
            if (a1VarWaitResponse != a1.OK) {
                L.e("SdpBluetoothUtil", "EBT_P2C_NOTIFY_AP_INFO response " + a1VarWaitResponse);
            }
            L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "receive (0x%08X) <<<<<<<<<<<<<<<<<<<<<< resp:%s", Integer.valueOf(cVar.getCMD()), a1VarWaitResponse));
        } catch (Exception e7) {
            L.e("SdpBluetoothUtil", "e1 = " + e7);
            w(context, e7.getMessage(), outputStream);
        }
    }

    private static void v(Context context, String str, OutputStream outputStream) throws Exception {
        b bVar = new b(context, str);
        bVar.sendCmd(outputStream);
        L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> msg:%s", Integer.valueOf(bVar.getCMD()), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(Context context, String str, OutputStream outputStream) {
        try {
            v(context, str, outputStream);
        } catch (Exception e7) {
            L.e("SdpBluetoothUtil", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void x(Context context, InputStream inputStream, OutputStream outputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e7) {
                L.e("SdpBluetoothUtil", e7);
                return;
            }
        }
        if (outputStream != null) {
            outputStream.close();
        }
        j();
    }

    public static synchronized void y(BluetoothDevice bluetoothDevice) {
        n4.b bVar = f53606b;
        if (bVar.b()) {
            L.w("SdpBluetoothUtil", "sendBuildNetSucceedToCar() running");
            return;
        }
        if (bluetoothDevice != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bluetoothDevice);
            bVar.c(arrayList);
            bVar.d(true);
            bVar.e();
        }
    }

    static void z(Context context, BluetoothDevice bluetoothDevice) {
        BluetoothAdapter defaultBluetoothAdapter;
        if (BuildConfigBridge.getImpl().isNeutral() && bluetoothDevice != null && bluetoothDevice.getBondState() == 12 && !h0.k(context).m().n() && (defaultBluetoothAdapter = BluetoothUtil.getDefaultBluetoothAdapter()) != null && defaultBluetoothAdapter.isEnabled()) {
            L.d("SdpBluetoothUtil", "getWifiDirectInfo name=" + bluetoothDevice.getName() + " address " + bluetoothDevice.getAddress());
            try {
                BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(f53605a);
                try {
                    bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                    InputStream inputStream = bluetoothSocketCreateRfcommSocketToServiceRecord.getInputStream();
                    OutputStream outputStream = bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream();
                    o4.a aVar = new o4.a(context);
                    aVar.sendCmd(outputStream);
                    a1 a1VarWaitResponse = aVar.waitResponse(inputStream);
                    if (a1VarWaitResponse != a1.OK) {
                        L.e("SdpBluetoothUtil", "EBT_CONN_TYPE_P2C response " + a1VarWaitResponse);
                        bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                        return;
                    }
                    L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> resp:%s", Integer.valueOf(aVar.getCMD()), a1VarWaitResponse));
                    o4.d dVar = new o4.d(context);
                    dVar.sendCmd(outputStream);
                    L.d("SdpBluetoothUtil", String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> resp:%s", Integer.valueOf(dVar.getCMD()), dVar.waitResponse(inputStream)));
                    bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                } catch (Throwable th) {
                    if (bluetoothSocketCreateRfcommSocketToServiceRecord != null) {
                        try {
                            bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e7) {
                L.e("SdpBluetoothUtil", e7);
            }
        }
    }
}
