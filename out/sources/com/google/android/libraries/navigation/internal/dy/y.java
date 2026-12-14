package com.google.android.libraries.navigation.internal.dy;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f23430a;

    public y(z zVar) {
        this.f23430a = zVar;
    }

    private static final float b(float f7, float f8, float f9) {
        return com.google.android.libraries.navigation.internal.dm.d.b(f8 + (f9 * com.google.android.libraries.geo.mapcore.api.model.aa.d(f8, f7)), 0.0f, 360.0f);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    public final void a(com.google.android.libraries.navigation.internal.df.g gVar) {
        z zVar = this.f23430a;
        if (zVar.f23432b.f16516k) {
            com.google.android.libraries.navigation.internal.hi.d dVar = zVar.f23437g;
            if (dVar == null || !dVar.x(com.google.android.libraries.navigation.internal.hi.y.F, false)) {
                this.f23430a.f23448r.j(-1.0f);
                z zVar2 = this.f23430a;
                float f7 = gVar.f22547f;
                long jC = zVar2.f23434d.c();
                if (f7 != -1.0f) {
                    z zVar3 = this.f23430a;
                    float f8 = gVar.f22547f;
                    zVar3.f23449s = f8;
                    long j7 = zVar3.f23452v;
                    if (j7 != Long.MIN_VALUE) {
                        float f9 = jC - j7;
                        if (f9 < 5000.0f) {
                            float f10 = zVar3.f23451u;
                            if (f10 != -1.0f) {
                                zVar3.f23453w = b(f8, f10, f9 / 5000.0f);
                            } else {
                                zVar3.f23453w = f8;
                            }
                        } else {
                            zVar3.f23453w = f8;
                        }
                    } else {
                        zVar3.f23453w = f8;
                    }
                    zVar3.f23454x = 1;
                    zVar3.f23450t = jC;
                } else {
                    z zVar4 = this.f23430a;
                    float f11 = gVar.f22542a;
                    zVar4.f23451u = f11;
                    if (f11 == -1.0f) {
                        zVar4.f23453w = -1.0f;
                    } else {
                        long j8 = zVar4.f23450t;
                        if (j8 != Long.MIN_VALUE) {
                            float f12 = jC - j8;
                            if (f12 < 5000.0f) {
                                float f13 = zVar4.f23449s;
                                if (f13 != -1.0f) {
                                    zVar4.f23453w = b(f11, f13, f12 / 5000.0f);
                                } else {
                                    zVar4.f23453w = f11;
                                }
                            } else {
                                zVar4.f23453w = f11;
                            }
                        } else {
                            zVar4.f23453w = f11;
                        }
                        zVar4.f23452v = jC;
                    }
                    zVar4.f23454x = 0;
                }
                z zVar5 = this.f23430a;
                zVar5.r(new com.google.android.libraries.navigation.internal.dz.a(zVar5.f23453w, gVar.f22547f, gVar.f22548g, gVar.f22543b, 0.0f, gVar.f22544c, gVar.f22545d, gVar.f22546e, com.google.android.libraries.navigation.internal.dz.g.FAST));
            } else {
                this.f23430a.f23448r.j(gVar.f22547f);
                this.f23430a.f23453w = gVar.f22542a;
            }
        } else {
            zVar.f23454x = 0;
            float f14 = gVar.f22542a;
            zVar.f23453w = f14;
            zVar.r(new com.google.android.libraries.navigation.internal.dz.a(f14, gVar.f22547f, gVar.f22548g, gVar.f22543b, 0.0f, gVar.f22544c, gVar.f22545d, gVar.f22546e, com.google.android.libraries.navigation.internal.dz.g.UNKNOWN));
        }
        z zVar6 = this.f23430a;
        if (zVar6.f23442l) {
            boolean zL = zVar6.f23448r.l(zVar6.f23453w);
            synchronized (this.f23430a.f23447q) {
                if (zL) {
                    try {
                        z zVar7 = this.f23430a;
                        if (zVar7.f23447q.f23693p) {
                            zVar7.s();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
