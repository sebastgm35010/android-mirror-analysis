package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.aef.dd;
import com.google.android.libraries.navigation.internal.yv.aq;
import com.google.android.libraries.navigation.internal.yv.ar;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ol.i f36611a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36614e;

    public d(int i7, int i8, int i9, com.google.android.libraries.navigation.internal.ol.i iVar) {
        this.f36612c = i7;
        this.f36613d = i8;
        this.f36614e = i9;
        this.f36611a = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.n
    public final com.google.android.libraries.navigation.internal.ol.i a() {
        return this.f36611a;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.n
    public final int b() {
        return this.f36614e;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.n
    public final int c() {
        return this.f36613d;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.n
    public final int d() {
        return this.f36612c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        int i7 = this.f36612c;
        boolean z6 = i7 == nVar.d();
        if (i7 == 0) {
            throw null;
        }
        if (z6) {
            int i8 = this.f36613d;
            boolean z7 = i8 == nVar.c();
            if (i8 == 0) {
                throw null;
            }
            if (z7) {
                int i9 = this.f36614e;
                boolean z8 = i9 == nVar.b();
                if (i9 == 0) {
                    throw null;
                }
                if (z8 && this.f36611a.equals(nVar.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((dd.a(this.f36612c) ^ 1000003) * 1000003) ^ ar.a(this.f36613d)) * 1000003) ^ aq.a(this.f36614e)) * 1000003) ^ this.f36611a.hashCode();
    }

    public final String toString() {
        int i7 = this.f36612c;
        String string$ar$edu$88e556e_0 = BuildConfig.TRAVIS;
        String string$ar$edu$a099e2c_0 = i7 != 0 ? dd.toString$ar$edu$a099e2c_0(i7) : BuildConfig.TRAVIS;
        int i8 = this.f36613d;
        String strValueOf = String.valueOf(string$ar$edu$a099e2c_0);
        String string$ar$edu$b0d0dbfa_0 = i8 != 0 ? ar.toString$ar$edu$b0d0dbfa_0(i8) : BuildConfig.TRAVIS;
        int i9 = this.f36614e;
        String strValueOf2 = String.valueOf(string$ar$edu$b0d0dbfa_0);
        if (i9 != 0) {
            string$ar$edu$88e556e_0 = aq.toString$ar$edu$88e556e_0(i9);
        }
        com.google.android.libraries.navigation.internal.ol.i iVar = this.f36611a;
        return "CameraSnapshot{cameraMoment=" + strValueOf + ", cameraMode=" + strValueOf2 + ", cameraOrientation=" + String.valueOf(string$ar$edu$88e556e_0) + ", relativeCameraPosition=" + String.valueOf(iVar) + "}";
    }
}
