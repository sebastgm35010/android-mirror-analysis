package com.google.android.libraries.navigation.internal.pq;

import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.navigation.internal.aaf.bj;
import com.google.android.libraries.navigation.internal.ps.aq;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aw f32303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ca f32304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qw.a f32305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aq f32306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f32307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bj f32308f;

    public a(aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qw.a aVar, aq aqVar, Integer num, bj bjVar) {
        if (awVar == null) {
            throw new NullPointerException("Null tileLayerId");
        }
        this.f32303a = awVar;
        if (caVar == null) {
            throw new NullPointerException("Null tileLayerState");
        }
        this.f32304b = caVar;
        this.f32305c = aVar;
        if (aqVar == null) {
            throw new NullPointerException("Null legend");
        }
        this.f32306d = aqVar;
        this.f32307e = num;
        this.f32308f = null;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public final aw a() {
        return this.f32303a;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public final aq b() {
        return this.f32306d;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public final ca c() {
        return this.f32304b;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public final com.google.android.libraries.navigation.internal.qw.a d() {
        return this.f32305c;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public final Integer e() {
        return this.f32307e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f32303a.equals(fVar.a()) && this.f32304b.equals(fVar.c()) && this.f32305c.equals(fVar.d()) && this.f32306d.equals(fVar.b()) && this.f32307e.equals(fVar.e())) {
                fVar.f();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public final bj f() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pq.f
    public int hashCode() {
        return (((((((((this.f32303a.hashCode() ^ 1000003) * 1000003) ^ this.f32304b.hashCode()) * 1000003) ^ this.f32305c.hashCode()) * 1000003) ^ this.f32306d.hashCode()) * 1000003) ^ this.f32307e.hashCode()) * 1000003;
    }

    public String toString() {
        return "TileCacheKey{tileLayerId=" + this.f32303a.f3670b + ", tileLayerState=" + this.f32304b.toString() + ", bitmask=" + this.f32305c.toString() + ", legend=" + this.f32306d.toString() + ", glStateToken=" + this.f32307e + ", ddsRestyler=" + BuildConfig.TRAVIS + "}";
    }
}
