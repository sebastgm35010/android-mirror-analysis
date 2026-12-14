package v4;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardNoTitleDialog;
import net.easyconn.carman.utils.Accounts;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class n extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f60720b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f60721f0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            n.this.z();
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            net.easyconn.carman.common.base.mirror.h.f().a(new f());
        }
    }

    class c extends i2.h {
        c() {
        }

        @Override // i2.h
        public void onEnterClick() {
            z2.l.l(l2.g.i());
            Accounts.clearUserInfo();
            n.this.finish();
        }
    }

    class d implements z2.n.c {
        d() {
        }
    }

    private void y() {
        z2.n.c(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
        mirrorStandardNoTitleDialog.setContent(R.string.logout_confirm);
        mirrorStandardNoTitleDialog.setEnterText(R.string.ok);
        mirrorStandardNoTitleDialog.setCancelText(R.string.ec_usb_cancel);
        mirrorStandardNoTitleDialog.setActionListener(new c());
        mirrorStandardNoTitleDialog.show();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "PersonalInfoLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.system.R.layout.layer_personal_info;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        TextView textView = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_name);
        this.f60720b = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_vip_status);
        View viewFindViewById = view.findViewById(net.easyconn.carman.system.R.id.item_mapbox);
        this.f60721f0 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        textView.setText(z2.l.e());
        view.findViewById(net.easyconn.carman.system.R.id.tv_logout).setOnClickListener(new a());
        TextView textView2 = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_logoff);
        textView2.getPaint().setFlags(8);
        textView2.getPaint().setAntiAlias(true);
        textView2.setOnClickListener(new b());
        y();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "http_token_error")) {
            finish();
        }
    }
}
