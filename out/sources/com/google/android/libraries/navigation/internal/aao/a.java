package com.google.android.libraries.navigation.internal.aao;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aag.j;
import com.google.android.libraries.navigation.internal.aag.l;
import com.google.android.libraries.navigation.internal.aau.k;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.aag.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7959c = "a";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f7962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f7963e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7960a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7961b = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7964f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7965g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7966h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7967i = false;

    public a(@NonNull c cVar, double d7) {
        this.f7962d = cVar;
        this.f7963e = d7;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final void b() {
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final boolean c(@Nullable l lVar) {
        p.f(f7959c, 3);
        if (!this.f7966h && this.f7961b && Math.abs(lVar.a()) >= 1.0f && Math.abs(lVar.b()) >= 1.0f) {
            float fA = lVar.a() - lVar.b();
            double d7 = this.f7963e;
            c cVar = this.f7962d;
            j jVar = ((com.google.android.libraries.navigation.internal.aag.b) lVar).f7035a;
            cVar.p(new com.google.android.libraries.navigation.internal.aap.f((float) (((double) fA) / (d7 * 180.0d)), jVar.f7072e, jVar.f7073f));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final boolean d() {
        p.f(f7959c, 3);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final boolean e() {
        p.f(f7959c, 3);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.h
    public final void f() {
        String str = f7959c;
        p.f(str, 4);
        if (!this.f7966h || this.f7967i) {
            return;
        }
        p.f(str, 4);
        this.f7967i = true;
        this.f7962d.n();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(@Nullable MotionEvent motionEvent) {
        p.f(f7959c, 3);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(@Nullable MotionEvent motionEvent) {
        String str = f7959c;
        p.f(str, 3);
        if (motionEvent == null) {
            p.f(str, 6);
            return true;
        }
        if (!this.f7966h && motionEvent.getAction() == 1) {
            p.f(str, 3);
            this.f7962d.l((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(@Nullable MotionEvent motionEvent) {
        String str = f7959c;
        p.f(str, 4);
        this.f7966h = false;
        this.f7967i = false;
        this.f7962d.p(new com.google.android.libraries.navigation.internal.aap.e());
        if (motionEvent == null) {
            p.f(str, 6);
            return true;
        }
        boolean zV = this.f7962d.v((int) motionEvent.getX(), (int) motionEvent.getY());
        this.f7966h = zV;
        if (zV) {
            p.f(str, 4);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(@Nullable MotionEvent motionEvent, @Nullable MotionEvent motionEvent2, float f7, float f8) {
        String str = f7959c;
        p.f(str, 3);
        if (motionEvent == null || motionEvent2 == null) {
            p.f(str, 6);
            return true;
        }
        if (!this.f7966h && this.f7960a) {
            this.f7962d.p(new com.google.android.libraries.navigation.internal.aap.a(k.i(this.f7964f, -2.5f, 2.5f) * 0.8f, k.i(this.f7965g, -2.5f, 2.5f) * 0.5f));
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(@Nullable MotionEvent motionEvent) {
        String str = f7959c;
        p.f(str, 4);
        if (motionEvent == null) {
            p.f(str, 6);
        } else {
            if (this.f7966h) {
                return;
            }
            p.f(str, 3);
            this.f7962d.o((int) motionEvent.getX(), (int) motionEvent.getY());
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(@Nullable MotionEvent motionEvent, @Nullable MotionEvent motionEvent2, float f7, float f8) {
        String str = f7959c;
        p.f(str, 3);
        if (motionEvent == null || motionEvent2 == null) {
            p.f(str, 6);
            return true;
        }
        if (this.f7966h) {
            this.f7962d.m((int) motionEvent2.getX(), (int) motionEvent2.getY());
            return true;
        }
        if (this.f7960a) {
            c cVar = this.f7962d;
            int width = cVar.getWidth();
            int height = cVar.getHeight();
            if (width != 0 && height != 0) {
                this.f7964f = 0.02f * f7;
                this.f7965g = (-0.01f) * f8;
                this.f7962d.p(new com.google.android.libraries.navigation.internal.aap.d((f7 * ((float) k.s(width, height))) / width, (f8 * ((float) k.d(width, height, 90.0d))) / (-height)));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(@Nullable MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(@Nullable MotionEvent motionEvent) {
        String str = f7959c;
        p.f(str, 3);
        if (motionEvent == null) {
            p.f(str, 6);
            return true;
        }
        if (this.f7966h) {
            return true;
        }
        p.f(str, 3);
        this.f7962d.r((int) motionEvent.getX(), (int) motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(@Nullable MotionEvent motionEvent) {
        p.f(f7959c, 3);
        return true;
    }
}
