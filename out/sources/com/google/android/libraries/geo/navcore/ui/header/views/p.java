package com.google.android.libraries.geo.navcore.ui.header.views;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes4.dex */
final class p extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SwipeableHeaderView f5515a;

    public p(SwipeableHeaderView swipeableHeaderView) {
        this.f5515a = swipeableHeaderView;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f A[PHI: r3
  0x001f: PHI (r3v7 com.google.android.libraries.geo.navcore.ui.header.views.SwipeableHeaderView) = 
  (r3v5 com.google.android.libraries.geo.navcore.ui.header.views.SwipeableHeaderView)
  (r3v8 com.google.android.libraries.geo.navcore.ui.header.views.SwipeableHeaderView)
 binds: [B:11:0x0025, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        SwipeableHeaderView swipeableHeaderView;
        if (Math.abs(f7) <= Math.abs(f8)) {
            return false;
        }
        int i7 = 3;
        if (this.f5515a.i()) {
            swipeableHeaderView = this.f5515a;
            if (f7 > 0.0f) {
                i7 = 2;
            }
        } else {
            swipeableHeaderView = this.f5515a;
            if (f7 < 0.0f) {
                i7 = 2;
            }
        }
        swipeableHeaderView.f5447u = i7;
        return false;
    }
}
