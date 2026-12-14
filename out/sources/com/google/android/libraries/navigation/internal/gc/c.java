package com.google.android.libraries.navigation.internal.gc;

import com.google.android.libraries.navigation.internal.abb.ln;
import com.google.maps.android.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f24731c;

    public /* synthetic */ c(boolean z6, int i7, int i8) {
        this.f24729a = z6;
        this.f24730b = (i8 & 2) != 0 ? 0 : i7;
        this.f24731c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24729a == cVar.f24729a && this.f24730b == cVar.f24730b && Intrinsics.e(null, null);
    }

    public final int hashCode() {
        int i7 = this.f24730b;
        return (((true != this.f24729a ? 1237 : 1231) * 31) + (i7 == 0 ? 0 : ln.a(i7))) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ConnectivityState(connected=");
        sb.append(this.f24729a);
        sb.append(", networkType=");
        int i7 = this.f24730b;
        sb.append((Object) (i7 != 0 ? ln.toString$ar$edu$9bc04cb6_0(i7) : BuildConfig.TRAVIS));
        sb.append(", downstreamBandwidthKbps=");
        sb.append((Object) null);
        sb.append(")");
        return sb.toString();
    }
}
