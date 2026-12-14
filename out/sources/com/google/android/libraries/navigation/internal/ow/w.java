package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends com.google.android.libraries.navigation.internal.pz.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f30914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f30915b;

    public w(y yVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar) {
        super(agVar);
        this.f30914a = false;
        this.f30915b = yVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.j, com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final void F(com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar2, com.google.android.libraries.geo.mapcore.renderer.w wVar) {
        if (!this.f30914a) {
            super.F(akVar, akVar2, wVar);
            return;
        }
        ((com.google.android.libraries.navigation.internal.pz.j) this).f33131g = new com.google.android.libraries.geo.mapcore.internal.vector.gl.r() { // from class: com.google.android.libraries.navigation.internal.ow.u
            @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.r
            public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, float[] fArr) {
                com.google.android.libraries.geo.mapcore.internal.vector.gl.t.a(tVar, zVar, null, f7, false, false, fArr);
            }
        };
        super.F(akVar, akVar2, wVar);
        this.f4532p = true;
        ((com.google.android.libraries.navigation.internal.pz.j) this).f33131g = new com.google.android.libraries.geo.mapcore.internal.vector.gl.r() { // from class: com.google.android.libraries.navigation.internal.ow.v
            @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.r
            public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, float[] fArr) {
                com.google.android.libraries.geo.mapcore.internal.vector.gl.t.a(tVar, zVar, null, f7, false, true, fArr);
            }
        };
        super.F(akVar, akVar2, wVar);
        ((com.google.android.libraries.navigation.internal.pz.j) this).f33131g = new com.google.android.libraries.geo.mapcore.internal.vector.gl.r() { // from class: com.google.android.libraries.navigation.internal.ow.u
            @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.r
            public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, float[] fArr) {
                com.google.android.libraries.geo.mapcore.internal.vector.gl.t.a(tVar, zVar, null, f7, false, false, fArr);
            }
        };
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final void b(long j7) {
        this.f30915b.B();
    }
}
