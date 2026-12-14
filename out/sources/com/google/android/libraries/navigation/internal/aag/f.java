package com.google.android.libraries.navigation.internal.aag;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7042a = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7043b = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7044c = ViewConfiguration.getDoubleTapTimeout();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f7050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GestureDetector.OnGestureListener f7051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public GestureDetector.OnDoubleTapListener f7052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MotionEvent f7057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MotionEvent f7058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f7060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f7061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f7062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f7063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public VelocityTracker f7065x;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        int scaledTouchSlop;
        int touchSlop;
        int i7;
        this.f7050i = new e(this, handler);
        this.f7051j = onGestureListener;
        this.f7052k = onGestureListener;
        if (onGestureListener == 0) {
            throw new NullPointerException("OnGestureListener must not be null");
        }
        this.f7064w = true;
        if (context == null) {
            touchSlop = ViewConfiguration.getTouchSlop();
            i7 = touchSlop + touchSlop;
            this.f7048g = ViewConfiguration.getMinimumFlingVelocity();
            this.f7049h = ViewConfiguration.getMaximumFlingVelocity();
            scaledTouchSlop = touchSlop;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop2 = viewConfiguration.getScaledTouchSlop();
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.f7048g = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f7049h = viewConfiguration.getScaledMaximumFlingVelocity();
            touchSlop = scaledTouchSlop2;
            i7 = scaledDoubleTapSlop;
        }
        this.f7045d = touchSlop * touchSlop;
        this.f7046e = scaledTouchSlop * scaledTouchSlop;
        this.f7047f = i7 * i7;
    }
}
