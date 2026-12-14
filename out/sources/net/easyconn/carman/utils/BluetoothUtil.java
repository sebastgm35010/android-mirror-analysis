package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.ParcelUuid;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class BluetoothUtil {
    private static final String TAG = "BluetoothUtil";
    private static final UUID UUID_CONTINUE = UUID.fromString("00000000-0000-0000-0000-000000000000");

    private static String formatBluetoothBondState(int i7) {
        if (i7 != 11) {
            return i7 != 12 ? "BOND_NONE" : "BOND_BONDED";
        }
        return "BOND_BONDING";
    }

    private static String formatBluetoothType(int i7) {
        if (i7 == 1) {
            return "DEVICE_TYPE_CLASSIC";
        }
        if (i7 != 2) {
            return i7 != 3 ? "DEVICE_TYPE_UNKNOWN" : "DEVICE_TYPE_DUAL";
        }
        return "DEVICE_TYPE_LE";
    }

    public static int getAppTargetSdkVersion() {
        try {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (applicationA != null) {
                return applicationA.getPackageManager().getPackageInfo(applicationA.getPackageName(), 0).applicationInfo.targetSdkVersion;
            }
        } catch (PackageManager.NameNotFoundException e7) {
            L.e(TAG, e7);
        }
        return 0;
    }

    public static String getBlueToothAdapterName() {
        try {
            BluetoothAdapter defaultBluetoothAdapter = getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter == null) {
                return "";
            }
            if (Build.VERSION.SDK_INT < 31 || getAppTargetSdkVersion() < 31) {
                return defaultBluetoothAdapter.getName();
            }
            return net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0 ? defaultBluetoothAdapter.getName() : "";
        } catch (Throwable th) {
            L.e(TAG, th);
            return "";
        }
    }

    public static int getBondState(String str) {
        BluetoothDevice remoteDevice;
        try {
            BluetoothAdapter defaultBluetoothAdapter = getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter != null) {
                if (!defaultBluetoothAdapter.isEnabled()) {
                    return 10;
                }
                if ((Build.VERSION.SDK_INT < 31 || net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) && (remoteDevice = defaultBluetoothAdapter.getRemoteDevice(str)) != null) {
                    return remoteDevice.getBondState();
                }
            }
        } catch (Throwable th) {
            L.e(TAG, th);
        }
        return -1;
    }

    @Nullable
    public static BluetoothAdapter getDefaultBluetoothAdapter() {
        BluetoothManager bluetoothManager = (BluetoothManager) net.easyconn.carman.common.base.x.a().getSystemService("bluetooth");
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    public static boolean hasBluetoothConnectedPermission() {
        return Build.VERSION.SDK_INT < 31 || net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0;
    }

    public static boolean hasBluetoothScanPermission() {
        return Build.VERSION.SDK_INT < 31 || net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_SCAN") == 0;
    }

    public static boolean isBlueToothA2DPConnected() {
        return isBluetoothConnected(2);
    }

    public static boolean isBlueToothA2DPConnectedOrHeadsetConnected() {
        return isBlueToothA2DPConnected() || isBlueToothHeadsetConnected() || isInputDeviceConnected();
    }

    public static boolean isBlueToothHeadsetConnected() {
        return isBluetoothConnected(1);
    }

    public static boolean isBlueToothOpen() {
        try {
            BluetoothAdapter defaultBluetoothAdapter = getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter != null) {
                return defaultBluetoothAdapter.isEnabled();
            }
            return false;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    private static boolean isBluetoothA2dpOn() {
        return ((AudioManager) net.easyconn.carman.common.base.x.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO)).isBluetoothA2dpOn();
    }

    private static boolean isBluetoothConnected(int i7) {
        try {
            BluetoothAdapter defaultBluetoothAdapter = getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter == null || !defaultBluetoothAdapter.isEnabled()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 31 || net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
                return defaultBluetoothAdapter.getProfileConnectionState(i7) == 2;
            }
            boolean zIsBluetoothA2dpOn = isBluetoothA2dpOn();
            L.d(TAG, "isBluetoothConnected() profile:" + i7 + ", isBluetoothA2dpOn:" + zIsBluetoothA2dpOn);
            return zIsBluetoothA2dpOn;
        } catch (Throwable th) {
            L.e(TAG, th);
        }
    }

    public static boolean isBonded(String str) {
        Set<BluetoothDevice> bondedDevices;
        try {
            BluetoothAdapter defaultBluetoothAdapter = getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter == null || !defaultBluetoothAdapter.isEnabled()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT < 31 || net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) && (bondedDevices = defaultBluetoothAdapter.getBondedDevices()) != null) {
                L.d(TAG, "bondedDevices: " + bondedDevices);
                Iterator<BluetoothDevice> it = bondedDevices.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().getAddress(), str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            L.e(TAG, th);
        }
        return false;
    }

    public static boolean isInputDeviceConnected() {
        return isBluetoothConnected(4);
    }

    @NonNull
    @SuppressLint({"MissingPermission"})
    public static String toStr(@NonNull BluetoothDevice bluetoothDevice) {
        try {
            if (Build.VERSION.SDK_INT >= 31 && net.easyconn.carman.common.base.x.a().checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
                return bluetoothDevice.getAddress();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mac", bluetoothDevice.getAddress());
            jSONObject.put("name", bluetoothDevice.getName());
            jSONObject.put("type", formatBluetoothType(bluetoothDevice.getType()));
            if (bluetoothDevice.getBluetoothClass() != null) {
                jSONObject.put("bluetoothClass", Integer.toHexString(bluetoothDevice.getBluetoothClass().getDeviceClass()));
            }
            jSONObject.put("bondState", formatBluetoothBondState(bluetoothDevice.getBondState()));
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            if (uuids != null) {
                JSONArray jSONArray = new JSONArray();
                for (ParcelUuid parcelUuid : uuids) {
                    if (!UUID_CONTINUE.equals(parcelUuid.getUuid())) {
                        jSONArray.put(parcelUuid);
                    }
                }
                jSONObject.put("uuids", jSONArray);
            }
            return jSONObject.toString(2);
        } catch (Exception e7) {
            L.e(TAG, "e = " + e7);
            return "";
        }
    }
}
