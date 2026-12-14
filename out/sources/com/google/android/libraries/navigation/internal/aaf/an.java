package com.google.android.libraries.navigation.internal.aaf;

/* JADX INFO: loaded from: classes4.dex */
final class an implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f6250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ float f6251b;

    public an(float f7, float f8) {
        this.f6250a = f7;
        this.f6251b = f8;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_SCROLL_BY);
        acVar.p(this.f6250a, this.f6251b, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_SCROLL_BY";
    }
}
