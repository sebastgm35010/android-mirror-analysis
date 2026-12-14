package com.google.android.libraries.navigation.internal.aal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.lq.g f7765a;

    public av(@Nullable com.google.android.libraries.navigation.internal.lq.g gVar) {
        this.f7765a = gVar;
    }

    public final void a() {
        try {
            this.f7765a.a();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void b() {
        try {
            this.f7765a.b();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof av) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f7765a, ((av) obj).f7765a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7765a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("callback", this.f7765a);
        return ajVarF.toString();
    }
}
