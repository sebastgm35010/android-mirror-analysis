package com.google.android.libraries.navigation.internal.bp;

import android.graphics.Rect;
import android.view.View;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.yc.ba;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lc;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.no.i f20660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.t.b f20661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f20662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.q.a f20663d;

    public b(com.google.android.libraries.navigation.internal.no.i iVar, com.google.android.libraries.navigation.internal.t.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.q.a aVar2) {
        this.f20660a = iVar;
        this.f20661b = bVar;
        this.f20662c = aVar;
        this.f20663d = aVar2;
    }

    protected void a(com.google.android.libraries.navigation.internal.oj.c cVar) {
        this.f20660a.g(cVar);
    }

    final void b(com.google.android.libraries.geo.mapcore.api.model.as asVar, boolean z6) {
        com.google.android.libraries.navigation.internal.mz.i.b();
        com.google.android.libraries.navigation.internal.rk.j jVar = ((bp) this.f20663d).f38327d;
        if (jVar != null) {
            com.google.android.libraries.navigation.internal.no.i iVar = jVar.f34086b;
            if (iVar != null) {
                iVar.b();
            }
            View view = jVar.f34094j;
            if (view != null && view.getVisibility() == 0 && view.getWidth() != 0 && view.getHeight() != 0) {
                com.google.android.libraries.navigation.internal.t.b bVar = this.f20661b;
                Rect rect = new Rect();
                bVar.f(null, rect);
                int iHeight = rect.height();
                Rect[] rectArr = {((bp) this.f20663d).e()};
                com.google.android.libraries.geo.mapcore.api.model.z zVarZ = com.google.android.libraries.geo.mapcore.api.model.z.z(this.f20661b.a());
                if (z6 && zVarZ != null) {
                    int i7 = 0;
                    while (i7 <= 0) {
                        Rect rect2 = rectArr[i7];
                        double dWidth = rect2.width();
                        double dHeight = rect2.height();
                        int i8 = asVar.f3662b;
                        int i9 = asVar.f3663c;
                        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
                        asVar.d(zVar);
                        com.google.android.libraries.geo.mapcore.api.model.z zVarC = zVarZ.C(zVar);
                        int i10 = i7;
                        zVarC.S(Math.toRadians(asVar.f3664d));
                        double d7 = zVarC.f3784b;
                        double d8 = iHeight;
                        double d9 = i9;
                        double d10 = d7 + (d9 / 2.0d);
                        int i11 = iHeight;
                        Rect[] rectArr2 = rectArr;
                        double dMax = Math.max(0.0d, (dHeight - d8) / d10);
                        if (d9 * dMax >= dHeight) {
                            dMax = dHeight / d9;
                        }
                        double d11 = i8;
                        double d12 = dWidth / d11;
                        double d13 = d10 - d9;
                        if (d11 * dMax > dWidth) {
                            dMax = d12;
                        }
                        rect2.top += (int) Math.round(Math.max(0.0d, (d13 * dMax) + d8));
                        i7 = i10 + 1;
                        iHeight = i11;
                        rectArr = rectArr2;
                    }
                }
                Rect rect3 = (Rect) new ba(new av(((double) asVar.f3662b) / ((double) asVar.f3663c)), lc.f40119a).d(ht.d(rectArr).iterator());
                if (c(new com.google.android.libraries.navigation.internal.bw.i(rect3.left, ((com.google.android.libraries.geo.mapcore.renderer.w) this.f20662c.a()).q() - rect3.right, rect3.top, ((com.google.android.libraries.geo.mapcore.renderer.w) this.f20662c.a()).p() - rect3.bottom), asVar)) {
                    return;
                }
                c(new com.google.android.libraries.navigation.internal.bw.i(0, 0, 0, 0), asVar);
            }
        }
    }

    final boolean c(com.google.android.libraries.navigation.internal.bw.i iVar, com.google.android.libraries.geo.mapcore.api.model.as asVar) {
        int i7;
        int i8;
        View viewA = this.f20660a.a();
        if (viewA.getWidth() <= iVar.f21397a + iVar.f21398b) {
            return false;
        }
        int height = viewA.getHeight();
        int i9 = iVar.f21399c;
        int i10 = iVar.f21400d;
        if (height <= i9 + i10 || (i7 = iVar.f21397a) < 0 || (i8 = iVar.f21398b) < 0 || i9 < 0 || i10 < 0) {
            return false;
        }
        a(new com.google.android.libraries.navigation.internal.oj.e(asVar, i7, i8, i9, i10));
        return true;
    }
}
