package com.google.android.libraries.navigation.internal.oj;

import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bg f29917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bg f29918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bg f29919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bg f29920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pi.a f29921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ak f29922h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bg[][] f29926l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f29923i = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bg f29915a = new bg(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bg f29916b = new bg(0.0f, 0.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f29924j = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final bg f29925k = new bg(0.0f, 0.0f);

    public ac(com.google.android.libraries.navigation.internal.pi.a aVar, ak akVar) {
        this.f29921g = aVar;
        this.f29922h = akVar;
        ar.a(akVar.e() > 0);
        float f7 = aVar.f31899a;
        float f8 = aVar.f31900b;
        bg bgVar = new bg(f7, f8);
        this.f29917c = bgVar;
        float f9 = aVar.f31902d;
        bg bgVar2 = new bg(f7, f9);
        this.f29918d = bgVar2;
        float f10 = aVar.f31901c;
        bg bgVar3 = new bg(f10, f8);
        this.f29919e = bgVar3;
        bg bgVar4 = new bg(f10, f9);
        this.f29920f = bgVar4;
        this.f29926l = new bg[][]{new bg[]{bgVar, bgVar2}, new bg[]{bgVar2, bgVar4}, new bg[]{bgVar4, bgVar3}, new bg[]{bgVar3, bgVar}};
    }

    public final boolean a(bg bgVar, bg bgVar2, bg bgVar3) {
        float f7 = bgVar.f3713b;
        float f8 = bgVar2.f3713b;
        float fMin = Math.min(f7, f8);
        float f9 = bgVar.f3714c;
        float f10 = bgVar2.f3714c;
        this.f29924j.e(fMin, Math.min(f9, f10), Math.max(f7, f8), Math.max(f9, f10));
        return this.f29921g.g(this.f29924j) && b(bgVar, bgVar2, false, bgVar3);
    }

    public final boolean b(bg bgVar, bg bgVar2, boolean z6, bg bgVar3) {
        float f7 = Float.MAX_VALUE;
        int i7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            bg[] bgVarArr = this.f29926l[i8];
            if (bg.h(bgVar, bgVar2, bgVarArr[0], bgVarArr[1], this.f29925k)) {
                if (z6) {
                    bgVar3.q(this.f29925k);
                    return true;
                }
                bg bgVar4 = this.f29925k;
                float fE = bg.e(bgVar4, bgVar2);
                if (i7 == 0 || fE < f7) {
                    bgVar3.q(bgVar4);
                    f7 = fE;
                }
                i7++;
                if (i7 == 2) {
                    break;
                }
            }
        }
        return i7 > 0;
    }

    public final int c(com.google.android.libraries.navigation.internal.qo.c cVar, int i7, bg bgVar, bg bgVar2) {
        if (i7 == this.f29922h.e() - 1) {
            bgVar2.q(bgVar);
            return i7;
        }
        bg bgVar3 = this.f29916b;
        int i8 = 0;
        while (i8 < 10) {
            int i9 = i7 + 1;
            if (!d(cVar, i9, bgVar3)) {
                return -1;
            }
            if (!this.f29921g.f(bgVar3)) {
                if (a(bgVar, bgVar3, bgVar2)) {
                    return i7;
                }
                return -1;
            }
            if (i9 == this.f29922h.e() - 1) {
                bgVar2.q(bgVar3);
                return i9;
            }
            bgVar.q(bgVar3);
            i8++;
            i7 = i9;
        }
        return -1;
    }

    public final boolean d(com.google.android.libraries.navigation.internal.qo.c cVar, int i7, bg bgVar) {
        this.f29922h.t(i7, this.f29923i);
        bg bgVarF = cVar.f(this.f29923i);
        if (bgVarF == null) {
            return false;
        }
        bgVar.p(bgVarF.f3713b, bgVarF.f3714c);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f29921g.equals(acVar.f29921g) && this.f29922h == acVar.f29922h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29921g, this.f29922h});
    }
}
