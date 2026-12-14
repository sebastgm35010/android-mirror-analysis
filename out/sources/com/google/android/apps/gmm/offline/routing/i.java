package com.google.android.apps.gmm.offline.routing;

import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.aef.hf;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.ho;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.ig;
import com.google.android.libraries.navigation.internal.aef.ii;
import com.google.android.libraries.navigation.internal.aef.ij;

/* JADX INFO: loaded from: classes3.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2726b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.offline.routing.i");

    static {
        ig igVar = (ig) ij.f17216a.q();
        int i7 = ii.f17214c;
        if (!igVar.f15117b.G()) {
            igVar.x();
        }
        ij ijVar = (ij) igVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        ijVar.f17221e = i8;
        ijVar.f17218b |= 2;
        ho hoVar = (ho) hp.f17126a.q();
        hf hfVar = (hf) hl.f17090a.q();
        at atVar = at.NO_ROUTES_FOUND;
        if (!hfVar.f15117b.G()) {
            hfVar.x();
        }
        hl hlVar = (hl) hfVar.f15117b;
        hlVar.f17097g = atVar.f13398i;
        hlVar.f17092b |= 8;
        if (!hoVar.f15117b.G()) {
            hoVar.x();
        }
        hp hpVar = (hp) hoVar.f15117b;
        hl hlVar2 = (hl) hfVar.v();
        hlVar2.getClass();
        hpVar.f17129c = hlVar2;
        hpVar.f17128b |= 1;
        if (!igVar.f15117b.G()) {
            igVar.x();
        }
        ij ijVar2 = (ij) igVar.f15117b;
        hp hpVar2 = (hp) hoVar.v();
        hpVar2.getClass();
        ijVar2.f17219c = hpVar2;
        ijVar2.f17218b |= 1;
        f2725a = ((ij) igVar.v()).m();
    }

    static void a(com.google.android.apps.gmm.jni.util.c cVar) {
        if (cVar == null) {
            return;
        }
        if (cVar.f2423a.equals(com.google.android.libraries.navigation.internal.ade.a.RESOURCE_EXHAUSTED)) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 422)).p("OfflineRoutingHelpers");
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2726b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(cVar)).F((char) 421)).o();
        }
    }
}
