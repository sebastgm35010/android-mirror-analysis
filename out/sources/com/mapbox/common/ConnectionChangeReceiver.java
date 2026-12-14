package com.mapbox.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
class ConnectionChangeReceiver extends BroadcastReceiver {
    private Reachability reachability;

    public ConnectionChangeReceiver(Reachability reachability) {
        this.reachability = reachability;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.reachability.onNetworkChanged();
    }
}
