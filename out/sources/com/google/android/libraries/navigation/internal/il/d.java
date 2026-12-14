package com.google.android.libraries.navigation.internal.il;

import android.content.Context;
import android.os.StatFs;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.aef.ek;
import com.google.android.libraries.navigation.internal.aef.en;
import com.google.android.libraries.navigation.internal.aef.x;
import com.google.android.libraries.navigation.internal.aef.y;
import com.google.android.libraries.navigation.internal.kd.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.aw;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f26491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final an f26493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ic.p f26494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f26495f;

    public d(Context context, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, Executor executor, an anVar) {
        com.google.android.libraries.navigation.internal.ic.p pVar = new com.google.android.libraries.navigation.internal.ic.p((dg) com.google.android.libraries.navigation.internal.go.m.f25095a.H(7), context, com.google.android.libraries.navigation.internal.ic.m.PERSISTENT_FILE, "SavedClientParameters.data");
        this.f26490a = context;
        this.f26491b = bVar;
        this.f26492c = aVar;
        this.f26495f = executor;
        this.f26493d = anVar;
        this.f26494e = pVar;
    }

    public final synchronized com.google.android.libraries.navigation.internal.go.m a() {
        final com.google.android.libraries.navigation.internal.go.m mVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersCache.loadFrom");
        try {
            final com.google.android.libraries.navigation.internal.ic.o oVarA = this.f26494e.a();
            mVar = (com.google.android.libraries.navigation.internal.go.m) oVarA.f26174a;
            if (mVar == null) {
                mVar = null;
            } else if (!oVarA.f26175b) {
                bb bbVar = (bb) mVar.H(5);
                bbVar.z(mVar);
                com.google.android.libraries.navigation.internal.go.l lVar = (com.google.android.libraries.navigation.internal.go.l) bbVar;
                y yVar = ((com.google.android.libraries.navigation.internal.go.m) lVar.f15117b).f25101f;
                if (yVar == null) {
                    yVar = y.f17677a;
                }
                bb bbVar2 = (bb) yVar.H(5);
                bbVar2.z(yVar);
                x xVar = (x) bbVar2;
                if (!xVar.f15117b.G()) {
                    xVar.x();
                }
                ((y) xVar.f15117b).f17680c = dj.f15216a;
                y yVar2 = mVar.f25101f;
                if (yVar2 == null) {
                    yVar2 = y.f17677a;
                }
                int size = yVar2.f17680c.size();
                for (int i7 = 0; i7 < size; i7++) {
                    y yVar3 = mVar.f25101f;
                    if (yVar3 == null) {
                        yVar3 = y.f17677a;
                    }
                    en enVar = (en) yVar3.f17680c.get(i7);
                    bb bbVar3 = (bb) enVar.H(5);
                    bbVar3.z(enVar);
                    ek ekVar = (ek) bbVar3;
                    if (!ekVar.f15117b.G()) {
                        ekVar.x();
                    }
                    en enVar2 = (en) ekVar.f15117b;
                    en enVar3 = en.f16800a;
                    enVar2.f16801b &= -3;
                    enVar2.f16805f = 0L;
                    xVar.d((en) ekVar.v());
                }
                y yVar4 = (y) xVar.v();
                if (!lVar.f15117b.G()) {
                    lVar.x();
                }
                com.google.android.libraries.navigation.internal.go.m mVar2 = (com.google.android.libraries.navigation.internal.go.m) lVar.f15117b;
                yVar4.getClass();
                mVar2.f25101f = yVar4;
                mVar2.f25097b |= 8;
                if (!lVar.f15117b.G()) {
                    lVar.x();
                }
                com.google.android.libraries.navigation.internal.go.m mVar3 = (com.google.android.libraries.navigation.internal.go.m) lVar.f15117b;
                mVar3.f25097b &= -5;
                mVar3.f25100e = 0L;
                mVar = (com.google.android.libraries.navigation.internal.go.m) lVar.v();
            }
            this.f26495f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.il.c
                @Override // java.lang.Runnable
                public final void run() {
                    long availableBytes;
                    d dVar = this.f26487a;
                    com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).a(am.f27411f);
                    com.google.android.libraries.navigation.internal.ic.o oVar = oVarA;
                    oVar.a(jVar);
                    try {
                        if (((com.google.android.libraries.navigation.internal.hp.q) ((aw) dVar.f26493d).f39454a).b()) {
                            oVar.a((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).a(am.f27412g));
                            int i8 = oVar.f26176c;
                            File filesDir = dVar.f26490a.getFilesDir();
                            long totalBytes = 0;
                            if (filesDir == null) {
                                availableBytes = 0;
                            } else {
                                try {
                                    availableBytes = new StatFs(filesDir.getPath()).getAvailableBytes();
                                } catch (IllegalArgumentException unused) {
                                    availableBytes = 0;
                                }
                            }
                            long jI = com.google.android.libraries.navigation.internal.hp.l.i(availableBytes);
                            File filesDir2 = dVar.f26490a.getFilesDir();
                            if (filesDir2 != null) {
                                try {
                                    totalBytes = new StatFs(filesDir2.getPath()).getTotalBytes();
                                } catch (IllegalArgumentException unused2) {
                                }
                            }
                            long jI2 = com.google.android.libraries.navigation.internal.hp.l.i(totalBytes);
                            ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).a(am.f27414i)).a(jI);
                            ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).a(am.f27413h)).a(jI2);
                            if (i8 == 7) {
                                ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).a(am.f27416k)).a(jI);
                                ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).a(am.f27415j)).a(jI2);
                            }
                        }
                    } catch (com.google.android.libraries.navigation.internal.hp.p unused3) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 688)).p("Unable to determine if app is in foreground");
                    }
                    com.google.android.libraries.navigation.internal.go.m mVar4 = mVar;
                    if (mVar4 != null) {
                        ((com.google.android.libraries.navigation.internal.kc.a) dVar.f26492c.a()).f(am.f27407b, TimeUnit.MINUTES.convert(dVar.f26491b.g().toEpochMilli() - mVar4.f25100e, TimeUnit.MILLISECONDS));
                    }
                }
            });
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
        return mVar;
    }

    public final synchronized boolean b(String str, Locale locale, long j7, y yVar, com.google.android.libraries.navigation.internal.ic.p pVar) {
        boolean zC;
        try {
            com.google.android.libraries.navigation.internal.go.l lVar = (com.google.android.libraries.navigation.internal.go.l) com.google.android.libraries.navigation.internal.go.m.f25095a.q();
            if (!lVar.f15117b.G()) {
                lVar.x();
            }
            com.google.android.libraries.navigation.internal.go.m mVar = (com.google.android.libraries.navigation.internal.go.m) lVar.f15117b;
            yVar.getClass();
            mVar.f25101f = yVar;
            mVar.f25097b |= 8;
            String strB = aq.b(str);
            if (!lVar.f15117b.G()) {
                lVar.x();
            }
            com.google.android.libraries.navigation.internal.go.m mVar2 = (com.google.android.libraries.navigation.internal.go.m) lVar.f15117b;
            mVar2.f25097b |= 1;
            mVar2.f25098c = strB;
            String string = locale.toString();
            if (!lVar.f15117b.G()) {
                lVar.x();
            }
            com.google.android.libraries.navigation.internal.go.m mVar3 = (com.google.android.libraries.navigation.internal.go.m) lVar.f15117b;
            string.getClass();
            mVar3.f25097b |= 2;
            mVar3.f25099d = string;
            if (!lVar.f15117b.G()) {
                lVar.x();
            }
            com.google.android.libraries.navigation.internal.go.m mVar4 = (com.google.android.libraries.navigation.internal.go.m) lVar.f15117b;
            mVar4.f25097b |= 4;
            mVar4.f25100e = j7;
            zC = pVar.c((com.google.android.libraries.navigation.internal.go.m) lVar.v(), pVar.f26178b.incrementAndGet());
            if (zC) {
                com.google.android.libraries.navigation.internal.fo.d.a(this.f26490a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zC;
    }

    public final synchronized void c(String str, Locale locale, long j7, y yVar) {
        b(str, locale, j7, yVar, this.f26494e);
    }
}
