package net.easyconn.carman.view.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import g5.f;
import net.easyconn.carman.thirdapp.ui.fragment.ThirdAppNewFragment;
import net.easyconn.carman.view.HomeViewPager;

/* JADX INFO: loaded from: classes8.dex */
public class HomeRootStatus extends RelativeLayout {
    private HomeViewPager hvp_main;

    public HomeRootStatus(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        HomeViewPager homeViewPager;
        if (motionEvent.getAction() == 0 && (homeViewPager = this.hvp_main) != null && homeViewPager.getPrimaryItem() != null && (this.hvp_main.getPrimaryItem() instanceof ThirdAppNewFragment) && f.D().C().b()) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setHvp_main(HomeViewPager homeViewPager) {
        this.hvp_main = homeViewPager;
    }

    public HomeRootStatus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HomeRootStatus(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
