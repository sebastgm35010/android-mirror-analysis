package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ys.ca;

/* JADX INFO: loaded from: classes4.dex */
final class j extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ca f26982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f26984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f26985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f26986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f26987f;

    public j(ca caVar, int i7, com.google.android.libraries.navigation.internal.ht.b bVar, com.google.android.libraries.navigation.internal.ht.b bVar2, com.google.android.libraries.navigation.internal.ht.b bVar3, com.google.android.libraries.navigation.internal.ht.b bVar4) {
        this.f26982a = caVar;
        this.f26983b = i7;
        this.f26984c = bVar;
        this.f26985d = bVar2;
        this.f26986e = bVar3;
        this.f26987f = bVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.aa
    public final int a() {
        return this.f26983b;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.aa
    public final com.google.android.libraries.navigation.internal.ht.b b() {
        return this.f26984c;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.aa
    public final com.google.android.libraries.navigation.internal.ht.b c() {
        return this.f26985d;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.aa
    public final com.google.android.libraries.navigation.internal.ht.b d() {
        return this.f26987f;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.aa
    public final com.google.android.libraries.navigation.internal.ht.b e() {
        return this.f26986e;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.ht.b bVar;
        com.google.android.libraries.navigation.internal.ht.b bVar2;
        com.google.android.libraries.navigation.internal.ht.b bVar3;
        com.google.android.libraries.navigation.internal.ht.b bVar4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa) {
            aa aaVar = (aa) obj;
            if (this.f26982a.equals(aaVar.f()) && this.f26983b == aaVar.a() && ((bVar = this.f26984c) != null ? bVar.equals(aaVar.b()) : aaVar.b() == null) && ((bVar2 = this.f26985d) != null ? bVar2.equals(aaVar.c()) : aaVar.c() == null) && ((bVar3 = this.f26986e) != null ? bVar3.equals(aaVar.e()) : aaVar.e() == null) && ((bVar4 = this.f26987f) != null ? bVar4.equals(aaVar.d()) : aaVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.aa
    public final ca f() {
        return this.f26982a;
    }

    public final int hashCode() {
        int iHashCode = this.f26982a.hashCode() ^ 1000003;
        com.google.android.libraries.navigation.internal.ht.b bVar = this.f26984c;
        int iHashCode2 = ((((iHashCode * 1000003) ^ this.f26983b) * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.ht.b bVar2 = this.f26985d;
        int iHashCode3 = (iHashCode2 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.ht.b bVar3 = this.f26986e;
        int iHashCode4 = (iHashCode3 ^ (bVar3 == null ? 0 : bVar3.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.ht.b bVar4 = this.f26987f;
        return iHashCode4 ^ (bVar4 != null ? bVar4.hashCode() : 0);
    }
}
