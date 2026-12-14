package net.easyconn.carman.phone.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes7.dex */
public class MyViewPager extends ViewPager {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f56746f0;

    public MyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56746f0 = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setScroll(boolean z6) {
        this.f56746f0 = z6;
    }
}
