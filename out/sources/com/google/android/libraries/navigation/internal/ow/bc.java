package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
public final class bc extends ah implements com.google.android.libraries.navigation.internal.nu.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh f30394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30395d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.ba f30397h;

    public bc(com.google.android.libraries.navigation.internal.ps.c cVar, de deVar, ag agVar, dh dhVar, com.google.android.libraries.navigation.internal.ace.ed edVar, int i7, com.google.android.libraries.navigation.internal.nu.ag agVar2) {
        super(deVar, agVar, com.google.android.libraries.navigation.internal.pf.eo.ar(edVar, null, i7, com.google.android.libraries.navigation.internal.pf.ch.e(cVar)), agVar2);
        this.f30397h = com.google.android.libraries.navigation.internal.nu.ba.f29482a;
        this.f30394c = dhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.on.b
    public final com.google.android.libraries.geo.mapcore.api.model.z a() {
        com.google.android.libraries.navigation.internal.ps.c cVar = ((com.google.android.libraries.navigation.internal.pf.m) ((com.google.android.libraries.navigation.internal.pf.b) ((ah) this).f30312f).f31453f).f31816a;
        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
        return cVar.f32601a;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.ox.d
    public final void aq() {
        c();
        super.aq();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.t
    public final void c() {
        synchronized (this) {
            try {
                this.f30394c.f30577a.remove(this);
                if (this.f30396g && this.f30395d) {
                    this.f30394c.b(this, this.f30397h);
                }
                this.f30396g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.t
    public final void d(com.google.android.libraries.navigation.internal.nu.ba baVar) {
        boolean z6;
        com.google.android.libraries.navigation.internal.nu.ba baVar2;
        synchronized (this) {
            z6 = this.f30396g;
            com.google.android.libraries.navigation.internal.nu.ba baVar3 = this.f30397h;
            com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) baVar3.H(5);
            bbVar.z(baVar3);
            com.google.android.libraries.navigation.internal.nu.av avVar = (com.google.android.libraries.navigation.internal.nu.av) bbVar;
            avVar.z(baVar);
            baVar2 = (com.google.android.libraries.navigation.internal.nu.ba) avVar.v();
            this.f30397h = baVar2;
            this.f30395d = true;
        }
        if (!z6) {
            this.f30394c.b(this, baVar2);
        }
        ((ah) this).f30311e.g();
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.ox.d
    public final /* bridge */ /* synthetic */ void g() {
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.ox.d
    public final void h() {
        synchronized (this) {
            try {
                if (!this.f30396g && this.f30395d) {
                    this.f30394c.c(this);
                }
                this.f30395d = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        super.h();
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.nu.u
    public final /* bridge */ /* synthetic */ void m() {
        throw null;
    }

    public bc(com.google.android.libraries.navigation.internal.ps.c cVar, de deVar, ag agVar, dh dhVar, com.google.android.libraries.navigation.internal.ace.ed edVar, int i7, com.google.android.libraries.navigation.internal.nu.ag agVar2, byte[] bArr) {
        super(deVar, agVar, com.google.android.libraries.navigation.internal.pf.eo.ar(edVar, null, i7, com.google.android.libraries.navigation.internal.pf.ch.e(cVar)), agVar2, false);
        this.f30397h = com.google.android.libraries.navigation.internal.nu.ba.f29482a;
        this.f30394c = dhVar;
    }
}
