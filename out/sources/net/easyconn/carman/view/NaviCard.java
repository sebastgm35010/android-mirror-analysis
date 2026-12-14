package net.easyconn.carman.view;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import java.util.ArrayList;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.dialog.CommonDialog;
import net.easyconn.carman.system.dialog.impl.WhichAppDialog;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.BaseHelper;
import net.easyconn.carman.utils.ChannelAndConfig;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocalConfigFileUtils;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapboxUtils;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class NaviCard extends AbstractHomeCardView implements u3.c {
    private static final String TAG = "NaviCard";
    private ImageView vIcon;
    private View view;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            NaviCard.this.topClick();
        }
    }

    class b implements View.OnLongClickListener {
        b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (ChannelAndConfig.tryParseInt(SpUtil.getChannel(NaviCard.this.getContext())) || z2.b.i()) {
                NaviCard.this.showMapSelectDialog();
                return true;
            }
            l2.e.c(NaviCard.this.getContext(), GeneralUtil.getFormatString(NaviCard.this.getString(R.string.toast_connect_easyconn)));
            return true;
        }
    }

    class c implements CommonDialog.d {
        c() {
        }

        @Override // net.easyconn.carman.common.dialog.CommonDialog.d
        public void onConfirm() {
            if (NaviCard.this.getContext() instanceof BaseActivity) {
                z2.l.k((Activity) NaviCard.this.getContext());
            }
        }
    }

    class d implements CommonDialog.d {
        d() {
        }

        @Override // net.easyconn.carman.common.dialog.CommonDialog.d
        public void onConfirm() {
            z2.t.v(NaviCard.this.getContext());
        }
    }

    class e implements WhichAppDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WhichAppDialog f58017a;

        e(WhichAppDialog whichAppDialog) {
            this.f58017a = whichAppDialog;
        }

        @Override // net.easyconn.carman.system.dialog.impl.WhichAppDialog.d
        public void a(PackageInfo packageInfo) {
            this.f58017a.dismiss();
            SpUtil.put(NaviCard.this.getContext(), "which_map", packageInfo.packageName);
            BaseHelper.openApp(NaviCard.this.getContext(), packageInfo.packageName);
        }
    }

    public NaviCard(@NonNull Context context) {
        this(context, null);
    }

    private boolean checkLoginState() {
        if (!TextUtils.isEmpty(Accounts.getToken(getContext()))) {
            return true;
        }
        CommonDialog commonDialog = (CommonDialog) net.easyconn.carman.common.dialog.c.a(CommonDialog.class);
        if (commonDialog == null) {
            return false;
        }
        commonDialog.setTitle(getString(R.string.login_title));
        commonDialog.setButton(null, getString(R.string.login_by_google));
        commonDialog.setOnActionListener(new c());
        commonDialog.show();
        return false;
    }

    private void checkVipState() {
        if (!z2.m.e()) {
            showPayDialog(z2.m.d());
        } else if (getContext() instanceof BaseActivity) {
            ((BaseActivity) getContext()).Q(MapboxUtils.getMapboxFragment(), true, true);
        }
        z2.m.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getString(@StringRes int i7) {
        return getContext().getString(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$mapActionClick$0() {
        ((BaseActivity) getContext()).Q(MapboxUtils.getMapboxFragment(), true, true);
    }

    private void mapActionClick() {
        if (!LocalConfigFileUtils.getInstance().hasGooglePay()) {
            z2.m.a(true, new Runnable() { // from class: net.easyconn.carman.view.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58398b.lambda$mapActionClick$0();
                }
            });
            return;
        }
        String string = SpUtil.getString(getContext(), "which_map", "");
        boolean zC = z2.m.c();
        L.d(TAG, "isMapboxOpen:" + zC + ", pckName:" + string);
        if (zC && TextUtils.isEmpty(string)) {
            if (!checkLoginState() || NetUtils.isOpenNetWork(getContext())) {
                return;
            }
            l2.e.b(getContext(), R.string.load_failure_please_check_network);
            return;
        }
        if (!BaseHelper.openApp(getContext(), string)) {
            showMapSelectDialog();
            return;
        }
        L.d(TAG, "open app:" + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMapSelectDialog() {
        WhichAppDialog whichAppDialog;
        if (MapHelper.checkShowMapSelectDialog(getContext()) && (whichAppDialog = (WhichAppDialog) net.easyconn.carman.common.dialog.c.a(WhichAppDialog.class)) != null) {
            ArrayList<PackageInfo> availableMap = MapHelper.getAvailableMap(getContext());
            if (availableMap != null) {
                whichAppDialog.setPackageInfos(availableMap);
            } else {
                whichAppDialog.setPackageInfos(new ArrayList<>());
            }
            whichAppDialog.setTitle(R.string.which_map_title);
            if (z2.m.c()) {
                WhichAppDialog.b bVar = new WhichAppDialog.b();
                bVar.f57334a = getString(R.string.mapbox_navigation);
                whichAppDialog.setHeaderAppInfo(bVar);
            }
            whichAppDialog.setListner(new e(whichAppDialog));
            whichAppDialog.show();
        }
    }

    private void showPayDialog(boolean z6) {
        CommonDialog commonDialog = (CommonDialog) net.easyconn.carman.common.dialog.c.a(CommonDialog.class);
        if (commonDialog != null) {
            if (z6) {
                commonDialog.setTitle(getString(R.string.mapbox_expired));
                commonDialog.setContent(getString(R.string.pay_dialog_content_2), getString(R.string.pay_dialog_content_1));
            } else {
                commonDialog.setTitle(getString(R.string.pay_dialog_title_non));
                commonDialog.setContent(getString(R.string.pay_dialog_content_1), null);
            }
            commonDialog.setButton(getString(R.string.ec_usb_cancel), getString(R.string.dialog_pay_button));
            commonDialog.setOnActionListener(new d());
            commonDialog.show();
        }
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void bottomLeftClick() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void bottomRightClick() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView, u3.b
    public i2.c getIHomeType() {
        return i2.c.NAVI;
    }

    @Override // u3.c
    public float getViewHeight() {
        return TypedValue.applyDimension(1, 110.0f, getResources().getDisplayMetrics());
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // u3.c
    public void onDestroy() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, MapHelper.EVENT_NAV_APP_CHANGE)) {
            onRefresh();
        }
    }

    public void onRefresh() {
    }

    @Override // u3.c
    public void onResume() {
    }

    public void searchNearby(int i7) {
    }

    public void setNextCrossDistance(@NonNull String str) {
    }

    public void setNextCrossIcon(@NonNull Bitmap bitmap) {
    }

    public void setNextRoadName(@NonNull String str) {
    }

    public void showDefault() {
    }

    public void showNavi() {
    }

    public void showPlan() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void topClick() {
        if (ChannelAndConfig.tryParseInt(SpUtil.getChannel(getContext())) || z2.b.i()) {
            mapActionClick();
        } else {
            l2.e.c(getContext(), GeneralUtil.getFormatString(getString(R.string.toast_connect_easyconn)));
        }
    }

    public NaviCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NaviCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, net.easyconn.carman.ec.R.layout.card_navi, this);
        View viewFindViewById = findViewById(net.easyconn.carman.ec.R.id.view_card_bg);
        this.view = viewFindViewById;
        viewFindViewById.setOnClickListener(new a());
        this.view.setOnLongClickListener(new b());
        this.vIcon = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_icon);
        onRefresh();
    }
}
