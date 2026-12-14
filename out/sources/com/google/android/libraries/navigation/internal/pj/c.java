package com.google.android.libraries.navigation.internal.pj;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pi.a f31919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pi.a f31920b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f31923e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f31921c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f31922d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f31924f = new a();

    public c(com.google.android.libraries.navigation.internal.pi.a aVar, com.google.android.libraries.navigation.internal.pi.a aVar2) {
        this.f31919a = aVar;
        this.f31920b = aVar2;
        int iCeil = (int) Math.ceil(aVar.b() / 350.0f);
        int iCeil2 = (int) Math.ceil(aVar.a() / 250.0f);
        this.f31923e = iCeil;
        for (int i7 = 0; i7 < iCeil * iCeil2; i7++) {
            this.f31921c.add(null);
            this.f31922d.add(null);
        }
    }

    private final void c(com.google.android.libraries.navigation.internal.pi.b bVar) {
        bg bgVar;
        bg bgVar2 = bVar.f31908e;
        float f7 = bgVar2.f3713b;
        float fMin = bgVar2.f3714c;
        float fMax = f7;
        float fMin2 = fMax;
        float fMax2 = fMin;
        for (int i7 = 1; i7 < 4; i7++) {
            if (i7 == 0) {
                bgVar = bVar.f31908e;
            } else if (i7 == 1) {
                bgVar = bVar.f31909f;
            } else if (i7 == 2) {
                bgVar = bVar.f31910g;
            } else {
                if (i7 != 3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                bgVar = bVar.f31911h;
            }
            float f8 = bgVar.f3713b;
            fMin2 = Math.min(f8, fMin2);
            float f9 = bgVar.f3714c;
            fMin = Math.min(f9, fMin);
            fMax = Math.max(f8, fMax);
            fMax2 = Math.max(f9, fMax2);
        }
        com.google.android.libraries.navigation.internal.pi.a aVar = this.f31919a;
        float f10 = aVar.f31899a;
        float f11 = aVar.f31900b;
        float f12 = fMin - f11;
        float f13 = fMax2 - f11;
        a aVar2 = this.f31924f;
        aVar2.f31914a = (int) Math.max(0.0d, Math.floor((fMin2 - f10) / 350.0f));
        aVar2.f31916c = (int) Math.min(this.f31923e, Math.ceil((fMax - f10) / 350.0f));
        aVar2.f31915b = (int) Math.max(0.0d, Math.floor(f12 / 250.0f));
        aVar2.f31917d = (int) Math.min(((double) this.f31921c.size()) / ((double) this.f31923e), Math.ceil(f13 / 250.0f));
    }

    public final boolean a(d dVar, f fVar, int i7) {
        if (!this.f31919a.f(dVar.f31926b.f31904a)) {
            return false;
        }
        c(dVar.f31926b);
        if (!b(dVar, fVar, i7)) {
            return false;
        }
        int i8 = this.f31924f.f31914a;
        while (true) {
            a aVar = this.f31924f;
            if (i8 >= aVar.f31916c) {
                return true;
            }
            for (int i9 = aVar.f31915b; i9 < this.f31924f.f31917d; i9++) {
                if (i7 - 1 != 1) {
                    b bVar = (b) this.f31921c.get((this.f31923e * i9) + i8);
                    if (bVar == null) {
                        bVar = new b();
                        this.f31921c.set((this.f31923e * i9) + i8, bVar);
                    }
                    bVar.a(dVar);
                } else {
                    b bVar2 = (b) this.f31922d.get((this.f31923e * i9) + i8);
                    if (bVar2 == null) {
                        bVar2 = new b();
                        this.f31922d.set((this.f31923e * i9) + i8, bVar2);
                    }
                    bVar2.a(dVar);
                }
            }
            i8++;
        }
    }

    public final boolean b(d dVar, f fVar, int i7) {
        b bVar;
        if (!this.f31919a.f(dVar.f31926b.f31904a)) {
            return false;
        }
        c(dVar.f31926b);
        int i8 = this.f31924f.f31914a;
        while (true) {
            a aVar = this.f31924f;
            if (i8 >= aVar.f31916c) {
                return true;
            }
            for (int i9 = aVar.f31915b; i9 < this.f31924f.f31917d; i9++) {
                b bVar2 = (b) this.f31921c.get((this.f31923e * i9) + i8);
                if (bVar2 != null && bVar2.b(dVar, fVar)) {
                    return false;
                }
                if (i7 == 2 && (bVar = (b) this.f31922d.get((this.f31923e * i9) + i8)) != null && bVar.b(dVar, fVar)) {
                    return false;
                }
            }
            i8++;
        }
    }
}
