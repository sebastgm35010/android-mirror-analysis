package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiManager$LocalOnlyHotspotCallback;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.common.base.y2;

/* JADX INFO: loaded from: classes8.dex */
public class WifiHotspotUtils {
    public static final int CREATE_TYPE_CUS = 1;
    public static final int CREATE_TYPE_LESS_8 = 2;
    public static final int CREATE_TYPE_NOR = 0;
    public static final int CREATE_TYPE_P = 3;
    private static String auth = "WPA2";
    private static StatusCallback callback = null;
    private static WifiP2pManager.Channel channel = null;
    private static boolean creatingAP = false;
    private static WifiManager.LocalOnlyHotspotReservation hotspotReservation = null;
    private static String ip = "";
    public static String mChannel = "";
    public static int mCreateType = 0;
    private static boolean mSupportIP = false;
    private static final Handler mainHandler = new AnonymousClass5(Looper.getMainLooper());
    private static int phoneApFrequency = 0;
    private static String pwd = "";
    private static String ssid = "";
    private static int tryTimes;
    public static WifiConfiguration wifiConfiguration;
    private static WifiP2pManager wifiP2pManager;

    /* JADX INFO: renamed from: net.easyconn.carman.utils.WifiHotspotUtils$5, reason: invalid class name */
    class AnonymousClass5 extends Handler {
        AnonymousClass5(Looper looper) {
            super(looper);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$handleMessage$0(WifiP2pInfo wifiP2pInfo) {
            L.d("WifiHotspotUtils", "onConnectionInfoAvailable  wifiP2pInfo = " + GsonUtils.toJson(wifiP2pInfo) + ",tryTimes = " + WifiHotspotUtils.tryTimes);
            if (wifiP2pInfo != null) {
                if (WifiHotspotUtils.callback != null) {
                    WifiHotspotUtils.callback.createSuccess();
                }
                int unused = WifiHotspotUtils.tryTimes = 0;
            } else {
                WifiHotspotUtils.access$308();
                if (WifiHotspotUtils.tryTimes < 3) {
                    WifiHotspotUtils.mainHandler.removeMessages(1);
                    WifiHotspotUtils.mainHandler.sendEmptyMessageDelayed(1, 2000L);
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            if (message.what != 1 || WifiHotspotUtils.tryTimes >= 3) {
                return;
            }
            WifiHotspotUtils.wifiP2pManager.requestConnectionInfo(WifiHotspotUtils.channel, new WifiP2pManager.ConnectionInfoListener() { // from class: net.easyconn.carman.utils.b2
                @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
                public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
                    WifiHotspotUtils.AnonymousClass5.lambda$handleMessage$0(wifiP2pInfo);
                }
            });
        }
    }

    public interface OnResultListener {
        void onResult(boolean z6);
    }

    public interface StatusCallback {
        void createFailed();

        void createFailed(int i7);

        void createSuccess();

        default void onlyCallBackSuccess() {
        }
    }

    static /* synthetic */ int access$308() {
        int i7 = tryTimes;
        tryTimes = i7 + 1;
        return i7;
    }

    public static void checkConnectionInfo(final Runnable runnable) {
        WifiP2pManager.Channel channel2;
        WifiP2pManager wifiP2pManager2 = wifiP2pManager;
        if (wifiP2pManager2 == null || (channel2 = channel) == null) {
            runnable.run();
        } else {
            wifiP2pManager2.requestConnectionInfo(channel2, new WifiP2pManager.ConnectionInfoListener() { // from class: net.easyconn.carman.utils.a2
                @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
                public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
                    WifiHotspotUtils.lambda$checkConnectionInfo$0(runnable, wifiP2pInfo);
                }
            });
        }
    }

    public static void clearApInfo() {
        L.ps("WifiHotspotUtils", "clearApInfo");
        closeWifiHotspot();
        creatingAP = false;
        wifiConfiguration = null;
        ssid = "";
        pwd = "";
    }

    public static void clearWaitSendHotsSport() {
        L.d("WifiHotspotUtils", "clearWaitSendHotsSport");
        mainHandler.removeMessages(1);
    }

    private static void closeWifiHotspot() {
        int i7 = mCreateType;
        if (i7 == 0 || i7 == 1 || i7 == 3) {
            return;
        }
        L.d("WifiHotspotUtils", "closeWifiHotspot()");
        WifiManager wifiManager = (WifiManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService("wifi");
        try {
            Method method = wifiManager.getClass().getMethod("getWifiApConfiguration", new Class[0]);
            method.setAccessible(true);
            wifiManager.getClass().getMethod("setWifiApEnabled", WifiConfiguration.class, Boolean.TYPE).invoke(wifiManager, (WifiConfiguration) method.invoke(wifiManager, new Object[0]), Boolean.FALSE);
        } catch (Exception e7) {
            e7.printStackTrace();
            L.e("WifiHotspotUtils", "closeWifiHotspot() e = " + e7.toString());
        }
    }

    @RequiresApi(api = 26)
    @SuppressLint({"MissingPermission"})
    public static void createAP_p() {
        L.d("WifiHotspotUtils", "createAP_p()");
        try {
            ((WifiManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService("wifi")).startLocalOnlyHotspot(new WifiManager$LocalOnlyHotspotCallback() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.7
                public void onFailed(int i7) {
                    super.onFailed(i7);
                    L.e("WifiHotspotUtils", "createAp onFailed reason = " + i7);
                    if (WifiHotspotUtils.callback != null) {
                        WifiHotspotUtils.callback.createFailed();
                    }
                    boolean unused = WifiHotspotUtils.creatingAP = false;
                    WifiHotspotUtils.clearApInfo();
                }

                public void onStarted(WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation) {
                    super.onStarted(localOnlyHotspotReservation);
                    L.d("WifiHotspotUtils", "createAp onStarted()");
                    WifiManager.LocalOnlyHotspotReservation unused = WifiHotspotUtils.hotspotReservation = localOnlyHotspotReservation;
                    WifiConfiguration wifiConfiguration2 = localOnlyHotspotReservation.getWifiConfiguration();
                    WifiHotspotUtils.wifiConfiguration = wifiConfiguration2;
                    String unused2 = WifiHotspotUtils.ssid = wifiConfiguration2.SSID;
                    String unused3 = WifiHotspotUtils.pwd = WifiHotspotUtils.wifiConfiguration.preSharedKey;
                    if (WifiHotspotUtils.wifiConfiguration.allowedProtocols.isEmpty() || WifiHotspotUtils.wifiConfiguration.allowedProtocols.get(0)) {
                        String unused4 = WifiHotspotUtils.auth = "WPA";
                    } else if (WifiHotspotUtils.wifiConfiguration.allowedProtocols.get(1)) {
                        String unused5 = WifiHotspotUtils.auth = "WPA2";
                    }
                    L.d("WifiHotspotUtils", String.format("wifiConfiguration auth = %s ssid = %s pwd = %s", WifiHotspotUtils.auth, WifiHotspotUtils.ssid, WifiHotspotUtils.pwd));
                    if (WifiHotspotUtils.callback != null) {
                        WifiHotspotUtils.callback.createSuccess();
                    }
                    boolean unused6 = WifiHotspotUtils.creatingAP = false;
                    WifiHotspotUtils.printHotspotMode(WifiHotspotUtils.wifiConfiguration);
                }

                public void onStopped() {
                    super.onStopped();
                    L.d("WifiHotspotUtils", "createAp onStopped()");
                    boolean unused = WifiHotspotUtils.creatingAP = false;
                }
            }, null);
        } catch (Exception e7) {
            L.e("WifiHotspotUtils", "createAp() e = " + e7.toString());
            creatingAP = false;
        }
    }

    @RequiresApi(api = 26)
    @SuppressLint({"MissingPermission"})
    public static void createAp() {
        L.d("WifiHotspotUtils", "createAp() creatingAP = " + creatingAP);
        if (creatingAP) {
            return;
        }
        creatingAP = true;
        createAP_p();
    }

    private static void createApLess8() {
        L.d("WifiHotspotUtils", "createApLess8() creatingAP = " + creatingAP);
        if (creatingAP) {
            return;
        }
        creatingAP = true;
        WifiManager wifiManager = (WifiManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService("wifi");
        try {
            if (wifiManager.isWifiEnabled()) {
                wifiManager.setWifiEnabled(false);
            }
        } catch (Exception e7) {
            L.e("WifiHotspotUtils", e7);
        }
        WifiConfiguration wifiConfiguration2 = new WifiConfiguration();
        wifiConfiguration = wifiConfiguration2;
        wifiConfiguration2.SSID = "DIRECT-xy-custom";
        wifiConfiguration2.preSharedKey = "11111111";
        wifiConfiguration2.hiddenSSID = true;
        wifiConfiguration2.allowedAuthAlgorithms.set(0);
        wifiConfiguration.allowedGroupCiphers.set(2);
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(1);
        wifiConfiguration.allowedGroupCiphers.set(3);
        wifiConfiguration.allowedPairwiseCiphers.set(2);
        WifiConfiguration wifiConfiguration3 = wifiConfiguration;
        wifiConfiguration3.status = 2;
        if (wifiConfiguration3.allowedProtocols.isEmpty() || wifiConfiguration.allowedProtocols.get(0)) {
            auth = "WPA";
        } else if (wifiConfiguration.allowedProtocols.get(1)) {
            auth = "WPA2";
        }
        try {
            if (((Boolean) wifiManager.getClass().getMethod("setWifiApEnabled", WifiConfiguration.class, Boolean.TYPE).invoke(wifiManager, wifiConfiguration, Boolean.TRUE)).booleanValue()) {
                L.d("WifiHotspotUtils", "热点已开启 SSID: DIRECT-xy-custom p@w@d: 11111111");
                StatusCallback statusCallback = callback;
                if (statusCallback != null) {
                    statusCallback.createSuccess();
                }
            } else {
                L.e("WifiHotspotUtils", "创建热点失败");
                StatusCallback statusCallback2 = callback;
                if (statusCallback2 != null) {
                    statusCallback2.createFailed();
                }
            }
            creatingAP = false;
        } catch (Exception e8) {
            e8.printStackTrace();
            L.e("WifiHotspotUtils", "创建热点失败");
            creatingAP = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public static void createApLessQ_p() {
        L.d("WifiHotspotUtils", "createApLessQ_p");
        wifiP2pManager.createGroup(channel, new WifiP2pManager.ActionListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.6
            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onFailure(int i7) {
                L.e("WifiHotspotUtils", "createApLessQ_p onFailure ：" + i7);
                if (WifiHotspotUtils.callback != null) {
                    WifiHotspotUtils.callback.createFailed();
                }
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onSuccess() {
                L.d("WifiHotspotUtils", "createApLessQ_p onSuccess");
                if (WifiHotspotUtils.callback != null) {
                    WifiHotspotUtils.callback.onlyCallBackSuccess();
                }
            }
        });
    }

    private static void createApP() {
        if (!a3.f54188b) {
            y2.q(net.easyconn.carman.common.base.x.a()).D(new Runnable() { // from class: net.easyconn.carman.utils.y1
                @Override // java.lang.Runnable
                public final void run() {
                    WifiHotspotUtils.createApLessQ_p();
                }
            });
        } else {
            L.d("WifiHotspotUtils", "mWifiDirectConnected =  true");
            removeGroupP();
        }
    }

    @RequiresApi(api = 29)
    private static void createCustomAP() {
        if (!a3.f54188b) {
            y2.q(net.easyconn.carman.common.base.x.a()).D(new Runnable() { // from class: net.easyconn.carman.utils.u1
                @Override // java.lang.Runnable
                public final void run() {
                    WifiHotspotUtils.createCustomAP_p();
                }
            });
        } else {
            L.d("WifiHotspotUtils", "mWifiDirectConnected =  true");
            removeGroup(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 29)
    @SuppressLint({"MissingPermission"})
    public static void createCustomAP_p() {
        L.d("WifiHotspotUtils", "createCustomAP() creatingAP = " + creatingAP);
        if (creatingAP) {
            return;
        }
        ssid = "DIRECT-xy-custom";
        pwd = "11111111";
        creatingAP = true;
        WifiP2pConfig.Builder passphrase = t1.a().setNetworkName(ssid).setPassphrase(pwd);
        L.d("WifiHotspotUtils", "isNeedBuildApOnAppStart: " + net.easyconn.carman.ble_net.a.n().t() + ", phoneApFrequency: " + phoneApFrequency);
        if (isBleFord()) {
            L.d("WifiHotspotUtils", "isBleFord");
            passphrase.setGroupOperatingFrequency(5745);
        } else {
            int i7 = phoneApFrequency;
            if (i7 > 0) {
                passphrase.setGroupOperatingFrequency(i7);
                L.d("WifiHotspotUtils", "create ap frequency is: " + phoneApFrequency);
            } else {
                passphrase.setGroupOperatingBand(2);
            }
        }
        WifiP2pConfig wifiP2pConfigBuild = passphrase.build();
        try {
            String strGenerateNetworkName = TextUtils.isEmpty(net.easyconn.carman.ble_net.a.n().p()) ? WifiApUtils.generateNetworkName() : net.easyconn.carman.ble_net.a.n().p();
            Field declaredField = WifiP2pConfig.class.getDeclaredField("networkName");
            declaredField.setAccessible(true);
            declaredField.set(wifiP2pConfigBuild, strGenerateNetworkName);
            ssid = strGenerateNetworkName;
        } catch (Exception e7) {
            L.e("WifiHotspotUtils", e7);
        }
        try {
            String strGeneratePassphrase = TextUtils.isEmpty(net.easyconn.carman.ble_net.a.n().o()) ? WifiApUtils.generatePassphrase() : net.easyconn.carman.ble_net.a.n().o();
            Field declaredField2 = WifiP2pConfig.class.getDeclaredField("passphrase");
            declaredField2.setAccessible(true);
            declaredField2.set(wifiP2pConfigBuild, strGeneratePassphrase);
            pwd = strGeneratePassphrase;
        } catch (Exception e8) {
            L.e("WifiHotspotUtils", e8);
        }
        wifiP2pManager.requestGroupInfo(channel, new WifiP2pManager.GroupInfoListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.2
            @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
            public void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
                L.d("WifiHotspotUtils", "wifiP2pGroup = " + GsonUtils.toJson(wifiP2pGroup));
            }
        });
        wifiP2pManager.requestConnectionInfo(channel, new WifiP2pManager.ConnectionInfoListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.3
            @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
            public void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
                L.d("WifiHotspotUtils", "onConnectionInfoAvailable  wifiP2pInfo = " + GsonUtils.toJson(wifiP2pInfo));
            }
        });
        wifiP2pManager.createGroup(channel, wifiP2pConfigBuild, new WifiP2pManager.ActionListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.4
            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onFailure(int i8) {
                L.e("WifiHotspotUtils", "createApGroup onFailure int = " + i8 + "， model = " + Build.MODEL + ",version = " + Build.VERSION.SDK_INT);
                if (WifiHotspotUtils.callback != null) {
                    WifiHotspotUtils.callback.createFailed(i8);
                }
                boolean unused = WifiHotspotUtils.creatingAP = false;
                if (BuildConfigBridge.getImpl().getProjectionType() == net.easyconn.carman.common.base.h1.VIRTUAL_MAP.f() && i8 == 0) {
                    String unused2 = WifiHotspotUtils.ssid = "";
                    String unused3 = WifiHotspotUtils.pwd = "";
                    WifiHotspotUtils.createApLessQ_p();
                }
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onSuccess() {
                boolean unused = WifiHotspotUtils.creatingAP = false;
                L.d("WifiHotspotUtils", "CreateGroup ssid : " + WifiHotspotUtils.ssid + ", pwd: " + WifiHotspotUtils.pwd);
                int unused2 = WifiHotspotUtils.tryTimes = 0;
                WifiHotspotUtils.mainHandler.sendEmptyMessageDelayed(1, 2000L);
            }
        });
    }

    @SuppressLint({"NewApi"})
    public static synchronized void createHotspot(StatusCallback statusCallback) {
        try {
            callback = statusCallback;
            L.d("WifiHotspotUtils", "mCreateType == " + mCreateType);
            int i7 = mCreateType;
            if (i7 == 0) {
                createAp();
            } else if (i7 == 3) {
                createApP();
            } else if (i7 == 1) {
                createCustomAP();
            } else if (i7 == 2) {
                createApLess8();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String getAuth() {
        return auth;
    }

    public static String getChannel() {
        return TextUtils.isEmpty(mChannel) ? SpUtil.getString(net.easyconn.carman.common.base.x.a(), "wifi_hotspot_channel", "") : mChannel;
    }

    public static WifiManager.LocalOnlyHotspotReservation getHotspotReservation() {
        return hotspotReservation;
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    public static String getMac() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b7 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b7)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "02:00:00:00:00:00";
        } catch (Exception unused) {
            return "02:00:00:00:00:00";
        }
    }

    public static void getPreApSsidSameWithNow(final OnResultListener onResultListener) {
        boolean zIs5GHzBandSupported = ((WifiManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService("wifi")).is5GHzBandSupported();
        if (Build.VERSION.SDK_INT < 29 || !zIs5GHzBandSupported) {
            return;
        }
        if (wifiP2pManager == null) {
            initCreateApType();
        }
        WifiP2pManager wifiP2pManager2 = wifiP2pManager;
        if (wifiP2pManager2 != null) {
            wifiP2pManager2.requestGroupInfo(channel, new WifiP2pManager.GroupInfoListener() { // from class: net.easyconn.carman.utils.z1
                @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                public final void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
                    WifiHotspotUtils.lambda$getPreApSsidSameWithNow$1(onResultListener, wifiP2pGroup);
                }
            });
        } else if (onResultListener != null) {
            onResultListener.onResult(false);
        }
    }

    public static boolean getSupportIP() {
        return mSupportIP;
    }

    public static WifiConfiguration getWifiConfiguration() {
        return wifiConfiguration;
    }

    public static String getWifiHotspotIp() {
        return ip;
    }

    public static String getWifiHotspotPwd() {
        return pwd;
    }

    public static String getWifiHotspotSsid() {
        return ssid;
    }

    public static WifiP2pManager getWifiP2pManager() {
        return wifiP2pManager;
    }

    public static synchronized void initCreateApInfo(@NonNull Runnable runnable) {
        initCreateApInfo(runnable, 0);
    }

    public static void initCreateApType() {
        int i7 = Build.VERSION.SDK_INT;
        boolean zIs5GHzBandSupported = ((WifiManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService("wifi")).is5GHzBandSupported();
        L.d("WifiHotspotUtils", "support5G = " + zIs5GHzBandSupported);
        if (i7 >= 26) {
            WifiP2pManager wifiP2pManager2 = (WifiP2pManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService(WifiP2pManager.class);
            wifiP2pManager = wifiP2pManager2;
            channel = wifiP2pManager2.initialize(net.easyconn.carman.common.base.x.a(), Looper.getMainLooper(), new WifiP2pManager.ChannelListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.1
                @Override // android.net.wifi.p2p.WifiP2pManager.ChannelListener
                public void onChannelDisconnected() {
                    L.d("WifiHotspotUtils", "onChannelDisconnected");
                }
            });
            if (i7 >= 29 && zIs5GHzBandSupported) {
                L.d("WifiHotspotUtils", " CREATE_TYPE_CUS;");
                mCreateType = 1;
            } else if (i7 == 28) {
                L.d("WifiHotspotUtils", " CREATE_TYPE_P;");
                mCreateType = 3;
            } else {
                L.d("WifiHotspotUtils", " CREATE_TYPE_NOR;");
                mCreateType = 3;
            }
        } else {
            L.d("WifiHotspotUtils", " CREATE_TYPE_LESS_8;");
            mCreateType = 2;
        }
        SpUtil.put(net.easyconn.carman.common.base.x.a(), SPConstant.SP_BLE_NET_LOCAL_AP_TYPE, Integer.valueOf(mCreateType));
    }

    private static boolean isBleFord() {
        mChannel = getChannel();
        L.d("WifiHotspotUtils", "isBleFord = " + mChannel);
        return ChannelUtil.FORD.equals(mChannel) || ChannelUtil.FORD03.equals(mChannel) || ChannelUtil.NJFORD01.equals(mChannel);
    }

    public static boolean isQType() {
        return mCreateType == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkConnectionInfo$0(Runnable runnable, WifiP2pInfo wifiP2pInfo) {
        InetAddress inetAddress;
        if (wifiP2pInfo == null || (inetAddress = wifiP2pInfo.groupOwnerAddress) == null) {
            L.d("WifiHotspotUtils", "checkConnectionInfo cannot get ip");
        } else {
            ip = inetAddress.getHostAddress();
            L.d("WifiHotspotUtils", "checkConnectionInfo ip: " + ip);
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0086  */
    public static /* synthetic */ void lambda$getPreApSsidSameWithNow$1(OnResultListener onResultListener, WifiP2pGroup wifiP2pGroup) {
        boolean z6;
        if (wifiP2pGroup != null) {
            String networkName = wifiP2pGroup.getNetworkName();
            String passphrase = wifiP2pGroup.getPassphrase();
            L.d("WifiHotspotUtils", "wifiP2pGroup = " + GsonUtils.toJson(wifiP2pGroup) + ", ssid = " + net.easyconn.carman.ble_net.a.n().p() + ", pwd = " + net.easyconn.carman.ble_net.a.n().o());
            if (wifiP2pGroup.getClientList() != null) {
                if (wifiP2pGroup.getClientList().size() >= 1) {
                    String strTrim = networkName.trim();
                    String strTrim2 = passphrase.trim();
                    z6 = !TextUtils.isEmpty(strTrim) && !TextUtils.isEmpty(strTrim2) && strTrim.equals(net.easyconn.carman.ble_net.a.n().p()) && strTrim2.equals(net.easyconn.carman.ble_net.a.n().o());
                }
            }
        }
        L.d("WifiHotspotUtils", "getPreApSsidSameWithNow = " + z6);
        if (onResultListener != null) {
            onResultListener.onResult(z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initCreateApInfo$3(boolean z6, int i7, final Runnable runnable, Context context, WifiP2pGroup wifiP2pGroup) {
        int frequency;
        String str;
        boolean z7 = false;
        if (wifiP2pGroup != null) {
            ssid = wifiP2pGroup.getNetworkName();
            pwd = wifiP2pGroup.getPassphrase();
            frequency = wifiP2pGroup.getFrequency();
            String str2 = ssid;
            if (str2 != null) {
                ssid = str2.trim();
            }
            String str3 = pwd;
            if (str3 != null) {
                pwd = str3.trim();
            }
        } else {
            pwd = "";
            ssid = "";
            frequency = 0;
        }
        boolean z8 = TextUtils.isEmpty(ssid) && TextUtils.isEmpty(pwd);
        String str4 = ssid;
        boolean z9 = str4 != null && str4.equals(net.easyconn.carman.ble_net.a.n().p()) && (str = pwd) != null && str.equals(net.easyconn.carman.ble_net.a.n().o());
        boolean z10 = (TextUtils.isEmpty(ssid) || TextUtils.isEmpty(pwd) || !z6) ? false : true;
        boolean z11 = TextUtils.isEmpty(net.easyconn.carman.ble_net.a.n().p()) && TextUtils.isEmpty(net.easyconn.carman.ble_net.a.n().o());
        if (mChannel == null) {
            mChannel = getChannel();
        }
        if (i7 <= 0 ? !isBleFord() || frequency == 5745 : frequency == i7) {
            z7 = true;
        }
        L.d("WifiHotspotUtils", "initCreateApInfo wifiP2pGroup = " + GsonUtils.toJson(wifiP2pGroup) + ",ssid = " + ssid + ", pwd = " + pwd + ", pre ssid = " + net.easyconn.carman.ble_net.a.n().p() + ", pre pwd = " + net.easyconn.carman.ble_net.a.n().o() + "recoverSsid = " + z6 + ",isSameFrequency = " + z7 + ", isEmpty = " + z8);
        if (z8 || ((z9 || z11 || z10) && z7)) {
            runnable.run();
            return;
        }
        L.d("WifiHotspotUtils", "clear cache ssid and pwd");
        pwd = "";
        ssid = "";
        y2.q(context).D(new Runnable() { // from class: net.easyconn.carman.utils.x1
            @Override // java.lang.Runnable
            public final void run() {
                WifiHotspotUtils.removeGroup(runnable);
            }
        });
    }

    public static boolean needOpenWifi() {
        int i7 = mCreateType;
        return i7 == 1 || i7 == 3;
    }

    public static void onHandShakeResponse(Context context, String str) {
        L.d("WifiHotspotUtils", "onHandShakeResponse channel = " + mChannel);
        mChannel = str;
        if (TextUtils.isEmpty(str)) {
            SpUtil.remove(context, "wifi_hotspot_channel");
        } else {
            SpUtil.put(context, "wifi_hotspot_channel", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void printHotspotMode(WifiConfiguration wifiConfiguration2) {
        String str;
        try {
            Field declaredField = WifiConfiguration.class.getDeclaredField("apBand");
            declaredField.setAccessible(true);
            Integer num = (Integer) declaredField.get(wifiConfiguration2);
            int iIntValue = num.intValue();
            Object[] objArr = new Object[2];
            objArr[0] = num;
            if (iIntValue == 0) {
                str = "2.4g ";
            } else {
                str = iIntValue == 1 ? "5g" : "any";
            }
            objArr[1] = str;
            L.d("WifiHotspotUtils", String.format("apBand == %s :  %s ", objArr));
        } catch (Exception e7) {
            L.e("WifiHotspotUtils", "e == " + e7.toString());
            e7.printStackTrace();
        }
    }

    @RequiresApi(api = 29)
    private static void removeGroup(final boolean z6) {
        L.d("WifiHotspotUtils", "removeGroup ()  needCreate = " + z6);
        l2.j(net.easyconn.carman.common.base.x.a()).G();
        if (!a3.f54188b) {
            WifiP2pManager wifiP2pManager2 = wifiP2pManager;
            if (wifiP2pManager2 != null) {
                wifiP2pManager2.removeGroup(channel, new WifiP2pManager.ActionListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.9
                    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                    public void onFailure(int i7) {
                        L.e("WifiHotspotUtils", "removeGroup onFailure i = " + i7);
                    }

                    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                    public void onSuccess() {
                        L.d("WifiHotspotUtils", "removeGroup onSuccess");
                    }
                });
                return;
            }
            return;
        }
        WifiP2pManager wifiP2pManager3 = wifiP2pManager;
        if (wifiP2pManager3 != null) {
            wifiP2pManager3.removeGroup(channel, new WifiP2pManager.ActionListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.8
                @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                public void onFailure(int i7) {
                    L.e("WifiHotspotUtils", "removeGroup onFailure i = " + i7);
                }

                @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
                public void onSuccess() {
                    L.d("WifiHotspotUtils", "removeGroup onSuccess");
                    if (z6) {
                        WifiHotspotUtils.createCustomAP_p();
                    }
                }
            });
        } else if (z6) {
            createCustomAP_p();
        }
    }

    private static void removeGroupP() {
        wifiP2pManager.removeGroup(channel, new WifiP2pManager.ActionListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.10
            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onFailure(int i7) {
                L.e("WifiHotspotUtils", "removeGroupP removeGroup onFailure : " + i7);
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onSuccess() {
                L.d("WifiHotspotUtils", "removeGroupP removeGroup onSuccess");
            }
        });
    }

    public static void reset() {
    }

    public static void setPhoneApFrequency(int i7) {
        phoneApFrequency = i7;
        SpUtil.put(net.easyconn.carman.common.base.x.a(), SPConstant.SP_BLE_PHONE_AP_FREQUENCY, Integer.valueOf(phoneApFrequency));
    }

    public static void setPwd(String str) {
        pwd = str;
    }

    public static void setSsid(String str) {
        ssid = str;
    }

    public static void setSupportIP(boolean z6) {
        mSupportIP = z6;
        SpUtil.put(net.easyconn.carman.common.base.x.a(), SPConstant.SP_BLE_SUPPORT_IP, Boolean.valueOf(mSupportIP));
    }

    public static int spApType() {
        return SpUtil.getInt(net.easyconn.carman.common.base.x.a(), SPConstant.SP_BLE_NET_LOCAL_AP_TYPE, -1);
    }

    public static boolean validSsid() {
        return (TextUtils.isEmpty(ssid) || TextUtils.isEmpty(pwd) || TextUtils.isEmpty(ip)) ? false : true;
    }

    public static synchronized void initCreateApInfo(@NonNull Runnable runnable, int i7) {
        initCreateApInfo(runnable, false, i7);
    }

    public static synchronized void initCreateApInfo(@NonNull final Runnable runnable, final boolean z6, final int i7) {
        try {
            final Application applicationA = net.easyconn.carman.common.base.x.a();
            boolean zIs5GHzBandSupported = ((WifiManager) applicationA.getApplicationContext().getSystemService("wifi")).is5GHzBandSupported();
            if (Build.VERSION.SDK_INT >= 29 && zIs5GHzBandSupported) {
                wifiP2pManager.requestGroupInfo(channel, new WifiP2pManager.GroupInfoListener() { // from class: net.easyconn.carman.utils.v1
                    @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                    public final void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
                        WifiHotspotUtils.lambda$initCreateApInfo$3(z6, i7, runnable, applicationA, wifiP2pGroup);
                    }
                });
            } else {
                L.d("WifiHotspotUtils", "clear cache ssid and pwd");
                pwd = "";
                ssid = "";
                y2.q(applicationA).D(new Runnable() { // from class: net.easyconn.carman.utils.w1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WifiHotspotUtils.removeGroup(runnable);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeGroup(@NonNull final Runnable runnable) {
        if (wifiP2pManager == null) {
            wifiP2pManager = (WifiP2pManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService(WifiP2pManager.class);
        }
        wifiP2pManager.removeGroup(channel, new WifiP2pManager.ActionListener() { // from class: net.easyconn.carman.utils.WifiHotspotUtils.11
            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onFailure(int i7) {
                L.e("WifiHotspotUtils", "removeGroupP removeGroup onFailure : " + i7);
                net.easyconn.carman.j.i().g(runnable, 100);
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onSuccess() {
                L.d("WifiHotspotUtils", "removeGroupP removeGroup onSuccess");
                if (a3.f54188b) {
                    a3.f54188b = false;
                }
                net.easyconn.carman.j.i().g(runnable, 100);
            }
        });
    }
}
