package com.google.android.libraries.navigation.internal.um;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bt<com.google.android.libraries.navigation.internal.uq.c> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f37641k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37642l = com.google.android.libraries.navigation.internal.wo.b.d("VotableButtonLayout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final cc f37632a = new cc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final cc f37633b = new cc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final cc f37634c = new cc();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.a f37635d = com.google.android.libraries.navigation.internal.mu.a.g(140);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.a f37636f = com.google.android.libraries.navigation.internal.mu.a.g(56);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.a f37637g = com.google.android.libraries.navigation.internal.mu.a.g(28);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.a f37638h = com.google.android.libraries.navigation.internal.mu.a.g(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.a f37639i = com.google.android.libraries.navigation.internal.mu.a.g(24);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.a f37640j = com.google.android.libraries.navigation.internal.mu.a.g(1);

    final class a extends com.google.android.libraries.navigation.internal.mu.ah {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.x f37643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.x f37644b;

        public a(com.google.android.libraries.navigation.internal.mu.x xVar, com.google.android.libraries.navigation.internal.mu.x xVar2) {
            super(new Object[0]);
            this.f37643a = xVar;
            this.f37644b = xVar2;
        }

        @Override // com.google.android.libraries.navigation.internal.mu.ah
        public final Drawable a(Context context) {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{com.google.android.libraries.navigation.internal.ai.c.b(this.f37643a, this.f37644b, j.f37638h, j.f37637g).a(context), new com.google.android.libraries.navigation.internal.mm.f()});
            transitionDrawable.setCrossFadeEnabled(true);
            return transitionDrawable;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.aa aaVar = new com.google.android.libraries.navigation.internal.mp.aa(f37632a);
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(f37635d);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.n(new com.google.android.libraries.navigation.internal.aj.b(new a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.i()), new a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.r())));
        Boolean bool = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.mp.w wVarU = com.google.android.libraries.navigation.internal.mk.ah.u(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(f37636f);
        com.google.android.libraries.navigation.internal.mp.w wVarAl = com.google.android.libraries.navigation.internal.mk.ah.al(new dd() { // from class: com.google.android.libraries.navigation.internal.um.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.uq.c cVar = (com.google.android.libraries.navigation.internal.uq.c) csVar;
                int i7 = j.f37641k;
                return cVar.f().booleanValue() ? cVar.b() : cVar.c();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarB = com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.um.f
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.c) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAk = com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.um.g
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.c) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.s(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarP = com.google.android.libraries.navigation.internal.mk.ah.P(17);
        com.google.android.libraries.navigation.internal.mp.aa aaVar2 = new com.google.android.libraries.navigation.internal.mp.aa(f37633b);
        com.google.android.libraries.navigation.internal.mu.a aVar = f37639i;
        com.google.android.libraries.navigation.internal.mp.w wVarAd2 = com.google.android.libraries.navigation.internal.mk.ah.ad(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarR2 = com.google.android.libraries.navigation.internal.mk.ah.R(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarP2 = com.google.android.libraries.navigation.internal.mk.ah.P(17);
        com.google.android.libraries.navigation.internal.mu.a aVar2 = f37640j;
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, aaVar, wVarAd, wVarS, wVarN, wVarU, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarR, wVarAl, wVarB, wVarAk, wVarS2, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAe2, wVarS3, wVarP, new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, aaVar2, wVarAd2, wVarR2, wVarP2, com.google.android.libraries.navigation.internal.mk.ah.V(aVar2), com.google.android.libraries.navigation.internal.mk.ah.j(Float.valueOf(0.0f))), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, new com.google.android.libraries.navigation.internal.mp.aa(f37634c), com.google.android.libraries.navigation.internal.mk.ah.P(17), com.google.android.libraries.navigation.internal.mk.ah.X(aVar2), com.google.android.libraries.navigation.internal.y.e.h(), com.google.android.libraries.navigation.internal.mk.ah.A(TextUtils.TruncateAt.END), com.google.android.libraries.navigation.internal.mk.ah.ah(1), com.google.android.libraries.navigation.internal.mk.ah.aL(4), com.google.android.libraries.navigation.internal.mk.ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.um.h
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                int i7 = j.f37641k;
                return ((com.google.android.libraries.navigation.internal.uq.c) csVar).f().booleanValue() ? com.google.android.libraries.navigation.internal.y.a.r() : new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.r());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.um.i
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.c) csVar).e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })))));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37642l;
    }
}
