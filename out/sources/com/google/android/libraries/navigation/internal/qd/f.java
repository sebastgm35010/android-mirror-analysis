package com.google.android.libraries.navigation.internal.qd;

/* JADX INFO: loaded from: classes4.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f33540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f33541b;

    public f(h hVar, byte[] bArr) {
        this.f33540a = bArr;
        this.f33541b = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.libraries.navigation.internal.ps.bw, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.ya.an anVarI;
        h hVar = this.f33541b;
        k kVar = hVar.f33545c;
        com.google.android.libraries.navigation.internal.ps.bx bxVar = hVar.f33543a;
        com.google.android.libraries.navigation.internal.qe.i iVar = hVar.f33544b;
        byte[] bArr = this.f33540a;
        if (bArr.length == 0) {
            anVarI = com.google.android.libraries.navigation.internal.ya.an.i(new com.google.android.libraries.navigation.internal.ps.t((com.google.android.libraries.navigation.internal.dv.s) kVar.b(bxVar).v(), k.f33553b, bxVar, com.google.android.libraries.geo.mapcore.api.model.az.UNKNOWN));
        } else {
            com.google.android.libraries.navigation.internal.dv.s sVar = (com.google.android.libraries.navigation.internal.dv.s) kVar.b(bxVar).v();
            bp bpVar = kVar.f33559h;
            com.google.android.libraries.navigation.internal.acg.an anVar = k.f33553b;
            com.google.android.libraries.navigation.internal.ps.q qVar = (com.google.android.libraries.navigation.internal.ps.q) bpVar.a(sVar, anVar, bxVar, bArr, com.google.android.libraries.geo.mapcore.api.model.az.NETWORK);
            if (qVar.f32766a == com.google.android.libraries.navigation.internal.ps.cd.IO_ERROR) {
                kVar.f(bxVar, iVar, com.google.android.libraries.navigation.internal.qe.h.IO_ERROR, null);
                kVar.f33557f.a(bxVar);
                RuntimeException runtimeException = new RuntimeException("I/O error unpacking tile");
                runtimeException.fillInStackTrace();
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) k.f33552a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(runtimeException)).F((char) 1082)).o();
            }
            if (!qVar.f32767b.g()) {
                anVar.name();
            }
            anVarI = qVar.f32767b;
        }
        if (anVarI.g()) {
            ?? C = anVarI.c();
            kVar.f33555d.e(bxVar, C);
            kVar.f33557f.b(bxVar);
            kVar.f(bxVar, iVar, com.google.android.libraries.navigation.internal.qe.h.OK, C);
        }
    }
}
