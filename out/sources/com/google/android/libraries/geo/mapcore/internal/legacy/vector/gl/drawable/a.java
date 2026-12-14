package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

/* JADX INFO: loaded from: classes4.dex */
class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.ai f4029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4030b;

    public a(com.google.android.libraries.navigation.internal.ps.ai aiVar, int i7) {
        if (aiVar == null) {
            throw new NullPointerException("Null style");
        }
        this.f4029a = aiVar;
        this.f4030b = i7;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.m
    public final com.google.android.libraries.navigation.internal.ps.ai a() {
        return this.f4029a;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.m
    public final int b() {
        return this.f4030b;
    }

    public final String toString() {
        int i7 = this.f4030b;
        return "TypedStyle{style=" + this.f4029a.toString() + ", type=" + (i7 != 1 ? "AREA_STROKE" : "LINE_STROKE") + "}";
    }
}
