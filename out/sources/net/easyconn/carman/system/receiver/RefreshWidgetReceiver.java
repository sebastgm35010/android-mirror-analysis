package net.easyconn.carman.system.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes8.dex */
public class RefreshWidgetReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f57410a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f57410a = System.currentTimeMillis();
        intent.getAction().equals(HttpConstants.SYSTEM_PERSONAL_DETAILS_REFRESH);
    }
}
