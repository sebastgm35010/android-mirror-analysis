package com.google.android.libraries.navigation.internal.gy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
final class l extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f25531a;

    public l(m mVar) {
        this.f25531a = mVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            m mVar = this.f25531a;
            synchronized (mVar) {
                try {
                    by byVar = mVar.f25533a;
                    if (byVar == null) {
                        return;
                    }
                    com.google.android.libraries.navigation.internal.gt.b bVarB = mVar.b();
                    if (bVarB != null) {
                        byVar.d(bVarB);
                    } else if (byVar.isDone()) {
                        mVar.f25533a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
