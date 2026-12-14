package com.google.android.libraries.navigation.internal.cr;

import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.aco.il;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.jq;
import com.google.android.libraries.navigation.internal.yc.jr;
import com.google.android.libraries.navigation.internal.yc.ln;
import com.google.android.libraries.navigation.internal.yc.ng;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public class ci extends ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21778a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.ci");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f21779b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cj f21780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nw.h f21781d;

    public ci(cj cjVar, com.google.android.libraries.navigation.internal.nw.h hVar) {
        this.f21780c = cjVar;
        this.f21781d = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ar
    protected final /* bridge */ /* synthetic */ List c(ax axVar, boolean z6, boolean z7) {
        List listB = b(axVar.f21681m);
        ng ngVar = new ng();
        int i7 = 0;
        ngVar.b(ln.c(0, Integer.MAX_VALUE), new com.google.android.libraries.navigation.internal.ya.ao(z7 ? this.f21780c.d() : this.f21780c.f21791e, this.f21780c.d()));
        while (i7 < axVar.f21673e.size()) {
            int i8 = i7 + 1;
            bb bbVar = (bb) axVar.f21673e.get(i7);
            if (bbVar.f21700c) {
                int i9 = bbVar.f21699b;
                if (i9 == 0) {
                    this.f21780c.f(-12216321, -13342503);
                } else {
                    this.f21780c.e(i9);
                }
            } else {
                int i10 = bbVar.f21699b;
                int i11 = i10 != 0 ? i10 : -12216321;
                float[] fArr = new float[3];
                ColorUtils.colorToHSL(i11, fArr);
                fArr[1] = fArr[1] * 0.4f;
                fArr[2] = (fArr[2] + 1.0f) / 2.0f;
                this.f21780c.e(ColorUtils.setAlphaComponent(ColorUtils.HSLToColor(fArr), Color.alpha(i11)));
            }
            if (i7 == axVar.f21673e.size() - 1) {
                ngVar.c(ln.c((Integer) listB.get(((bb) axVar.f21673e.get(i7)).f21698a), (Integer) go.d(listB)), new com.google.android.libraries.navigation.internal.ya.ao(z7 ? this.f21780c.d() : this.f21780c.f21791e, this.f21780c.d()));
            } else {
                ngVar.c(ln.c((Integer) listB.get(((bb) axVar.f21673e.get(i7)).f21698a), (Integer) listB.get(((bb) axVar.f21673e.get(i8)).f21698a)), new com.google.android.libraries.navigation.internal.ya.ao(z7 ? this.f21780c.d() : this.f21780c.f21791e, this.f21780c.d()));
            }
            i7 = i8;
        }
        for (il ilVar : axVar.f21676h) {
            int i12 = ilVar.f14179d;
            ln lnVarC = ln.c(Integer.valueOf(i12), Integer.valueOf(i12 + ilVar.f14180e));
            cj cjVar = this.f21780c;
            ngVar.c(lnVarC, new com.google.android.libraries.navigation.internal.ya.ao(cjVar.f21790d, cjVar.d()));
        }
        Stream map = new jq((jr) ngVar.a()).stream().map(new Function() { // from class: com.google.android.libraries.navigation.internal.cr.ch
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                return new aq((com.google.android.libraries.navigation.internal.nu.an) ((com.google.android.libraries.navigation.internal.ya.ao) entry.getValue()).f39444a, (com.google.android.libraries.navigation.internal.nu.an) ((com.google.android.libraries.navigation.internal.ya.ao) entry.getValue()).f39445b, ((Integer) ((ln) entry.getKey()).e()).intValue());
            }
        });
        int i13 = er.f39868d;
        return (er) map.collect(com.google.android.libraries.navigation.internal.yc.bn.f39750a);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final void e(com.google.android.libraries.navigation.internal.nu.au auVar) {
        cj cjVar = this.f21780c;
        Iterator it = cjVar.f21788b.values().iterator();
        while (it.hasNext()) {
            auVar.k((com.google.android.libraries.navigation.internal.nu.an) it.next());
        }
        auVar.k(cjVar.f21789c);
        auVar.k(cjVar.f21790d);
        auVar.k(cjVar.f21791e);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final List f(ax axVar, boolean z6, int i7) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!z6) {
            g(axVar, arrayList, arrayList4, arrayList2);
            com.google.android.libraries.navigation.internal.nw.h hVar = this.f21781d;
            com.google.android.libraries.navigation.internal.nu.an anVar = this.f21780c.f21791e;
            int i8 = fd.f12009b;
            return er.q(hVar.k(arrayList, anVar, i8, i8, cz.f11752a));
        }
        if (axVar.f21673e.isEmpty()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21778a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 134)).p("polyline.getVertexBreaks() is empty");
            g(axVar, arrayList, arrayList4, arrayList2);
        } else {
            d(axVar, true, arrayList, arrayList4, arrayList2, arrayList3);
        }
        com.google.android.libraries.navigation.internal.nw.h hVar2 = this.f21781d;
        int[] iArrF = com.google.android.libraries.navigation.internal.za.i.f(arrayList4);
        float f7 = axVar.f21679k;
        int i9 = fd.f12009b;
        return hVar2.j(com.google.android.libraries.navigation.internal.nw.h.a(arrayList), iArrF, arrayList2, arrayList3, 0, 0, i9, i9, cz.f11752a, f7, 1, fc.f19260a);
    }

    protected final void g(ax axVar, List list, List list2, List list3) {
        int[] iArr;
        list3.add(this.f21780c.f21791e);
        list.addAll(axVar.f21681m);
        List list4 = axVar.f21673e;
        if (list4.isEmpty()) {
            iArr = f21779b;
        } else {
            int[] iArr2 = new int[list4.size() - 1];
            for (int i7 = 1; i7 < list4.size(); i7++) {
                iArr2[i7 - 1] = ((bb) list4.get(i7)).f21698a;
            }
            iArr = iArr2;
        }
        int length = iArr.length;
        list2.addAll(length == 0 ? Collections.emptyList() : new com.google.android.libraries.navigation.internal.za.h(iArr, 0, length));
    }
}
