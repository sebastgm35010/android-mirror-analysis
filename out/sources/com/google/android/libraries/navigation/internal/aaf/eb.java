package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6561a = "eb";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6562b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.ax f6563c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.ax f6564d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f6565e;

    public eb(Executor executor) {
        this.f6565e = executor;
    }

    public final void a() {
        synchronized (this) {
            try {
                if (!this.f6562b || (this.f6564d == null && this.f6563c == null)) {
                    return;
                }
                this.f6565e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ea
                    @Override // java.lang.Runnable
                    public final void run() {
                        eb ebVar = this.f6560a;
                        synchronized (ebVar) {
                            try {
                                if (ebVar.f6562b && (ebVar.f6564d != null || ebVar.f6563c != null)) {
                                    ArrayList arrayList = new ArrayList(2);
                                    com.google.android.libraries.navigation.internal.lq.ax axVar = ebVar.f6564d;
                                    if (axVar != null) {
                                        arrayList.add(axVar);
                                        ebVar.f6564d = null;
                                    }
                                    com.google.android.libraries.navigation.internal.lq.ax axVar2 = ebVar.f6563c;
                                    if (axVar2 != null) {
                                        arrayList.add(axVar2);
                                        ebVar.f6563c = null;
                                    }
                                    com.google.android.libraries.navigation.internal.aad.p.f(eb.f6561a, 2);
                                    int size = arrayList.size();
                                    for (int i7 = 0; i7 < size; i7++) {
                                        try {
                                            ((com.google.android.libraries.navigation.internal.lq.ax) arrayList.get(i7)).a();
                                        } catch (RemoteException e7) {
                                            throw new RuntimeRemoteException(e7);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z6) {
        synchronized (this) {
            this.f6562b = z6;
        }
        a();
    }
}
