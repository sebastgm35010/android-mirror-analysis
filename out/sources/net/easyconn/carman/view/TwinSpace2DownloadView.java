package net.easyconn.carman.view;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes8.dex */
public class TwinSpace2DownloadView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f58116b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f58117f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f58118g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f58119h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ViewPager f58120i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private PagerAdapter f58121j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private List f58122k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final DarkIndicatorView f58123l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private b f58124m0;

    public class GuidePageChangeListener implements ViewPager.OnPageChangeListener {
        public GuidePageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i7) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i7, float f7, int i8) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i7) {
            L.d("TwinSpaceDownloadView", "onPageSelected:" + i7);
            TwinSpace2DownloadView.this.f58123l0.createIndicators(TwinSpace2DownloadView.this.f58122k0.size(), i7 % TwinSpace2DownloadView.this.f58122k0.size());
        }
    }

    class a extends PagerAdapter {
        a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return TwinSpace2DownloadView.this.f58122k0.size() * 10000;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i7) {
            View view = (View) TwinSpace2DownloadView.this.f58122k0.get(i7 % TwinSpace2DownloadView.this.f58122k0.size());
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    private static class b extends WeakReferenceHandler {
        public b(TwinSpace2DownloadView twinSpace2DownloadView) {
            super(twinSpace2DownloadView, Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            TwinSpace2DownloadView twinSpace2DownloadView = (TwinSpace2DownloadView) this.mWeakReferenceInstance.get();
            if (twinSpace2DownloadView != null) {
                twinSpace2DownloadView.r();
            }
        }
    }

    public TwinSpace2DownloadView(Context context) {
        this(context, null);
    }

    private String getInstructionsForUseUrl() {
        return String.format("%s?theme=%s&dpi=%s", m2.e.h().i(), 1, Integer.valueOf(getResources().getDisplayMetrics().densityDpi));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        ViewPager viewPager = this.f58120i0;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
        b bVar = this.f58124m0;
        if (bVar != null) {
            bVar.sendEmptyMessageDelayed(0, 5000L);
        }
    }

    public int getLayoutId() {
        return R.layout.view_twin_space_download_land_2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        L.d("TwinSpaceDownloadView", "onAttachedToWindow");
    }

    public void onDestroy() {
        L.d("TwinSpaceDownloadView", "onDestroy()");
        b bVar = this.f58124m0;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            this.f58124m0 = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onThemeChanged() {
        this.f58116b.setBackground(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_img_horizontalbg));
        OutlineProvider.clipRoundRect((View) this.f58120i0, net.easyconn.carman.theme.dark.R.dimen.r_2);
        this.f58117f0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f58118g0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f58119h0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
    }

    public TwinSpace2DownloadView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwinSpace2DownloadView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public TwinSpace2DownloadView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f58122k0 = new ArrayList();
        View.inflate(context, getLayoutId(), this);
        this.f58116b = (ViewGroup) findViewById(R.id.cl_root);
        this.f58120i0 = (ViewPager) findViewById(R.id.view_pager);
        DarkIndicatorView darkIndicatorView = (DarkIndicatorView) findViewById(R.id.indicator_view);
        this.f58123l0 = darkIndicatorView;
        this.f58117f0 = (TextView) findViewById(R.id.tv_introduce_step1);
        this.f58118g0 = (TextView) findViewById(R.id.tv_introduce_step2);
        this.f58119h0 = (TextView) findViewById(R.id.tv_introduce_step3);
        this.f58120i0.addOnPageChangeListener(new GuidePageChangeListener());
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        View viewInflate = layoutInflaterFrom.inflate(R.layout.item_vm_download_introduce1, (ViewGroup) null);
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.item_vm_download_introduce2, (ViewGroup) null);
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.item_vm_download_introduce3, (ViewGroup) null);
        View viewInflate4 = layoutInflaterFrom.inflate(R.layout.item_vm_download_introduce4, (ViewGroup) null);
        this.f58122k0.add(viewInflate);
        this.f58122k0.add(viewInflate2);
        this.f58122k0.add(viewInflate3);
        this.f58122k0.add(viewInflate4);
        a aVar = new a();
        this.f58121j0 = aVar;
        this.f58120i0.setAdapter(aVar);
        if (this.f58124m0 == null) {
            b bVar = new b(this);
            this.f58124m0 = bVar;
            bVar.sendEmptyMessageDelayed(0, 5000L);
        }
        this.f58120i0.setCurrentItem(this.f58122k0.size() * 1000);
        darkIndicatorView.createIndicators(this.f58122k0.size(), 0);
        onThemeChanged();
    }
}
