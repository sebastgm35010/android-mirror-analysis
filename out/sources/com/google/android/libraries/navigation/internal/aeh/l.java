package com.google.android.libraries.navigation.internal.aeh;

import android.graphics.Paint;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes4.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f18140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f18141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f18143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18146g;

    public l(m mVar, Attributes attributes) {
        this.f18140a = null;
        this.f18141b = null;
        this.f18146g = 0;
        Float fValueOf = Float.valueOf(0.0f);
        this.f18142c = mVar.a("x", attributes, fValueOf).floatValue();
        this.f18143d = mVar.a("y", attributes, fValueOf).floatValue();
        this.f18144e = null;
        this.f18145f = true;
        k kVar = new k(attributes);
        if (mVar.b(kVar, mVar.f18166s)) {
            Paint paint = new Paint(mVar.f18155h);
            this.f18141b = paint;
            mVar.d(attributes, paint);
        }
        if (mVar.c(kVar)) {
            Paint paint2 = new Paint(mVar.f18151d);
            this.f18140a = paint2;
            mVar.d(attributes, paint2);
        }
        String strD = o.d("alignment-baseline", attributes);
        if ("middle".equals(strD)) {
            this.f18146g = 1;
        } else if ("top".equals(strD)) {
            this.f18146g = 2;
        }
    }
}
