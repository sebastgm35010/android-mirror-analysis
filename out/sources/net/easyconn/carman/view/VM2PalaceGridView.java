package net.easyconn.carman.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.common.view.PalaceGridIndicatorView;
import net.easyconn.carman.mirror.PalaceGridItemVM2App;
import net.easyconn.carman.mirror.PalaceGridItemVM2Beta;
import net.easyconn.carman.mirror.PalaceGridThemeItem;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.FloatUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PalaceGridSizeUtil;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.custom.home.palace_grid.OnPageChangeAdapter;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;
import net.easyconn.custom.home.palace_grid.PalaceGridLayout;

/* JADX INFO: loaded from: classes8.dex */
public class VM2PalaceGridView extends AbstractHomeCardView {
    private static final String DIALOG_SHOW = "DIALOG_SHOW";
    public static final String TAG = "VM2PalaceGridView";
    private final View ct_dialog;
    private boolean display;
    private final TextView enter_button;
    private final ImageView ivBg;
    private final ImageView ivLaunchMode;
    private PalaceGridHolder mPalaceGridHolder;
    private final TextView tvLaunchMode;
    private final TextView tvModeFloat;
    private final TextView tvModeFull;
    private PalaceGridIndicatorView vIndicator;
    private final View vLaunchMode;
    private final View vLine;
    private final View vPopBg;
    private final ViewGroup vPopRoot;
    private final ViewGroup vRoot;
    private final LayerStandardTitleView vTextTitleView;

    class a implements net.easyconn.carman.common.base.mirror.b0 {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.b0
        public void onActionClick(View view) {
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            VM2PalaceGridView.this.vPopBg.setVisibility(0);
            VM2PalaceGridView.this.vPopRoot.setVisibility(0);
            if (FloatUtils.isShowFloatKey()) {
                VM2PalaceGridView.this.tvModeFull.setTextColor(VM2PalaceGridView.this.getContext().getColor(R.color.c_t1));
                VM2PalaceGridView.this.tvModeFloat.setTextColor(VM2PalaceGridView.this.getContext().getColor(R.color.c_t17));
            } else {
                VM2PalaceGridView.this.tvModeFull.setTextColor(VM2PalaceGridView.this.getContext().getColor(R.color.c_t17));
                VM2PalaceGridView.this.tvModeFloat.setTextColor(VM2PalaceGridView.this.getContext().getColor(R.color.c_t1));
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            FloatUtils.setShowFloatKey(false);
            VM2PalaceGridView.this.refreshLaunchMode();
        }
    }

    class d extends net.easyconn.carman.common.view.f {
        d() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            FloatUtils.setShowFloatKey(true);
            VM2PalaceGridView.this.refreshLaunchMode();
        }
    }

    class e extends net.easyconn.carman.common.view.f {
        e() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            VM2PalaceGridView.this.refreshLaunchMode();
        }
    }

    class f extends OnPageChangeAdapter {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            VM2PalaceGridView.this.vIndicator.onPageSelected(i7);
        }

        @Override // net.easyconn.custom.home.palace_grid.OnPageChangeAdapter, net.easyconn.custom.home.palace_grid.e
        public void onPageSelected(final int i7) {
            L.d(VM2PalaceGridView.TAG, "onPageSelected() position:" + i7);
            if (VM2PalaceGridView.this.vIndicator != null) {
                VM2PalaceGridView.this.vIndicator.postDelayed(new Runnable() { // from class: net.easyconn.carman.view.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58264b.b(i7);
                    }
                }, 50L);
            }
        }
    }

    public VM2PalaceGridView(@NonNull Context context) {
        this(context, null);
    }

    private String getTitle(int i7) {
        return getContext().getString(i7);
    }

    private void initIndicator() {
        PalaceGridIndicatorView palaceGridIndicatorView = (PalaceGridIndicatorView) findViewById(net.easyconn.carman.ec.R.id.indicator_view);
        this.vIndicator = palaceGridIndicatorView;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.setOnSelectedIndexChanged(new PalaceGridIndicatorView.a() { // from class: net.easyconn.carman.view.a2
            });
        }
    }

    private void initPager() {
        this.mPalaceGridHolder = ((PalaceGridLayout) findViewById(net.easyconn.carman.ec.R.id.view_pager)).getHolder();
        Rect palaceGridSize = PalaceGridSizeUtil.getPalaceGridSize(getContext());
        this.mPalaceGridHolder.setItemSize(palaceGridSize.width(), palaceGridSize.height());
        this.mPalaceGridHolder.setHorizontalMinPageOffset(0.01f);
        this.mPalaceGridHolder.setOnLayoutChangedListener(new net.easyconn.custom.home.palace_grid.d() { // from class: net.easyconn.carman.view.c2
            @Override // net.easyconn.custom.home.palace_grid.d
            public final void a(int i7, int i8) {
                this.f58201a.lambda$initPager$2(i7, i8);
            }
        });
        this.mPalaceGridHolder.setOnPageChangeListener(new f());
    }

    private /* synthetic */ void lambda$initIndicator$3(int i7) {
        this.mPalaceGridHolder.setCurrentItem(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initPager$1(int i7, int i8) {
        this.vIndicator.createIndicators(i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initPager$2(final int i7, final int i8) {
        L.d(TAG, "onLayoutChanged() pageCount:" + i7 + " currentItem:" + i8);
        PalaceGridIndicatorView palaceGridIndicatorView = this.vIndicator;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.post(new Runnable() { // from class: net.easyconn.carman.view.d2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58259b.lambda$initPager$1(i7, i8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        this.ct_dialog.setVisibility(8);
        SpUtil.put(getContext(), DIALOG_SHOW, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshLaunchMode() {
        this.tvLaunchMode.setText(FloatUtils.isShowFloatKey() ? net.easyconn.carman.common.R.string.launch_mode_float : net.easyconn.carman.common.R.string.launch_mode_full);
        boolean zA1 = net.easyconn.carman.sdk_communication.h0.k(getContext()).m().a1();
        boolean zB = net.easyconn.carman.common.base.z1.A().b();
        if (!zA1 || zB) {
            this.vLaunchMode.setVisibility(8);
        } else {
            this.vLaunchMode.setVisibility(0);
        }
        this.vPopBg.setVisibility(8);
        this.vPopRoot.setVisibility(4);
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

    public int getPageSize() {
        return this.mPalaceGridHolder.getPageCount();
    }

    public void initCard() {
        ArrayList arrayList = new ArrayList();
        for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.c()) {
            net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(appListBean.getPackageName() + "-vm2", appListBean.getAppName(), PalaceGridItemVM2App.class);
            gVar.c(appListBean);
            arrayList.add(gVar);
        }
        if (!VM2AppApi.f56023d.f().isEmpty()) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemVM2Beta.KEY, getContext().getString(net.easyconn.carman.common.R.string.more_apps), R.drawable.theme_ivi_home_ic_add, PalaceGridItemVM2Beta.class));
        }
        this.mPalaceGridHolder.release();
        this.mPalaceGridHolder.addPalaceGridList(arrayList);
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

    public void onResume() {
        L.d(TAG, "onResume()");
        net.easyconn.carman.i1.onPageStart(TAG);
    }

    public void onSplitMirrorStart() {
        refreshLaunchMode();
    }

    public void onSplitMirrorStop() {
        refreshLaunchMode();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void onThemeChanged() {
        this.ivBg.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_virhome_img_launcher_bg));
        PalaceGridIndicatorView palaceGridIndicatorView = this.vIndicator;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.onThemeChanged(true);
        }
        this.vLaunchMode.setBackgroundColor(getResources().getColor(R.color.c_b3));
        this.tvLaunchMode.setTextColor(getResources().getColor(R.color.c_t1));
        this.ivLaunchMode.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_virhome_ic_into));
        this.vPopRoot.setBackgroundColor(getResources().getColor(R.color.c_popup_bg));
        this.vLine.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.C_Card_Line));
        if (FloatUtils.isShowFloatKey()) {
            this.tvModeFull.setTextColor(ContextCompat.getColor(getContext(), R.color.c_t1));
            this.tvModeFloat.setTextColor(ContextCompat.getColor(getContext(), R.color.c_t17));
        } else {
            this.tvModeFull.setTextColor(ContextCompat.getColor(getContext(), R.color.c_t17));
            this.tvModeFloat.setTextColor(ContextCompat.getColor(getContext(), R.color.c_t1));
        }
        this.mPalaceGridHolder.sendMessage2AllItem(Message.obtain((Handler) null, PalaceGridThemeItem.MESSAGE_WHAT_THEME_CHANGED));
    }

    public void setOnPalaceGridClickListener(net.easyconn.custom.home.palace_grid.f fVar) {
        this.mPalaceGridHolder.setOnPalaceGridClickListener(fVar);
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void topClick() {
    }

    public VM2PalaceGridView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public VM2PalaceGridView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.display = false;
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_twin_space_palace_grid, this);
        this.vRoot = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.cl_root);
        this.ivBg = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_bg);
        LayerStandardTitleView layerStandardTitleView = (LayerStandardTitleView) findViewById(net.easyconn.carman.ec.R.id.title_view);
        this.vTextTitleView = layerStandardTitleView;
        layerStandardTitleView.setTitle(getResources().getString(net.easyconn.carman.common.R.string.title_vm_home));
        layerStandardTitleView.setTitleGravity(8388611);
        View viewFindViewById = findViewById(net.easyconn.carman.ec.R.id.ct_dialog);
        this.ct_dialog = viewFindViewById;
        OutlineProvider.clipRoundRect(findViewById(net.easyconn.carman.ec.R.id.v_top), R.dimen.r_2);
        TextView textView = (TextView) findViewById(net.easyconn.carman.ec.R.id.enter_button);
        this.enter_button = textView;
        if (SpUtil.getBoolean(getContext(), DIALOG_SHOW, false)) {
            viewFindViewById.setVisibility(0);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f58197b.lambda$new$0(view);
            }
        });
        layerStandardTitleView.s(false);
        layerStandardTitleView.setOnTitleActionClickListener(new a());
        View viewFindViewById2 = findViewById(net.easyconn.carman.ec.R.id.ll_launch_mode);
        this.vLaunchMode = viewFindViewById2;
        OutlineProvider.clipRoundRect(viewFindViewById2, ScreenUtils.dp2px(getContext(), 18) * 1.0f);
        this.tvLaunchMode = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_launch_mode);
        this.ivLaunchMode = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_launch_mode);
        View viewFindViewById3 = findViewById(net.easyconn.carman.ec.R.id.view_pop_bg);
        this.vPopBg = viewFindViewById3;
        ViewGroup viewGroup = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.ll_pop);
        this.vPopRoot = viewGroup;
        OutlineProvider.clipRoundRect((View) viewGroup, R.dimen.r_3);
        this.vLine = findViewById(net.easyconn.carman.ec.R.id.view_line);
        TextView textView2 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_mode_full);
        this.tvModeFull = textView2;
        TextView textView3 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_mode_float);
        this.tvModeFloat = textView3;
        viewFindViewById2.setOnClickListener(new b());
        textView2.setOnClickListener(new c());
        textView3.setOnClickListener(new d());
        viewFindViewById3.setOnClickListener(new e());
        refreshLaunchMode();
        initPager();
        initIndicator();
        initCard();
        onThemeChanged();
    }
}
