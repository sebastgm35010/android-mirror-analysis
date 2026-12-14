package com.google.android.libraries.navigation.internal.aal;

/* JADX INFO: loaded from: classes4.dex */
final class an implements bf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ float f7715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ float f7716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f7717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ float f7718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ as f7719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f7720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f7721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ac f7722j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ar f7713a = null;

    public an(as asVar, float f7, float f8, boolean z6, float f9) {
        this.f7715c = f7;
        this.f7716d = f8;
        this.f7717e = z6;
        this.f7718f = f9;
        this.f7719g = asVar;
        this.f7720h = f7;
        this.f7721i = f8;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        if (!this.f7719g.y().f7656j) {
            ac acVarI = awVar.i();
            this.f7722j = acVarI;
            this.f7720h = (float) acVarI.f7661a;
            this.f7721i = (float) acVarI.f7662b;
        }
        if (this.f7717e) {
            this.f7714b = -1.0f;
            this.f7713a = this.f7719g.B(awVar, -1.0f, this.f7722j, 330);
            return;
        }
        float fLog = (float) (Math.log(this.f7718f) / as.f7733a);
        this.f7714b = fLog;
        as asVar = this.f7719g;
        float f7 = this.f7720h;
        float f8 = this.f7721i;
        au auVarC = asVar.C();
        auVarC.b(fLog, 0.0f, f7, f8, 0.0f, 0.0f);
        asVar.D(auVarC, awVar);
        ar arVar = null;
        if (asVar.f7739f != null && asVar.f7737d != null) {
            arVar = new ar(awVar.c() + fLog, awVar.i());
        }
        this.f7713a = arVar;
    }
}
