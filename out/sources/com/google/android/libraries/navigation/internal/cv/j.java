package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f22181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f22182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f22183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bb f22185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f22186f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final bm.a f22187g;

    public j(er erVar, er erVar2, er erVar3, int i7, bb bbVar, String str, bm.a aVar) {
        this.f22181a = erVar;
        this.f22182b = erVar2;
        this.f22183c = erVar3;
        this.f22184d = i7;
        this.f22185e = bbVar;
        this.f22187g = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    public final int a() {
        return this.f22184d;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    public final bb b() {
        return this.f22185e;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    @Deprecated
    public final er c() {
        return this.f22182b;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    @Deprecated
    public final er d() {
        return this.f22183c;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    public final er e() {
        return this.f22181a;
    }

    public final boolean equals(Object obj) {
        bb bbVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (ht.i(this.f22181a, wVar.e()) && ht.i(this.f22182b, wVar.c()) && ht.i(this.f22183c, wVar.d()) && this.f22184d == wVar.a() && ((bbVar = this.f22185e) != null ? bbVar.equals(wVar.b()) : wVar.b() == null)) {
                wVar.g();
                bm.a aVar = this.f22187g;
                if (aVar != null ? aVar.equals(wVar.f()) : wVar.f() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    public final bm.a f() {
        return this.f22187g;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.w
    public final String g() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f22181a.hashCode() ^ 1000003) * 1000003) ^ this.f22182b.hashCode()) * 1000003) ^ this.f22183c.hashCode();
        bb bbVar = this.f22185e;
        int iHashCode2 = bbVar == null ? 0 : bbVar.hashCode();
        int i7 = ((iHashCode * 1000003) ^ this.f22184d) * 1000003;
        bm.a aVar = this.f22187g;
        return ((i7 ^ iHashCode2) * (-721379959)) ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        bm.a aVar = this.f22187g;
        bb bbVar = this.f22185e;
        er erVar = this.f22183c;
        er erVar2 = this.f22182b;
        return "{" + String.valueOf(this.f22181a) + SearchAddress.SEPARATOR + String.valueOf(erVar2) + SearchAddress.SEPARATOR + String.valueOf(erVar) + SearchAddress.SEPARATOR + this.f22184d + SearchAddress.SEPARATOR + String.valueOf(bbVar) + SearchAddress.SEPARATOR + ((String) null) + SearchAddress.SEPARATOR + String.valueOf(aVar) + "}";
    }
}
