package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.ya.cb;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class NavApiImpl implements com.google.android.libraries.navigation.internal.rc.n, v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f5224b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bh f5223a = com.google.android.libraries.navigation.internal.ze.ax.f(new IllegalStateException("NavApiImpl not initialized"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ut.d f5225c = new com.google.android.libraries.navigation.internal.ut.d();

    public NavApiImpl(Executor executor) {
        this.f5224b = com.google.android.libraries.navigation.internal.io.l.a(executor);
    }

    @UsedByNative
    public static native boolean nativeInitClass();

    @Override // com.google.android.libraries.navigation.internal.rc.n
    public final void a(com.google.android.libraries.navigation.internal.rc.l lVar, Executor executor) {
        this.f5225c.c(lVar, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.rc.n
    public final void b(com.google.android.libraries.navigation.internal.rc.l lVar) {
        this.f5225c.b(lVar);
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.v
    public final void c(final com.google.android.libraries.navigation.internal.sn.m mVar) {
        final boolean z6 = mVar.a().n() <= 2;
        this.f5225c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.ad
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                com.google.android.libraries.navigation.internal.rc.l lVar = (com.google.android.libraries.navigation.internal.rc.l) obj;
                if (lVar instanceof com.google.android.libraries.navigation.internal.rc.j) {
                    ((com.google.android.libraries.navigation.internal.rc.j) lVar).a(mVar);
                }
            }
        });
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.v
    public final void d(final com.google.android.libraries.navigation.internal.sn.m mVar, final com.google.android.libraries.navigation.internal.di.o oVar) {
        this.f5225c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.aa
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                com.google.android.libraries.navigation.internal.rc.l lVar = (com.google.android.libraries.navigation.internal.rc.l) obj;
                if (lVar instanceof com.google.android.libraries.navigation.internal.rc.o) {
                    com.google.android.libraries.navigation.internal.rc.o oVar2 = (com.google.android.libraries.navigation.internal.rc.o) lVar;
                    oVar2.j(mVar, oVar);
                }
            }
        });
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.v
    public final void e(final com.google.android.libraries.navigation.internal.sn.m mVar, final boolean z6) {
        this.f5225c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.ah
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                com.google.android.libraries.navigation.internal.rc.l lVar = (com.google.android.libraries.navigation.internal.rc.l) obj;
                if (lVar instanceof com.google.android.libraries.navigation.internal.rc.t) {
                    com.google.android.libraries.navigation.internal.rc.t tVar = (com.google.android.libraries.navigation.internal.rc.t) lVar;
                    tVar.c(mVar, z6);
                }
            }
        });
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.v
    public final void f(final com.google.android.libraries.navigation.internal.sn.m mVar) {
        this.f5225c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.af
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                com.google.android.libraries.navigation.internal.rc.l lVar = (com.google.android.libraries.navigation.internal.rc.l) obj;
                if (lVar instanceof com.google.android.libraries.navigation.internal.rc.u) {
                    ((com.google.android.libraries.navigation.internal.rc.u) lVar).d(mVar);
                }
            }
        });
    }

    protected final void finalize() {
        final bh bhVarI = i();
        bhVarI.l(new Runnable() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.ag
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.google.android.libraries.navigation.internal.ze.ax.l(bhVarI);
                } catch (ExecutionException e7) {
                    throw new cb(e7);
                }
            }
        }, this.f5224b);
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.v
    public final synchronized void g(final h hVar) {
        final com.google.android.libraries.navigation.internal.xw.a aVarB = com.google.android.libraries.navigation.internal.xw.a.a(this.f5223a).b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.ae
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                Long l6 = (Long) obj;
                if (l6.longValue() == 0) {
                    return null;
                }
                this.f5240a.nativeTriggerEvent(l6.longValue(), hVar.m());
                return null;
            }
        }, this.f5224b);
        aVarB.l(new Runnable() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.ab
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.google.android.libraries.navigation.internal.ze.ax.l(aVarB);
                } catch (ExecutionException e7) {
                    throw new IllegalStateException("Failed to post event", e7);
                }
            }
        }, this.f5224b);
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.v
    public final void h(final com.google.android.libraries.navigation.internal.sn.m mVar, final int i7, final boolean z6) {
        this.f5225c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.x
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                com.google.android.libraries.navigation.internal.rc.l lVar = (com.google.android.libraries.navigation.internal.rc.l) obj;
                if (lVar instanceof com.google.android.libraries.navigation.internal.rc.w) {
                    boolean z7 = z6;
                    com.google.android.libraries.navigation.internal.rc.w wVar = (com.google.android.libraries.navigation.internal.rc.w) lVar;
                    wVar.av(mVar, i7, z7);
                }
            }
        });
    }

    public final synchronized bh i() {
        return com.google.android.libraries.navigation.internal.xw.a.a(this.f5223a).b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.y
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                NavApiImpl navApiImpl = this.f5323a;
                Long l6 = (Long) obj;
                synchronized (navApiImpl) {
                    navApiImpl.f5223a = com.google.android.libraries.navigation.internal.ze.ax.g(0L);
                }
                if (l6.longValue() == 0) {
                    return null;
                }
                navApiImpl.nativeUnsubscribeAndFree(l6.longValue());
                return null;
            }
        }, this.f5224b);
    }

    @UsedByNative
    public native long nativeAllocateAndSubscribe(long j7);

    @UsedByNative
    public native void nativeTriggerEvent(long j7, byte[] bArr);

    @UsedByNative
    public native void nativeUnsubscribeAndFree(long j7);

    @UsedByNative
    void receiveEvent(byte[] bArr) {
        try {
            bi biVarV = bi.v(h.f5293a, bArr, 0, bArr.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            bi.I(biVarV);
            final h hVar = (h) biVarV;
            this.f5225c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.z
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    int i7;
                    h hVar2 = hVar;
                    com.google.android.libraries.navigation.internal.rc.l lVar = (com.google.android.libraries.navigation.internal.rc.l) obj;
                    int i8 = hVar2.f5295b;
                    switch (i8) {
                        case 0:
                            i7 = g.f5291j;
                            break;
                        case 1:
                            i7 = g.f5282a;
                            break;
                        case 2:
                            i7 = g.f5283b;
                            break;
                        case 3:
                            i7 = g.f5284c;
                            break;
                        case 4:
                            i7 = g.f5285d;
                            break;
                        case 5:
                            i7 = g.f5286e;
                            break;
                        case 6:
                            i7 = g.f5287f;
                            break;
                        case 7:
                            i7 = g.f5288g;
                            break;
                        case 8:
                            i7 = g.f5289h;
                            break;
                        case 9:
                            i7 = g.f5290i;
                            break;
                        default:
                            i7 = 0;
                            break;
                    }
                    if (i7 == 0) {
                        throw null;
                    }
                    int i9 = 1;
                    int i10 = i7 - 1;
                    if (i10 == 0) {
                        if (lVar instanceof com.google.android.libraries.navigation.internal.rc.p) {
                            if ((i8 == 1 ? (q) hVar2.f5296c : q.f5307a).f5310c == null) {
                                aj ajVar = aj.f5246a;
                            }
                            ((com.google.android.libraries.navigation.internal.rc.p) lVar).a();
                            return;
                        }
                        return;
                    }
                    if (i10 == 1) {
                        if (lVar instanceof com.google.android.libraries.navigation.internal.rc.p) {
                            int iA = t.a((i8 == 2 ? (u) hVar2.f5296c : u.f5316a).f5319c);
                            if (iA == 0) {
                                iA = t.f5312a;
                            }
                            if (iA == 0) {
                                throw null;
                            }
                            ((com.google.android.libraries.navigation.internal.rc.p) lVar).b();
                            return;
                        }
                        return;
                    }
                    if (i10 != 2) {
                        if (i10 == 3 && (lVar instanceof com.google.android.libraries.navigation.internal.rc.r)) {
                            int iA2 = aq.a((i8 == 4 ? (ar) hVar2.f5296c : ar.f5263a).f5266c);
                            if (iA2 == 0) {
                                iA2 = aq.f5259a;
                            }
                            if (iA2 == 0) {
                                throw null;
                            }
                            ((com.google.android.libraries.navigation.internal.rc.r) lVar).a();
                            return;
                        }
                        return;
                    }
                    if (lVar instanceof com.google.android.libraries.navigation.internal.rc.s) {
                        int iA3 = am.a((i8 == 3 ? (an) hVar2.f5296c : an.f5254a).f5257c);
                        if (iA3 == 0) {
                            iA3 = am.f5249a;
                        }
                        int i11 = iA3 - 1;
                        if (iA3 == 0) {
                            throw null;
                        }
                        if (i11 != 0) {
                            if (i11 == 1) {
                                i9 = 2;
                            } else if (i11 == 3) {
                                i9 = 3;
                            } else if (i11 == 4) {
                                i9 = 4;
                            }
                        }
                        ((com.google.android.libraries.navigation.internal.rc.s) lVar).b(i9);
                    }
                }
            });
        } catch (cc unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1333)).p("Invalid protobuf received from JNI");
        }
    }
}
