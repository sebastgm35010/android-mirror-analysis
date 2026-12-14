package com.google.android.libraries.navigation.internal.ps;

import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f32751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f32753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f32754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32755i;

    public n() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bu
    public final bv a() {
        if (this.f32753g == -1) {
            return new o(this.f32747a, this.f32748b, this.f32754h, this.f32749c, this.f32750d, this.f32751e, this.f32755i, this.f32752f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f32753g & 1) == 0) {
            sb.append(" color");
        }
        if ((this.f32753g & 2) == 0) {
            sb.append(" outlineColor");
        }
        if ((this.f32753g & 4) == 0) {
            sb.append(" size");
        }
        if ((this.f32753g & 8) == 0) {
            sb.append(" outlineWidth");
        }
        if ((this.f32753g & 16) == 0) {
            sb.append(" leadingRatio");
        }
        if ((this.f32753g & 32) == 0) {
            sb.append(" trackingRatio");
        }
        if ((this.f32753g & SignedBytes.MAX_POWER_OF_TWO) == 0) {
            sb.append(" attributes");
        }
        if ((this.f32753g & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
            sb.append(" off");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bu
    public final void b(int i7) {
        this.f32755i = i7;
        this.f32753g = (byte) (this.f32753g | SignedBytes.MAX_POWER_OF_TWO);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bu
    public final void c(int i7) {
        this.f32754h = i7;
        this.f32753g = (byte) (this.f32753g | 4);
    }

    public n(bv bvVar) {
        o oVar = (o) bvVar;
        this.f32747a = oVar.f32756a;
        this.f32748b = oVar.f32757b;
        this.f32754h = oVar.f32758c;
        this.f32749c = oVar.f32759d;
        this.f32750d = oVar.f32760e;
        this.f32751e = oVar.f32761f;
        this.f32755i = oVar.f32762g;
        this.f32752f = oVar.f32763h;
        this.f32753g = (byte) -1;
    }
}
