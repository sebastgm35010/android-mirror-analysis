package v3;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import io.reactivex.rxjava3.annotations.Nullable;
import java.util.ArrayList;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.common.view.PalaceGridIndicatorView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.mirror.PalaceGridItemVM2ManageApp;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PalaceGridSizeUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.custom.home.palace_grid.OnPageChangeAdapter;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;
import net.easyconn.custom.home.palace_grid.PalaceGridLayout;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class y0 extends e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f60615b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f60616f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private PalaceGridHolder f60617g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private PalaceGridIndicatorView f60618h0;

    class a extends OnPageChangeAdapter {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            y0.this.f60618h0.onPageSelected(i7);
        }

        @Override // net.easyconn.custom.home.palace_grid.OnPageChangeAdapter, net.easyconn.custom.home.palace_grid.e
        public void onPageSelected(final int i7) {
            L.d(y0.this.TAG(), "onPageSelected() position:" + i7);
            if (y0.this.f60618h0 != null) {
                y0.this.f60618h0.postDelayed(new Runnable() { // from class: v3.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60610b.b(i7);
                    }
                }, 50L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(int i7, int i8) {
        this.f60618h0.createIndicators(i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(final int i7, final int i8) {
        L.d(TAG(), "onLayoutChanged() pageCount:" + i7 + " currentItem:" + i8);
        PalaceGridIndicatorView palaceGridIndicatorView = this.f60618h0;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.post(new Runnable() { // from class: v3.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60551b.A(i7, i8);
                }
            });
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "Vm2BetaAppLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_vm2_beta_app;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60615b = (ViewGroup) view.findViewById(R.id.cl_root);
        this.f60616f0 = (ImageView) view.findViewById(R.id.iv_bg);
        this.f60617g0 = ((PalaceGridLayout) view.findViewById(R.id.view_pager)).getHolder();
        Rect palaceGridSize = PalaceGridSizeUtil.getPalaceGridSize(getContext());
        this.f60617g0.setItemSize(palaceGridSize.width(), palaceGridSize.height());
        this.f60617g0.setHorizontalMinPageOffset(0.01f);
        this.f60617g0.setOnLayoutChangedListener(new net.easyconn.custom.home.palace_grid.d() { // from class: v3.u0
            @Override // net.easyconn.custom.home.palace_grid.d
            public final void a(int i7, int i8) {
                this.f60548a.B(i7, i8);
            }
        });
        this.f60617g0.setOnPageChangeListener(new a());
        PalaceGridIndicatorView palaceGridIndicatorView = (PalaceGridIndicatorView) view.findViewById(R.id.indicator_view);
        this.f60618h0 = palaceGridIndicatorView;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.setOnSelectedIndexChanged(new PalaceGridIndicatorView.a() { // from class: v3.v0
            });
        }
        ArrayList arrayList = new ArrayList();
        for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.g()) {
            net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(appListBean.getPackageName() + "-vm2", appListBean.getAppName(), PalaceGridItemVM2ManageApp.class);
            gVar.c(appListBean);
            arrayList.add(gVar);
        }
        this.f60617g0.addPalaceGridList(arrayList);
        SpUtil.getBoolean(getContext(), "SPLIT_SHOW_DIALOG_VM2_BETA", true);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        this.f60617g0.setOnPageChangeListener(null);
        this.f60617g0.setOnLayoutChangedListener(null);
        this.f60617g0.setOnLayerActionListener(null);
        this.f60617g0.release();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        VM2AppApi.f56023d.l();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(@Nullable String str) {
        if (TextUtils.equals("event_vm2_manage_app", str)) {
            setResult(-1);
        }
    }
}
