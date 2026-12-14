package com.google.android.libraries.navigation.internal.ov;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f30210a = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30211b = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30212c = ViewConfiguration.getDoubleTapTimeout();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f30218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f30219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f30220k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public GestureDetector.OnDoubleTapListener f30221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f30222m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f30223n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f30224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MotionEvent f30226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public MotionEvent f30227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f30228s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f30229t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f30230u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f30231v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f30232w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f30233x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public VelocityTracker f30234y;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, d dVar, Handler handler) {
        int scaledTouchSlop;
        int touchSlop;
        int i7;
        this.f30219j = new c(this, handler);
        this.f30220k = dVar;
        this.f30221l = dVar;
        if (dVar == 0) {
            throw new NullPointerException("OnGestureListener must not be null");
        }
        this.f30233x = true;
        if (context == null) {
            touchSlop = ViewConfiguration.getTouchSlop();
            i7 = touchSlop + touchSlop;
            this.f30217h = ViewConfiguration.getMinimumFlingVelocity();
            this.f30218i = ViewConfiguration.getMaximumFlingVelocity();
            scaledTouchSlop = touchSlop;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop2 = viewConfiguration.getScaledTouchSlop();
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.f30217h = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f30218i = viewConfiguration.getScaledMaximumFlingVelocity();
            touchSlop = scaledTouchSlop2;
            i7 = scaledDoubleTapSlop;
        }
        this.f30213d = touchSlop;
        this.f30214e = touchSlop * touchSlop;
        this.f30215f = scaledTouchSlop * scaledTouchSlop;
        this.f30216g = i7 * i7;
    }

    public final void a(MotionEvent motionEvent) {
        this.f30219j.removeMessages(1);
        this.f30219j.removeMessages(2);
        this.f30219j.removeMessages(3);
        if (this.f30228s && this.f30221l != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getMetaState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags());
            GestureDetector.OnDoubleTapListener onDoubleTapListener = this.f30221l;
            ar.q(onDoubleTapListener);
            onDoubleTapListener.onDoubleTapEvent(motionEventObtain);
        }
        this.f30228s = false;
        this.f30224o = false;
        this.f30225p = false;
        if (this.f30223n) {
            this.f30223n = false;
        }
    }
}
