package com.google.android.libraries.navigation.internal.pg;

import android.graphics.RectF;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ace.b;
import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bt;
import com.google.android.libraries.navigation.internal.ps.m;
import com.google.android.libraries.navigation.internal.qw.g;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final j f31872i = j.e("com.google.android.libraries.navigation.internal.pg.a");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ai f31873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f31875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f31876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f31877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f31878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f31879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f31880h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f31881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f31882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f31883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pi.a f31884m = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    public a(float f7, float f8, float f9, float f10, b bVar, ai aiVar, float f11, boolean z6) {
        this.f31873a = aiVar;
        this.f31875c = f7;
        this.f31876d = f8;
        this.f31881j = f9 / 2.0f;
        this.f31882k = f10 / 2.0f;
        this.f31874b = f11;
        this.f31880h = a(aiVar, bVar, f11);
        this.f31883l = z6;
        k(bVar);
        this.f31877e = bVar;
        this.f31878f = h(this.f31880h);
        this.f31879g = g(this.f31880h);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static RectF a(ai aiVar, b bVar, float f7) {
        float f8;
        bt btVar = aiVar.f32391s;
        float f9 = 0.0f;
        if (btVar == null) {
            ((h) f31872i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 968)).p("Styles for GLCalloutLabels should have a TextBoxStyle.");
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        m mVar = (m) btVar;
        float f10 = mVar.f32737g;
        float fS = btVar.s() + f10;
        float f11 = mVar.f32738h;
        float fQ = btVar.q() + f11;
        float fT = f10 + btVar.t();
        float fR = f11 + btVar.r();
        switch (bVar) {
            case CENTER:
                f9 = fS;
                break;
            case LEFT:
                f8 = fT + mVar.f32739i;
                fT = f8;
                f9 = fS;
                break;
            case RIGHT:
                f9 = fS + mVar.f32739i;
                break;
            case TOP:
                fR += mVar.f32739i;
                f9 = fS;
                break;
            case TOP_LEFT:
                float f12 = mVar.f32741k;
                f8 = fT + f12;
                fR = f12 + fR;
                fT = f8;
                f9 = fS;
                break;
            case TOP_RIGHT:
                float f13 = mVar.f32741k;
                f9 = fS + f13;
                fR = f13 + fR;
                break;
            case BOTTOM:
                fQ += mVar.f32739i;
                f9 = fS;
                break;
            case BOTTOM_LEFT:
                float f14 = mVar.f32741k;
                f8 = fT + f14;
                fQ = f14 + fQ;
                fT = f8;
                f9 = fS;
                break;
            case BOTTOM_RIGHT:
                float f15 = mVar.f32741k;
                f9 = fS + f15;
                fQ = f15 + fQ;
                break;
            default:
                ((h) f31872i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 967)).p("Anchor position is not supported.");
                fT = 0.0f;
                fR = 0.0f;
                fQ = 0.0f;
                break;
        }
        return new RectF(g.a(f7, f9), g.a(f7, fQ), g.a(f7, fT), g.a(f7, fR));
    }

    private final float g(RectF rectF) {
        return this.f31876d + rectF.top + rectF.bottom;
    }

    private final float h(RectF rectF) {
        return ((((this.f31875c + rectF.left) + rectF.right) + i(this.f31873a)) - this.f31881j) - this.f31882k;
    }

    private final float i(ai aiVar) {
        if (aiVar != null && aiVar.p() && ((m) aiVar.f32391s).f32745o == ik.f12316c) {
            return this.f31876d;
        }
        return 0.0f;
    }

    private final int j(float f7) {
        return Math.round(this.f31874b * f7);
    }

    private final void k(b bVar) {
        if (this.f31883l) {
            ai aiVar = this.f31873a;
            if (((aiVar == null || !aiVar.p()) ? lx.f40159a : fu.n(((m) this.f31873a.f32391s).f32743m)).contains(bVar)) {
                return;
            }
            ((h) f31872i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 971)).p("The requested anchor position is not supported.");
        }
    }

    public final void b(b bVar) {
        k(bVar);
        if (bVar != this.f31877e) {
            this.f31877e = bVar;
            RectF rectFA = a(this.f31873a, bVar, this.f31874b);
            this.f31880h = rectFA;
            this.f31878f = h(rectFA);
            this.f31879g = g(this.f31880h);
        }
    }

    public final void c(float f7, float f8, float f9, b bVar, RectF rectF, com.google.android.libraries.navigation.internal.pi.a aVar) {
        bg bgVar = new bg();
        e(f7, f8, f9, bVar, rectF, bgVar);
        float fH = h(rectF);
        float fG = g(rectF);
        float f10 = bgVar.f3713b;
        float f11 = (fH / 2.0f) * f9;
        float f12 = bgVar.f3714c;
        float f13 = (fG / 2.0f) * f9;
        aVar.e(f10 - f11, f12 - f13, f10 + f11, f12 + f13);
    }

    public final void d(float f7, float f8, com.google.android.libraries.navigation.internal.pi.a aVar) {
        c(f7, f8, 1.0f, this.f31877e, this.f31880h, aVar);
    }

    public final void e(float f7, float f8, float f9, b bVar, RectF rectF, bg bgVar) {
        float fJ;
        float f10;
        float fJ2;
        float f11;
        float fJ3;
        float fJ4;
        float f12;
        float fH = h(rectF);
        float fG = g(rectF);
        float fJ5 = 0.0f;
        if (this.f31873a.p()) {
            ai aiVar = this.f31873a;
            int iOrdinal = bVar.ordinal();
            bt btVar = aiVar.f32391s;
            switch (iOrdinal) {
                case 1:
                    fJ = j(btVar.t());
                    f10 = fH / 2.0f;
                    fJ2 = (j(btVar.r()) - j(btVar.q())) / 2.0f;
                    f12 = fJ - f10;
                    float f13 = fJ2;
                    fJ5 = f12;
                    fJ4 = f13;
                    break;
                case 2:
                    f11 = fH / 2.0f;
                    fJ3 = j(btVar.s());
                    fJ2 = (j(btVar.r()) - j(btVar.q())) / 2.0f;
                    f12 = f11 - fJ3;
                    float f14 = fJ2;
                    fJ5 = f12;
                    fJ4 = f14;
                    break;
                case 3:
                    fJ5 = (j(btVar.t()) - j(btVar.s())) / 2.0f;
                    fJ4 = j(btVar.r()) - (fG / 2.0f);
                    break;
                case 4:
                    fJ = j(btVar.t());
                    f10 = fH / 2.0f;
                    fJ2 = j(btVar.r()) - (fG / 2.0f);
                    f12 = fJ - f10;
                    float f15 = fJ2;
                    fJ5 = f12;
                    fJ4 = f15;
                    break;
                case 5:
                    f11 = fH / 2.0f;
                    fJ3 = j(btVar.s());
                    fJ2 = j(btVar.r()) - (fG / 2.0f);
                    f12 = f11 - fJ3;
                    float f16 = fJ2;
                    fJ5 = f12;
                    fJ4 = f16;
                    break;
                case 6:
                    fJ5 = (j(btVar.t()) - j(btVar.s())) / 2.0f;
                    fJ4 = (fG / 2.0f) - j(btVar.q());
                    break;
                case 7:
                    fJ = j(btVar.t());
                    f10 = fH / 2.0f;
                    fJ2 = (fG / 2.0f) - j(btVar.q());
                    f12 = fJ - f10;
                    float f17 = fJ2;
                    fJ5 = f12;
                    fJ4 = f17;
                    break;
                case 8:
                    f11 = fH / 2.0f;
                    fJ3 = j(btVar.s());
                    fJ2 = (fG / 2.0f) - j(btVar.q());
                    f12 = f11 - fJ3;
                    float f18 = fJ2;
                    fJ5 = f12;
                    fJ4 = f18;
                    break;
                default:
                    ((h) f31872i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 969)).p("Anchor position is not supported.");
                    break;
            }
            bgVar.p(fJ5, fJ4);
            bgVar.o(f9);
            bgVar.i(f7, f8);
        }
        ((h) f31872i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 970)).p("Styles for CalloutGeometries should have a TextBoxStyle.");
        fJ4 = 0.0f;
        bgVar.p(fJ5, fJ4);
        bgVar.o(f9);
        bgVar.i(f7, f8);
    }

    public final void f(float f7, float f8, float f9, bg bgVar) {
        com.google.android.libraries.navigation.internal.pi.a aVar = this.f31884m;
        c(f7, f8, f9, this.f31877e, this.f31880h, aVar);
        RectF rectF = this.f31880h;
        float fI = i(this.f31873a) / 2.0f;
        aVar.e(aVar.f31899a + (((rectF.left + fI) - this.f31881j) * f9), aVar.f31900b + (rectF.top * f9), aVar.f31901c - (((rectF.right + fI) - this.f31882k) * f9), aVar.f31902d - (rectF.bottom * f9));
        this.f31884m = aVar;
        bgVar.q(aVar.f31903e);
    }
}
