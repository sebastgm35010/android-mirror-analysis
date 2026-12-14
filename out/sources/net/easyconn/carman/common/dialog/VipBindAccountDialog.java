package net.easyconn.carman.common.dialog;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.response.AuthorizationDeviceResponse;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import z2.l;

/* JADX INFO: loaded from: classes7.dex */
public class VipBindAccountDialog extends MirrorDialog {
    private static final String MAPBOX_SUB_ID = "navigation_front";
    private static final String TWINSPACE_SUB_ID = "twinspace_front";
    private TextView accountTag;
    private a bindListener;
    private TextView vBtnBind;
    private ViewGroup vRightListView;

    public interface a {
        void a();

        default void onClose() {
        }
    }

    public VipBindAccountDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    private void initData() {
        if (TextUtils.isEmpty(Accounts.getToken(getContext()))) {
            this.accountTag.setText(getResources().getString(R.string.account_info, getResources().getString(R.string.not_login)));
            this.vBtnBind.setText(R.string.login_on_phone);
        } else {
            this.accountTag.setText(getResources().getString(R.string.account_info, Accounts.getUserName(getContext())));
            this.vBtnBind.setText(R.string.bind);
        }
        EventBus.getDefault().register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        dismiss();
        a aVar = this.bindListener;
        if (aVar != null) {
            aVar.onClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        if (!TextUtils.isEmpty(Accounts.getToken(getContext()))) {
            dismiss();
            a aVar = this.bindListener;
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        this.vBtnBind.setEnabled(false);
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            l.k(activityO);
            if (activityO instanceof BaseActivity) {
                ((BaseActivity) activityO).z();
            }
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return OrientationManager.get().isLand(getContext()) ? R.layout.dialog_vip_bind_account : R.layout.dialog_vip_bind_account_port;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.root);
        OutlineProvider.clipRoundRect((View) constraintLayout, net.easyconn.carman.theme.dark.R.dimen.r_2);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        if (OrientationManager.get().isLand(getContext())) {
            constraintSet.constrainMaxHeight(R.id.content_view, (int) (((double) OrientationManager.get().getMirrorHeight()) * 0.5d));
        } else {
            constraintSet.constrainMaxHeight(R.id.content_view, (int) (((double) OrientationManager.get().getMirrorHeight()) * 0.6d));
        }
        constraintSet.applyTo(constraintLayout);
        this.accountTag = (TextView) findViewById(R.id.account_tag);
        this.vBtnBind = (TextView) findViewById(R.id.btn_bind);
        findViewById(R.id.cancle).setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.common.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54902b.lambda$initView$0(view);
            }
        });
        findViewById(R.id.btn_bind).setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.common.dialog.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54903b.lambda$initView$1(view);
            }
        });
        this.vRightListView = (ViewGroup) findViewById(R.id.ll_right_list);
        initData();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void onDismiss() {
        super.onDismiss();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "http_login_success_vip_info")) {
            this.accountTag.setText(getResources().getString(R.string.account_info, SpUtil.getString(getContext(), HttpConstants.NICK_NAME, "")));
            this.vBtnBind.setEnabled(true);
            this.vBtnBind.setText(R.string.bind);
            return;
        }
        if (TextUtils.equals(str, "http_login_fail")) {
            this.vBtnBind.setEnabled(true);
            this.vBtnBind.setText(R.string.login_on_phone);
        }
    }

    public void setAuthorizationDeviceResponse(@NonNull List<AuthorizationDeviceResponse.RightInfo> list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            AuthorizationDeviceResponse.RightInfo rightInfo = list.get(i7);
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_vip_bind, this.vRightListView, false);
            this.vRightListView.addView(viewInflate, i7);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.user_icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.vip_type);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.vip_time);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.vip_contain);
            if (TextUtils.equals(MAPBOX_SUB_ID, rightInfo.getProductId())) {
                imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_mapbox);
                textView.setText(R.string.title_navi);
                textView3.setText(getContext().getString(R.string.include_at) + getContext().getString(R.string.bind_navigation_text) + "," + getContext().getString(R.string.buy_mapbox_info_3));
            } else if (TextUtils.equals(TWINSPACE_SUB_ID, rightInfo.getProductId())) {
                imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_virhome);
                textView.setText(R.string.title_vm_home);
                textView3.setText(R.string.twinspace_rights_content);
            } else {
                L.e("VipBindAccountDialog", "right info type error");
            }
            textView2.setText(getResources().getString(R.string.vip_time, rightInfo.getValidDay()));
        }
    }

    public void setBindListener(a aVar) {
        this.bindListener = aVar;
    }
}
