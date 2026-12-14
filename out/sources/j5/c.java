package j5;

import android.app.Activity;
import android.view.View;
import androidx.viewpager2.widget.MyViewPager2;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.view.PagerIndicatorView;
import net.easyconn.carman.thirdapp.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected MyViewPager2 f48553b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected PagerIndicatorView f48554f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected int f48555g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected int f48556h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected int f48557i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    protected int f48558j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected int f48559k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected int f48560l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected int f48561m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final ViewPager2.OnPageChangeCallback f48562n0 = new a();

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i7) {
            PagerIndicatorView pagerIndicatorView = c.this.f48554f0;
            if (pagerIndicatorView != null) {
                pagerIndicatorView.onPageSelected(i7);
            }
            L.d(c.this.TAG(), "select position = " + i7);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public abstract String TAG();

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f48553b = (MyViewPager2) view.findViewById(R.id.view_pager2);
        this.f48554f0 = (PagerIndicatorView) view.findViewById(R.id.indicator_view);
        this.f48555g0 = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.r_2);
        this.f48556h0 = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.mirror_app_manager_item_icon_size);
        this.f48553b.setMinTouchSlop(DimenUtil.dp2PixelSize(getContext(), 5.0f));
        this.f48553b.registerOnPageChangeCallback(this.f48562n0);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        MyViewPager2 myViewPager2 = this.f48553b;
        if (myViewPager2 != null) {
            myViewPager2.unregisterOnPageChangeCallback(this.f48562n0);
        }
    }

    protected List w(List list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i7 = this.f48558j0 * this.f48557i0;
        int i8 = size / i7;
        this.f48561m0 = i8;
        if (size % i7 != 0) {
            this.f48561m0 = i8 + 1;
        }
        arrayList.clear();
        int i9 = 0;
        for (int i10 = 0; i10 < this.f48561m0; i10++) {
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < i7; i11++) {
                if (i9 < size) {
                    arrayList2.add(list.get(i9));
                    i9++;
                }
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    protected void y(int i7, int i8) {
        int mirrorWidth = i7 == -1 ? OrientationManager.get().getMirrorWidth() : i7;
        if (i7 == -1) {
            i8 = OrientationManager.get().getMirrorHeight();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.L_t);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.manager_app_indicator_height);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.manager_app_indicator_margin_bottom);
        int dimensionPixelSize4 = 0;
        if (OrientationManager.get().isPort(getContext())) {
            dimensionPixelSize = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.L_y);
            if (!(getContext() instanceof Activity)) {
                dimensionPixelSize4 = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.h_status);
            }
        }
        int i9 = (((i8 - dimensionPixelSize) - dimensionPixelSize2) - dimensionPixelSize3) - dimensionPixelSize4;
        int paddingLeft = (mirrorWidth - this.f48553b.getPaddingLeft()) - this.f48553b.getPaddingRight();
        int paddingTop = (i9 - this.f48553b.getPaddingTop()) - this.f48553b.getPaddingBottom();
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.mirror_app_manager_item_size);
        L.d("MirrorManagerAppBaseLayer", String.format("onGlobalLayout() validWidth:%s validHeight:%s itemSize:%s", Integer.valueOf(paddingLeft), Integer.valueOf(paddingTop), Integer.valueOf(dimensionPixelSize5)));
        int i10 = paddingLeft / dimensionPixelSize5;
        this.f48557i0 = i10;
        int i11 = paddingLeft - (dimensionPixelSize5 * i10);
        if (i10 > 1 && i11 / (i10 + 1) <= 20) {
            this.f48557i0 = i10 - 1;
        }
        if (this.f48557i0 <= 1) {
            this.f48557i0 = 2;
        }
        if (this.f48557i0 > 6) {
            this.f48557i0 = 6;
        }
        float f7 = paddingLeft;
        int i12 = this.f48557i0;
        this.f48559k0 = (int) ((f7 - (i12 * dimensionPixelSize5)) / (i12 + 1));
        int i13 = paddingTop / dimensionPixelSize5;
        this.f48558j0 = i13;
        int i14 = paddingTop - (dimensionPixelSize5 * i13);
        if (i13 > 1 && i14 / (i13 + 1) <= 10) {
            this.f48558j0 = i13 - 1;
        }
        if (this.f48558j0 <= 1) {
            this.f48558j0 = 2;
        }
        int i15 = this.f48558j0;
        this.f48560l0 = (int) ((paddingTop - (dimensionPixelSize5 * i15)) / (i15 + 1));
    }

    protected void z(int i7) {
        PagerIndicatorView pagerIndicatorView = this.f48554f0;
        if (pagerIndicatorView == null) {
            return;
        }
        if (i7 == 1) {
            pagerIndicatorView.setVisibility(8);
        } else {
            pagerIndicatorView.setVisibility(0);
        }
    }
}
