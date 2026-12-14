package v3;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import net.easyconn.carman.common.base.b2;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.mirror.LayerBorwseTitleView;
import net.easyconn.carman.t2;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SettingsCompat;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.BrowserViewContainer;
import net.easyconn.carman.view.BrowserWebViewActivity;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class c extends net.easyconn.carman.common.base.mirror.b implements u3.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f60383b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LayerBorwseTitleView f60384f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private BrowserViewContainer f60385g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ConstraintLayout f60386h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f60387i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b2 f60388j0;

    /* JADX INFO: renamed from: v3.c$c, reason: collision with other inner class name */
    class C0370c implements net.easyconn.carman.common.base.mirror.g0 {
        C0370c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(boolean z6) {
            L.d(c.this.TAG(), "topClick: isRequestOk=" + z6);
            if (z6) {
                c.this.D();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g0
        public void a() {
            boolean zQ = net.easyconn.carman.b.n().q();
            boolean zHasSystemAlertWindowPermission = SettingsCompat.hasSystemAlertWindowPermission(c.this.getContext());
            L.d(c.this.TAG(), "topClick: isForeground:" + zQ + ", hasSystemAlertWindowPermission:" + zHasSystemAlertWindowPermission);
            if (zHasSystemAlertWindowPermission) {
                c.this.D();
                return;
            }
            ArrayList arrayList = new ArrayList();
            net.easyconn.carman.permission.e eVarD = net.easyconn.carman.permission.f.d(c.this.getContext(), 17);
            if (eVarD.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
                arrayList.add(eVarD);
            }
            PermissionCheck.checkEasyConnPermissions(arrayList, new PermissionCheck.RequestResultListener() { // from class: v3.d
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f60395b.c(z6);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.f60386h0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            net.easyconn.carman.common.base.mirror.v.h(getContext(), l2.f0.a());
            return;
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        Intent intent = new Intent(getContext(), (Class<?>) BrowserWebViewActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("come_from", "BrowseLayer");
        if (activityO != null) {
            activityO.startActivity(intent);
        }
        EventBus.getDefault().post("event_car_info_browser_keyboard");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        SpUtil.put(getContext(), "sp_browse_remain_dialog_show", Boolean.TRUE);
        this.f60386h0.setVisibility(8);
    }

    public void B() {
        BrowserViewContainer browserViewContainer = this.f60385g0;
        if (browserViewContainer != null) {
            browserViewContainer.onThemeChanged();
        }
        LayerBorwseTitleView layerBorwseTitleView = this.f60384f0;
        if (layerBorwseTitleView != null) {
            layerBorwseTitleView.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
            this.f60384f0.setIv_homeImage(R.drawable.theme_ivi_common_title_ic_homepage_invalid);
            this.f60384f0.setIv_backImage(R.drawable.theme_ivi_common_title_ic_back_pressed);
        }
        u3.e eVarC = t2.b().c();
        if (eVarC != null) {
            eVarC.e();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "BrowseLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_browse;
    }

    @Override // u3.g
    public void k() {
        L.d(TAG(), "onCardClick");
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60387i0 = z1.A().getOrientation();
        this.f60388j0 = z1.A().e();
        this.f60386h0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_dialog);
        OutlineProvider.clipRoundRect(view.findViewById(net.easyconn.carman.ec.R.id.v_top), R.dimen.r_2);
        this.f60384f0 = (LayerBorwseTitleView) view.findViewById(net.easyconn.carman.ec.R.id.ll_title);
        view.findViewById(net.easyconn.carman.ec.R.id.enter_button).setOnClickListener(new View.OnClickListener() { // from class: v3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f60351b.lambda$onCreate$0(view2);
            }
        });
        this.f60386h0.setOnClickListener(new a());
        this.f60384f0.setTitleBackClickListener(new b());
        this.f60384f0.setTitleKeyBoardClickListener(new C0370c());
        this.f60384f0.setTitleHomePageClickListener(new d());
        this.f60383b = (LinearLayout) view.findViewById(net.easyconn.carman.ec.R.id.ll_container);
        this.f60385g0 = new BrowserViewContainer(getContext());
        this.f60383b.addView(this.f60385g0, new LinearLayout.LayoutParams(-1, -1));
        t2.b().j(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        if (t2.b().c() != null) {
            t2.b().c().d();
        }
        LayerBorwseTitleView layerBorwseTitleView = this.f60384f0;
        if (layerBorwseTitleView != null) {
            layerBorwseTitleView.u();
            this.f60384f0 = null;
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
        if (this.f60385g0 != null) {
            this.f60386h0.setVisibility(8);
        }
        k();
        t2.b().g(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        BrowserViewContainer browserViewContainer;
        super.onResume();
        B();
        if (!SpUtil.getBoolean(getContext(), "sp_browse_remain_dialog_show", false) && (browserViewContainer = this.f60385g0) != null) {
            browserViewContainer.post(new Runnable() { // from class: v3.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60356b.A();
                }
            });
        }
        t2.b().j(this);
        LayerBorwseTitleView layerBorwseTitleView = this.f60384f0;
        if (layerBorwseTitleView != null) {
            layerBorwseTitleView.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
        }
        BrowserViewContainer browserViewContainer2 = this.f60385g0;
        if (browserViewContainer2 != null) {
            browserViewContainer2.onNotifyChange();
            this.f60385g0.changeAdapter();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStart() {
        super.onSplitMirrorStart();
        L.d(TAG(), "onSplitMirrorStart");
        BrowserViewContainer browserViewContainer = this.f60385g0;
        if (browserViewContainer != null) {
            browserViewContainer.changeAdapter();
        }
        if (this.f60387i0 == z1.A().getOrientation() && this.f60388j0 == z1.A().e()) {
            return;
        }
        this.f60386h0.setVisibility(8);
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStartBegin() {
        super.onSplitMirrorStartBegin();
        L.d(TAG(), "onSplitMirrorStartBegin");
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStop() {
        super.onSplitMirrorStop();
        L.d(TAG(), "onSplitMirrorStop");
        BrowserViewContainer browserViewContainer = this.f60385g0;
        if (browserViewContainer != null) {
            browserViewContainer.changeAdapter();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStopBegin() {
        super.onSplitMirrorStopBegin();
        L.d(TAG(), "onSplitMirrorStopBegin");
    }

    @Override // u3.g
    public void q() {
        L.d(TAG(), "onLifeCycleDestroy");
        EventBus.getDefault().post("event_car_info_browser_keyboard_cancel");
    }

    class b implements net.easyconn.carman.common.base.mirror.c0 {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
        }
    }

    class d implements net.easyconn.carman.common.base.mirror.f0 {
        d() {
        }

        @Override // net.easyconn.carman.common.base.mirror.f0
        public void a() {
        }
    }

    @Override // u3.g
    public void b() {
    }

    @Override // u3.g
    public void n() {
    }

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
        }
    }

    @Override // u3.g
    public void a(View view, WebChromeClient.CustomViewCallback customViewCallback) {
    }

    @Override // u3.g
    public void e(float f7, float f8, boolean z6, boolean z7) {
    }
}
