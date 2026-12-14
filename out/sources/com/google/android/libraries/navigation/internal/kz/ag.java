package com.google.android.libraries.navigation.internal.kz;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class ag extends ad {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f28114f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f28115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Handler f28116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.lc.a f28117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f28118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final af f28119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f28120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private volatile Executor f28121m;

    public ag(Context context, Looper looper) {
        af afVar = new af(this);
        this.f28119k = afVar;
        this.f28115g = context.getApplicationContext();
        this.f28116h = new com.google.android.libraries.navigation.internal.ll.c(looper, afVar);
        if (com.google.android.libraries.navigation.internal.lc.a.f28258b == null) {
            synchronized (com.google.android.libraries.navigation.internal.lc.a.f28257a) {
                try {
                    if (com.google.android.libraries.navigation.internal.lc.a.f28258b == null) {
                        com.google.android.libraries.navigation.internal.lc.a.f28258b = new com.google.android.libraries.navigation.internal.lc.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.google.android.libraries.navigation.internal.lc.a aVar = com.google.android.libraries.navigation.internal.lc.a.f28258b;
        ba.j(aVar);
        this.f28117i = aVar;
        this.f28120l = 5000L;
        this.f28118j = 300000L;
        this.f28121m = null;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ad
    protected final boolean b(ac acVar, ServiceConnection serviceConnection, String str) {
        boolean z6;
        synchronized (this.f28114f) {
            try {
                ae aeVar = (ae) this.f28114f.get(acVar);
                if (aeVar == null) {
                    aeVar = new ae(this, acVar);
                    aeVar.c(serviceConnection, serviceConnection);
                    aeVar.d();
                    this.f28114f.put(acVar, aeVar);
                } else {
                    this.f28116h.removeMessages(0, acVar);
                    if (aeVar.a(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + acVar.toString());
                    }
                    aeVar.c(serviceConnection, serviceConnection);
                    int i7 = aeVar.f28107b;
                    if (i7 == 1) {
                        serviceConnection.onServiceConnected(aeVar.f28111f, aeVar.f28109d);
                    } else if (i7 == 2) {
                        aeVar.d();
                    }
                }
                z6 = aeVar.f28108c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ad
    protected final void c(ac acVar, ServiceConnection serviceConnection) {
        synchronized (this.f28114f) {
            try {
                ae aeVar = (ae) this.f28114f.get(acVar);
                if (aeVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + acVar.toString());
                }
                if (!aeVar.a(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + acVar.toString());
                }
                aeVar.f28106a.remove(serviceConnection);
                if (aeVar.b()) {
                    this.f28116h.sendMessageDelayed(this.f28116h.obtainMessage(0, acVar), this.f28120l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
