package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.Locale;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes8.dex */
public class NetUtils {
    public static String TAG = "NetUtils";

    public enum NetType {
        WIFI,
        CMNET,
        CMWAP,
        NONE
    }

    @SuppressLint({"MissingPermission"})
    public static NetType getAPNType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return NetType.NONE;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            return activeNetworkInfo.getExtraInfo().toLowerCase(Locale.getDefault()).equals("cmnet") ? NetType.CMNET : NetType.CMWAP;
        }
        return type == 1 ? NetType.WIFI : NetType.NONE;
    }

    @SuppressLint({"MissingPermission"})
    public static int getConnectionType(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return 0;
        }
        if (networkCapabilities.hasTransport(1)) {
            return 2;
        }
        if (networkCapabilities.hasTransport(0)) {
            return 1;
        }
        return networkCapabilities.hasTransport(4) ? 3 : 0;
    }

    @SuppressLint({"MissingPermission"})
    public static String getIpAddress(Context context) throws SocketException {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        if (activeNetworkInfo.getType() == 0) {
            return getMobileNetAddress();
        }
        if (activeNetworkInfo.getType() == 1) {
            return getWifiAddress(context);
        }
        return null;
    }

    private static String getMobileNetAddress() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        String hostAddress = null;
        while (networkInterfaces.hasMoreElements()) {
            Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                    hostAddress = inetAddressNextElement.getHostAddress();
                }
            }
        }
        return hostAddress;
    }

    private static String getWifiAddress(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (!wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(true);
        }
        return intIP2String(wifiManager.getConnectionInfo().getIpAddress());
    }

    private static String intIP2String(int i7) {
        return (i7 & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + ((i7 >> 8) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + ((i7 >> 16) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + ((i7 >> 24) & 255);
    }

    public static boolean isLocationEnabled(@NonNull Context context) {
        if (!isMarshmallowOrAbove()) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
            if (locationManager != null) {
                return locationManager.isLocationEnabled();
            }
            return true;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0;
        } catch (Settings.SettingNotFoundException unused) {
        }
    }

    public static boolean isMarshmallowOrAbove() {
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isMobileConnected(Context context) {
        NetworkInfo networkInfo;
        if (context == null || (networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(0)) == null) {
            return false;
        }
        return networkInfo.isAvailable();
    }

    public static boolean isMobileNetwork(@NonNull Context context) {
        return getConnectionType(context) == 1;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isNetworkConnected(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isAvailable();
    }

    public static boolean isOpenGPS(@NonNull Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService(EasyDriveProp.LOC);
        if (locationManager == null) {
            return false;
        }
        try {
            return locationManager.isProviderEnabled("gps");
        } catch (Throwable th) {
            L.e(TAG, th);
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isOpenNetWork(@NonNull Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                L.w(TAG, "no active network");
                return false;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                L.w(TAG, "no network capabilities");
                return false;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(1);
            boolean zHasTransport2 = networkCapabilities.hasTransport(0);
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            L.d(TAG, "hasTransportWifi:" + zHasTransport + ", hasCapabilityValidated:" + zHasCapability);
            if (zHasCapability) {
                L.d(TAG, "network is available");
                return true;
            }
            L.d(TAG, "hasTransportMobile:" + zHasTransport2);
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            if (networkInfo != null) {
                boolean zIsAvailable = networkInfo.isAvailable();
                boolean zIsConnected = networkInfo.isConnected();
                L.d(TAG, "mobileAvailable:" + zIsAvailable + ", mobileConnected:" + zIsConnected);
                if (zIsConnected) {
                    L.d(TAG, "mobile network is available");
                    return true;
                }
            } else {
                L.w(TAG, "mobile network info is null");
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isOpenNetWorkByTry(@NonNull Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            if (!activeNetworkInfo.isAvailable()) {
                return false;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                return true;
            }
        }
        return getConnectionType(context) > 0;
    }

    public static boolean isWifiConnected(Context context) {
        return getConnectionType(context) == 2;
    }
}
