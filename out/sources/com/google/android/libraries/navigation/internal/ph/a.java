package com.google.android.libraries.navigation.internal.ph;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.geo.mapcore.renderer.ed;
import com.google.android.libraries.geo.mapcore.renderer.el;
import com.google.android.libraries.geo.mapcore.renderer.em;
import com.google.android.libraries.geo.mapcore.renderer.eo;
import com.google.android.libraries.geo.mapcore.renderer.eq;
import com.google.android.libraries.navigation.internal.ace.by;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ps.ab;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.o;
import com.google.android.libraries.navigation.internal.ps.y;
import com.google.android.libraries.navigation.internal.ps.z;
import com.google.android.libraries.navigation.internal.qh.h;
import com.google.android.libraries.navigation.internal.qi.f;
import com.google.android.libraries.navigation.internal.qi.g;
import com.google.android.libraries.navigation.internal.qi.k;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final er f31885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final em f31886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f31887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f31888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ou.a f31889e;

    static {
        int i7 = er.f39868d;
        f31885a = lr.f40142a;
    }

    public a(em emVar, h hVar, com.google.android.libraries.navigation.internal.ou.a aVar, float f7) {
        this.f31886b = emVar;
        this.f31888d = hVar;
        this.f31889e = aVar;
        this.f31887c = f7;
    }

    public static Bitmap a(String str, ab abVar, ai aiVar, d dVar, h hVar, String str2, g gVar) {
        er erVar;
        String str3;
        ab abVar2;
        Bitmap bitmap;
        if (aiVar != null && (abVar2 = aiVar.f32392t) != null && (bitmap = abVar2.f32333f) != null) {
            return bitmap;
        }
        if (abVar != null && (str3 = abVar.f32329b) != null) {
            k kVarB = hVar.b(str3, str2, gVar);
            if (kVarB.o()) {
                return kVarB.c();
            }
            return null;
        }
        if (abVar != null) {
            erVar = abVar.f32330c;
            ar.q(erVar);
        } else {
            erVar = f31885a;
        }
        er erVar2 = erVar;
        int i7 = (aiVar == null || !aiVar.q()) ? 0 : ((o) aiVar.f32390r).f32756a;
        k kVarA = hVar.a(erVar2, abVar != null ? abVar.f32332e : 1, str, h(aiVar, dVar), i7, (aiVar == null || !aiVar.q()) ? 0 : ((o) aiVar.f32390r).f32762g, str2, gVar);
        if (kVarA.o()) {
            return kVarA.c();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final ab g(er erVar, ab abVar) {
        boolean z6;
        if (abVar.f32330c == null || erVar.isEmpty()) {
            return abVar;
        }
        ArrayList arrayList = new ArrayList(abVar.f32330c.size());
        er erVar2 = abVar.f32330c;
        int size = erVar2.size();
        for (int i7 = 0; i7 < size; i7++) {
            z zVar = (z) erVar2.get(i7);
            String strF = zVar.f();
            int iC = zVar.c();
            boolean z7 = true;
            byte[] bArrB = null;
            if (zVar.d() == 0) {
                z6 = false;
                break;
            }
            int size2 = erVar.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    z6 = false;
                    break;
                }
                if (((by) erVar.get(size2)).f11650c == zVar.d()) {
                    if ((((by) erVar.get(size2)).f11649b & 4) == 0) {
                        if ((((by) erVar.get(size2)).f11649b & 1024) != 0) {
                            strF = ((by) erVar.get(size2)).f11653f;
                            if (!strF.startsWith("http://") && !strF.startsWith("https://") && !strF.startsWith("//") && !strF.startsWith("data:")) {
                                strF = com.google.android.libraries.navigation.internal.b.b.g(strF, "icon/name=", "&scale=4");
                            }
                        }
                        z6 = true;
                        break;
                    }
                    bArrB = ((by) erVar.get(size2)).f11651d.B();
                    strF = "";
                    z6 = true;
                    break;
                }
            }
            if (zVar.b() == 0) {
                z7 = z6;
                break;
            }
            int size3 = erVar.size();
            while (true) {
                size3--;
                if (size3 < 0) {
                    z7 = z6;
                    break;
                }
                if (((by) erVar.get(size3)).f11650c == zVar.b() && (((by) erVar.get(size3)).f11649b & 8) != 0) {
                    iC = ((by) erVar.get(size3)).f11652e & ViewCompat.MEASURED_SIZE_MASK;
                    break;
                }
            }
            if (z7) {
                y yVarH = z.h();
                yVarH.f(strF);
                ((com.google.android.libraries.navigation.internal.ps.h) yVarH).f32693a = bArrB;
                yVarH.d(iC);
                yVarH.b(zVar.a());
                yVarH.e(zVar.e());
                arrayList.add(yVarH.a());
            } else {
                arrayList.add(zVar);
            }
        }
        return new ab(er.o(arrayList), abVar.f32332e);
    }

    private static float h(ai aiVar, d dVar) {
        if (aiVar == null || !aiVar.q()) {
            return 0.0f;
        }
        return b.b(((o) aiVar.f32390r).f32758c, dVar, 1.0f);
    }

    private final eo i(int i7, Bitmap bitmap, float f7) {
        a aVar = this;
        int iB = aVar.f31886b.b() - 1;
        int iA = aVar.f31886b.a() - 1;
        int width = bitmap.getWidth();
        float f8 = f7;
        int height = bitmap.getHeight();
        int i8 = width;
        Bitmap bitmapCreateBitmap = bitmap;
        while (true) {
            if (i8 <= iB && height <= iA && f8 > 0.5d) {
                return aVar.f31886b.f(bitmapCreateBitmap, i7, -1, 1, 0, f8);
            }
            int width2 = bitmapCreateBitmap.getWidth();
            int height2 = bitmapCreateBitmap.getHeight();
            int i9 = width2 / 2;
            int i10 = height2 / 2;
            int[] iArr = new int[width2 * height2];
            int[] iArr2 = new int[i9 * i10];
            bitmapCreateBitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
            int i11 = width2 / i9;
            int i12 = height2 / i10;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = 0;
                while (i14 < i9) {
                    int i15 = i14 * i11;
                    int i16 = i13 * i12;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    int i21 = 0;
                    while (i17 < i12) {
                        int i22 = iB;
                        int i23 = 0;
                        while (i23 < i11) {
                            int i24 = iA;
                            int i25 = iArr[((i16 + i17) * width2) + i15 + i23];
                            i21 += i25 & 255;
                            i20 += (i25 >> 8) & 255;
                            i19 += (i25 >> 16) & 255;
                            i18 += (i25 >> 24) & 255;
                            i23++;
                            i15 = i15;
                            iA = i24;
                        }
                        i17++;
                        iB = i22;
                    }
                    int i26 = iB;
                    int i27 = i11 * i12;
                    iArr2[(i13 * i9) + i14] = (i21 / i27) | ((i20 / i27) << 8) | ((i19 / i27) << 16) | ((i18 / i27) << 24);
                    i14++;
                    iB = i26;
                    iA = iA;
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i9, i10, Bitmap.Config.ARGB_8888);
            i8 /= 2;
            height /= 2;
            f8 += f8;
            aVar = this;
            iB = iB;
        }
    }

    private final eo j(Bitmap bitmap, float f7) {
        int iHashCode = bitmap.hashCode();
        eo eoVarB = b(iHashCode);
        return eoVarB != null ? eoVarB : i(iHashCode, bitmap, f7);
    }

    final eo b(int i7) {
        return this.f31886b.g(i7);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    public final eo c(dp dpVar, er erVar, ai aiVar, d dVar, g gVar) {
        int iHashCode;
        eo eoVarB;
        Bitmap bitmapA;
        eo eoVarI;
        ab abVarG = aiVar != null ? aiVar.f32392t : null;
        if (abVarG == null || !abVarG.c()) {
            String name = a.class.getName();
            if (abVarG == null) {
                if (abVarG != null) {
                    abVarG = g(erVar, abVarG);
                }
                iHashCode = Arrays.hashCode(new Object[]{dpVar.f11803c, abVarG, Float.valueOf(h(aiVar, dVar))});
                eoVarB = b(iHashCode);
                if (eoVarB != null) {
                    eoVarI = eoVarB;
                } else {
                    bitmapA = a(dpVar.f11803c, abVarG, aiVar, dVar, this.f31888d, name.concat("#getTextureForLabelElement()"), gVar);
                    if (bitmapA == null && abVarG != null) {
                        eoVarI = i(iHashCode, bitmapA, this.f31887c / abVarG.f32332e);
                    } else {
                        eoVarI = null;
                    }
                }
            } else {
                String str = abVarG.f32329b;
                if (str == null && abVarG.f32330c == null) {
                    eoVarI = null;
                } else if (str != null) {
                    eoVarI = e(str, gVar, abVarG.f32331d, 1.0f / abVarG.f32332e);
                } else {
                    if (abVarG != null) {
                        abVarG = g(erVar, abVarG);
                    }
                    iHashCode = Arrays.hashCode(new Object[]{dpVar.f11803c, abVarG, Float.valueOf(h(aiVar, dVar))});
                    eoVarB = b(iHashCode);
                    if (eoVarB != null) {
                        eoVarI = eoVarB;
                    } else {
                        bitmapA = a(dpVar.f11803c, abVarG, aiVar, dVar, this.f31888d, name.concat("#getTextureForLabelElement()"), gVar);
                        if (bitmapA == null) {
                            eoVarI = null;
                        } else {
                            eoVarI = i(iHashCode, bitmapA, this.f31887c / abVarG.f32332e);
                        }
                    }
                }
            }
        } else {
            eoVarI = d(abVarG.f32333f);
        }
        if (eoVarI != null) {
            return eoVarI;
        }
        return null;
    }

    public final eo d(Bitmap bitmap) {
        return j(bitmap, 1.0f);
    }

    final eo e(String str, g gVar, ed edVar, float f7) {
        Picture picture;
        float f8;
        float f9;
        int i7;
        int i8;
        int i9;
        int i10;
        f fVar;
        int iHashCode = Arrays.hashCode(new Object[]{str, edVar, Float.valueOf(f7)});
        eo eoVarB = b(iHashCode);
        if (eoVarB != null) {
            return eoVarB;
        }
        k kVarB = this.f31888d.b(str, a.class.getName().concat("#getTextureForIcon()"), gVar);
        if (kVarB.o()) {
            if (kVarB.a() == 3) {
                Bitmap bitmapC = kVarB.c();
                if (bitmapC != null) {
                    return i(iHashCode, bitmapC, f7 * this.f31887c);
                }
            } else if (kVarB.a() == 6) {
                if (kVarB.f33735b != 6 || (fVar = kVarB.f33738e) == null) {
                    picture = null;
                } else {
                    picture = (Picture) fVar.c();
                    if (picture == null) {
                        kVarB.l();
                    }
                }
                if (picture != null) {
                    float f10 = f7 * this.f31887c;
                    float fB = this.f31886b.b();
                    float fA = this.f31886b.a();
                    int width = edVar.c() ? ((com.google.android.libraries.geo.mapcore.renderer.g) edVar).f5082a : picture.getWidth();
                    int height = (int) ((edVar.c() ? ((com.google.android.libraries.geo.mapcore.renderer.g) edVar).f5083b : picture.getHeight()) * f10);
                    int i11 = (int) (width * f10);
                    float f11 = 1.0f;
                    while (true) {
                        f8 = i11;
                        if (f8 <= fB) {
                            f9 = height;
                            if (f9 <= fA && f11 > 0.5d) {
                                break;
                            }
                        }
                        i11 /= 2;
                        height /= 2;
                        f11 += f11;
                    }
                    int i12 = 0;
                    if (f8 > fB - 2.0f || f9 > fA - 2.0f) {
                        i7 = height;
                        i8 = i11;
                        i9 = -1;
                        i10 = 0;
                    } else {
                        el elVarJ = this.f31886b.j(iHashCode, i11, height);
                        int i13 = elVarJ.f4981a;
                        if (elVarJ.f4982b) {
                            i8 = i11 + 2;
                            i7 = height + 2;
                            i9 = i13;
                            i10 = 1;
                        } else {
                            i7 = height;
                            i8 = i11;
                            i9 = i13;
                            i10 = 0;
                            i12 = 1;
                        }
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i8, i7, Bitmap.Config.ARGB_8888);
                    new Canvas(bitmapCreateBitmap).drawPicture(picture, new Rect(i10, i10, i11 + i10, height + i10));
                    return this.f31886b.f(bitmapCreateBitmap, iHashCode, i9, i12, i10, f11);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final eq f(dp dpVar, er erVar, ai aiVar, d dVar, g gVar) {
        Bitmap bitmapC;
        int i7;
        k[] kVarArr;
        eo eoVarE;
        ab abVar = aiVar != null ? aiVar.f32392t : null;
        String name = a.class.getName();
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        if (abVar != null) {
            if (abVar.c()) {
                emVar.h(d(abVar.f32333f));
                return new eq(emVar.g());
            }
            String str = abVar.f32329b;
            if (str != null || abVar.f32330c != null) {
                if (str != null && (eoVarE = e(str, gVar, abVar.f32331d, 1.0f / abVar.f32332e)) != null) {
                    return new eq(er.q(eoVarE));
                }
                if (abVar.f32330c != null) {
                    ab abVarG = g(erVar, abVar);
                    String str2 = dpVar.f11803c;
                    h hVar = this.f31888d;
                    er erVar2 = abVarG.f32330c;
                    int size = erVar2 == null ? 0 : erVar2.size();
                    int i8 = aiVar.q() ? ((o) aiVar.f32390r).f32756a : 0;
                    float fH = h(aiVar, dVar);
                    int i9 = aiVar.q() ? ((o) aiVar.f32390r).f32762g : 0;
                    k[] kVarArr2 = new k[size];
                    int i10 = 0;
                    while (i10 < size) {
                        ar.q(erVar2);
                        z zVar = (z) erVar2.get(i10);
                        if (aq.c(zVar.f())) {
                            i7 = i10;
                            kVarArr = kVarArr2;
                        } else {
                            i7 = i10;
                            kVarArr = kVarArr2;
                            kVarArr[i7] = hVar.a(er.q(zVar), abVarG.f32332e, str2, fH, i8, i9, name.concat("#getTextureGroupForLabelElement()"), gVar);
                        }
                        i10 = i7 + 1;
                        size = size;
                        kVarArr2 = kVarArr;
                    }
                    k[] kVarArr3 = kVarArr2;
                    int i11 = size;
                    ArrayList arrayList = new ArrayList(abVarG.f32330c.size());
                    for (int i12 = 0; i12 < i11; i12++) {
                        k kVar = kVarArr3[i12];
                        if (kVar == null) {
                            arrayList.add(null);
                        } else if (kVar.o() && (bitmapC = kVar.c()) != null) {
                            arrayList.add(bitmapC);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = arrayList.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        Bitmap bitmap = (Bitmap) arrayList.get(i13);
                        if (bitmap != null) {
                            arrayList2.add(j(bitmap, this.f31887c / abVarG.f32332e));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        return new eq(arrayList2);
                    }
                }
            }
        }
        return null;
    }
}
