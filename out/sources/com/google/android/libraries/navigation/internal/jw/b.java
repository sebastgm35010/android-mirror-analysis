package com.google.android.libraries.navigation.internal.jw;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class b extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.fz.h f27125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f27129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.jp.b f27130f;

    public b(com.google.android.libraries.navigation.internal.fz.h hVar, int i7, String str, String str2, Integer num, com.google.android.libraries.navigation.internal.jp.b bVar) {
        Objects.requireNonNull(hVar);
        this.f27125a = hVar;
        this.f27126b = i7;
        Objects.requireNonNull(str);
        this.f27127c = str;
        this.f27128d = str2;
        this.f27129e = num;
        Objects.requireNonNull(bVar);
        this.f27130f = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.u
    public final int a() {
        return this.f27126b;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.u
    public final com.google.android.libraries.navigation.internal.fz.h b() {
        return this.f27125a;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.u
    public final com.google.android.libraries.navigation.internal.jp.b c() {
        return this.f27130f;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.u
    public final Integer d() {
        return this.f27129e;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.u
    public final String e() {
        return this.f27127c;
    }

    public final boolean equals(Object obj) {
        String str;
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f27125a.equals(uVar.b()) && this.f27126b == uVar.a() && this.f27127c.equals(uVar.e()) && ((str = this.f27128d) != null ? str.equals(uVar.f()) : uVar.f() == null) && ((num = this.f27129e) != null ? num.equals(uVar.d()) : uVar.d() == null) && this.f27130f.equals(uVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.u
    public final String f() {
        return this.f27128d;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f27125a.hashCode() ^ 1000003) * 1000003) ^ this.f27126b) * 1000003) ^ this.f27127c.hashCode();
        String str = this.f27128d;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        Integer num = this.f27129e;
        return ((iHashCode2 ^ (num != null ? num.hashCode() : 0)) * 1000003) ^ this.f27130f.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.jp.b bVar = this.f27130f;
        return "{" + String.valueOf(this.f27125a) + SearchAddress.SEPARATOR + this.f27126b + SearchAddress.SEPARATOR + this.f27127c + SearchAddress.SEPARATOR + this.f27128d + SearchAddress.SEPARATOR + this.f27129e + SearchAddress.SEPARATOR + bVar.toString() + "}";
    }
}
