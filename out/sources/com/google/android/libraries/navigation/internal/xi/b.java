package com.google.android.libraries.navigation.internal.xi;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;

/* JADX INFO: loaded from: classes4.dex */
final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f39244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cy f39245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f39246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f39247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ah f39248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f39249f;

    public b(Uri uri, cy cyVar, com.google.android.libraries.navigation.internal.ya.an anVar, er erVar, ah ahVar, boolean z6) {
        this.f39244a = uri;
        this.f39245b = cyVar;
        this.f39246c = anVar;
        this.f39247d = erVar;
        this.f39248e = ahVar;
        this.f39249f = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final Uri a() {
        return this.f39244a;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final ah b() {
        return this.f39248e;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final com.google.android.libraries.navigation.internal.ya.an c() {
        return this.f39246c;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final er d() {
        return this.f39247d;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final cy e() {
        return this.f39245b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f39244a.equals(mVar.a()) && this.f39245b.equals(mVar.e()) && this.f39246c.equals(mVar.c()) && ht.i(this.f39247d, mVar.d()) && this.f39248e.equals(mVar.b()) && this.f39249f == mVar.f()) {
                mVar.g();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final boolean f() {
        return this.f39249f;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.m
    public final void g() {
    }

    public final int hashCode() {
        return ((((((((((((this.f39244a.hashCode() ^ 1000003) * 1000003) ^ this.f39245b.hashCode()) * 1000003) ^ this.f39246c.hashCode()) * 1000003) ^ this.f39247d.hashCode()) * 1000003) ^ this.f39248e.hashCode()) * 1000003) ^ (true != this.f39249f ? 1237 : 1231)) * 1000003) ^ 1237;
    }

    public final String toString() {
        ah ahVar = this.f39248e;
        er erVar = this.f39247d;
        com.google.android.libraries.navigation.internal.ya.an anVar = this.f39246c;
        cy cyVar = this.f39245b;
        return "ProtoDataStoreConfig{uri=" + String.valueOf(this.f39244a) + ", schema=" + String.valueOf(cyVar) + ", handler=" + String.valueOf(anVar) + ", migrations=" + String.valueOf(erVar) + ", variantConfig=" + String.valueOf(ahVar) + ", useGeneratedExtensionRegistry=" + this.f39249f + ", enableTracing=false}";
    }
}
