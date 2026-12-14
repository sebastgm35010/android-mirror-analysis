package com.google.android.libraries.navigation.internal.vv;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bk;
import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38111c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.vv.m");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bk f38112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bh f38113b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f38115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f38116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f38117g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38118h;

    public m(int i7, int i8, h hVar, bk bkVar, bh bhVar) {
        this.f38114d = i7;
        this.f38115e = i8;
        this.f38116f = hVar;
        this.f38112a = bkVar;
        this.f38113b = bhVar;
    }

    private final synchronized k e(k kVar) {
        try {
            c cVar = this.f38117g;
            cVar.f38087a++;
            cVar.f38088b++;
            final b bVar = new b(kVar);
            bVar.f38086c = null;
            b bVar2 = cVar.f38089c;
            bVar.f38085b = bVar2;
            if (bVar2 != null) {
                bVar2.f38086c = bVar;
            }
            cVar.f38089c = bVar;
            if (cVar.f38090d == null) {
                cVar.f38090d = bVar;
            }
            f();
            if (!this.f38117g.c(bVar)) {
                final by byVar = kVar.f38107c;
                byVar.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.vv.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (byVar.isCancelled()) {
                            this.f38091a.b(bVar);
                        }
                    }
                }, this.f38112a);
            }
            c cVar2 = this.f38117g;
            if (cVar2.f38087a <= this.f38115e) {
                return null;
            }
            return (k) cVar2.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.libraries.navigation.internal.ze.bk, java.util.concurrent.Executor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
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
    private final void f() {
        int i7;
        ?? A;
        while (this.f38113b.isDone() && this.f38117g.f38089c != null && (i7 = this.f38118h) < this.f38114d) {
            this.f38118h = i7 + 1;
            ?? r6 = this.f38112a;
            int iOrdinal = this.f38116f.ordinal();
            if (iOrdinal == 0) {
                c cVar = this.f38117g;
                A = cVar.a(cVar.f38089c);
            } else {
                if (iOrdinal != 1) {
                    throw new AssertionError(this.f38116f);
                }
                A = this.f38117g.b();
            }
            r6.execute(A);
        }
    }

    public final bh a(String str, l lVar) {
        k kVar = new k(this, str, new f(lVar), SystemClock.elapsedRealtime());
        k kVarE = e(kVar);
        if (kVarE != null) {
            kVarE.f38107c.an(new i());
        }
        return kVar.f38107c;
    }

    public final synchronized void b(b bVar) {
        c cVar = this.f38117g;
        if (cVar.c(bVar)) {
            return;
        }
        cVar.a(bVar);
    }

    public final synchronized void c() {
        this.f38118h--;
        f();
    }

    public final synchronized void d() {
        f();
    }
}
