package net.easyconn.carman.system.layer;

import androidx.viewpager.widget.ViewPager;
import net.easyconn.carman.common.base.mirror.b;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.DarkIndicatorView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ToConsumerLayer extends b {

    public class GuidePageChangeListener implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i7) {
            L.d("ToConsumerLayer", "onPageScrollStateChanged:" + i7);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i7, float f7, int i8) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i7) {
            L.d("ToConsumerLayer", "onPageSelected:" + i7);
            ToConsumerLayer.y(null, i7 % ToConsumerLayer.w(null));
            ToConsumerLayer.z(null).createIndicators(ToConsumerLayer.w(null), i7 % ToConsumerLayer.w(null));
        }
    }

    static /* synthetic */ int w(ToConsumerLayer toConsumerLayer) {
        throw null;
    }

    static /* synthetic */ void y(ToConsumerLayer toConsumerLayer, int i7) {
        throw null;
    }

    static /* synthetic */ DarkIndicatorView z(ToConsumerLayer toConsumerLayer) {
        throw null;
    }
}
