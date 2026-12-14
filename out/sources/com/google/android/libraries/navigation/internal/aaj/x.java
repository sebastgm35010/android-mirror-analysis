package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.libraries.navigation.internal.aaf.fq;
import com.google.android.libraries.navigation.internal.aaf.fz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements fq, ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final fz f7221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final s f7222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final w f7223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private List f7224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private List f7225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final List f7226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final List f7227g;

    public x(@NonNull fz fzVar, @NonNull s sVar) {
        w wVar = w.f7214a;
        this.f7221a = fzVar;
        this.f7222b = sVar;
        sVar.j(this);
        this.f7224d = new ArrayList();
        this.f7225e = new ArrayList();
        this.f7226f = new ArrayList();
        this.f7227g = new ArrayList();
        com.google.android.libraries.navigation.internal.aad.s.k(wVar, "polyUtils");
        this.f7223c = wVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaj.ab
    public final float a() {
        return this.f7221a.z();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fq
    public final void b(int i7) {
        this.f7222b.m();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fq
    public final void c() {
        this.f7222b.n(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaj.ab
    public final void d(Canvas canvas, aa aaVar) {
        if (this.f7221a.J()) {
            Path path = new Path();
            this.f7224d = new ArrayList();
            this.f7225e = new ArrayList();
            this.f7221a.E(this.f7226f);
            this.f7223c.a(this.f7226f, aaVar, this.f7224d, path);
            this.f7221a.D(this.f7227g);
            Iterator it = this.f7227g.iterator();
            while (it.hasNext()) {
                this.f7223c.a((List) it.next(), aaVar, this.f7225e, path);
            }
            int iA = this.f7221a.A();
            Paint paint = (Paint) w.f7215b.get();
            com.google.android.libraries.navigation.internal.aad.s.k(canvas, "canvas");
            com.google.android.libraries.navigation.internal.aad.s.k(paint, "paint");
            if (!path.isEmpty() && Color.alpha(iA) != 0) {
                path.setFillType(Path.FillType.EVEN_ODD);
                paint.reset();
                paint.setAntiAlias(true);
                paint.setColor(iA);
                paint.setStyle(Paint.Style.FILL);
                canvas.drawPath(path, paint);
            }
            fz fzVar = this.f7221a;
            int iB = fzVar.B();
            float fY = fzVar.y();
            int iC = fzVar.C();
            PatternItem[] patternItemArrK = fzVar.K();
            if (patternItemArrK == null) {
                this.f7223c.c(canvas, path, iB, fY, iC);
            } else {
                this.f7223c.b(canvas, path, patternItemArrK, iB, iC, fY);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaj.ab
    public final boolean e(float f7, float f8) {
        if (!this.f7221a.H()) {
            return false;
        }
        List list = this.f7224d;
        List list2 = this.f7225e;
        com.google.android.libraries.navigation.internal.aad.s.k(list, "outlinesCanvasXY");
        com.google.android.libraries.navigation.internal.aad.s.k(list2, "holesCanvasXY");
        com.google.android.libraries.navigation.internal.aah.c cVar = new com.google.android.libraries.navigation.internal.aah.c((int) f7, (int) f8);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((com.google.android.libraries.navigation.internal.aah.d) it.next()).j(cVar)) {
                Iterator it2 = list2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                    this.f7221a.F();
                    return true;
                } while (!((com.google.android.libraries.navigation.internal.aah.d) it2.next()).j(cVar));
            }
        }
        if (!this.f7223c.f(f7, f8, this.f7224d)) {
            return false;
        }
        this.f7221a.F();
        return true;
    }
}
