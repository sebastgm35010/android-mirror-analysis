package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.er;
import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class l extends bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private bm f32715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f32719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f32720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f32721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f32725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private er f32726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private short f32729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f32730q;

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final float a() {
        if ((this.f32729p & 1024) != 0) {
            return this.f32725l;
        }
        throw new IllegalStateException("Property \"cornerRadius\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final float b() {
        if ((this.f32729p & 16) != 0) {
            return this.f32719f;
        }
        throw new IllegalStateException("Property \"dropShadowBlurRadius\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final float c() {
        if ((this.f32729p & 32) != 0) {
            return this.f32720g;
        }
        throw new IllegalStateException("Property \"majorAxisPadding\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final float d() {
        if ((this.f32729p & 64) != 0) {
            return this.f32721h;
        }
        throw new IllegalStateException("Property \"minorAxisPadding\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final int e() {
        if ((this.f32729p & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE) != 0) {
            return this.f32724k;
        }
        throw new IllegalStateException("Property \"caretCornerOffsetDistance\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final int f() {
        if ((this.f32729p & Protocol.REQ_START_H264) != 0) {
            return this.f32722i;
        }
        throw new IllegalStateException("Property \"caretHeight\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final int g() {
        if ((this.f32729p & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE) != 0) {
            return this.f32723j;
        }
        throw new IllegalStateException("Property \"caretHeightCorner\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final int h() {
        if ((this.f32729p & 2) != 0) {
            return this.f32716c;
        }
        throw new IllegalStateException("Property \"dropShadowMajorAxisOffset\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final int i() {
        if ((this.f32729p & 4) != 0) {
            return this.f32717d;
        }
        throw new IllegalStateException("Property \"dropShadowMinorAxisOffset\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final bt j() {
        if (this.f32729p == 8191 && this.f32715b != null && this.f32726m != null && this.f32730q != 0) {
            return new m(this.f32714a, this.f32715b, this.f32716c, this.f32717d, this.f32718e, this.f32719f, this.f32720g, this.f32721h, this.f32722i, this.f32723j, this.f32724k, this.f32725l, this.f32726m, this.f32730q, this.f32727n, this.f32728o);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f32729p & 1) == 0) {
            sb.append(" fillColor");
        }
        if (this.f32715b == null) {
            sb.append(" outline");
        }
        if ((this.f32729p & 2) == 0) {
            sb.append(" dropShadowMajorAxisOffset");
        }
        if ((this.f32729p & 4) == 0) {
            sb.append(" dropShadowMinorAxisOffset");
        }
        if ((this.f32729p & 8) == 0) {
            sb.append(" dropShadowColor");
        }
        if ((this.f32729p & 16) == 0) {
            sb.append(" dropShadowBlurRadius");
        }
        if ((this.f32729p & 32) == 0) {
            sb.append(" majorAxisPadding");
        }
        if ((this.f32729p & 64) == 0) {
            sb.append(" minorAxisPadding");
        }
        if ((this.f32729p & Protocol.REQ_START_H264) == 0) {
            sb.append(" caretHeight");
        }
        if ((this.f32729p & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE) == 0) {
            sb.append(" caretHeightCorner");
        }
        if ((this.f32729p & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE) == 0) {
            sb.append(" caretCornerOffsetDistance");
        }
        if ((this.f32729p & 1024) == 0) {
            sb.append(" cornerRadius");
        }
        if (this.f32726m == null) {
            sb.append(" supportedAnchorPoints");
        }
        if (this.f32730q == 0) {
            sb.append(" shapeType");
        }
        if ((this.f32729p & 2048) == 0) {
            sb.append(" allowIconNestling");
        }
        if ((this.f32729p & 4096) == 0) {
            sb.append(" isRasterBox");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void k(boolean z6) {
        this.f32727n = z6;
        this.f32729p = (short) (this.f32729p | 2048);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void l(int i7) {
        this.f32724k = i7;
        this.f32729p = (short) (this.f32729p | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void m(int i7) {
        this.f32722i = i7;
        this.f32729p = (short) (this.f32729p | Protocol.REQ_START_H264);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void n(int i7) {
        this.f32723j = i7;
        this.f32729p = (short) (this.f32729p | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void o(float f7) {
        this.f32725l = f7;
        this.f32729p = (short) (this.f32729p | 1024);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void p(float f7) {
        this.f32719f = f7;
        this.f32729p = (short) (this.f32729p | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void q(int i7) {
        this.f32718e = i7;
        this.f32729p = (short) (this.f32729p | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void r(int i7) {
        this.f32716c = i7;
        this.f32729p = (short) (this.f32729p | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void s(int i7) {
        this.f32717d = i7;
        this.f32729p = (short) (this.f32729p | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void t(int i7) {
        this.f32714a = i7;
        this.f32729p = (short) (this.f32729p | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void u(boolean z6) {
        this.f32728o = z6;
        this.f32729p = (short) (this.f32729p | 4096);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void v(float f7) {
        this.f32720g = f7;
        this.f32729p = (short) (this.f32729p | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void w(float f7) {
        this.f32721h = f7;
        this.f32729p = (short) (this.f32729p | 64);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void x(bm bmVar) {
        if (bmVar == null) {
            throw new NullPointerException("Null outline");
        }
        this.f32715b = bmVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void y(er erVar) {
        if (erVar == null) {
            throw new NullPointerException("Null supportedAnchorPoints");
        }
        this.f32726m = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bs
    public final void z(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null shapeType");
        }
        this.f32730q = i7;
    }
}
