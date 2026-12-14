package com.google.android.libraries.navigation.internal.s;

import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.t;
import com.google.android.libraries.navigation.internal.nw.l;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f34861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final an f34862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final l f34863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final l f34864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final an f34865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ g f34866f;

    public f(g gVar, t tVar, an anVar, l lVar, l lVar2, an anVar2) {
        this.f34866f = gVar;
        this.f34861a = tVar;
        this.f34862b = anVar;
        this.f34863c = lVar;
        this.f34864d = lVar2;
        this.f34865e = anVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.google.android.libraries.navigation.internal.nu.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.google.android.libraries.navigation.internal.nu.g, java.lang.Object] */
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
    @Override // com.google.android.libraries.navigation.internal.s.e
    public final void a() {
        ag agVar = ((com.google.android.libraries.navigation.internal.rk.c) this.f34866f.f34868b).f34078a;
        agVar.h(this.f34861a);
        agVar.f(this.f34861a);
        an anVar = this.f34862b;
        if (anVar.g()) {
            g gVar = this.f34866f;
            ?? C = anVar.c();
            com.google.android.libraries.navigation.internal.nu.a aVar = ((com.google.android.libraries.navigation.internal.rk.b) gVar.f34867a).f34077a;
            aVar.d(C);
            aVar.c(this.f34862b.c());
        }
        this.f34863c.b();
        this.f34864d.b();
        an anVar2 = this.f34865e;
        if (anVar2.g()) {
            anVar2.c();
        }
    }
}
