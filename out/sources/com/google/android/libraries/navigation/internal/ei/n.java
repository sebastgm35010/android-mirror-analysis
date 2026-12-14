package com.google.android.libraries.navigation.internal.ei;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bt<com.google.android.libraries.navigation.internal.uq.a> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f23943a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ei.n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f23944b = com.google.android.libraries.navigation.internal.wo.b.d("ReportIncidentPromptConfirmationLayout");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.ap f23945c = com.google.android.libraries.navigation.internal.mu.z.b(54.0d);

    private static com.google.android.libraries.navigation.internal.mp.g d(com.google.android.libraries.navigation.internal.mp.m mVar) {
        return new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.y.c.j()), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.y.c.j()), com.google.android.libraries.navigation.internal.mk.ah.aL(4), com.google.android.libraries.navigation.internal.y.e.l(), com.google.android.libraries.navigation.internal.y.e.k(), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(18)), mVar);
    }

    private static com.google.android.libraries.navigation.internal.mp.k h(dd ddVar) {
        com.google.android.libraries.navigation.internal.mp.w wVarJ = com.google.android.libraries.navigation.internal.mk.ah.j(0);
        com.google.android.libraries.navigation.internal.mk.ag agVarA = com.google.android.libraries.navigation.internal.af.d.a();
        agVarA.f28718a = Float.valueOf(1.0f);
        agVarA.c(300L);
        agVarA.b(300);
        agVarA.f28724g = new com.google.android.libraries.navigation.internal.mk.af() { // from class: com.google.android.libraries.navigation.internal.ei.f
            @Override // com.google.android.libraries.navigation.internal.mk.af
            public final void a(View view, cs csVar) {
                com.google.android.libraries.navigation.internal.ye.j jVar = n.f23943a;
                view.sendAccessibilityEvent(8);
                ((com.google.android.libraries.navigation.internal.uq.a) csVar).c();
            }
        };
        com.google.android.libraries.navigation.internal.mp.w wVarA = agVarA.a();
        com.google.android.libraries.navigation.internal.mk.ag agVarA2 = com.google.android.libraries.navigation.internal.af.d.a();
        agVarA2.f28718a = Float.valueOf(0.0f);
        agVarA2.b(0);
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{wVarJ, new com.google.android.libraries.navigation.internal.mp.r(ddVar, wVarA, agVarA2.a())});
    }

    private static com.google.android.libraries.navigation.internal.mp.k i(dd ddVar, com.google.android.libraries.navigation.internal.mk.af afVar) {
        Float fValueOf = Float.valueOf(0.0f);
        com.google.android.libraries.navigation.internal.mp.w wVarAB = com.google.android.libraries.navigation.internal.mk.ah.aB(fValueOf);
        com.google.android.libraries.navigation.internal.mp.w wVarAC = com.google.android.libraries.navigation.internal.mk.ah.aC(fValueOf);
        com.google.android.libraries.navigation.internal.mk.ag agVar = new com.google.android.libraries.navigation.internal.mk.ag();
        Float fValueOf2 = Float.valueOf(1.0f);
        agVar.f28722e = fValueOf2;
        agVar.f28723f = fValueOf2;
        agVar.c(400L);
        agVar.b(300);
        agVar.f28719b = new OvershootInterpolator();
        agVar.f28724g = afVar;
        com.google.android.libraries.navigation.internal.mp.w wVarA = agVar.a();
        com.google.android.libraries.navigation.internal.mk.ag agVarA = com.google.android.libraries.navigation.internal.af.d.a();
        agVarA.f28722e = fValueOf;
        agVarA.f28723f = fValueOf;
        agVarA.b(0);
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{wVarAB, wVarAC, new com.google.android.libraries.navigation.internal.mp.r(ddVar, wVarA, agVarA.a())});
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarA = com.google.android.libraries.navigation.internal.ah.b.a(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.i.f15878i));
        com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.N(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAn = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarH = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        com.google.android.libraries.navigation.internal.mu.ap apVar = f23945c;
        com.google.android.libraries.navigation.internal.mp.w wVarAx = com.google.android.libraries.navigation.internal.mk.ah.ax(apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAr = com.google.android.libraries.navigation.internal.mk.ah.ar(apVar);
        Boolean bool = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.mp.w wVarD = com.google.android.libraries.navigation.internal.mk.ah.D(bool);
        Boolean bool2 = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool2);
        com.google.android.libraries.navigation.internal.mp.k kVarH = h(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.j jVarD = com.google.android.libraries.navigation.internal.mk.ah.d(new m(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.c
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        jVarD.a(ch.c(com.google.android.libraries.navigation.internal.mk.e.PROGRESS_DRAWABLE, new by() { // from class: com.google.android.libraries.navigation.internal.ei.d
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return new com.google.android.libraries.navigation.internal.ty.n.a(((com.google.android.libraries.navigation.internal.uq.a) csVar).h(), com.google.android.libraries.navigation.internal.mu.a.g(8), com.google.android.libraries.navigation.internal.mu.a.g(4), com.google.android.libraries.navigation.internal.y.a.h());
            }
        }), i(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, null));
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarN, wVarAn, wVarAe2, wVarS2, wVarH, wVarAx, wVarAr, wVarD, wVarT, kVarH, jVarD, d(com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.P(17), com.google.android.libraries.navigation.internal.mk.ah.H(17), com.google.android.libraries.navigation.internal.ah.b.a(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.i.f15894y)), com.google.android.libraries.navigation.internal.mk.ah.q(com.google.android.libraries.navigation.internal.jl.a.f26874a), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.y.e.h(), com.google.android.libraries.navigation.internal.mk.ah.A(TextUtils.TruncateAt.END), com.google.android.libraries.navigation.internal.mk.ah.ah(1), com.google.android.libraries.navigation.internal.mk.ah.aL(4), com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.jl.a.f26875b), com.google.android.libraries.navigation.internal.mk.ah.aK(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.ba))), com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(20)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(20)), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.y.c.e()), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(20)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(20)), com.google.android.libraries.navigation.internal.mk.ah.aj(com.google.android.libraries.navigation.internal.mu.a.g(90)), com.google.android.libraries.navigation.internal.mk.ah.ai(com.google.android.libraries.navigation.internal.y.c.c()), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))));
        com.google.android.libraries.navigation.internal.mp.w wVarM = com.google.android.libraries.navigation.internal.mk.ah.M(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAn2 = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarH2 = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        com.google.android.libraries.navigation.internal.mp.w wVarAx2 = com.google.android.libraries.navigation.internal.mk.ah.ax(apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAr2 = com.google.android.libraries.navigation.internal.mk.ah.ar(apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarD2 = com.google.android.libraries.navigation.internal.mk.ah.D(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT2 = com.google.android.libraries.navigation.internal.mk.ah.t(bool2);
        com.google.android.libraries.navigation.internal.mp.k kVarH2 = h(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.g
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ye.j jVar = n.f23943a;
                return Boolean.valueOf(!((com.google.android.libraries.navigation.internal.uq.a) csVar).i().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(64));
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(64));
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mp.w wVarU = com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(16);
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarS, wVarA, eVar, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarM, wVarAn2, wVarAe3, wVarS3, wVarH2, wVarAx2, wVarAr2, wVarD2, wVarT2, kVarH2, new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, wVarR, wVarAd, wVarZ, wVarU, com.google.android.libraries.navigation.internal.mk.ah.ao(aVarG, aVarG, aVarG, aVarG), i(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.h
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ye.j jVar = n.f23943a;
                return Boolean.valueOf(!((com.google.android.libraries.navigation.internal.uq.a) csVar).i().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mk.af() { // from class: com.google.android.libraries.navigation.internal.ei.i
            @Override // com.google.android.libraries.navigation.internal.mk.af
            public final void a(View view, cs csVar) {
                com.google.android.libraries.navigation.internal.ye.j jVar = n.f23943a;
                AnimatedVectorDrawableCompat animatedVectorDrawableCompatCreate = AnimatedVectorDrawableCompat.create(view.getContext(), com.google.android.libraries.navigation.internal.ef.c.f23742a);
                if (animatedVectorDrawableCompatCreate == null) {
                    ((com.google.android.libraries.navigation.internal.ye.h) n.f23943a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(405)).p("Animated drawable not found. Cannot perform animation.");
                } else {
                    ((ImageView) view).setImageDrawable(animatedVectorDrawableCompatCreate);
                    animatedVectorDrawableCompatCreate.start();
                }
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.mu.ai.a(com.google.android.libraries.navigation.internal.y.a.d()))), d(com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.j
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).f();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f23944b;
    }
}
