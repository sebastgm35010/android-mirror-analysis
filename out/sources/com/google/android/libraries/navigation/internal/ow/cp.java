package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cp implements com.google.android.libraries.navigation.internal.pk.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pf.ej f30523a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f30524b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ps.v f30525c;

    public cp(com.google.android.libraries.navigation.internal.ps.v vVar) {
        this.f30525c = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pk.f
    public final boolean a(com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.ace.ae aeVar) {
        long jP;
        if (com.google.android.libraries.navigation.internal.ps.f.a(ejVar.n().f11883q, aeVar)) {
            return true;
        }
        com.google.android.libraries.navigation.internal.ps.v vVarJ = ejVar.j();
        if (vVarJ == null && ejVar.o().f11938c != 0) {
            vVarJ = this.f30525c;
        }
        if (vVarJ == null) {
            return false;
        }
        synchronized (this) {
            try {
                if (ejVar == this.f30523a) {
                    jP = this.f30524b;
                } else {
                    this.f30523a = ejVar;
                    com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
                    int i7 = ejVar.o().f11938c;
                    if (i7 != 0) {
                        jP = vVarJ.f32778c.b(i7).f32558b;
                    } else {
                        jP = (edVarN.f11868b & 16384) != 0 ? he.p(edVarN.f11879m, new com.google.android.libraries.navigation.internal.afa.fb(com.google.android.libraries.navigation.internal.pf.eh.a(edVarN)), vVarJ.f32779d) : -1L;
                    }
                    this.f30524b = jP;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jP == -1) {
            return false;
        }
        com.google.android.libraries.navigation.internal.ps.bb bbVar = vVarJ.f32779d;
        List list = ejVar.n().f11883q;
        List list2 = (List) bbVar.f32498b.f32673b.p((int) jP);
        if (list2 == null) {
            if (list.isEmpty()) {
                return false;
            }
            return com.google.android.libraries.navigation.internal.ps.f.a(list, aeVar);
        }
        if (!list2.isEmpty()) {
            if (list.isEmpty()) {
                list = list2;
            } else {
                ArrayList arrayList = new ArrayList(list2.size() + list.size());
                com.google.android.libraries.navigation.internal.yc.gv gvVarI = com.google.android.libraries.navigation.internal.yc.gx.i(list2.iterator());
                com.google.android.libraries.navigation.internal.yc.gv gvVarI2 = com.google.android.libraries.navigation.internal.yc.gx.i(list.iterator());
                while (gvVarI.hasNext() && gvVarI2.hasNext()) {
                    int iCompare = com.google.android.libraries.navigation.internal.ps.f.f32672a.compare((com.google.android.libraries.navigation.internal.ace.u) gvVarI.a(), (com.google.android.libraries.navigation.internal.ace.u) gvVarI2.a());
                    if (iCompare < 0) {
                        arrayList.add((com.google.android.libraries.navigation.internal.ace.u) gvVarI.next());
                    } else if (iCompare > 0) {
                        arrayList.add((com.google.android.libraries.navigation.internal.ace.u) gvVarI2.next());
                    } else {
                        arrayList.add((com.google.android.libraries.navigation.internal.ace.u) gvVarI.next());
                        gvVarI2.next();
                    }
                }
                com.google.android.libraries.navigation.internal.yc.gx.f(arrayList, gvVarI);
                com.google.android.libraries.navigation.internal.yc.gx.f(arrayList, gvVarI2);
                list = arrayList;
            }
        }
        return com.google.android.libraries.navigation.internal.ps.f.a(list, aeVar);
    }
}
