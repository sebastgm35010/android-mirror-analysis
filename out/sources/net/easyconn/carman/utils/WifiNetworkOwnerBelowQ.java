package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class WifiNetworkOwnerBelowQ {
    private final WifiManager mWifiManager = (WifiManager) net.easyconn.carman.common.base.x.a().getApplicationContext().getSystemService("wifi");

    @SuppressLint({"MissingPermission"})
    private void removeExistingNetwork(String str) {
        List<WifiConfiguration> configuredNetworks = this.mWifiManager.getConfiguredNetworks();
        if (configuredNetworks != null) {
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                String str2 = wifiConfiguration.SSID;
                if (str2 != null) {
                    if (str2.equals("\"" + str + "\"")) {
                        this.mWifiManager.removeNetwork(wifiConfiguration.networkId);
                        this.mWifiManager.saveConfiguration();
                    }
                }
            }
        }
    }

    public boolean isConnectedTo(String str) {
        WifiInfo connectionInfo;
        String ssid;
        if (!this.mWifiManager.isWifiEnabled() || (connectionInfo = this.mWifiManager.getConnectionInfo()) == null || (ssid = connectionInfo.getSSID()) == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return ssid.equals(sb.toString());
    }

    public void requestWifiConnection(String str, String str2) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.SSID = "\"" + str + "\"";
        wifiConfiguration.preSharedKey = "\"" + str2 + "\"";
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.allowedGroupCiphers.set(2);
        wifiConfiguration.allowedGroupCiphers.set(3);
        wifiConfiguration.allowedPairwiseCiphers.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(2);
        wifiConfiguration.allowedProtocols.set(1);
        wifiConfiguration.allowedProtocols.set(0);
        removeExistingNetwork(str);
        int iAddNetwork = this.mWifiManager.addNetwork(wifiConfiguration);
        if (iAddNetwork == -1) {
            L.d("WifiNetworkOwnerBelowQ", "addNetwork failed");
            return;
        }
        this.mWifiManager.disconnect();
        L.d("WifiNetworkOwnerBelowQ", "enableNetwork: " + this.mWifiManager.enableNetwork(iAddNetwork, true) + ", reconnect: " + this.mWifiManager.reconnect());
    }
}
