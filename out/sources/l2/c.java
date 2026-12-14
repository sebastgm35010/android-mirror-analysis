package l2;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static boolean a() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return defaultAdapter != null && defaultAdapter.isEnabled() && defaultAdapter.getProfileConnectionState(1) == 2;
        } catch (Throwable th) {
            L.e("BluetoothUtil", th);
        }
    }

    public static boolean b(Context context) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        return false;
    }
}
