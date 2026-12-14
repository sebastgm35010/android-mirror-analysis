package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.view.PalaceGridIndicatorView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PalaceGridSizeUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.custom.home.palace_grid.OnPageChangeAdapter;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;
import net.easyconn.custom.home.palace_grid.PalaceGridLayout;

/* JADX INFO: loaded from: classes8.dex */
public class TwinSpacePalaceGridView extends AbstractHomeCardView {
    public static final String TAG = "TwinSpacePalaceGridView";
    private boolean display;
    private PalaceGridHolder mPalaceGridHolder;
    private PalaceGridIndicatorView vIndicator;

    class a extends OnPageChangeAdapter {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            TwinSpacePalaceGridView.this.vIndicator.onPageSelected(i7);
        }

        @Override // net.easyconn.custom.home.palace_grid.OnPageChangeAdapter, net.easyconn.custom.home.palace_grid.e
        public void onPageSelected(final int i7) {
            L.d(TwinSpacePalaceGridView.TAG, "onPageSelected() position:" + i7);
            if (TwinSpacePalaceGridView.this.vIndicator != null) {
                TwinSpacePalaceGridView.this.vIndicator.postDelayed(new Runnable() { // from class: net.easyconn.carman.view.z1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58399b.b(i7);
                    }
                }, 50L);
            }
        }
    }

    public TwinSpacePalaceGridView(@NonNull Context context) {
        this(context, null);
    }

    private void initIndicator() {
        PalaceGridIndicatorView palaceGridIndicatorView = (PalaceGridIndicatorView) findViewById(R.id.indicator_view);
        this.vIndicator = palaceGridIndicatorView;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.setOnSelectedIndexChanged(new PalaceGridIndicatorView.a() { // from class: net.easyconn.carman.view.x1
            });
        }
    }

    private void initPager() {
        this.mPalaceGridHolder = ((PalaceGridLayout) findViewById(R.id.view_pager)).getHolder();
        Rect palaceGridSize = PalaceGridSizeUtil.getPalaceGridSize(getContext());
        this.mPalaceGridHolder.setItemSize(palaceGridSize.width(), palaceGridSize.height());
        this.mPalaceGridHolder.setHorizontalMinPageOffset(0.01f);
        this.mPalaceGridHolder.setOnLayoutChangedListener(new net.easyconn.custom.home.palace_grid.d() { // from class: net.easyconn.carman.view.y1
            @Override // net.easyconn.custom.home.palace_grid.d
            public final void a(int i7, int i8) {
                this.f58396a.lambda$initPager$1(i7, i8);
            }
        });
        this.mPalaceGridHolder.setOnPageChangeListener(new a());
    }

    private /* synthetic */ void lambda$initIndicator$2(int i7) {
        this.mPalaceGridHolder.setCurrentItem(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initPager$0(int i7, int i8) {
        this.vIndicator.createIndicators(i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initPager$1(final int i7, final int i8) {
        L.d(TAG, "onLayoutChanged() pageCount:" + i7 + " currentItem:" + i8);
        PalaceGridIndicatorView palaceGridIndicatorView = this.vIndicator;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.post(new Runnable() { // from class: net.easyconn.carman.view.w1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58390b.lambda$initPager$0(i7, i8);
                }
            });
        }
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void bottomLeftClick() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void bottomRightClick() {
    }

    public int getCurrentItem() {
        return this.mPalaceGridHolder.getCurrentItem();
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView, u3.b
    public i2.c getIHomeType() {
        return null;
    }

    public int getLayoutId() {
        return R.layout.view_twin_space_palace_grid;
    }

    public int getPageSize() {
        return this.mPalaceGridHolder.getPageCount();
    }

    public PalaceGridHolder getPalaceGridHolder() {
        return this.mPalaceGridHolder;
    }

    public void onDestroy() {
        L.d(TAG, "onDestroy()");
        this.mPalaceGridHolder.setOnPageChangeListener(null);
        this.mPalaceGridHolder.setOnLayoutChangedListener(null);
        this.mPalaceGridHolder.setOnLayerActionListener(null);
        this.mPalaceGridHolder.release();
    }

    public void onDisplay() {
        if (this.display) {
            return;
        }
        this.display = true;
        L.d(TAG, "onDisplay()");
        net.easyconn.carman.i1.onPageStart(TAG);
    }

    public void onHidden() {
        if (this.display) {
            this.display = false;
            L.d(TAG, "onHidden()");
            net.easyconn.carman.i1.onPageEnd(TAG);
        }
    }

    public void onPause() {
        L.d(TAG, "onPause()");
        net.easyconn.carman.i1.onPageEnd(TAG);
    }

    public void onReceivePxcState(int i7) {
    }

    public void onResume() {
        L.d(TAG, "onResume()");
        net.easyconn.carman.i1.onPageStart(TAG);
    }

    public void resetPosition() {
        if (this.mPalaceGridHolder.getCurrentItem() != 0) {
            this.mPalaceGridHolder.setCurrentItem(0);
        }
    }

    public void setOnPalaceGridClickListener(net.easyconn.custom.home.palace_grid.f fVar) {
        this.mPalaceGridHolder.setOnPalaceGridClickListener(fVar);
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void topClick() {
    }

    public TwinSpacePalaceGridView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwinSpacePalaceGridView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.display = false;
        View.inflate(context, getLayoutId(), this);
        TranslucentStatusUtil.applyStatusBarPadding(findViewById(R.id.cl_root));
        initPager();
        initIndicator();
    }
}
