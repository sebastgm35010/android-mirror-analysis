package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bq f6363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.v f6364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final fh f6366d;

    public bs(bq bqVar, fh fhVar, af afVar) {
        this.f6363a = bqVar;
        this.f6366d = fhVar;
        afVar.f6229c.a();
        afVar.f6237k.add(this);
    }

    public final void a(int i7) {
        if (!this.f6365c) {
            if (i7 == 4) {
                this.f6365c = true;
                com.google.android.libraries.navigation.internal.lq.v vVar = this.f6364b;
                if (vVar != null) {
                    try {
                        vVar.a();
                        return;
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
                return;
            }
            return;
        }
        if (i7 != 4) {
            this.f6365c = false;
            this.f6363a.i();
            this.f6366d.d(i7 == 1);
            com.google.android.libraries.navigation.internal.lq.v vVar2 = this.f6364b;
            if (vVar2 != null) {
                try {
                    vVar2.b();
                } catch (RemoteException e8) {
                    throw new RuntimeRemoteException(e8);
                }
            }
        }
    }
}
