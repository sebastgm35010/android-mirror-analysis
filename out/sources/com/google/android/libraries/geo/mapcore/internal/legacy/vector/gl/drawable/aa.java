package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ps.bl;
import com.google.android.libraries.navigation.internal.ps.ci;
import com.google.android.libraries.navigation.internal.ps.cj;
import com.google.android.libraries.navigation.internal.yc.cg;
import java.util.Comparator;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes4.dex */
final class aa implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IdentityHashMap f4031a;

    public aa(com.google.android.libraries.navigation.internal.pp.c cVar, cj cjVar) {
        this.f4031a = new IdentityHashMap(cjVar.f32643f.size());
        ci ciVarJ = cjVar.j();
        while (ciVarJ.hasNext()) {
            bl next = ciVarJ.next();
            this.f4031a.put(next, Integer.valueOf(cVar.e(next).H));
        }
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        bl blVar = (bl) obj;
        bl blVar2 = (bl) obj2;
        Integer num = (Integer) this.f4031a.get(blVar);
        Integer num2 = (Integer) this.f4031a.get(blVar2);
        return cg.f39791b.c(num == null ? 0 : num.intValue(), num2 != null ? num2.intValue() : 0).c(blVar.b(), blVar2.b()).c(blVar.c(), blVar2.c()).a();
    }
}
