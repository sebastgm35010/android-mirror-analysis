package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ak implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    boolean f7701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f7702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final ac f7703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f7705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f7706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private v f7707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CameraPosition f7708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7709i;

    public ak(float f7, @Nullable ac acVar, long j7, c cVar) {
        synchronized (this) {
            this.f7702b = f7;
            this.f7703c = acVar;
            this.f7704d = j7;
            this.f7705e = cVar;
            this.f7706f = 1;
            this.f7707g = null;
            this.f7708h = null;
            this.f7709i = false;
            this.f7701a = false;
        }
    }

    private final synchronized void b(be beVar) {
        CameraPosition cameraPositionE;
        try {
            ac acVar = this.f7703c;
            CameraPosition cameraPositionF = beVar.f();
            if (acVar == null) {
                CameraPosition.Builder builder = CameraPosition.builder(cameraPositionF);
                builder.zoom(cameraPositionF.zoom + this.f7702b);
                cameraPositionE = builder.build();
            } else {
                cameraPositionE = beVar.e(cameraPositionF, this.f7702b, this.f7703c, this.f7705e);
            }
            CameraPosition cameraPosition = cameraPositionE;
            long j7 = this.f7704d;
            this.f7707g = j7 == 0 ? new ax(cameraPosition, true, this.f7706f) : new aj(cameraPosition, true, true, j7, this.f7706f);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return this.f7706f;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final synchronized CameraPosition c(be beVar, long j7) {
        CameraPosition cameraPositionC;
        try {
            if (this.f7707g == null) {
                b(beVar);
            }
            cameraPositionC = this.f7707g.c(beVar, j7);
            this.f7708h = cameraPositionC;
        } catch (Throwable th) {
            throw th;
        }
        if (this.f7709i) {
            return null;
        }
        return cameraPositionC;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    public final synchronized boolean equals(Object obj) {
        boolean z6 = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return false;
        }
        ak akVar = (ak) obj;
        synchronized (akVar) {
            try {
                if (this.f7702b != akVar.f7702b || !com.google.android.libraries.navigation.internal.aad.r.a(this.f7703c, akVar.f7703c) || this.f7704d != akVar.f7704d || !com.google.android.libraries.navigation.internal.aad.r.a(this.f7707g, akVar.f7707g) || this.f7709i != akVar.f7709i || this.f7706f != akVar.f7706f || this.f7701a != akVar.f7701a) {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.aad.q f() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final synchronized void h(boolean z6) {
    }

    public final synchronized int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f7702b), this.f7703c, Long.valueOf(this.f7704d), this.f7707g, Boolean.valueOf(this.f7709i), Boolean.valueOf(this.f7701a), Integer.valueOf(this.f7706f)});
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final synchronized boolean i() {
        return this.f7709i || this.f7707g.i() || this.f7701a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final synchronized boolean k(CameraPosition cameraPosition, be beVar) {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.k()) {
                return this.f7707g.k(cameraPosition, beVar);
            }
            if (com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().t()) {
                float f7 = cameraPosition.zoom;
                CameraPosition cameraPosition2 = this.f7708h;
                if (f7 != cameraPosition2.zoom || !cameraPosition.target.equals(cameraPosition2.target)) {
                    this.f7701a = true;
                }
            } else {
                this.f7701a = true;
            }
            if (this.f7709i) {
                return false;
            }
            CameraPosition cameraPosition3 = this.f7708h;
            boolean z6 = cameraPosition3.zoom > cameraPosition.zoom && (cameraPosition3.target.equals(cameraPosition.target) ^ true);
            this.f7709i = z6;
            return !z6;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarD;
        com.google.android.libraries.navigation.internal.aad.aj ajVarB = com.google.android.libraries.navigation.internal.aad.aj.f(this).b("zoomBy", this.f7702b);
        ajVarB.g("focusPixel", this.f7703c);
        ajVarD = ajVarB.d("durationMs", this.f7704d);
        ajVarD.g("actualAnimation", this.f7707g);
        return ajVarD.e("hasReachedClampingLimit", this.f7709i).c("animationReason", this.f7706f).e("isOuterExhausted", this.f7701a).toString();
    }
}
