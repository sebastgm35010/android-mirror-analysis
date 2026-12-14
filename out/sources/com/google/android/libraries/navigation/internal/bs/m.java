package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f21125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f21126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ez f21127c;

    public m(er erVar, er erVar2, ez ezVar) {
        Objects.requireNonNull(erVar);
        this.f21125a = erVar;
        Objects.requireNonNull(erVar2);
        this.f21126b = erVar2;
        Objects.requireNonNull(ezVar);
        this.f21127c = ezVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bi
    public final er a() {
        return this.f21126b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bi
    public final er b() {
        return this.f21125a;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bi
    public final ez c() {
        return this.f21127c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bi) {
            bi biVar = (bi) obj;
            if (ht.i(this.f21125a, biVar.b()) && ht.i(this.f21126b, biVar.a()) && this.f21127c.equals(biVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f21125a.hashCode() ^ 1000003) * 1000003) ^ this.f21126b.hashCode()) * 1000003) ^ this.f21127c.hashCode();
    }

    public final String toString() {
        ez ezVar = this.f21127c;
        er erVar = this.f21126b;
        return "{" + String.valueOf(this.f21125a) + SearchAddress.SEPARATOR + String.valueOf(erVar) + SearchAddress.SEPARATOR + String.valueOf(ezVar) + "}";
    }
}
