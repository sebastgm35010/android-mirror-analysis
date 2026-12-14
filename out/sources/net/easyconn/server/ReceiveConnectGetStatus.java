package net.easyconn.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import net.easyconn.carman.utils.BroadcastReceiverUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class ReceiveConnectGetStatus extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f58628b = "ReceiveConnectGetStatus";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f58629c = "net.easyconn.server.get_status";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f58630d = "net.easyconn.server.phone_connected";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f58631e = "net.easyconn.server.phone_disconnected";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f58632a = false;

    public void a(Context context) {
        if (this.f58632a) {
            return;
        }
        this.f58632a = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f58629c);
        L.d(f58628b, "registerGetStatusReceiver");
        BroadcastReceiverUtils.registerReceiver(context.getApplicationContext(), this, intentFilter);
    }

    public void b(Context context) {
        if (this.f58632a) {
            this.f58632a = false;
            L.d(f58628b, "unRegisterrGetStatusReceiver");
            context.getApplicationContext().unregisterReceiver(this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(f58629c)) {
            L.d(f58628b, "net.easyconn.server.get_status onReceive!");
            Intent intent2 = new Intent();
            intent2.setAction(PackageService.I0() ? f58630d : f58631e);
            L.d(f58628b, "isconnect =" + PackageService.I0());
            context.sendBroadcast(intent2);
        }
    }
}
