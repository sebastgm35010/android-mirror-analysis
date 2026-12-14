package com.google.android.libraries.navigation.internal.pk;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.renderer.eo;
import com.google.android.libraries.geo.mapcore.renderer.eq;
import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bt;
import com.google.android.libraries.navigation.internal.ps.m;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f31935a = j.e("com.google.android.libraries.navigation.internal.pk.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pg.a f31936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ph.a f31937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EnumMap f31938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f31939e;

    public d(com.google.android.libraries.navigation.internal.pg.a aVar, com.google.android.libraries.navigation.internal.ph.a aVar2, Resources resources) {
        super(aVar.f31878f, aVar.f31879g);
        this.f31938d = new EnumMap(com.google.android.libraries.navigation.internal.ace.b.class);
        this.f31936b = aVar;
        this.f31937c = aVar2;
        this.f31939e = resources;
    }

    private static float e(float f7, float f8) {
        double dMin = Math.min(f8, f7);
        float f9 = f7 / 2.0f;
        return f9 - ((float) Math.sqrt(Math.pow(f9, 2.0d) - (Math.pow(dMin, 2.0d) / 4.0d)));
    }

    private final int f(float f7) {
        return com.google.android.libraries.navigation.internal.qw.g.a(this.f31939e.getDisplayMetrics().density, f7);
    }

    private final Bitmap g() {
        RectF rectF;
        RectF rectF2;
        float fHeight;
        float fMin;
        float fE;
        Bitmap bitmapCreateBitmap = (Bitmap) this.f31938d.get(this.f31936b.f31877e);
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        com.google.android.libraries.navigation.internal.pg.a aVar = this.f31936b;
        int i7 = (int) aVar.f31878f;
        int i8 = (int) aVar.f31879g;
        if (i7 <= 0 || i7 > 2048 || i8 <= 0 || i8 > 2048) {
            ((com.google.android.libraries.navigation.internal.ye.h) f31935a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(979)).t("Bitmap %d, %d creation failed", i7, i8);
        } else {
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError unused) {
            }
        }
        if (bitmapCreateBitmap == null) {
            return bitmapCreateBitmap;
        }
        bitmapCreateBitmap.setDensity(this.f31939e.getDisplayMetrics().densityDpi);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        ai aiVar = this.f31936b.f31873a;
        if (aiVar != null) {
            if (aiVar.p()) {
                bt btVar = this.f31936b.f31873a.f32391s;
                float f7 = f(((m) btVar).f32732b.f32543d);
                RectF rectF3 = new RectF(f(btVar.s()) + f7, f(btVar.q()) + f7, (this.f31953h - f(btVar.t())) - f7, (this.f31954i - f(btVar.r())) - f7);
                com.google.android.libraries.navigation.internal.pg.a aVar2 = this.f31936b;
                m mVar = (m) btVar;
                float f8 = mVar.f32741k;
                com.google.android.libraries.navigation.internal.ace.b bVar = aVar2.f31877e;
                float f9 = f(f8);
                float f10 = f(mVar.f32739i);
                switch (bVar) {
                    case CENTER:
                        rectF = new RectF(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom);
                        break;
                    case LEFT:
                        rectF = new RectF(rectF3.left, rectF3.top, rectF3.right - f10, rectF3.bottom);
                        break;
                    case RIGHT:
                        rectF = new RectF(rectF3.left + f10, rectF3.top, rectF3.right, rectF3.bottom);
                        break;
                    case TOP:
                        rectF = new RectF(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom - f10);
                        break;
                    case TOP_LEFT:
                        rectF2 = new RectF(rectF3.left, rectF3.top, rectF3.right - f9, rectF3.bottom - f9);
                        rectF = rectF2;
                        break;
                    case TOP_RIGHT:
                        rectF2 = new RectF(rectF3.left + f9, rectF3.top, rectF3.right, rectF3.bottom - f9);
                        rectF = rectF2;
                        break;
                    case BOTTOM:
                        rectF = new RectF(rectF3.left, rectF3.top + f10, rectF3.right, rectF3.bottom);
                        break;
                    case BOTTOM_LEFT:
                        rectF2 = new RectF(rectF3.left, rectF3.top + f9, rectF3.right - f9, rectF3.bottom);
                        rectF = rectF2;
                        break;
                    case BOTTOM_RIGHT:
                        rectF2 = new RectF(rectF3.left + f9, rectF3.top + f9, rectF3.right, rectF3.bottom);
                        rectF = rectF2;
                        break;
                    default:
                        ((com.google.android.libraries.navigation.internal.ye.h) f31935a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 982)).p("Anchor position is not supported.");
                        rectF = null;
                        break;
                }
                if (rectF != null) {
                    float f11 = f(mVar.f32740j);
                    float f12 = f(mVar.f32739i);
                    int i9 = mVar.f32745o;
                    if (i9 == ik.f12315b) {
                        float f13 = f(mVar.f32742l);
                        fHeight = f13 + f13;
                    } else {
                        fHeight = i9 == ik.f12316c ? rectF.height() : 0.0f;
                    }
                    float fMin2 = Math.min(fHeight, Math.min(rectF.height(), rectF.width()));
                    float f14 = fMin2 / 2.0f;
                    float fMin3 = Math.min(f11, Math.min(rectF3.height() - f14, rectF3.width() - f14));
                    if (mVar.f32745o == ik.f12316c && (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.LEFT) || bVar.equals(com.google.android.libraries.navigation.internal.ace.b.RIGHT))) {
                        fMin = Math.min(f12, rectF3.height() / 2.0f);
                        fE = e(fMin2, fMin + fMin);
                    } else if ((bVar.equals(com.google.android.libraries.navigation.internal.ace.b.TOP) || bVar.equals(com.google.android.libraries.navigation.internal.ace.b.BOTTOM)) && rectF3.width() <= 4.0f + fMin2) {
                        fMin = Math.min(f12, rectF3.width() / 2.0f);
                        fE = e(fMin2, fMin + fMin);
                    } else {
                        fMin = Math.min(f12, Math.min((rectF3.height() - fMin2) / 2.0f, (rectF3.width() - fMin2) / 2.0f));
                        fE = 0.0f;
                    }
                    Path path = new Path();
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT)) {
                        bg bgVar = new bg(rectF.left, rectF3.top + fMin3);
                        path.moveTo(bgVar.f3713b, bgVar.f3714c);
                        h(path, bgVar, new bg(rectF3.left, rectF3.top), new bg(rectF3.left + fMin3, rectF.top));
                    } else {
                        float f15 = rectF.left;
                        float f16 = rectF.top;
                        i(path, new RectF(f15, f16, f15 + fMin2, f16 + fMin2), 180.0f);
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.BOTTOM)) {
                        float f17 = rectF.top + fE;
                        h(path, new bg(rectF.centerX() - fMin, f17), new bg(rectF.centerX(), rectF3.top), new bg(rectF.centerX() + fMin, f17));
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT)) {
                        h(path, new bg(rectF3.right - fMin3, rectF.top), new bg(rectF3.right, rectF3.top), new bg(rectF.right, rectF3.top + fMin3));
                    } else {
                        float f18 = rectF.right;
                        float f19 = rectF.top;
                        i(path, new RectF(f18 - fMin2, f19, f18, f19 + fMin2), 270.0f);
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.LEFT)) {
                        float f20 = rectF.right - fE;
                        h(path, new bg(f20, rectF.centerY() - fMin), new bg(rectF3.right, rectF.centerY()), new bg(f20, rectF.centerY() + fMin));
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT)) {
                        h(path, new bg(rectF.right, rectF3.bottom - fMin3), new bg(rectF3.right, rectF3.bottom), new bg(rectF3.right - fMin3, rectF.bottom));
                    } else {
                        float f21 = rectF.right;
                        float f22 = rectF.bottom;
                        i(path, new RectF(f21 - fMin2, f22 - fMin2, f21, f22), 0.0f);
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.TOP)) {
                        float f23 = rectF.bottom - fE;
                        h(path, new bg(rectF.centerX() + fMin, f23), new bg(rectF.centerX(), rectF3.bottom), new bg(rectF.centerX() - fMin, f23));
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT)) {
                        h(path, new bg(rectF3.left + fMin3, rectF.bottom), new bg(rectF3.left, rectF3.bottom), new bg(rectF.left, rectF3.bottom - fMin3));
                    } else {
                        float f24 = rectF.left;
                        float f25 = rectF.bottom;
                        i(path, new RectF(f24, f25 - fMin2, fMin2 + f24, f25), 90.0f);
                    }
                    if (bVar.equals(com.google.android.libraries.navigation.internal.ace.b.RIGHT)) {
                        float f26 = rectF.left + fE;
                        h(path, new bg(f26, rectF.centerY() + fMin), new bg(rectF3.left, rectF.centerY()), new bg(f26, rectF.centerY() - fMin));
                    }
                    path.close();
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(mVar.f32731a);
                    if (canvas.isHardwareAccelerated()) {
                        ((com.google.android.libraries.navigation.internal.ye.h) f31935a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 981)).p("The canvas created to draw callout backgrounds was not expected to be hardware accelerated. Paint's setShadowLayer is only supported in the software rendering pipeline. The callout drop shadow will not be rendered.");
                    } else {
                        paint.setShadowLayer(f(mVar.f32736f), f(mVar.f32733c), f(mVar.f32734d), mVar.f32735e);
                    }
                    canvas.drawPath(path, paint);
                    if (mVar.f32732b.f32543d != 0.0f) {
                        Paint paint2 = new Paint();
                        paint2.setAntiAlias(true);
                        paint2.setStyle(Paint.Style.STROKE);
                        paint2.setStrokeJoin(Paint.Join.ROUND);
                        paint2.setColor(mVar.f32732b.f32541b);
                        paint2.setStrokeWidth(mVar.f32732b.f32543d);
                        canvas.drawPath(path, paint2);
                    }
                }
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) f31935a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 984)).p("Styles for CalloutGeometries should have a TextBoxStyle.");
            }
            bitmapCreateBitmap = bitmapCreateBitmap;
        } else {
            bitmapCreateBitmap = bitmapCreateBitmap;
            ((com.google.android.libraries.navigation.internal.ye.h) f31935a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 983)).p("Callout style type not supported.");
        }
        Bitmap bitmap = bitmapCreateBitmap;
        this.f31938d.put(this.f31936b.f31877e, bitmap);
        return bitmap;
    }

    private static void h(Path path, bg bgVar, bg bgVar2, bg bgVar3) {
        path.lineTo(bgVar.f3713b, bgVar.f3714c);
        path.lineTo(bgVar2.f3713b, bgVar2.f3714c);
        path.lineTo(bgVar3.f3713b, bgVar3.f3714c);
    }

    private static void i(Path path, RectF rectF, float f7) {
        path.arcTo(rectF, f7, 90.0f);
    }

    @Override // com.google.android.libraries.navigation.internal.pk.a
    public final RectF a() {
        return this.f31936b.f31880h;
    }

    @Override // com.google.android.libraries.navigation.internal.pk.i
    public final eq j() {
        eo eoVarD;
        Bitmap bitmapG = g();
        if (bitmapG == null || (eoVarD = this.f31937c.d(bitmapG)) == null) {
            return null;
        }
        return new eq(er.q(eoVarD));
    }
}
