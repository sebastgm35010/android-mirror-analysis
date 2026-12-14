package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Bitmap;
import android.graphics.Picture;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class b extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Picture f25965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p.d f25966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f25967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f25968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25969e;

    public b(Picture picture, com.google.android.libraries.navigation.internal.p.d dVar, Bitmap.Config config, int i7, int i8) {
        this.f25965a = picture;
        this.f25966b = dVar;
        this.f25967c = config;
        this.f25968d = i7;
        this.f25969e = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.s
    public final int a() {
        return this.f25969e;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.s
    public final int b() {
        return this.f25968d;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.s
    public final Bitmap.Config c() {
        return this.f25967c;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.s
    public final Picture d() {
        return this.f25965a;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.s
    public final com.google.android.libraries.navigation.internal.p.d e() {
        return this.f25966b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f25965a.equals(sVar.d()) && this.f25966b.equals(sVar.e()) && this.f25967c.equals(sVar.c()) && this.f25968d == sVar.b() && this.f25969e == sVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f25965a.hashCode() ^ 1000003) * 1000003) ^ this.f25966b.hashCode()) * 1000003) ^ this.f25967c.hashCode()) * 1000003) ^ this.f25968d) * 1000003) ^ this.f25969e;
    }

    public final String toString() {
        Bitmap.Config config = this.f25967c;
        com.google.android.libraries.navigation.internal.p.d dVar = this.f25966b;
        return "{" + String.valueOf(this.f25965a) + SearchAddress.SEPARATOR + String.valueOf(dVar) + SearchAddress.SEPARATOR + String.valueOf(config) + SearchAddress.SEPARATOR + this.f25968d + SearchAddress.SEPARATOR + this.f25969e + "}";
    }
}
