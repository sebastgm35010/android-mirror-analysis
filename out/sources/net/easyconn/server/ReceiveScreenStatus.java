package net.easyconn.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class ReceiveScreenStatus extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f58633b = "ReceiveScreenStatus";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f58634a = false;

    public void a(Context context) {
        if (this.f58634a) {
            this.f58634a = false;
            L.d(f58633b, "unRegisterScreenActionReceiver");
            context.getApplicationContext().unregisterReceiver(this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            L.e("ReceiveScreenStatus", "intent or action is null!");
            return;
        }
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            L.d("ReceiveScreenStatus", "Screen off!");
            PackageService.W0 = -1;
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            L.d("ReceiveScreenStatus", "Screen on!");
            PackageService.W0 = 1;
        }
    }
}
