package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.ew;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends GestureDetector.SimpleOnGestureListener implements com.google.android.libraries.navigation.internal.aag.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f7199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f7200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f7201c;

    public p(l lVar, s sVar, o oVar) {
        this.f7199a = lVar;
        this.f7200b = sVar;
        this.f7201c = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final void b() {
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final boolean c(com.google.android.libraries.navigation.internal.aag.l lVar) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final boolean d() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final boolean e() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final void f() {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        s sVar = this.f7200b;
        if (sVar.q(motionEvent.getX(), motionEvent.getY())) {
            ew ewVar = sVar.f7206e;
            ewVar.f6631b.h(ewVar);
            return;
        }
        l lVar = this.f7199a;
        aa aaVar = lVar.f7167d;
        if (aaVar == null || lVar.f7169f == null) {
            return;
        }
        try {
            lVar.f7169f.a(aaVar.b(new Point((int) motionEvent.getX(), (int) motionEvent.getY())));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        s sVar = this.f7200b;
        if (sVar.q(motionEvent.getX(), motionEvent.getY())) {
            ew ewVar = sVar.f7206e;
            ewVar.f6631b.f(ewVar);
            return true;
        }
        sVar.k();
        o oVar = this.f7201c;
        if (oVar.f7190b && oVar.f7192d != null && oVar.f7195g != null) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            Point point = oVar.f7196h;
            if (point != null && Math.pow(x6 - point.x, 2.0d) + Math.pow(y6 - oVar.f7196h.y, 2.0d) < Math.pow(oVar.f7197i + 10.0f, 2.0d) && oVar.f7195g.i()) {
                return true;
            }
        }
        s sVar2 = this.f7200b;
        float x7 = motionEvent.getX();
        float y7 = motionEvent.getY();
        ew ewVarA = sVar2.f7205d.a(sVar2.f7203b, x7, y7);
        if (ewVarA != null && ewVarA.F()) {
            Rect rectP = ewVarA.P();
            Rect rect = new Rect(rectP.left - 10, rectP.top - 10, rectP.right + 10, rectP.bottom + 10);
            if (x7 >= rect.left && x7 <= rect.right && y7 >= rect.top && y7 <= rect.bottom) {
                ewVarA.f6631b.p(ewVarA);
                return true;
            }
        }
        if (sVar2.o(x7, y7)) {
            return true;
        }
        return this.f7199a.X(motionEvent);
    }
}
