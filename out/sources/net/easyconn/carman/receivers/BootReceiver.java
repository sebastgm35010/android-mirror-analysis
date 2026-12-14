package net.easyconn.carman.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        L.i("CarMan BLE", "BootReceiver onReceive()->>>" + intent.getAction());
    }
}
