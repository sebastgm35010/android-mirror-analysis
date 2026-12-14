package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.UiThread;
import com.google.android.libraries.navigation.internal.aaf.ev;
import com.google.android.libraries.navigation.internal.aaf.ew;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements ev {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ew f7184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f7185b = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f7186c = new Point(-2, -2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Point f7187d = new Point(-1, -1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f7188e;

    public n(ew ewVar, s sVar) {
        this.f7184a = ewVar;
        this.f7188e = sVar;
    }

    public final float a() {
        return this.f7184a.c();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final Rect c() {
        Point point = this.f7186c;
        int i7 = point.x;
        int i8 = point.y;
        Point point2 = this.f7187d;
        return new Rect(i7, i8, point2.x, point2.y);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    @UiThread
    public final void d() {
        s sVar = this.f7188e;
        if (com.google.android.libraries.navigation.internal.aeo.d.d()) {
            sVar.f7203b.add(this);
            sVar.m();
        } else {
            sVar.f7203b.add(this);
            sVar.m();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void e() {
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f7184a.equals(((n) obj).f7184a);
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void g() {
        this.f7188e.l(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void h(int i7) {
        if (i7 == 3) {
            com.google.android.libraries.navigation.internal.aad.p.e("Marker.setFlat()");
            return;
        }
        if (i7 == 4) {
            com.google.android.libraries.navigation.internal.aad.p.e("Marker.setRotation()");
            return;
        }
        if (i7 == 5) {
            com.google.android.libraries.navigation.internal.aad.p.e("Marker.setDraggable()");
        } else {
            if (i7 != 6) {
                this.f7188e.m();
                return;
            }
            if (!this.f7184a.Z()) {
                this.f7188e.l(this);
            }
            this.f7188e.m();
        }
    }

    public final int hashCode() {
        return this.f7184a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void i() {
        s sVar = this.f7188e;
        sVar.f7203b.remove(this);
        if (sVar.f7206e == this.f7184a) {
            sVar.f7206e = null;
        }
        sVar.m();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void j(boolean z6) {
        ew ewVar = this.f7184a;
        if (ewVar.F()) {
            s sVar = this.f7188e;
            ew ewVar2 = sVar.f7206e;
            if (ewVar2 != null && ewVar != ewVar2) {
                sVar.k();
            }
            sVar.f7206e = this.f7184a;
            sVar.m();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final boolean k() {
        return this.f7188e.f7206e == this.f7184a;
    }
}
