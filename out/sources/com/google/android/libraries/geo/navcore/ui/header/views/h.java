package com.google.android.libraries.geo.navcore.ui.header.views;

import android.content.res.Resources;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.aco.dp;
import com.google.android.libraries.navigation.internal.bs.ao;
import com.google.android.libraries.navigation.internal.hm.w;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(MultiIconView multiIconView, List list, com.google.android.libraries.navigation.internal.tt.d dVar, com.google.android.libraries.navigation.internal.tt.c cVar, int i7) {
        int i8;
        int i9;
        int i10;
        e[] eVarArr;
        e eVar;
        List listA;
        int i11;
        int i12;
        List listO = list;
        if (listO == null) {
            int i13 = er.f39868d;
            multiIconView.setIcons(lr.f40142a);
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z6 = true;
        int i14 = 0;
        if (i7 > 0 && list.size() > i7) {
            if (list.size() <= i7) {
                listO = er.o(list);
            } else {
                int size = list.size() - i7;
                int size2 = -1;
                int i15 = -1;
                for (int i16 = 0; i16 < list.size(); i16++) {
                    if (size2 < 0 && ((ao) listO.get(i16)).f20922b == dp.f13678a) {
                        size2 = i16;
                    }
                    if (i15 < 0 && ((ao) listO.get((list.size() - i16) - 1)).f20922b == dp.f13678a) {
                        i15 = i16;
                    }
                }
                if (size2 < 0 || i15 < 0) {
                    size2 = list.size() / 2;
                    i15 = size2;
                }
                ArrayList arrayList2 = new ArrayList(listO);
                int i17 = size + 2;
                int iMax = Math.max(size2, i15);
                if (iMax >= i17) {
                    int i18 = size + 1;
                    listA = iMax == i15 ? f.a(arrayList2, 0, i18) : f.a(arrayList2, i18, 0);
                } else if (size2 + i15 >= size + 4) {
                    if (Math.min(size2, i15) == i15) {
                        i11 = i15 - 1;
                        i12 = (size - i11) + 2;
                    } else {
                        int i19 = size2 - 1;
                        i11 = (size - i19) + 2;
                        i12 = i19;
                    }
                    listA = f.a(arrayList2, i12, i11);
                } else {
                    listA = f.a(arrayList2, 0, size + 1);
                }
                listO = er.o(listA);
            }
        }
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(f.b((ao) it.next())[0]);
        }
        er erVarO = er.o(arrayList);
        Resources resources = multiIconView.getResources();
        ArrayList arrayList3 = new ArrayList();
        int i20 = 0;
        while (i20 < erVarO.size()) {
            if (i20 > 0) {
                Picture pictureA = dVar.f36884a.a(resources, com.google.android.libraries.navigation.internal.ef.g.f23822c);
                com.google.android.libraries.navigation.internal.hm.o oVar = dVar.f36885b;
                w wVarF = x.f();
                wVarF.b(z6);
                com.google.android.libraries.navigation.internal.hm.d dVar2 = (com.google.android.libraries.navigation.internal.hm.d) wVarF;
                dVar2.f25972a = Integer.valueOf(dVar.f36886c);
                dVar2.f25973b = Integer.valueOf(dVar.f36887d);
                Drawable drawableB = oVar.b(resources, pictureA, wVarF.c());
                arrayList3.add(new g(drawableB, Math.round(drawableB.getIntrinsicWidth() / 2.0f), Math.round((i20 - 0.5f) * cVar.f36882d), 0, false, cVar.f36881c));
            }
            e[] eVarArr2 = (e[]) erVarO.get(i20);
            int length = eVarArr2.length;
            int i21 = i14;
            while (i21 < length) {
                e eVar2 = eVarArr2[i21];
                int i22 = eVar2.f5477c ? cVar.f36879a : cVar.f36880b;
                int i23 = cVar.f36882d;
                int i24 = cVar.f36883e;
                com.google.android.libraries.navigation.internal.tt.b bVar = eVar2.f5475a;
                com.google.android.libraries.navigation.internal.tt.a aVar = (com.google.android.libraries.navigation.internal.tt.a) dVar.f36889f.get(bVar);
                if (aVar == null) {
                    Picture pictureA2 = dVar.f36884a.a(resources, bVar.f36877m);
                    float width = pictureA2.getWidth();
                    float f7 = dVar.f36888e;
                    float height = pictureA2.getHeight();
                    float f8 = dVar.f36888e;
                    int i25 = i21;
                    float f9 = width * f7;
                    float f10 = bVar.f36878n * f9;
                    int iCeil = (int) Math.ceil(f10);
                    float f11 = iCeil - f10;
                    int i26 = length;
                    int iCeil2 = (int) Math.ceil(f9 + f11);
                    float f12 = height * f8;
                    int iCeil3 = (int) Math.ceil(f12);
                    i8 = i24;
                    eVar = eVar2;
                    i9 = i25;
                    i10 = i26;
                    eVarArr = eVarArr2;
                    com.google.android.libraries.navigation.internal.tt.a aVar2 = new com.google.android.libraries.navigation.internal.tt.a(dVar, resources, pictureA2, iCeil2, iCeil3, com.google.android.libraries.navigation.internal.p.d.e(f11, iCeil3 - f12, f9, f12), iCeil);
                    dVar.f36889f.put(bVar, aVar2);
                    aVar = aVar2;
                } else {
                    i8 = i24;
                    i9 = i21;
                    i10 = length;
                    eVarArr = eVarArr2;
                    eVar = eVar2;
                }
                arrayList3.add(new g(aVar.b(), aVar.a(), i20 * i23, -i8, eVar.f5476b, i22));
                i21 = i9 + 1;
                resources = resources;
                cVar = cVar;
                erVarO = erVarO;
                length = i10;
                eVarArr2 = eVarArr;
                i20 = i20;
            }
            i20++;
            z6 = true;
            i14 = 0;
        }
        multiIconView.setIcons(er.o(arrayList3));
    }
}
