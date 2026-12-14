package l2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g0 {
    public static boolean a(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
    }

    public static boolean b(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver = Build.VERSION.SDK_INT >= 26 ? context.registerReceiver(null, intentFilter, 2) : context.registerReceiver(null, intentFilter);
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return (intExtra == 2 || intExtra == 5) && intentRegisterReceiver.getIntExtra("plugged", -1) == 2;
    }
}
