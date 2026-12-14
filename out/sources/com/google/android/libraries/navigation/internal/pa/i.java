package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.navigation.internal.ps.ay;
import com.google.android.libraries.navigation.internal.ps.bl;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ci;
import com.google.android.libraries.navigation.internal.ps.cj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.qe.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f30979a;

    public i(f fVar) {
        this.f30979a = fVar;
    }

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
    @Override // com.google.android.libraries.navigation.internal.qe.i
    public final void a(bx bxVar, com.google.android.libraries.navigation.internal.qe.h hVar, bw bwVar) {
        int i7 = hVar.f33612j;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 != 0) {
            if (i8 == 1) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(867)).s("IO error for %s", bxVar);
                this.f30979a.a(bxVar, 1, null);
                return;
            } else if (i8 != 3) {
                this.f30979a.a(bxVar, 1, null);
                return;
            } else {
                this.f30979a.a(bxVar, 2, null);
                return;
            }
        }
        if (bwVar == null || !(bwVar instanceof cj)) {
            this.f30979a.a(bxVar, 1, null);
            return;
        }
        int i9 = er.f39868d;
        List arrayList = lr.f40142a;
        ci ciVarJ = ((cj) bwVar).j();
        while (ciVarJ.hasNext()) {
            bl next = ciVarJ.next();
            if (next.a() == 3) {
                com.google.android.libraries.navigation.internal.ps.g gVar = (com.google.android.libraries.navigation.internal.ps.g) next;
                com.google.android.libraries.navigation.internal.pb.b bVar = !ay.f(gVar.f32682i, 8) ? null : new com.google.android.libraries.navigation.internal.pb.b(gVar.f32687n, gVar.f32680g);
                if (bVar != null) {
                    if (arrayList.isEmpty()) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(bVar);
                }
            }
        }
        arrayList.size();
        this.f30979a.a(bxVar, 0, arrayList);
    }
}
