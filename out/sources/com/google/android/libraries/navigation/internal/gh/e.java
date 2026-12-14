package com.google.android.libraries.navigation.internal.gh;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import androidx.core.util.Consumer;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.aef.fm;
import com.google.android.libraries.navigation.internal.ig.cp;
import com.google.android.libraries.navigation.internal.ku.ai;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.mirror.MirrorGoogleCard;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f24880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gq.b f24881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f24882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f24883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aef.aa f24884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f24885f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f24886g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gr.c f24888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ay.b f24889j;

    private e(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.aef.aa aaVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.gr.c cVar, com.google.android.libraries.navigation.internal.ay.b bVar, com.google.android.libraries.navigation.internal.gq.b bVar2, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3) {
        this.f24880a = dVar;
        this.f24884e = aaVar;
        this.f24887h = aVar;
        this.f24888i = cVar;
        this.f24889j = bVar;
        this.f24881b = bVar2;
        this.f24882c = aVar2;
        this.f24883d = aVar3;
    }

    public static e e(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gf.a aVar, Context context, com.google.android.libraries.navigation.internal.hy.b bVar, fm fmVar, com.google.android.libraries.navigation.internal.gc.l lVar, String str, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.gr.c cVar, an anVar, com.google.android.libraries.navigation.internal.ay.b bVar2, com.google.android.libraries.navigation.internal.gq.b bVar3, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4) {
        int i7;
        String strB = com.google.android.libraries.navigation.internal.ia.a.b(bVar);
        String strA = com.google.android.libraries.navigation.internal.ia.a.a(context);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmServerImpl - create ClientPropertiesProtoBuf");
        try {
            long jLongValue = bVar.c().longValue();
            Resources resources = context.getResources();
            final com.google.android.libraries.navigation.internal.aef.aa aaVar = (com.google.android.libraries.navigation.internal.aef.aa) com.google.android.libraries.navigation.internal.aef.ad.f16291a.q();
            String strI = dVar.i(com.google.android.libraries.navigation.internal.hi.y.O, null);
            if (strI != null) {
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.aef.ad adVar = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                adVar.f16292b |= 1;
                adVar.f16295e = strI;
            }
            String strA2 = aVar.a();
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar2 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            strA2.getClass();
            adVar2.f16292b |= 4;
            adVar2.f16296f = strA2;
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad.e((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            bi biVar = aaVar.f15117b;
            com.google.android.libraries.navigation.internal.aef.ad adVar3 = (com.google.android.libraries.navigation.internal.aef.ad) biVar;
            adVar3.f16292b |= 16384;
            adVar3.f16301k = true;
            if (!biVar.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad.i((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
            Context applicationContext = lVar.f24767b;
            Intrinsics.j(applicationContext, "applicationContext");
            boolean z6 = applicationContext.getResources().getConfiguration().smallestScreenWidthDp >= 600;
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar4 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar4.f16292b |= 268435456;
            adVar4.f16308r = z6;
            boolean zC = lVar.c();
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar5 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar5.f16292b |= Integer.MIN_VALUE;
            adVar5.f16309s = zC;
            boolean z7 = !lVar.g();
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar6 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar6.f16293c |= 1;
            adVar6.f16310t = z7;
            com.google.android.libraries.navigation.internal.aef.q qVar = (com.google.android.libraries.navigation.internal.aef.q) com.google.android.libraries.navigation.internal.aef.r.f17648a.q();
            int i8 = resources.getDisplayMetrics().densityDpi;
            if (!qVar.f15117b.G()) {
                qVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.r rVar = (com.google.android.libraries.navigation.internal.aef.r) qVar.f15117b;
            rVar.f17650b = 1 | rVar.f17650b;
            rVar.f17651c = i8;
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar7 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            com.google.android.libraries.navigation.internal.aef.r rVar2 = (com.google.android.libraries.navigation.internal.aef.r) qVar.v();
            rVar2.getClass();
            adVar7.f16305o = rVar2;
            adVar7.f16292b |= 4194304;
            int i9 = resources.getDisplayMetrics().densityDpi;
            if (i9 > 300) {
                i7 = com.google.android.libraries.navigation.internal.aef.ac.f16289d;
            } else {
                i7 = i9 > 200 ? com.google.android.libraries.navigation.internal.aef.ac.f16288c : com.google.android.libraries.navigation.internal.aef.ac.f16286a;
            }
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            bi biVar2 = aaVar.f15117b;
            com.google.android.libraries.navigation.internal.aef.ad adVar8 = (com.google.android.libraries.navigation.internal.aef.ad) biVar2;
            if (i7 == 0) {
                throw null;
            }
            adVar8.f16304n = i7;
            adVar8.f16292b |= 2097152;
            if (!biVar2.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar9 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            str.getClass();
            adVar9.f16292b |= 1024;
            adVar9.f16298h = str;
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad.h((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
            String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar10 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            strValueOf.getClass();
            adVar10.f16292b |= NTLMConstants.FLAG_UNIDENTIFIED_8;
            adVar10.f16307q = strValueOf;
            com.google.android.libraries.navigation.internal.ku.h hVar = com.google.android.libraries.navigation.internal.ku.h.f27870a;
            int iA = ai.a(context.getApplicationContext());
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            bi biVar3 = aaVar.f15117b;
            com.google.android.libraries.navigation.internal.aef.ad adVar11 = (com.google.android.libraries.navigation.internal.aef.ad) biVar3;
            adVar11.f16293c |= 8192;
            adVar11.B = iA;
            if (!biVar3.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar12 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar12.f16293c |= 512;
            adVar12.f16315y = jLongValue;
            String strA3 = aVar.a();
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar13 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            strA3.getClass();
            adVar13.f16292b |= 4;
            adVar13.f16296f = strA3;
            int iE = bVar.e();
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            bi biVar4 = aaVar.f15117b;
            com.google.android.libraries.navigation.internal.aef.ad adVar14 = (com.google.android.libraries.navigation.internal.aef.ad) biVar4;
            int i10 = iE - 1;
            if (iE == 0) {
                throw null;
            }
            adVar14.E = i10;
            adVar14.f16293c |= 67108864;
            if (!biVar4.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar15 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar15.f16316z = fmVar.f16915g;
            adVar15.f16293c |= 1024;
            com.google.android.libraries.navigation.internal.hp.n.a(bVar.b(), new Consumer() { // from class: com.google.android.libraries.navigation.internal.gh.d
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    String string = ((com.google.android.libraries.navigation.internal.hz.b) obj).toString();
                    com.google.android.libraries.navigation.internal.aef.aa aaVar2 = aaVar;
                    if (!aaVar2.f15117b.G()) {
                        aaVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar16 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar2.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar17 = com.google.android.libraries.navigation.internal.aef.ad.f16291a;
                    string.getClass();
                    adVar16.f16293c |= 256;
                    adVar16.f16314x = string;
                }
            });
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            bi biVar5 = aaVar.f15117b;
            com.google.android.libraries.navigation.internal.aef.ad adVar16 = (com.google.android.libraries.navigation.internal.aef.ad) biVar5;
            adVar16.f16293c |= 64;
            adVar16.f16312v = strA;
            if (!biVar5.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar17 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar17.f16293c |= 128;
            adVar17.f16313w = strB;
            String strC = com.google.android.libraries.navigation.internal.lz.b.c(context.getContentResolver(), "logging_id2", "");
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar18 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
            adVar18.f16292b |= 131072;
            adVar18.f16302l = strC;
            if (dVarB != null) {
                Trace.endSection();
            }
            return new e(dVar, aaVar, aVar2, cVar, bVar2, bVar3, aVar3, aVar4);
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final String a() {
        String str;
        synchronized (this.f24884e) {
            str = ((com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.f15117b).f16300j;
        }
        return str;
    }

    public final void b(String str, String str2) {
        synchronized (this.f24884e) {
            try {
                if (Objects.equals(((com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.f15117b).f16300j, aq.b(str))) {
                    if (str2 == null) {
                        com.google.android.libraries.navigation.internal.aef.aa aaVar = this.f24884e;
                        if (!aaVar.f15117b.G()) {
                            aaVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                        adVar.f16292b &= -4097;
                        adVar.f16300j = com.google.android.libraries.navigation.internal.aef.ad.f16291a.f16300j;
                    } else {
                        com.google.android.libraries.navigation.internal.aef.aa aaVar2 = this.f24884e;
                        if (!aaVar2.f15117b.G()) {
                            aaVar2.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar2 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar2.f15117b;
                        adVar2.f16292b |= 4096;
                        adVar2.f16300j = str2;
                    }
                    com.google.android.libraries.navigation.internal.fz.f fVar = com.google.android.libraries.navigation.internal.fz.h.f24611d;
                    com.google.android.libraries.navigation.internal.fz.a aVar = com.google.android.libraries.navigation.internal.fz.i.f24614a;
                    Object objB = aVar != null ? aVar.b() : null;
                    com.google.android.libraries.navigation.internal.fz.b bVar = com.google.android.libraries.navigation.internal.fz.i.f24615b;
                    if (bVar == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    new Account(fVar.f24613f, MirrorGoogleCard.PACKAGE_NAME);
                    bVar.c(str2, objB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f24884e) {
            try {
                com.google.android.libraries.navigation.internal.aef.aa aaVar = this.f24884e;
                bi biVar = aaVar.f15117b;
                if (((com.google.android.libraries.navigation.internal.aef.ad) biVar).f16299i) {
                    return;
                }
                if (!biVar.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.aef.ad.g((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
                String strA = com.google.android.libraries.navigation.internal.fz.h.f24611d.a();
                if (strA != null && !strA.isEmpty()) {
                    com.google.android.libraries.navigation.internal.aef.aa aaVar2 = this.f24884e;
                    if (!aaVar2.f15117b.G()) {
                        aaVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar = (com.google.android.libraries.navigation.internal.aef.ad) aaVar2.f15117b;
                    adVar.f16292b |= 4096;
                    adVar.f16300j = strA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        boolean z6;
        synchronized (this.f24884e) {
            z6 = (((com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.f15117b).f16292b & 4096) != 0;
        }
        return z6;
    }

    public final com.google.android.libraries.navigation.internal.aef.ad f(com.google.android.libraries.navigation.internal.gt.d dVar, String str) {
        synchronized (this.f24884e) {
            if (str != null) {
                try {
                    com.google.android.libraries.navigation.internal.aef.aa aaVar = this.f24884e;
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar2 = com.google.android.libraries.navigation.internal.aef.ad.f16291a;
                    adVar.F = dj.f15216a;
                    com.google.android.libraries.navigation.internal.aef.aa aaVar2 = this.f24884e;
                    if (!aaVar2.f15117b.G()) {
                        aaVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar3 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar2.f15117b;
                    bz bzVar = adVar3.F;
                    if (!bzVar.c()) {
                        adVar3.F = bi.y(bzVar);
                    }
                    adVar3.F.add(str);
                } catch (Throwable th) {
                    throw th;
                }
            }
            em emVar = new em();
            bq bqVar = ((cp) this.f24887h).a().f9722b;
            int i7 = com.google.android.libraries.navigation.internal.gt.e.f25248k;
            emVar.j(bqVar);
            emVar.j(this.f24888i.a());
            er erVarG = emVar.g();
            synchronized (this.f24884e) {
                try {
                    com.google.android.libraries.navigation.internal.aef.aa aaVar3 = this.f24884e;
                    if (!aaVar3.f15117b.G()) {
                        aaVar3.x();
                    }
                    bi biVar = aaVar3.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar4 = com.google.android.libraries.navigation.internal.aef.ad.f16291a;
                    ((com.google.android.libraries.navigation.internal.aef.ad) biVar).f16306p = bj.f15127a;
                    if (!biVar.G()) {
                        aaVar3.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar5 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar3.f15117b;
                    bq bqVar2 = adVar5.f16306p;
                    if (!bqVar2.c()) {
                        adVar5.f16306p = bi.w(bqVar2);
                    }
                    com.google.android.libraries.navigation.internal.adh.b.n(erVarG, adVar5.f16306p);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            com.google.android.libraries.navigation.internal.aef.p pVar = (com.google.android.libraries.navigation.internal.aef.p) this.f24880a.g(com.google.android.libraries.navigation.internal.hi.y.bU, com.google.android.libraries.navigation.internal.aef.p.class, null);
            if (pVar != null) {
                synchronized (this.f24884e) {
                    try {
                        com.google.android.libraries.navigation.internal.aef.aa aaVar4 = this.f24884e;
                        if (!aaVar4.f15117b.G()) {
                            aaVar4.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar6 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar4.f15117b;
                        adVar6.D = pVar.f17647e;
                        adVar6.f16293c |= NTLMConstants.FLAG_UNIDENTIFIED_8;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            com.google.android.libraries.navigation.internal.hp.n.a(com.google.android.libraries.navigation.internal.ay.b.a(), new Consumer() { // from class: com.google.android.libraries.navigation.internal.gh.c
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    com.google.android.libraries.navigation.internal.abb.l lVar = (com.google.android.libraries.navigation.internal.abb.l) obj;
                    e eVar = this.f24878a;
                    synchronized (eVar.f24884e) {
                        try {
                            com.google.android.libraries.navigation.internal.aef.aa aaVar5 = eVar.f24884e;
                            if (!aaVar5.f15117b.G()) {
                                aaVar5.x();
                            }
                            com.google.android.libraries.navigation.internal.aef.ad adVar7 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar5.f15117b;
                            com.google.android.libraries.navigation.internal.aef.ad adVar8 = com.google.android.libraries.navigation.internal.aef.ad.f16291a;
                            lVar.getClass();
                            adVar7.G = lVar;
                            adVar7.f16293c |= 536870912;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            });
            long jB = this.f24880a.b(com.google.android.libraries.navigation.internal.hi.y.ch, 0L);
            if (jB > 0) {
                synchronized (this.f24884e) {
                    try {
                        com.google.android.libraries.navigation.internal.aef.aa aaVar5 = this.f24884e;
                        if (!aaVar5.f15117b.G()) {
                            aaVar5.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar7 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar5.f15117b;
                        adVar7.f16294d |= 4;
                        adVar7.H = jB;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
            synchronized (this.f24884e) {
                try {
                    com.google.android.libraries.navigation.internal.aef.aa aaVar6 = this.f24884e;
                    if (!aaVar6.f15117b.G()) {
                        aaVar6.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar8 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar6.f15117b;
                    adVar8.f16292b |= 524288;
                    adVar8.f16303m = true;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            if (d() && com.google.android.libraries.navigation.internal.fz.h.f24611d.a() == null && this.f24886g == null) {
                com.google.android.libraries.navigation.internal.aef.ad adVar9 = (com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.v();
                bb bbVar = (bb) adVar9.H(5);
                bbVar.z(adVar9);
                com.google.android.libraries.navigation.internal.aef.aa aaVar7 = (com.google.android.libraries.navigation.internal.aef.aa) bbVar;
                if (!aaVar7.f15117b.G()) {
                    aaVar7.x();
                }
                com.google.android.libraries.navigation.internal.aef.ad adVar10 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar7.f15117b;
                adVar10.f16292b &= -4097;
                adVar10.f16300j = com.google.android.libraries.navigation.internal.aef.ad.f16291a.f16300j;
                com.google.android.libraries.navigation.internal.aef.ad adVar11 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar7.v();
                this.f24886g = ((com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.f15117b).f16300j;
                return adVar11;
            }
            if (dVar == null) {
                return (com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.v();
            }
            com.google.android.libraries.navigation.internal.aef.ad adVar12 = (com.google.android.libraries.navigation.internal.aef.ad) this.f24884e.v();
            bb bbVar2 = (bb) adVar12.H(5);
            bbVar2.z(adVar12);
            com.google.android.libraries.navigation.internal.aef.aa aaVar8 = (com.google.android.libraries.navigation.internal.aef.aa) bbVar2;
            if (!aaVar8.f15117b.G()) {
                aaVar8.x();
            }
            com.google.android.libraries.navigation.internal.aef.ad.g((com.google.android.libraries.navigation.internal.aef.ad) aaVar8.f15117b);
            Object obj = dVar.f25247a;
            if (obj != null) {
                if (!aaVar8.f15117b.G()) {
                    aaVar8.x();
                }
                com.google.android.libraries.navigation.internal.aef.ad adVar13 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar8.f15117b;
                adVar13.f16292b |= 4096;
                adVar13.f16300j = (String) obj;
            } else {
                if (!aaVar8.f15117b.G()) {
                    aaVar8.x();
                }
                com.google.android.libraries.navigation.internal.aef.ad adVar14 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar8.f15117b;
                adVar14.f16292b &= -4097;
                adVar14.f16300j = com.google.android.libraries.navigation.internal.aef.ad.f16291a.f16300j;
            }
            return (com.google.android.libraries.navigation.internal.aef.ad) aaVar8.v();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
    }
}
