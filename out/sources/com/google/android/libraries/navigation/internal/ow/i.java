package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
final class i extends gv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f30894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.internal.vector.gl.o f30895b;

    public i(Bitmap bitmap, com.google.android.libraries.geo.mapcore.internal.vector.gl.o oVar) {
        if (bitmap == null) {
            throw new NullPointerException("Null bitmap");
        }
        this.f30894a = bitmap;
        if (oVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f30895b = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gv
    public final Bitmap a() {
        return this.f30894a;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gv
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.o b() {
        return this.f30895b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gv) {
            gv gvVar = (gv) obj;
            if (this.f30894a.equals(gvVar.a()) && this.f30895b.equals(gvVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f30894a.hashCode() ^ 1000003) * 1000003) ^ this.f30895b.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.o oVar = this.f30895b;
        return "BitmapCacheKey{bitmap=" + this.f30894a.toString() + ", type=" + oVar.toString() + "}";
    }
}
