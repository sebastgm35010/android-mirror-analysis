package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.dz;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final co f28832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bb f28833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bg f28834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f28835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.az f28836e = dz.g();

    public cr(Context context, co coVar, bb bbVar, bg bgVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(context);
        this.f28835d = context;
        com.google.android.libraries.navigation.internal.ya.ar.q(coVar);
        this.f28832a = coVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(bbVar);
        this.f28833b = bbVar;
        this.f28834c = bgVar;
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    final ck a(bt btVar, ViewGroup viewGroup, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.mp.j jVar) throws Throwable {
        Throwable th;
        AutoCloseable autoCloseableB;
        com.google.android.libraries.navigation.internal.mp.g gVarA;
        com.google.android.libraries.navigation.internal.mp.g gVar;
        cd cdVarD = ce.d();
        try {
            cd cdVarA = ce.a("VHF.create ", btVar.getClass());
            try {
                try {
                    bb bbVar = this.f28833b;
                    if (btVar instanceof com.google.android.libraries.navigation.internal.xv.e) {
                        autoCloseableB = com.google.android.libraries.navigation.internal.xv.d.b("CurvularInflater.inflate ", ((com.google.android.libraries.navigation.internal.xv.e) btVar).c());
                    } else {
                        Class<?> cls = btVar.getClass();
                        if (com.google.android.libraries.navigation.internal.xt.at.d(com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
                            autoCloseableB = com.google.android.libraries.navigation.internal.xv.d.e("CurvularInflater.inflate ".concat(cls.getName()));
                        } else {
                            autoCloseableB = Trace.isEnabled() ? com.google.android.libraries.navigation.internal.xv.f.b("CurvularInflater.inflate ".concat(cls.getSimpleName())) : com.google.android.libraries.navigation.internal.xv.d.f39410a;
                        }
                    }
                    AutoCloseable autoCloseable = autoCloseableB;
                    try {
                        cd cdVarA2 = ce.a("layout.create ", btVar.getClass());
                        try {
                            bg bgVar = bbVar.f28764a;
                            synchronized (bgVar.f28776c) {
                                gVarA = bgVar.f28775b.a(btVar);
                            }
                            if (gVarA == null) {
                                gVarA = btVar.a();
                            }
                            synchronized (bgVar.f28776c) {
                                try {
                                    com.google.android.libraries.navigation.internal.mp.g gVarA2 = bgVar.f28775b.a(btVar);
                                    if (gVarA2 == null) {
                                        bgVar.f28775b.f28773a.put(btVar, gVarA);
                                        gVar = gVarA;
                                    } else {
                                        gVar = gVarA2;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (cdVarA2 != null) {
                                Trace.endSection();
                            }
                            ck ckVarA = bbVar.a(btVar, gVar, viewGroup, z6, null, null, z7, jVar);
                            autoCloseable.close();
                            if (cdVarA != null) {
                                Trace.endSection();
                            }
                            if (cdVarD != null) {
                                Trace.endSection();
                            }
                            return ckVarA;
                        } catch (Throwable th3) {
                            if (cdVarA2 == null) {
                                throw th3;
                            }
                            try {
                                Trace.endSection();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                            th = th;
                            th = th;
                            if (cdVarD != null) {
                                throw th;
                            }
                            try {
                                Trace.endSection();
                                throw th;
                            } catch (Throwable th5) {
                                th.addSuppressed(th5);
                                throw th;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            autoCloseable.close();
                            throw th6;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                            throw th6;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    th = th;
                    if (cdVarD != null) {
                        throw th;
                    }
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th9) {
                if (cdVarA == null) {
                    throw th9;
                }
                try {
                    Trace.endSection();
                    throw th9;
                } catch (Throwable th10) {
                    th9.addSuppressed(th10);
                    throw th9;
                }
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    @Deprecated
    public final void b(View view) {
        this.f28834c.a(view);
    }

    public final cq c(bt btVar, ViewGroup viewGroup) {
        return d(btVar, viewGroup, true);
    }

    public final cq d(bt btVar, ViewGroup viewGroup, boolean z6) {
        cq cqVarE = e(btVar, viewGroup, z6);
        cd cdVarD = ce.d();
        if (cqVarE != null) {
            if (cdVarD != null) {
                Trace.endSection();
            }
            return cqVarE;
        }
        try {
            ck ckVarA = a(btVar, viewGroup, z6, true, null);
            cq cqVar = new cq(ckVarA);
            ckVarA.f(cqVar);
            if (cdVarD != null) {
                Trace.endSection();
            }
            return cqVar;
        } catch (Throwable th) {
            if (cdVarD != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final cq e(bt btVar, ViewGroup viewGroup, boolean z6) {
        cq cqVar;
        bg bgVar = this.f28834c;
        synchronized (bgVar.f28776c) {
            try {
                List listC = bgVar.f28774a.c(btVar);
                cqVar = listC.isEmpty() ? null : (cq) listC.remove(listC.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cqVar != null) {
            this.f28832a.c(viewGroup, cqVar.a(), z6);
        }
        return cqVar;
    }
}
