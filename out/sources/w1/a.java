package w1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import net.easyconn.carman.bluetooth.bean.IDevice;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static String a(Context context) {
        return context.getSharedPreferences("ble_device_status", 0).getString("ble_saved_mac", "");
    }

    public static boolean b(Context context, String str) {
        return TextUtils.equals(context.getSharedPreferences("ble_device_status", 0).getString("ble_saved_mac", null), str);
    }

    public static boolean c() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return defaultAdapter != null && defaultAdapter.isEnabled();
        } catch (Exception e7) {
            b.c("BleUtil", e7);
            return false;
        }
    }

    public static void d(Context context, String str, boolean z6) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ble_device_status", 0).edit();
        if (!z6) {
            editorEdit.remove("ble_saved_mac");
        } else if (str == null || str.length() <= 0) {
            b.b("BleUtil", "setDeviceBinding error");
        } else {
            editorEdit.putString("ble_saved_mac", str);
        }
        editorEdit.apply();
    }

    public static void e(Context context, IDevice iDevice, boolean z6) {
        if (iDevice != null) {
            d(context, iDevice.f53955j0, z6);
        } else {
            d(context, "", z6);
        }
    }

    public static boolean f(Context context) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getPackageManager()) == null || !packageManager.hasSystemFeature("android.hardware.bluetooth_le")) {
            return false;
        }
        Object systemService = context.getSystemService("bluetooth");
        return (systemService instanceof BluetoothManager) && ((BluetoothManager) systemService).getAdapter() != null;
    }
}
