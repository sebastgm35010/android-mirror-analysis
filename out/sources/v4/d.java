package v4;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import j4.f0;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.sdk_communication.s;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.AppCommonInfoPrinter;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.OverSeaChannelUtils;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WifiHotspotUtils;

/* JADX INFO: loaded from: classes8.dex */
public class d extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f60646b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LinearLayout f60647f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private LinearLayout f60648g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private LinearLayout f60649h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private LinearLayout f60650i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private LinearLayout f60651j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private CheckBox f60652k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private CheckBox f60653l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private CheckBox f60654m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CheckBox f60655n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f60656o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f60657p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private TextView f60658q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private TextView f60659r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f60660s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private TextView f60661t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private TextView f60662u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private View f60663v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f60664w0 = new CompoundButton.OnCheckedChangeListener() { // from class: v4.c
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
            this.f60645a.E(compoundButton, z6);
        }
    };

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private net.easyconn.carman.common.view.f f60665x0 = new a();

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: v4.d$a$a, reason: collision with other inner class name */
        class C0373a extends MirrorStandardDialog.d {

            /* JADX INFO: renamed from: v4.d$a$a$a, reason: collision with other inner class name */
            class C0374a extends f0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ CountDownLatch f60668a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0374a(Context context, CountDownLatch countDownLatch) {
                    super(context);
                    this.f60668a = countDownLatch;
                }

                @Override // net.easyconn.carman.sdk_communication.x0
                public void onError(Throwable th) {
                    this.f60668a.countDown();
                    super.onError(th);
                }

                @Override // net.easyconn.carman.sdk_communication.x0
                public void onRemove() {
                    this.f60668a.countDown();
                    super.onRemove();
                }

                @Override // net.easyconn.carman.sdk_communication.x0
                public int onResponse() {
                    this.f60668a.countDown();
                    return super.onResponse();
                }

                @Override // net.easyconn.carman.sdk_communication.x0
                public void unsupported() {
                    this.f60668a.countDown();
                    super.unsupported();
                }
            }

            C0373a() {
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onEnterClick() {
                ClientVerify.removeAllHUIDsFromSP(d.this.getContext());
                ClientVerify.clearRefuseList();
                SpUtil.putSupportConnect(-1);
                SpUtil.putSupportFunction(-1);
                s.D().v();
                s.D().u();
                k1.b.c0().b0(true);
                w1.a.d(d.this.getContext(), "", false);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                if (h0.k(d.this.getContext()).m().n()) {
                    AppCommonInfoPrinter.printDisconnectReason("disconnect ec by hand !", "ConnectSettingLayer clear pair");
                    h0.k(d.this.getContext()).m().e(new C0374a(d.this.getContext(), countDownLatch));
                    try {
                        synchronized (countDownLatch) {
                            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                        }
                    } catch (InterruptedException unused) {
                    }
                }
                d.this.B();
                if (d.this.getContext() instanceof BaseActivity) {
                    ((BaseActivity) d.this.getContext()).r0();
                }
                d.this.f60647f0.setVisibility(8);
                d.this.f60663v0.setVisibility(8);
            }
        }

        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.item_codec_type) {
                net.easyconn.carman.common.base.mirror.h.f().a(new b());
                return;
            }
            if (view.getId() != R.id.item_clear_pari) {
                if (view.getId() != R.id.item_ble_hud && view.getId() == R.id.item_project_quality_adjust) {
                    net.easyconn.carman.common.base.mirror.h.f().a(new o());
                    return;
                }
                return;
            }
            String string = SpUtil.getString(d.this.getContext(), ClientVerify.SP_KEY_WIFI_CONNECTED_INFOS, "");
            String strA = w1.a.a(d.this.getContext());
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(strA)) {
                v.j(GeneralUtil.getFormatString(d.this.getContext().getString(net.easyconn.carman.common.R.string.ec_not_link_ec)));
                return;
            }
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                mirrorStandardDialog.setTitle(net.easyconn.carman.common.R.string.ec_cancel_wifi_conn_match);
                mirrorStandardDialog.setContent(GeneralUtil.getFormatString(d.this.getContext().getString(net.easyconn.carman.common.R.string.ec_cancel_wifi_conn_match_dialog)));
                mirrorStandardDialog.setActionListener(new C0373a());
                mirrorStandardDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        o0.z().M0();
        w2.a.i().n(false);
        WifiHotspotUtils.clearApInfo();
        b0 b0VarM = h0.k(getContext()).m();
        if (b0VarM.n()) {
            L.d(TAG(), "close pxc connections when clear pair");
            b0VarM.x();
        }
        net.easyconn.carman.ble_net.a.n().l();
        this.f60647f0.setVisibility(8);
        if (getContext() instanceof BaseActivity) {
            ((BaseActivity) getContext()).F0();
        }
        WifiHotspotUtils.clearApInfo();
    }

    private void D() {
        this.f60652k0.setChecked(c2.a.c(getContext()).k(getContext(), "screen_always_light"));
        this.f60653l0.setChecked(c2.a.c(getContext()).l(getContext(), "key_inner_project_tips", false));
        this.f60654m0.setChecked(c2.a.c(getContext()).k(getContext(), "key_net_share"));
        this.f60655n0.setChecked(SpUtil.getBoolean(getContext(), "KEY_LOCK_FLOAT_BUTTON", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(CompoundButton compoundButton, boolean z6) {
        if (compoundButton.getId() == R.id.switch_keep_screen_light) {
            c2.a.c(getContext()).o(getContext(), "screen_always_light", z6);
            Context context = getContext();
            if (context instanceof BaseActivity) {
                ((BaseActivity) context).A0("screen_always_light", z6 ? 1 : 0);
                return;
            }
            return;
        }
        if (compoundButton.getId() == R.id.switch_set_touping_tips) {
            c2.a.c(getContext()).o(getContext(), "key_inner_project_tips", z6);
            return;
        }
        if (compoundButton.getId() != R.id.switch_setting_net_share) {
            if (compoundButton.getId() == R.id.switch_lock_loat_button) {
                SpUtil.put(getContext(), "KEY_LOCK_FLOAT_BUTTON", Boolean.valueOf(z6));
                return;
            }
            return;
        }
        c2.a.c(getContext()).o(getContext(), "key_net_share", z6);
        if (z6) {
            if (w2.a.i().j()) {
                return;
            }
            w2.a.i().o(h0.k(getContext()).m().M());
        } else if (w2.a.i().j()) {
            w2.a.i().q();
        }
    }

    private void G() {
        String string = SpUtil.getString(getContext(), ClientVerify.SP_KEY_WIFI_CONNECTED_INFOS, "");
        String strA = w1.a.a(getContext());
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(strA)) {
            this.f60647f0.setVisibility(8);
            this.f60663v0.setVisibility(8);
        } else {
            this.f60647f0.setVisibility(0);
            this.f60663v0.setVisibility(0);
        }
        if (w2.a.i().r()) {
            this.f60650i0.setVisibility(0);
        } else {
            this.f60650i0.setVisibility(8);
        }
        if (OverSeaChannelUtils.isNBJLChannel(ChannelUtil.getLinkChannel(getContext()))) {
            this.f60651j0.setVisibility(8);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "ConnectSettingsLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_connect_settings;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60663v0 = view.findViewById(R.id.v_divider);
        this.f60652k0 = (CheckBox) view.findViewById(R.id.switch_keep_screen_light);
        this.f60653l0 = (CheckBox) view.findViewById(R.id.switch_set_touping_tips);
        this.f60654m0 = (CheckBox) view.findViewById(R.id.switch_setting_net_share);
        this.f60655n0 = (CheckBox) view.findViewById(R.id.switch_lock_loat_button);
        this.f60652k0.setOnCheckedChangeListener(this.f60664w0);
        this.f60653l0.setOnCheckedChangeListener(this.f60664w0);
        this.f60654m0.setOnCheckedChangeListener(this.f60664w0);
        this.f60655n0.setOnCheckedChangeListener(this.f60664w0);
        this.f60646b = (LinearLayout) view.findViewById(R.id.item_codec_type);
        this.f60647f0 = (LinearLayout) view.findViewById(R.id.item_clear_pari);
        this.f60648g0 = (LinearLayout) view.findViewById(R.id.item_ble_hud);
        this.f60649h0 = (LinearLayout) view.findViewById(R.id.item_lock_loat_button);
        this.f60646b.setOnClickListener(this.f60665x0);
        this.f60647f0.setOnClickListener(this.f60665x0);
        this.f60648g0.setOnClickListener(this.f60665x0);
        this.f60656o0 = (TextView) view.findViewById(R.id.keep_screen_light);
        this.f60657p0 = (TextView) view.findViewById(R.id.set_touping_tips);
        this.f60650i0 = (LinearLayout) view.findViewById(R.id.item_sher_net);
        this.f60658q0 = (TextView) view.findViewById(R.id.sher_net);
        this.f60659r0 = (TextView) view.findViewById(R.id.codec_type);
        this.f60660s0 = (TextView) view.findViewById(R.id.clear_pari);
        this.f60661t0 = (TextView) view.findViewById(R.id.ble_hud);
        this.f60662u0 = (TextView) view.findViewById(R.id.lock_loat_button);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.item_project_quality_adjust);
        this.f60651j0 = linearLayout;
        linearLayout.setOnClickListener(this.f60665x0);
        G();
        D();
        OutlineProvider.clipRoundRect(view.findViewById(R.id.settings_view), net.easyconn.carman.theme.dark.R.dimen.r_3);
    }
}
