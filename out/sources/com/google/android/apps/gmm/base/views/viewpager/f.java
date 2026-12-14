package com.google.android.apps.gmm.base.views.viewpager;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2415e;

    public f(ArrowViewPager arrowViewPager, View view) {
        this.f2411a = view;
        this.f2415e = ViewConfiguration.get(arrowViewPager.getContext()).getScaledPagingTouchSlop();
    }

    private final boolean b(float f7, float f8, float f9, float f10) {
        int i7 = this.f2415e;
        float fAbs = Math.abs(f7 - f9);
        float f11 = i7;
        return fAbs < f11 && Math.abs(f8 - f10) < f11;
    }

    public final boolean a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f2411a.getVisibility() == 0 && motionEvent.getX() >= this.f2411a.getLeft() && motionEvent.getX() <= this.f2411a.getRight() && motionEvent.getY() >= this.f2411a.getTop() && motionEvent.getY() <= this.f2411a.getBottom()) {
            this.f2412b = true;
            this.f2411a.setPressed(true);
            this.f2413c = motionEvent.getX();
            this.f2414d = motionEvent.getY();
            return false;
        }
        if (motionEvent.getAction() == 2 && this.f2412b) {
            if (!b(this.f2413c, this.f2414d, motionEvent.getX(), motionEvent.getY())) {
                this.f2412b = false;
                this.f2411a.setPressed(false);
            }
            return false;
        }
        if (motionEvent.getAction() == 1 && this.f2412b) {
            this.f2412b = false;
            this.f2411a.setPressed(false);
            return b(this.f2413c, this.f2414d, motionEvent.getX(), motionEvent.getY());
        }
        this.f2412b = false;
        this.f2411a.setPressed(false);
        return false;
    }
}
