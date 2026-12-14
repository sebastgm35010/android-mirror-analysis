package com.google.android.libraries.navigation.internal.ac;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import com.google.android.libraries.navigation.internal.aj.e;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.mu.p;
import com.google.android.libraries.navigation.internal.mu.x;
import com.google.android.libraries.navigation.internal.mu.y;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f11173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ap f11174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final ah f11175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final ah f11176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final ah f11177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ah f11178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ah f11179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final ah f11180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final ah f11181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final ah f11182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ap f11183k = com.google.android.libraries.navigation.internal.mu.a.f(0.8d);

    static {
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(4);
        f11173a = aVarG;
        com.google.android.libraries.navigation.internal.mu.a aVarF = com.google.android.libraries.navigation.internal.mu.a.f(2.5d);
        f11174b = aVarF;
        int i7 = com.google.android.libraries.navigation.internal.f.b.f24209k;
        com.google.android.libraries.navigation.internal.n.c cVar = com.google.android.libraries.navigation.internal.n.b.f29170a;
        com.google.android.libraries.navigation.internal.n.b.b(i7, 0, cVar);
        f11175c = com.google.android.libraries.navigation.internal.n.b.c(h(), null, cVar);
        com.google.android.libraries.navigation.internal.n.c cVar2 = com.google.android.libraries.navigation.internal.n.b.f29171b;
        com.google.android.libraries.navigation.internal.n.b.b(i7, 0, cVar2);
        x xVarH = h();
        com.google.android.libraries.navigation.internal.n.c cVar3 = com.google.android.libraries.navigation.internal.n.b.f29172c;
        com.google.android.libraries.navigation.internal.n.b.c(xVarH, null, cVar3);
        com.google.android.libraries.navigation.internal.n.b.c(g(), null, cVar);
        com.google.android.libraries.navigation.internal.n.b.c(g(), null, cVar3);
        com.google.android.libraries.navigation.internal.n.b.c(e(), e.a(com.google.android.libraries.navigation.internal.f.b.f24213o, com.google.android.libraries.navigation.internal.w.a.C), cVar3);
        com.google.android.libraries.navigation.internal.n.b.c(e.a(com.google.android.libraries.navigation.internal.f.b.A, com.google.android.libraries.navigation.internal.w.a.f38150t), null, cVar);
        com.google.android.libraries.navigation.internal.n.b.c(f(), null, cVar);
        int i8 = com.google.android.libraries.navigation.internal.f.b.C;
        int i9 = com.google.android.libraries.navigation.internal.f.b.H;
        com.google.android.libraries.navigation.internal.n.b.b(i8, i9, cVar);
        com.google.android.libraries.navigation.internal.n.b.c(e(), g(), cVar);
        int i10 = com.google.android.libraries.navigation.internal.f.b.f24217s;
        com.google.android.libraries.navigation.internal.n.b.b(i10, 0, cVar);
        com.google.android.libraries.navigation.internal.n.b.b(i10, 0, cVar2);
        int i11 = com.google.android.libraries.navigation.internal.f.b.G;
        com.google.android.libraries.navigation.internal.n.b.b(i10, i11, cVar);
        com.google.android.libraries.navigation.internal.n.b.b(com.google.android.libraries.navigation.internal.f.b.D, i8, cVar);
        com.google.android.libraries.navigation.internal.n.b.c(f(), com.google.android.libraries.navigation.internal.y.b.b(), cVar);
        com.google.android.libraries.navigation.internal.n.b.b(i8, i10, cVar);
        com.google.android.libraries.navigation.internal.n.b.c(e(), e.a(i10, com.google.android.libraries.navigation.internal.w.a.f38141k), cVar);
        com.google.android.libraries.navigation.internal.n.c cVar4 = com.google.android.libraries.navigation.internal.n.b.f29174e;
        com.google.android.libraries.navigation.internal.n.b.b(i8, i9, cVar4);
        f11176d = com.google.android.libraries.navigation.internal.n.b.c(e(), g(), cVar4);
        com.google.android.libraries.navigation.internal.n.b.c(e.a(i8, com.google.android.libraries.navigation.internal.w.a.f38131a), g(), cVar4);
        ah ahVarB = com.google.android.libraries.navigation.internal.n.b.b(i8, i9, cVar4);
        int i12 = com.google.android.libraries.navigation.internal.f.b.f24207i;
        f11177e = i(ahVarB, j.f(i12), aVarF);
        f11178f = i(com.google.android.libraries.navigation.internal.n.b.c(e(), g(), cVar4), e.a(i12, com.google.android.libraries.navigation.internal.f.b.f24208j), aVarF);
        ah ahVarC = com.google.android.libraries.navigation.internal.n.b.c(e(), e.a(i9, i11), cVar4);
        int i13 = com.google.android.libraries.navigation.internal.f.b.f24219u;
        f11179g = i(ahVarC, e.a(i12, i13), aVarG);
        f11180h = i(com.google.android.libraries.navigation.internal.n.b.b(i10, i11, cVar4), j.f(i13), aVarG);
        f11181i = i(com.google.android.libraries.navigation.internal.n.b.b(com.google.android.libraries.navigation.internal.f.b.f24216r, com.google.android.libraries.navigation.internal.f.b.F, cVar4), j.f(i13), aVarG);
        f11182j = com.google.android.libraries.navigation.internal.n.b.c(e.a(com.google.android.libraries.navigation.internal.f.b.f24221w, com.google.android.libraries.navigation.internal.w.a.f38149s), e.a(com.google.android.libraries.navigation.internal.f.b.f24220v, com.google.android.libraries.navigation.internal.w.a.D), cVar4);
    }

    @Deprecated
    public static ah a(ap apVar, x xVar) {
        return c(com.google.android.libraries.navigation.internal.ai.c.b(xVar, xVar, com.google.android.libraries.navigation.internal.mu.a.g(0), apVar), j.f(com.google.android.libraries.navigation.internal.f.b.f24207i), apVar, f11174b);
    }

    @Deprecated
    public static ah b(ap apVar, x xVar) {
        return c(com.google.android.libraries.navigation.internal.ai.c.b(xVar, xVar, com.google.android.libraries.navigation.internal.mu.a.g(0), apVar), j.f(com.google.android.libraries.navigation.internal.f.b.f24219u), apVar, f11173a);
    }

    @Deprecated
    public static ah c(final ah ahVar, final x xVar, final ap apVar, final ap apVar2) {
        return new ah(new Object[]{ahVar, xVar, apVar}) { // from class: com.google.android.libraries.navigation.internal.ac.a.2
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                ap apVar3 = a.f11173a;
                float[] fArr = new float[8];
                Arrays.fill(fArr, apVar.a(context));
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                a.d(context, shapeDrawable.getPaint(), xVar, apVar2);
                return new LayerDrawable(new Drawable[]{shapeDrawable, ahVar.a(context)});
            }
        };
    }

    @Deprecated
    public static void d(Context context, Paint paint, x xVar, ap apVar) {
        paint.setColor(xVar.b(context));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(p.b(f11183k, Float.valueOf(2.0f)).a(context));
        paint.setShadowLayer(apVar.e(context), 0.0f, 0.0f, paint.getColor());
    }

    private static final com.google.android.libraries.navigation.internal.aj.a e() {
        return e.a(com.google.android.libraries.navigation.internal.f.b.C, com.google.android.libraries.navigation.internal.w.a.f38156z);
    }

    private static final com.google.android.libraries.navigation.internal.aj.a f() {
        return e.a(com.google.android.libraries.navigation.internal.f.b.D, com.google.android.libraries.navigation.internal.w.a.f38156z);
    }

    private static final com.google.android.libraries.navigation.internal.aj.a g() {
        return e.a(com.google.android.libraries.navigation.internal.f.b.H, com.google.android.libraries.navigation.internal.w.a.D);
    }

    private static final x h() {
        return y.a(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.r()), 0.06f);
    }

    @Deprecated
    private static ah i(final ah ahVar, final x xVar, final ap apVar) {
        return new ah(new Object[]{ahVar, xVar, apVar}) { // from class: com.google.android.libraries.navigation.internal.ac.a.1
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                a.d(context, shapeDrawable.getPaint(), xVar, apVar);
                return new LayerDrawable(new Drawable[]{new b(shapeDrawable, com.google.android.libraries.navigation.internal.mu.a.g(4).d(context)), ahVar.a(context)});
            }
        };
    }
}
