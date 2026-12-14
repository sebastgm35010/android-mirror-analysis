package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathDashPathEffect;
import android.graphics.Point;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f7218e = "w";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f7214a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f7215b = new u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal f7219f = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f7216c = new u();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f7220g = new v();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f7217d = new u();

    private w() {
    }

    @VisibleForTesting
    static void d(@NonNull Canvas canvas, @NonNull Path path, int i7, float f7, int i8, @NonNull Paint paint) {
        com.google.android.libraries.navigation.internal.aad.s.k(canvas, "canvas");
        com.google.android.libraries.navigation.internal.aad.s.k(paint, "paint");
        if (path.isEmpty() || f7 <= 0.0f || Color.alpha(i7) == 0) {
            return;
        }
        paint.reset();
        paint.setAntiAlias(true);
        paint.setColor(i7);
        paint.setStrokeWidth(f7);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(null);
        e(paint, i8, f7);
        canvas.drawPath(path, paint);
    }

    @VisibleForTesting
    static void e(@NonNull Paint paint, int i7, float f7) {
        com.google.android.libraries.navigation.internal.aad.s.k(paint, "paint");
        com.google.android.libraries.navigation.internal.aad.s.a(f7 > 0.0f, "strokeWidthPx <= 0: " + f7);
        if (i7 == 1) {
            paint.setStrokeJoin(Paint.Join.BEVEL);
        } else if (i7 == 2) {
            paint.setStrokeJoin(Paint.Join.ROUND);
        } else {
            paint.setStrokeMiter(f7 * 0.5f);
            paint.setStrokeJoin(Paint.Join.MITER);
        }
    }

    public final void a(List list, aa aaVar, List list2, Path path) {
        float fE = aaVar.e();
        int iCeil = (int) Math.ceil((aaVar.f7112f - fE) / (fE + fE));
        for (int i7 = -iCeil; i7 <= iCeil; i7++) {
            int i8 = 0;
            Point pointA = aaVar.a((LatLng) list.get(0));
            ArrayList<Point> arrayList = new ArrayList();
            float f7 = i7 * fE;
            path.moveTo(pointA.x + f7, pointA.y);
            arrayList.add(new Point((int) (pointA.x + f7), pointA.y));
            int i9 = 1;
            int i10 = 0;
            Point point = pointA;
            while (i9 < list.size()) {
                Point pointA2 = aaVar.a((LatLng) list.get(i9));
                int i11 = pointA2.x;
                int i12 = point.x;
                if (i11 - i12 > fE / 2.0f) {
                    i10--;
                } else if (i11 - i12 < (-fE) / 2.0f) {
                    i10++;
                }
                float f8 = i11;
                float f9 = (i7 + i10) * fE;
                path.lineTo(f8 + f9, pointA2.y);
                arrayList.add(new Point((int) (pointA2.x + f9), pointA2.y));
                i9++;
                point = pointA2;
            }
            if (pointA.x == point.x + (i10 * fE) && pointA.y == point.y) {
                path.close();
            }
            int size = arrayList.size();
            int[] iArr = new int[size + size];
            for (Point point2 : arrayList) {
                iArr[i8] = point2.x;
                iArr[i8 + 1] = point2.y;
                i8 += 2;
            }
            list2.add(new com.google.android.libraries.navigation.internal.aah.d(iArr));
        }
    }

    public final void b(@NonNull Canvas canvas, @NonNull Path path, @NonNull PatternItem[] patternItemArr, int i7, int i8, float f7) {
        int length;
        int i9;
        float f8;
        boolean z6;
        int length2;
        Paint paint = (Paint) f7216c.get();
        Path path2 = (Path) f7220g.get();
        com.google.android.libraries.navigation.internal.aad.s.k(canvas, "canvas");
        com.google.android.libraries.navigation.internal.aad.s.k(paint, "paint");
        com.google.android.libraries.navigation.internal.aad.s.k(path2, "dotShapePath");
        int i10 = 5;
        if (!path.isEmpty() && (length2 = patternItemArr.length) != 0 && f7 > 0.0f && Color.alpha(i7) != 0) {
            float f9 = 0.5f * f7;
            ArrayList arrayList = new ArrayList(length2);
            float fFloatValue = 0.0f;
            int i11 = 0;
            while (i11 < patternItemArr.length) {
                PatternItem patternItem = patternItemArr[i11];
                if (patternItem == null) {
                    com.google.android.libraries.navigation.internal.aad.p.f(f7218e, i10);
                } else if (patternItem.f3532a == 1) {
                    arrayList.add(Float.valueOf(-(fFloatValue + f9)));
                    fFloatValue += f7;
                } else {
                    fFloatValue += patternItem.f3533b.floatValue();
                }
                i11++;
                i10 = 5;
            }
            if (!arrayList.isEmpty()) {
                paint.reset();
                paint.setAntiAlias(true);
                paint.setColor(i7);
                paint.setStyle(Paint.Style.STROKE);
                path2.reset();
                path2.addCircle(0.0f, 0.0f, f9, Path.Direction.CCW);
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    paint.setPathEffect(new PathDashPathEffect(path2, fFloatValue, ((Float) arrayList.get(i12)).floatValue(), PathDashPathEffect.Style.TRANSLATE));
                    canvas.drawPath(path, paint);
                }
            }
        }
        Paint paint2 = (Paint) f7219f.get();
        com.google.android.libraries.navigation.internal.aad.s.k(canvas, "canvas");
        com.google.android.libraries.navigation.internal.aad.s.k(paint2, "paint");
        if (path.isEmpty() || f7 <= 0.0f || (length = patternItemArr.length) == 0 || Color.alpha(i7) == 0) {
            return;
        }
        List arrayList2 = new ArrayList(length + 1);
        com.google.android.libraries.navigation.internal.aad.s.a(true, "dotDiameterPx <= 0: " + f7);
        arrayList2.clear();
        boolean z7 = false;
        boolean z8 = false;
        for (PatternItem patternItem2 : patternItemArr) {
            if (patternItem2 == null) {
                com.google.android.libraries.navigation.internal.aad.p.f(f7218e, 5);
            } else {
                int i13 = patternItem2.f3532a;
                float fFloatValue2 = i13 == 1 ? f7 : patternItem2.f3533b.floatValue();
                boolean z9 = i13 == 0;
                if (arrayList2.isEmpty()) {
                    arrayList2.add(Float.valueOf(fFloatValue2));
                    z7 = z9;
                } else if (z8 == z9) {
                    int size2 = arrayList2.size() - 1;
                    arrayList2.set(size2, Float.valueOf(((Float) arrayList2.get(size2)).floatValue() + fFloatValue2));
                } else {
                    arrayList2.add(Float.valueOf(fFloatValue2));
                }
                z8 = z9;
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1) {
            if (z7) {
                d(canvas, path, i7, f7, i8, paint2);
                return;
            }
            return;
        }
        if (arrayList2.size() % 2 == 1) {
            float fFloatValue3 = ((Float) arrayList2.remove(arrayList2.size() - 1)).floatValue();
            i9 = 0;
            arrayList2.set(0, Float.valueOf(((Float) arrayList2.get(0)).floatValue() + fFloatValue3));
            f8 = fFloatValue3 + 0.0f;
        } else {
            i9 = 0;
            f8 = 0.0f;
        }
        if (z7) {
            z6 = true;
        } else {
            Float f10 = (Float) arrayList2.get(i9);
            float fFloatValue4 = f10.floatValue();
            arrayList2.add(f10);
            z6 = true;
            arrayList2 = arrayList2.subList(1, arrayList2.size());
            f8 -= fFloatValue4;
        }
        paint2.reset();
        paint2.setAntiAlias(z6);
        paint2.setColor(i7);
        paint2.setStrokeWidth(f7);
        paint2.setStyle(Paint.Style.STROKE);
        com.google.android.libraries.navigation.internal.aad.s.k(arrayList2, "List<Float>");
        int size3 = arrayList2.size();
        float[] fArr = new float[size3];
        for (int i14 = i9; i14 < size3; i14++) {
            fArr[i14] = ((Float) arrayList2.get(i14)).floatValue();
        }
        paint2.setPathEffect(new DashPathEffect(fArr, f8));
        e(paint2, i8, f7);
        canvas.drawPath(path, paint2);
    }

    public final void c(@NonNull Canvas canvas, @NonNull Path path, int i7, float f7, int i8) {
        d(canvas, path, i7, f7, i8, (Paint) f7215b.get());
    }

    public final boolean f(float f7, float f8, @NonNull List list) {
        com.google.android.libraries.navigation.internal.aad.s.k(list, "outlinesCanvasXY");
        int i7 = (int) f7;
        int iA = com.google.android.libraries.navigation.internal.aad.e.a(15.0d);
        int i8 = i7 - iA;
        int i9 = (int) f8;
        int i10 = i9 - iA;
        int i11 = i7 + iA;
        int i12 = i9 + iA;
        com.google.android.libraries.navigation.internal.aah.a aVar = new com.google.android.libraries.navigation.internal.aah.a(new com.google.android.libraries.navigation.internal.aah.c[]{new com.google.android.libraries.navigation.internal.aah.c(i8, i10), new com.google.android.libraries.navigation.internal.aah.c(i11, i10), new com.google.android.libraries.navigation.internal.aah.c(i11, i12), new com.google.android.libraries.navigation.internal.aah.c(i8, i12)});
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.aah.d dVar = (com.google.android.libraries.navigation.internal.aah.d) it.next();
            int iD = dVar.d();
            if (iD > 1) {
                com.google.android.libraries.navigation.internal.aah.c cVar = new com.google.android.libraries.navigation.internal.aah.c();
                dVar.g(0, cVar);
                com.google.android.libraries.navigation.internal.aah.c cVar2 = new com.google.android.libraries.navigation.internal.aah.c();
                for (int i13 = 1; i13 < iD; i13++) {
                    dVar.g(i13, cVar2);
                    if (!aVar.a(cVar) && !aVar.a(cVar2)) {
                        com.google.android.libraries.navigation.internal.aah.c[] cVarArr = aVar.f7097a;
                        if (!com.google.android.libraries.navigation.internal.aah.c.f(cVar, cVar2, cVarArr[0], cVarArr[1])) {
                            com.google.android.libraries.navigation.internal.aah.c[] cVarArr2 = aVar.f7097a;
                            if (!com.google.android.libraries.navigation.internal.aah.c.f(cVar, cVar2, cVarArr2[1], cVarArr2[2])) {
                                com.google.android.libraries.navigation.internal.aah.c[] cVarArr3 = aVar.f7097a;
                                if (!com.google.android.libraries.navigation.internal.aah.c.f(cVar, cVar2, cVarArr3[2], cVarArr3[3])) {
                                    com.google.android.libraries.navigation.internal.aah.c[] cVarArr4 = aVar.f7097a;
                                    if (!com.google.android.libraries.navigation.internal.aah.c.f(cVar, cVar2, cVarArr4[3], cVarArr4[0])) {
                                        cVar.c(cVar2);
                                    }
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
