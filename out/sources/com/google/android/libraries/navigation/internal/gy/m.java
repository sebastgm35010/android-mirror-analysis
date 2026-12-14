package com.google.android.libraries.navigation.internal.gy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.gt.b f25532c = new com.google.android.libraries.navigation.internal.gt.a("connectivity", Boolean.toString(true));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public by f25533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final BroadcastReceiver f25534b = new l(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f25535d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.d f25536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f25537f;

    public m(Context context, com.google.android.libraries.navigation.internal.gc.d dVar) {
        this.f25536e = dVar;
        this.f25537f = context;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final bh a() {
        com.google.android.libraries.navigation.internal.gt.b bVarB = b();
        if (bVarB != null) {
            return ax.g(bVarB);
        }
        synchronized (this) {
            try {
                by byVar = this.f25533a;
                if (byVar != null) {
                    return ax.h(byVar);
                }
                by byVar2 = new by();
                this.f25533a = byVar2;
                return ax.h(byVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.android.libraries.navigation.internal.gt.b b() {
        if (!this.f25535d.getAndSet(true)) {
            this.f25537f.registerReceiver(this.f25534b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if (this.f25536e.e()) {
            return f25532c;
        }
        return null;
    }
}
