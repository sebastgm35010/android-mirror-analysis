package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes8.dex */
public class ThroughViewPager extends ViewPager {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Context f58113f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f58114g0;

    public ThroughViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58114g0 = true;
        this.f58113f0 = context;
        a();
    }

    private void a() {
        setOffscreenPageLimit(5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f58114g0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i7, int i8) {
        if (this.f58114g0) {
            super.scrollTo(i7, i8);
        }
    }

    public void setScanScroll(boolean z6) {
        this.f58114g0 = z6;
    }
}
