package com.google.android.libraries.navigation.internal.aaf;

/* JADX INFO: loaded from: classes4.dex */
final class am implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f6247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f6248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f6249c;

    public am(float f7, int i7, int i8) {
        this.f6247a = f7;
        this.f6248b = i7;
        this.f6249c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_ZOOM_BY_FIXING);
        acVar.v(this.f6247a, this.f6248b, this.f6249c, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_ZOOM_BY_FIXING";
    }
}
