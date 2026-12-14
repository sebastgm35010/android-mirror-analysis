package com.google.android.libraries.navigation.internal.cr;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fh;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cj implements bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.za.e f21782a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21783f = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.cj");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f21784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f21785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f21786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final fy f21787j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f21788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21791e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.au f21792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @ColorInt
    private int f21793l;

    static {
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "the total number of elements must fit in an int");
        int[] iArr = new int[7];
        iArr[0] = 0;
        System.arraycopy(new int[]{4, 8, 11, 12, 13, 16}, 0, iArr, 1, 6);
        f21782a = new com.google.android.libraries.navigation.internal.za.e(iArr);
        f21784g = new int[]{3, 5, 7, 8, 8, 6, 8};
        f21785h = new int[]{0, 0, 0, 0, 0, 8, 10};
        f21786i = new int[]{4, 7, 11, 12, 12, 20, 22};
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        fh fhVar = (fh) fi.f12037a.q();
        if (!fhVar.f15117b.G()) {
            fhVar.x();
        }
        fi fiVar = (fi) fhVar.f15117b;
        fiVar.f12039b |= 8;
        fiVar.f12045h = true;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        fi fiVar2 = (fi) fhVar.v();
        fiVar2.getClass();
        dbVar2.f11770f = fiVar2;
        dbVar2.f11766b |= 8;
        fvVar.c(daVar);
        f21787j = (fy) fvVar.v();
    }

    public cj(com.google.android.libraries.navigation.internal.nu.au auVar) {
        HashMap map = new HashMap();
        this.f21793l = 0;
        this.f21792k = auVar;
        this.f21788b = map;
        com.google.android.libraries.navigation.internal.nu.s sVarA = auVar.a(f21787j);
        this.f21789c = sVarA;
        map.put(0, sVarA);
        int i7 = er.f39868d;
        this.f21790d = auVar.a(com.google.android.libraries.navigation.internal.bu.f.c(1224412166, -1, -1033214, lr.f40142a, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE_OVERLAY, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABAAAAAWCAYAAADJqhx8AAAAAXNSR0IArs4c6QAAAOJJREFUOBGdkz0OgkAQRr8lVrQ2ngFtiaewtNba+2ir1J5E7UzwCMaC2g7WHRLNOAvLLDQsO3xv3vBjMPJ4rpBWLxzMmHy5RNY0OFuLLIkFlDm2dY0bhSmrNvgqw2LDm6oAXJmHaT04glSWgF6DPmUVIKQsAd4IQ8oS8BtBq9wJiFFmgHeSYGdaZYu9K6SsGFwag4cLr+cXd64tjjFh9+kV0xlyClOXSbDVf7FVXlxR8G0VgCvzMK291yhvkMqyHjLoVFYBQsoS4I8gnrIMyGs+gkq5ExCjLAG45zjRf+AVlBsf0d9mMDTLt3oAAAAASUVORK5CYII=", f21784g, f21785h, f21786i, f21782a.f()));
        this.f21791e = auVar.a(com.google.android.libraries.navigation.internal.bu.f.a(-8354165, -4341306, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE_DEACTIVATED));
    }

    @ColorInt
    public static int c(@ColorInt int i7) {
        return Color.argb(Color.alpha(i7), (int) (Color.red(i7) * 0.77f), (int) (Color.green(i7) * 0.77f), (int) (Color.blue(i7) * 0.77f));
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final void a(com.google.android.libraries.navigation.internal.nu.au auVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final cc b(ak akVar) {
        return new ci(this, akVar.f21639b);
    }

    public final com.google.android.libraries.navigation.internal.nu.an d() {
        Integer numValueOf = Integer.valueOf(this.f21793l);
        if (!this.f21788b.containsKey(numValueOf)) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21783f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 136)).p("Attempting to retrieve a cached style for a color that is not contained by the TransitPolylineStyles.");
        }
        com.google.android.libraries.navigation.internal.nu.an anVar = (com.google.android.libraries.navigation.internal.nu.an) this.f21788b.get(numValueOf);
        if (anVar != null) {
            return anVar;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f21783f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 135)).p("getCachedStyle attempted to return a null style.");
        return this.f21789c;
    }

    public final void e(@ColorInt int i7) {
        f(i7, c(i7));
    }

    public final void f(@ColorInt int i7, @ColorInt int i8) {
        this.f21793l = i7;
        Map map = this.f21788b;
        Integer numValueOf = Integer.valueOf(i7);
        if (map.containsKey(numValueOf)) {
            return;
        }
        this.f21788b.put(numValueOf, this.f21792k.a(com.google.android.libraries.navigation.internal.bu.f.a(i8, i7, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE)));
    }
}
