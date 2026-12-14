package net.easyconn.carman.utils;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes8.dex */
public class WifiNetworkOwner {
    private static volatile WifiNetworkOwner mInstance;

    @Nullable
    private String mIpAddress;

    @Nullable
    private Network mNetwork;

    @Nullable
    private ConnectivityManager.NetworkCallback mNetworkCallback;

    @Nullable
    private WifiNetworkOwnerCallback mWifiNetworkOwnerCallback;

    @NonNull
    private final Runnable mMirroringTimeoutRunnable = new Runnable() { // from class: net.easyconn.carman.utils.d2
        @Override // java.lang.Runnable
        public final void run() {
            this.f57715b.lambda$new$0();
        }
    };
    private final ConnectivityManager mConnectivityManager = (ConnectivityManager) net.easyconn.carman.common.base.x.a().getSystemService("connectivity");

    private WifiNetworkOwner() {
    }

    public static WifiNetworkOwner getInstance() {
        if (mInstance == null) {
            synchronized (WifiNetworkOwner.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new WifiNetworkOwner();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        dismissMirroringDialog(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 29)
    /* JADX INFO: renamed from: requestWifiConnectionInner, reason: merged with bridge method [inline-methods] */
    public void lambda$requestWifiConnection$1(final String str, String str2) {
        WifiNetworkSpecifier.Builder ssid = n4.c.a().setSsid(str);
        if (!TextUtils.isEmpty(str2)) {
            ssid.setWpa2Passphrase(str2);
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).setNetworkSpecifier(ssid.build()).removeCapability(12).addCapability(13).addCapability(14).build();
        unregisterNetworkCallback();
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: net.easyconn.carman.utils.WifiNetworkOwner.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                super.onAvailable(network);
                L.d("WifiNetworkOwner", "Wi-Fi connected! Bound to this app.");
                net.easyconn.carman.sdk_communication.s.D().H(network);
                WifiNetworkOwner.this.mNetwork = network;
                WifiNetworkOwner.this.tryConnectToServer();
                if (WifiNetworkOwner.this.mWifiNetworkOwnerCallback != null) {
                    WifiNetworkOwner.this.mWifiNetworkOwnerCallback.dismissConnectingDialog();
                    WifiNetworkOwner.this.mWifiNetworkOwnerCallback.apConnectResult(true, str);
                    WifiNetworkOwner.this.mWifiNetworkOwnerCallback.showMirroringDialog();
                    net.easyconn.carman.j.i().g(WifiNetworkOwner.this.mMirroringTimeoutRunnable, 30000);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                super.onLost(network);
                L.d("WifiNetworkOwner", "Wi-Fi connection lost!");
                net.easyconn.carman.sdk_communication.s.D().H(null);
                WifiNetworkOwner.this.unregisterNetworkCallback();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
                L.w("WifiNetworkOwner", "Wi-Fi connection failed!");
                if (WifiNetworkOwner.this.mWifiNetworkOwnerCallback != null) {
                    WifiNetworkOwner.this.mWifiNetworkOwnerCallback.dismissConnectingDialog();
                    WifiNetworkOwner.this.mWifiNetworkOwnerCallback.apConnectResult(false, str);
                }
            }
        };
        this.mNetworkCallback = networkCallback;
        try {
            this.mConnectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Exception e7) {
            L.e("WifiNetworkOwner", e7);
        }
    }

    public void dismissMirroringDialog(boolean z6) {
        net.easyconn.carman.j.i().n(this.mMirroringTimeoutRunnable);
        WifiNetworkOwnerCallback wifiNetworkOwnerCallback = this.mWifiNetworkOwnerCallback;
        if (wifiNetworkOwnerCallback != null) {
            wifiNetworkOwnerCallback.dismissMirroringDialog();
            if (z6) {
                return;
            }
            this.mWifiNetworkOwnerCallback.onMirroringTimeout();
        }
    }

    @Nullable
    public Network getNetwork() {
        return this.mNetwork;
    }

    public void requestWifiConnection(final String str, final String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("current os version is: ");
        int i7 = Build.VERSION.SDK_INT;
        sb.append(i7);
        L.d("WifiNetworkOwner", sb.toString());
        if (i7 < 29) {
            new WifiNetworkOwnerBelowQ().requestWifiConnection(str, str2);
            return;
        }
        WifiNetworkOwnerCallback wifiNetworkOwnerCallback = this.mWifiNetworkOwnerCallback;
        if (wifiNetworkOwnerCallback != null) {
            wifiNetworkOwnerCallback.showConnectingDialog();
        }
        net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.utils.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.f57724b.lambda$requestWifiConnection$1(str, str2);
            }
        }, 500L);
    }

    public void setIpAddress(@Nullable String str) {
        this.mIpAddress = str;
    }

    public void setWifiNetworkOwnerCallback(@Nullable WifiNetworkOwnerCallback wifiNetworkOwnerCallback) {
        this.mWifiNetworkOwnerCallback = wifiNetworkOwnerCallback;
    }

    public void tryConnectToServer() {
        L.d("WifiNetworkOwner", "tryConnectToServer(): " + this.mIpAddress);
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager == null) {
            return;
        }
        Network network = this.mNetwork;
        if (network == null) {
            L.w("WifiNetworkOwner", "network is null!");
            return;
        }
        if (this.mIpAddress == null) {
            L.w("WifiNetworkOwner", "ip is null!");
            return;
        }
        if (connectivityManager.getNetworkCapabilities(network) == null) {
            L.w("WifiNetworkOwner", "NetworkCapabilities is null!");
            return;
        }
        LinkProperties linkProperties = this.mConnectivityManager.getLinkProperties(this.mNetwork);
        if (linkProperties == null) {
            L.w("WifiNetworkOwner", "LinkProperties is null!");
            return;
        }
        String interfaceName = linkProperties.getInterfaceName();
        L.d("WifiNetworkOwner", "Interface Name: " + interfaceName);
        try {
            L.d("WifiNetworkOwner", "connectByAp: " + net.easyconn.carman.sdk_communication.s.D().w(InetAddress.getByName(this.mIpAddress), 10930, interfaceName));
        } catch (UnknownHostException e7) {
            L.e("WifiNetworkOwner", e7);
        }
    }

    public void unregisterNetworkCallback() {
        if (this.mNetworkCallback != null) {
            L.d("WifiNetworkOwner", "unregisterNetworkCallback");
            this.mConnectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
            this.mNetworkCallback = null;
        }
    }
}
