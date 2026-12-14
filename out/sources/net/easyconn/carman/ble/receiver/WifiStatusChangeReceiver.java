package net.easyconn.carman.ble.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class WifiStatusChangeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        L.d("WifiStatusChangeReceiver", "onReceive state == " + intent.getIntExtra("wifi_state", 0));
    }
}
