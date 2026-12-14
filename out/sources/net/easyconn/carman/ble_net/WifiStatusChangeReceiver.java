package net.easyconn.carman.ble_net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class WifiStatusChangeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f53911a;

    public interface a {
        void a(boolean z6);
    }

    public WifiStatusChangeReceiver(a aVar) {
        this.f53911a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a aVar;
        int intExtra = intent.getIntExtra("wifi_state", 0);
        L.d("WifiStatusChangeReceiver", "onReceive state == " + intExtra);
        if (intExtra != 1) {
            if (intExtra == 3 && (aVar = this.f53911a) != null) {
                aVar.a(true);
                return;
            }
            return;
        }
        a aVar2 = this.f53911a;
        if (aVar2 != null) {
            aVar2.a(false);
        }
    }
}
