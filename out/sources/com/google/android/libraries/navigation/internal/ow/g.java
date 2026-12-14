package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class g extends eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pz.f f30776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f30778c;

    public g() {
    }

    @Override // com.google.android.libraries.navigation.internal.ow.eo
    public final ep a() {
        com.google.android.libraries.navigation.internal.pz.f fVar;
        if (this.f30778c == 1 && (fVar = this.f30776a) != null) {
            return new h(fVar, this.f30777b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f30776a == null) {
            sb.append(" drawMode");
        }
        if (this.f30778c == 0) {
            sb.append(" epoch");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.ow.eo
    public final void b(com.google.android.libraries.navigation.internal.pz.f fVar) {
        if (fVar == null) {
            throw new NullPointerException("Null drawMode");
        }
        this.f30776a = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.eo
    public final void c(int i7) {
        this.f30777b = i7;
        this.f30778c = (byte) 1;
    }

    public g(ep epVar) {
        h hVar = (h) epVar;
        this.f30776a = hVar.f30847a;
        this.f30777b = hVar.f30848b;
        this.f30778c = (byte) 1;
    }
}
