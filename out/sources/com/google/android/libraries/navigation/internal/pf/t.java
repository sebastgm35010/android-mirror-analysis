package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class t extends dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f31848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ej f31849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private dv f31850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31851d;

    public t() {
        this.f31848a = com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dz
    public final ea a() {
        dv dvVar;
        int i7;
        ej ejVar = this.f31849b;
        if (ejVar != null && (dvVar = this.f31850c) != null && (i7 = this.f31851d) != 0) {
            return new u(ejVar, dvVar, i7, this.f31848a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f31849b == null) {
            sb.append(" opInfo");
        }
        if (this.f31850c == null) {
            sb.append(" visibility");
        }
        if (this.f31851d == 0) {
            sb.append(" reason");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dz
    public final void b(com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f31848a = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dz
    public final void c(ej ejVar) {
        if (ejVar == null) {
            throw new NullPointerException("Null opInfo");
        }
        this.f31849b = ejVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dz
    public final void d(int i7) {
        this.f31851d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dz
    public final void e(dv dvVar) {
        if (dvVar == null) {
            throw new NullPointerException("Null visibility");
        }
        this.f31850c = dvVar;
    }

    public t(ea eaVar) {
        this.f31848a = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        u uVar = (u) eaVar;
        this.f31849b = uVar.f31852a;
        this.f31850c = uVar.f31853b;
        this.f31851d = uVar.f31855d;
        this.f31848a = uVar.f31854c;
    }
}
