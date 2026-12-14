package com.google.android.libraries.navigation.internal.pq;

import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.navigation.internal.aaf.bj;
import com.google.android.libraries.navigation.internal.ps.aq;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile transient int f32309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile transient boolean f32310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile transient String f32311i;

    public b(aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qw.a aVar, aq aqVar, Integer num, bj bjVar) {
        super(awVar, caVar, aVar, aqVar, num, null);
    }

    @Override // com.google.android.libraries.navigation.internal.pq.a
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b) || hashCode() != obj.hashCode()) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (!this.f32303a.equals(fVar.a()) || !this.f32304b.equals(fVar.c()) || !this.f32305c.equals(fVar.d()) || !this.f32306d.equals(fVar.b()) || !this.f32307e.equals(fVar.e())) {
                return false;
            }
            fVar.f();
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.a, com.google.android.libraries.navigation.internal.pq.f
    public final int hashCode() {
        if (!this.f32310h) {
            synchronized (this) {
                try {
                    if (!this.f32310h) {
                        this.f32309g = (((((((((this.f32303a.hashCode() ^ 1000003) * 1000003) ^ this.f32304b.hashCode()) * 1000003) ^ this.f32305c.hashCode()) * 1000003) ^ this.f32306d.hashCode()) * 1000003) ^ this.f32307e.hashCode()) * 1000003;
                        this.f32310h = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f32309g;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.a
    public final String toString() {
        if (this.f32311i == null) {
            synchronized (this) {
                try {
                    if (this.f32311i == null) {
                        this.f32311i = "TileCacheKey{tileLayerId=" + this.f32303a.f3670b + ", tileLayerState=" + this.f32304b.toString() + ", bitmask=" + this.f32305c.toString() + ", legend=" + this.f32306d.toString() + ", glStateToken=" + this.f32307e + ", ddsRestyler=" + BuildConfig.TRAVIS + "}";
                        if (this.f32311i == null) {
                            throw new NullPointerException("toString() cannot return null");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f32311i;
    }
}
