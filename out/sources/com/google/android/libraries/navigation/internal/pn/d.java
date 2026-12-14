package com.google.android.libraries.navigation.internal.pn;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.gb.f;
import com.google.android.libraries.navigation.internal.gb.j;
import com.google.android.libraries.navigation.internal.gb.p;
import com.google.android.libraries.navigation.internal.nk.e;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f32197e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final br f32199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f32200h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f32198f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32193a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32194b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32195c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f32196d = new Runnable() { // from class: com.google.android.libraries.navigation.internal.pn.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f32185a.f();
        }
    };

    static {
        fu.s("SAMSUNG-SGH-I747", "SGH-T999", "SCH-I535", "SPH-L710", "SGH-I337", "SCH-I545", new String[0]);
    }

    public d(f fVar, com.google.android.libraries.navigation.internal.mb.b bVar, br brVar) {
        new HashMap();
        this.f32197e = bVar;
        this.f32199g = brVar;
        this.f32200h = 64;
        fVar.d(this, "GLTileCacheManager");
    }

    private final synchronized void i() {
        int i7 = this.f32193a;
        String[] strArr = e.f29327a;
        Trace.setCounter("GLTileCacheManager - glDataSize (B)", i7);
        Trace.setCounter("GLTileCacheManager - javaAndNativeDataSize (B)", this.f32194b);
    }

    private static boolean j(j jVar, long j7) {
        if (jVar == null) {
            return false;
        }
        if (j7 != 0 && ((b) jVar.f24681b).f32189d > j7) {
            return false;
        }
        com.google.android.libraries.navigation.internal.pq.e eVar = ((b) jVar.f24681b).f32186a;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized String a() {
        int iC;
        StringBuilder sb;
        try {
            Iterator it = this.f32198f.entrySet().iterator();
            iC = 0;
            while (it.hasNext()) {
                iC += ((c) ((Map.Entry) it.next()).getValue()).c();
            }
            int i7 = this.f32194b * 10;
            sb = new StringBuilder();
            int i8 = (i7 + 524288) / 1048576;
            sb.append(i8 / 10);
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
            sb.append(i8 % 10);
        } catch (Throwable th) {
            throw th;
        }
        return "javaAndNativeDataSize: " + sb.toString() + " tileCount: " + iC;
    }

    public final synchronized com.google.android.libraries.navigation.internal.pq.d b(com.google.android.libraries.navigation.internal.pq.f fVar, bx bxVar, boolean z6) {
        com.google.android.libraries.navigation.internal.pq.e eVarC;
        eVarC = c(fVar, bxVar, z6, this.f32197e.c());
        if (eVarC != null) {
            eVarC.s();
        }
        return eVarC;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:3:0x0001, B:6:0x000e, B:21:0x004f, B:10:0x0020, B:12:0x0028, B:14:0x002c, B:16:0x0032, B:17:0x003b, B:19:0x0042), top: B:28:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:3:0x0001, B:6:0x000e, B:21:0x004f, B:10:0x0020, B:12:0x0028, B:14:0x002c, B:16:0x0032, B:17:0x003b, B:19:0x0042), top: B:28:0x0001 }] */
    public final synchronized com.google.android.libraries.navigation.internal.pq.e c(com.google.android.libraries.navigation.internal.pq.f fVar, bx bxVar, boolean z6, long j7) {
        b bVar;
        com.google.android.libraries.navigation.internal.pq.e eVar;
        try {
            c cVar = (c) this.f32198f.get(fVar);
            if (cVar != null) {
                bVar = (b) cVar.f(bxVar);
                if (bVar != null) {
                    eVar = bVar.f32186a;
                    if (eVar != null || eVar.z()) {
                        bVar.f32189d = j7;
                        cVar.f32190c = j7;
                    } else {
                        bVar.f32186a.s();
                        cVar.g(bxVar);
                    }
                } else if (z6) {
                    cVar.m(bxVar, new b(j7));
                    cVar.f32190c = j7;
                }
                bVar = null;
            } else if (z6) {
                cVar = new c(this, this.f32200h);
                this.f32198f.put(fVar, cVar);
                z6 = true;
                bVar = (b) cVar.f(bxVar);
                if (bVar != null) {
                    eVar = bVar.f32186a;
                    if (eVar != null) {
                    }
                    bVar.f32189d = j7;
                    cVar.f32190c = j7;
                } else if (z6) {
                    cVar.m(bxVar, new b(j7));
                    cVar.f32190c = j7;
                }
                bVar = null;
            } else {
                bVar = null;
            }
            if (bVar == null) {
                return null;
            }
            return bVar.f32186a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(com.google.android.libraries.navigation.internal.pq.f fVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("clearAllByCacheKey");
        try {
            c cVar = (c) this.f32198f.get(fVar);
            if (cVar != null) {
                cVar.k();
                this.f32198f.remove(fVar);
                i();
            }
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

    public final synchronized void e(com.google.android.libraries.navigation.internal.pq.f fVar, bx bxVar, com.google.android.libraries.navigation.internal.pq.e eVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("insertByCacheKey");
        try {
            eVar.p();
            c cVar = (c) this.f32198f.get(fVar);
            if (cVar == null) {
                cVar = new c(this, this.f32200h);
                this.f32198f.put(fVar, cVar);
            }
            b bVar = (b) cVar.e(bxVar);
            if (bVar == null) {
                eVar.s();
            } else {
                com.google.android.libraries.navigation.internal.pq.e eVar2 = bVar.f32186a;
                if (eVar2 != null) {
                    this.f32193a -= bVar.f32187b;
                    this.f32194b -= bVar.f32188c;
                    eVar2.s();
                    bVar.f32186a.s();
                } else {
                    this.f32195c++;
                }
                bVar.f32186a = eVar;
                bVar.f32187b = eVar.i();
                int iJ = eVar.j();
                bVar.f32188c = iJ;
                this.f32193a += bVar.f32187b;
                this.f32194b += iJ;
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = e.b("trim");
                try {
                    long jC = this.f32197e.c() - 500;
                    boolean zBooleanValue = ((Boolean) this.f32199g.a()).booleanValue();
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : this.f32198f.entrySet()) {
                        c cVar2 = (c) entry.getValue();
                        while (true) {
                            if (cVar2.c() <= cVar2.f32191d && !zBooleanValue) {
                                break;
                            }
                            j jVarS = cVar2.s();
                            if (!j(jVarS, jC)) {
                                break;
                            } else {
                                cVar2.g((bx) jVarS.f24680a);
                            }
                        }
                        if (cVar2.r()) {
                            arrayList.add((com.google.android.libraries.navigation.internal.pq.f) entry.getKey());
                        }
                    }
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f32198f.remove(arrayList.get(i7));
                    }
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    i();
                } catch (Throwable th) {
                    if (dVarB2 != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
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

    public final synchronized void f() {
        j jVarS;
        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("cleanOldCaches");
        try {
            long jC = this.f32197e.c() - 5000;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : this.f32198f.entrySet()) {
                c cVar = (c) entry.getValue();
                long j7 = cVar.f32190c;
                if (j7 > 0 && j7 < jC && (jVarS = cVar.s()) != null) {
                    cVar.g((bx) jVarS.f24680a);
                }
                if (cVar.r()) {
                    arrayList.add((com.google.android.libraries.navigation.internal.pq.f) entry.getKey());
                }
            }
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                this.f32198f.remove(arrayList.get(i7));
            }
            i();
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

    public final synchronized void g(com.google.android.libraries.navigation.internal.pq.f fVar, int i7) {
        try {
            c cVar = (c) this.f32198f.get(fVar);
            if (cVar != null) {
                int i8 = this.f32200h;
                if (i7 > 0) {
                    float f7 = i7;
                    int iCeil = (int) Math.ceil(f7 + f7);
                    int i9 = cVar.f32191d;
                    if (iCeil > i9) {
                        cVar.f32191d = iCeil;
                    } else {
                        cVar.f32191d = i9 - ((int) Math.ceil((i9 - iCeil) * 0.05f));
                    }
                }
                int i10 = cVar.f32191d;
                if (i10 < 16) {
                    cVar.f32191d = 16;
                    i10 = 16;
                }
                if (i10 > i8) {
                    cVar.f32191d = i8;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized void h(float f7) {
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("trimToFractionOfMeasuredSize");
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : this.f32198f.entrySet()) {
                    c cVar = (c) entry.getValue();
                    float fC = cVar.c() * f7;
                    while (cVar.c() > ((int) fC)) {
                        j jVarS = cVar.s();
                        if (!j(jVarS, 0L)) {
                            break;
                        } else {
                            cVar.g((bx) jVarS.f24680a);
                        }
                    }
                    if (cVar.r()) {
                        arrayList.add((com.google.android.libraries.navigation.internal.pq.f) entry.getKey());
                    }
                }
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    this.f32198f.remove(arrayList.get(i7));
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
                i();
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
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
