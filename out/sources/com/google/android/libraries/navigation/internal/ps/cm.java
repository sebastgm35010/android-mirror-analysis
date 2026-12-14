package com.google.android.libraries.navigation.internal.ps;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.jy;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32664a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32665b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f32666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ez f32667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ez f32668e;

    public cm(com.google.android.libraries.navigation.internal.aff.a aVar) {
        ez ezVar = lw.f40155b;
        this.f32667d = ezVar;
        this.f32668e = ezVar;
        this.f32666c = aVar;
    }

    private final synchronized void e(ez ezVar, ez ezVar2) {
        this.f32667d = ezVar;
        this.f32668e = ezVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized ck a(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.acg.an anVar) {
        try {
            er erVar = (er) this.f32668e.get(anVar);
            ck ckVar = null;
            if (erVar != null) {
                loop0: for (int i7 = 0; i7 < erVar.size(); i7++) {
                    cl clVar = (cl) erVar.get(i7);
                    for (int i8 = 0; i8 < clVar.f32662a.size(); i8++) {
                        if (((bx) clVar.f32662a.get(i8)).e().k(zVar)) {
                            ckVar = clVar.f32663b;
                            break loop0;
                        }
                    }
                }
            }
            if (ckVar == null) {
                ckVar = (ck) this.f32667d.get(anVar);
            }
            if (ckVar != null) {
                return ckVar;
            }
            return ck.f32660b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("init ZoomTableManager");
        try {
            c();
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void c() {
        ez ezVarB;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ZoomTableManager.onParametersChanged");
        try {
            synchronized (this) {
                try {
                    com.google.android.libraries.navigation.internal.acg.ar arVar = ((com.google.android.libraries.navigation.internal.nv.p) this.f32666c.a()).f().f12561c;
                    if (arVar == null) {
                        arVar = com.google.android.libraries.navigation.internal.acg.ar.f12640a;
                    }
                    com.google.android.libraries.navigation.internal.adh.bz<com.google.android.libraries.navigation.internal.acg.al> bzVar = arVar.f12643c;
                    int i7 = com.google.android.libraries.navigation.internal.hp.o.f26050a;
                    HashMap map = new HashMap(bzVar.size(), 1.0f);
                    int i8 = 0;
                    for (com.google.android.libraries.navigation.internal.acg.al alVar : bzVar) {
                        if (alVar.f12599f.size() > 0) {
                            i8++;
                            int[] iArr = new int[alVar.f12599f.size()];
                            for (int i9 = 0; i9 < alVar.f12599f.size(); i9++) {
                                iArr[i9] = alVar.f12599f.d(i9);
                            }
                            ck ckVar = new ck(iArr);
                            com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                            if (anVarB == null) {
                                anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                            }
                            if (anVarB != com.google.android.libraries.navigation.internal.acg.an.UNKNOWN) {
                                if (map.containsKey(anVarB)) {
                                    anVarB.name();
                                } else {
                                    map.put(anVarB, ckVar);
                                }
                            }
                        } else {
                            com.google.android.libraries.navigation.internal.acg.an anVarB2 = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                            if (anVarB2 == null) {
                                anVarB2 = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                            }
                            if (anVarB2 != com.google.android.libraries.navigation.internal.acg.an.GMM_LABELS_ONLY) {
                                com.google.android.libraries.navigation.internal.acg.an anVarB3 = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                                if (anVarB3 == null) {
                                    anVarB3 = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                                }
                                if (anVarB3 != com.google.android.libraries.navigation.internal.acg.an.GMM_ROAD_GRAPH) {
                                    com.google.android.libraries.navigation.internal.acg.an anVarB4 = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                                    if (anVarB4 == null) {
                                        anVarB4 = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                                    }
                                    if (anVarB4 != com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_PERSONALIZED_SMARTMAPS_PER_TILE) {
                                        com.google.android.libraries.navigation.internal.acg.an anVarB5 = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                                        if (anVarB5 == null) {
                                            anVarB5 = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                                        }
                                        anVarB5.name();
                                    }
                                }
                            }
                        }
                    }
                    if (i8 == 0) {
                        ezVarB = lw.f40155b;
                    } else {
                        map.put(com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY, ck.f32659a);
                        ezVarB = jy.b(map);
                    }
                    com.google.android.libraries.navigation.internal.acg.ar arVar2 = ((com.google.android.libraries.navigation.internal.nv.p) this.f32666c.a()).f().f12561c;
                    if (arVar2 == null) {
                        arVar2 = com.google.android.libraries.navigation.internal.acg.ar.f12640a;
                    }
                    com.google.android.libraries.navigation.internal.adh.bz<com.google.android.libraries.navigation.internal.acg.al> bzVar2 = arVar2.f12643c;
                    HashMap map2 = new HashMap(bzVar2.size(), 1.0f);
                    for (com.google.android.libraries.navigation.internal.acg.al alVar2 : bzVar2) {
                        if (alVar2.f12599f.size() > 0) {
                            com.google.android.libraries.navigation.internal.acg.an anVarB6 = com.google.android.libraries.navigation.internal.acg.an.b(alVar2.f12596c);
                            if (anVarB6 == null) {
                                anVarB6 = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                            }
                            if (anVarB6 != com.google.android.libraries.navigation.internal.acg.an.UNKNOWN && !map2.containsKey(anVarB6)) {
                                em emVar = new em();
                                for (com.google.android.libraries.navigation.internal.acg.bz bzVar3 : alVar2.f12600g) {
                                    int[] iArr2 = new int[bzVar3.f12795b.size()];
                                    for (int i10 = 0; i10 < bzVar3.f12795b.size(); i10++) {
                                        iArr2[i10] = bzVar3.f12795b.d(i10);
                                    }
                                    emVar.h(new cl(new ck(iArr2), bzVar3.f12796c));
                                }
                                map2.put(anVarB6, emVar.g());
                            }
                        }
                    }
                    e(ezVarB, jy.b(map2));
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this.f32664a) {
                try {
                    this.f32665b = true;
                    while (this.f32664a.size() > 0) {
                        ((com.google.android.libraries.navigation.internal.pz.ah) this.f32664a.get(0)).a();
                        this.f32664a.remove(0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th3) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public final synchronized boolean d() {
        return !this.f32667d.isEmpty();
    }
}
