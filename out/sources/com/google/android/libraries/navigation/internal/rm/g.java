package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.wf.ez;
import com.google.android.libraries.navigation.internal.wf.fb;
import com.google.android.libraries.navigation.internal.wf.fc;
import com.google.android.libraries.navigation.internal.ya.am;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f34153a;

    public g(j jVar) {
        this.f34153a = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ea A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0013, B:12:0x0020, B:16:0x0030, B:18:0x0038, B:20:0x003a, B:22:0x004b, B:24:0x0051, B:26:0x005b, B:27:0x0060, B:29:0x0069, B:33:0x0076, B:35:0x0080, B:39:0x0090, B:41:0x0094, B:46:0x00a4, B:47:0x00aa, B:49:0x00b0, B:51:0x00b8, B:53:0x00ca, B:56:0x00d0, B:58:0x00d4, B:45:0x009f, B:59:0x00de, B:62:0x00e4, B:70:0x0106, B:72:0x010c, B:73:0x0113, B:75:0x0117, B:77:0x011d, B:79:0x0121, B:82:0x0136, B:64:0x00ea, B:66:0x00f0, B:67:0x00f6, B:69:0x00fc, B:83:0x013a, B:85:0x013c), top: B:89:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f0 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0013, B:12:0x0020, B:16:0x0030, B:18:0x0038, B:20:0x003a, B:22:0x004b, B:24:0x0051, B:26:0x005b, B:27:0x0060, B:29:0x0069, B:33:0x0076, B:35:0x0080, B:39:0x0090, B:41:0x0094, B:46:0x00a4, B:47:0x00aa, B:49:0x00b0, B:51:0x00b8, B:53:0x00ca, B:56:0x00d0, B:58:0x00d4, B:45:0x009f, B:59:0x00de, B:62:0x00e4, B:70:0x0106, B:72:0x010c, B:73:0x0113, B:75:0x0117, B:77:0x011d, B:79:0x0121, B:82:0x0136, B:64:0x00ea, B:66:0x00f0, B:67:0x00f6, B:69:0x00fc, B:83:0x013a, B:85:0x013c), top: B:89:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc A[Catch: all -> 0x002b, LOOP:1: B:67:0x00f6->B:69:0x00fc, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0013, B:12:0x0020, B:16:0x0030, B:18:0x0038, B:20:0x003a, B:22:0x004b, B:24:0x0051, B:26:0x005b, B:27:0x0060, B:29:0x0069, B:33:0x0076, B:35:0x0080, B:39:0x0090, B:41:0x0094, B:46:0x00a4, B:47:0x00aa, B:49:0x00b0, B:51:0x00b8, B:53:0x00ca, B:56:0x00d0, B:58:0x00d4, B:45:0x009f, B:59:0x00de, B:62:0x00e4, B:70:0x0106, B:72:0x010c, B:73:0x0113, B:75:0x0117, B:77:0x011d, B:79:0x0121, B:82:0x0136, B:64:0x00ea, B:66:0x00f0, B:67:0x00f6, B:69:0x00fc, B:83:0x013a, B:85:0x013c), top: B:89:0x0003 }] */
    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        Iterator it;
        j jVar;
        ez ezVar;
        boolean z6;
        synchronized (this.f34153a) {
            try {
                j jVar2 = this.f34153a;
                if (jVar2.f34162g && jVar2.f34166k.d()) {
                    com.google.android.libraries.navigation.internal.sn.h hVar = ((com.google.android.libraries.navigation.internal.rc.h) bVar).f33976b;
                    if (((com.google.android.libraries.navigation.internal.rc.h) bVar).f33977c == null && hVar == null) {
                        this.f34153a.j();
                        this.f34153a.k();
                    }
                    if (hVar != null) {
                        if (this.f34153a.u(hVar)) {
                            return;
                        }
                        j jVar3 = this.f34153a;
                        jVar3.f34164i = true;
                        com.google.android.libraries.navigation.internal.di.o oVarB = jVar3.f34172q.b();
                        m mVar = this.f34153a.f34165j;
                        z zVarQ = oVarB != null ? oVarB.q() : null;
                        cg cgVarA = this.f34153a.f34166k.a();
                        if (zVarQ != null) {
                            mVar.f34191d.add(zVarQ);
                        }
                        com.google.android.libraries.navigation.internal.rg.b bVarC = hVar.c();
                        com.google.android.libraries.navigation.internal.rg.b bVar2 = mVar.f34192e;
                        boolean z7 = bVar2 == null || !am.a(bVar2.f34054b, bVarC.f34054b);
                        mVar.f34192e = bVarC;
                        if (!mVar.f34193f.isEmpty()) {
                            int iC = mVar.f34192e.c();
                            int i7 = mVar.f34192e.f34061i;
                            if (iC != -1 && i7 != -1) {
                                if (mVar.f34188a && cgVarA.equals(mVar.f34189b)) {
                                    z6 = false;
                                } else {
                                    mVar.f34188a = true;
                                    mVar.f34189b = cgVarA;
                                    z6 = true;
                                }
                                for (l lVar : mVar.f34193f) {
                                    if (!z6) {
                                        int iAbs = Math.abs(iC - lVar.f34185c);
                                        int iAbs2 = Math.abs(i7 - lVar.f34186d);
                                        if ((iAbs <= 0 || iAbs < lVar.f34183a) && (iAbs2 <= 0 || iAbs2 < lVar.f34184b)) {
                                        }
                                    }
                                    lVar.f34185c = iC;
                                    lVar.f34186d = i7;
                                    lVar.f34187e.a();
                                }
                            }
                        }
                        fc fcVar = mVar.f34194g;
                        if (fcVar != null) {
                            if (z7) {
                                fcVar.a();
                            } else if (hVar.f()) {
                                it = mVar.f34190c.iterator();
                                while (it.hasNext()) {
                                    ((fb) it.next()).a();
                                }
                            }
                        } else if (!z7) {
                            if (hVar.f()) {
                                it = mVar.f34190c.iterator();
                                while (it.hasNext()) {
                                    ((fb) it.next()).a();
                                }
                            }
                        }
                        com.google.android.libraries.navigation.internal.uu.b bVar3 = this.f34153a.f34167l;
                        if (bVar3 != null) {
                            bVar3.a(hVar.c());
                        }
                        if (hVar.f35872h && (ezVar = (jVar = this.f34153a).f34174s) != null && !jVar.f34163h) {
                            jVar.f34163h = true;
                            ezVar.a(jVar.f34166k.a(), true ^ (this.f34153a.f34166k.f34122c.size() > 1));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
