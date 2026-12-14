package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.cr.cc;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.ze.by;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cc f20570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f20571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final er f20574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final by f20575f;

    public a(cc ccVar, er erVar, boolean z6, boolean z7, er erVar2, by byVar) {
        Objects.requireNonNull(ccVar);
        this.f20570a = ccVar;
        Objects.requireNonNull(erVar);
        this.f20571b = erVar;
        this.f20572c = z6;
        this.f20573d = z7;
        Objects.requireNonNull(erVar2);
        this.f20574e = erVar2;
        Objects.requireNonNull(byVar);
        this.f20575f = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bp.ao
    public final cc a() {
        return this.f20570a;
    }

    @Override // com.google.android.libraries.navigation.internal.bp.ao
    public final er b() {
        return this.f20571b;
    }

    @Override // com.google.android.libraries.navigation.internal.bp.ao
    public final er c() {
        return this.f20574e;
    }

    @Override // com.google.android.libraries.navigation.internal.bp.ao
    public final by d() {
        return this.f20575f;
    }

    @Override // com.google.android.libraries.navigation.internal.bp.ao
    public final boolean e() {
        return this.f20572c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ao) {
            ao aoVar = (ao) obj;
            if (this.f20570a.equals(aoVar.a()) && ht.i(this.f20571b, aoVar.b()) && this.f20572c == aoVar.e() && this.f20573d == aoVar.f() && ht.i(this.f20574e, aoVar.c()) && this.f20575f.equals(aoVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.bp.ao
    public final boolean f() {
        return this.f20573d;
    }

    public final int hashCode() {
        return ((((((((((this.f20570a.hashCode() ^ 1000003) * 1000003) ^ this.f20571b.hashCode()) * 1000003) ^ (true != this.f20572c ? 1237 : 1231)) * 1000003) ^ (true != this.f20573d ? 1237 : 1231)) * 1000003) ^ this.f20574e.hashCode()) * 1000003) ^ this.f20575f.hashCode();
    }

    public final String toString() {
        by byVar = this.f20575f;
        er erVar = this.f20574e;
        er erVar2 = this.f20571b;
        return "{" + String.valueOf(this.f20570a) + SearchAddress.SEPARATOR + String.valueOf(erVar2) + SearchAddress.SEPARATOR + this.f20572c + SearchAddress.SEPARATOR + this.f20573d + SearchAddress.SEPARATOR + String.valueOf(erVar) + SearchAddress.SEPARATOR + String.valueOf(byVar) + "}";
    }
}
