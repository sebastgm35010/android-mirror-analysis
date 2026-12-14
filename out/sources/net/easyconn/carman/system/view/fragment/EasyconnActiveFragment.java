package net.easyconn.carman.system.view.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import l2.e;
import l2.f0;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.common.httpapi.request.LoginRequest;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.system.R;
import net.easyconn.carman.system.fragment.BaseSystemFragment;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class EasyconnActiveFragment extends BaseSystemFragment implements d5.a {
    private static final String E0 = "EasyconnActiveFragment";
    private LinearLayout A0;
    private LinearLayout B0;
    private LoginRequest C0 = new LoginRequest();
    private f D0 = new b(1000);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private a5.c f57447m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f57448n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private View f57449o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f57450p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private TextView f57451q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private TextView f57452r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f57453s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private EditText f57454t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private EditText f57455u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private EditText f57456v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private TextView f57457w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private TextView f57458x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private ScrollView f57459y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private LinearLayout f57460z0;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            EasyconnActiveFragment.this.k0();
        }
    }

    class b extends f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view == EasyconnActiveFragment.this.f57449o0) {
                EasyconnActiveFragment.this.n0();
            } else if (view == EasyconnActiveFragment.this.f57458x0) {
                if (NetUtils.isOpenNetWork(((BaseFragment) EasyconnActiveFragment.this).mActivity)) {
                    EasyconnActiveFragment.this.i0();
                } else {
                    e.c(((BaseSystemFragment) EasyconnActiveFragment.this).f57345f0, "当前网络不可用，请检查网络");
                }
            }
        }
    }

    class c implements a5.c.e {
        c() {
        }

        @Override // a5.c.e
        public void a(int i7) {
            EasyconnActiveFragment.this.f57459y0.setVisibility(0);
            EasyconnActiveFragment.this.f57460z0.setVisibility(8);
            EasyconnActiveFragment.this.f57450p0.setText(R.string.easyconn_active_title);
        }

        @Override // a5.c.e
        public void b(JSONObject jSONObject) {
            Date date;
            EasyconnActiveFragment.this.f57451q0.setText(jSONObject.optString("use_phone_num"));
            EasyconnActiveFragment.this.f57452r0.setText(jSONObject.optString("remark"));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(EasyDriveProp.DATEFORMATE);
            Date date2 = new Date(System.currentTimeMillis());
            try {
                date = simpleDateFormat.parse(jSONObject.optString("expired_date"));
            } catch (ParseException e7) {
                L.e(EasyconnActiveFragment.E0, e7.getMessage());
                date = null;
            }
            long time = date.getTime() - date2.getTime();
            long j7 = time / 86400000;
            long j8 = (time / 3600000) - (24 * j7);
            long j9 = ((time / 60000) - (1440 * j7)) - (j8 * 60);
            EasyconnActiveFragment.this.f57453s0.setText(j7 + "天" + j8 + "小时" + j9 + "分" + ((((time / 1000) - (86400 * j7)) - (3600 * j8)) - (60 * j9)) + "秒");
        }
    }

    private void g0(boolean z6) {
        this.f57448n0 = z6;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.B0.getLayoutParams();
        if (z6) {
            layoutParams.width = 0;
            layoutParams.height = -2;
            layoutParams.weight = 1.0f;
            this.A0.setOrientation(0);
            this.A0.setGravity(0);
            return;
        }
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.weight = 0.0f;
        this.A0.setOrientation(1);
        this.A0.setGravity(1);
    }

    private void j0() {
        this.f57447m0.g(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        h0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(View view, boolean z6) {
        if (z6) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
    }

    @Override // d5.a
    public void B() {
        this.f57458x0.setEnabled(false);
    }

    @Override // d5.a
    public void J() {
        this.f57457w0.setEnabled(false);
    }

    @Override // d5.a
    public void K(boolean z6) {
        L.d(E0, "save login response:" + z6);
        if (z6) {
            this.f57459y0.setVisibility(8);
            this.f57460z0.setVisibility(0);
            this.f57450p0.setText("登录成功");
            j0();
        }
    }

    @Override // d5.a
    public void L() {
        this.f57457w0.setEnabled(true);
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    public void M(View view) {
        this.f57449o0 = view.findViewById(net.easyconn.carman.common.R.id.rl_left);
        this.f57450p0 = (TextView) view.findViewById(R.id.tv_title);
        this.f57454t0 = (EditText) view.findViewById(R.id.et_phone);
        this.f57456v0 = (EditText) view.findViewById(R.id.et_memo);
        this.f57455u0 = (EditText) view.findViewById(R.id.et_verification_code);
        this.f57457w0 = (TextView) view.findViewById(R.id.btn_get);
        this.f57458x0 = (TextView) view.findViewById(R.id.btn_login);
        this.A0 = (LinearLayout) view.findViewById(R.id.ll_login_container);
        this.B0 = (LinearLayout) view.findViewById(R.id.ll_phone_login);
        this.f57459y0 = (ScrollView) view.findViewById(R.id.sv_main_login);
        this.f57460z0 = (LinearLayout) view.findViewById(R.id.ll_active_success);
        this.f57451q0 = (TextView) view.findViewById(R.id.tv_success_phone);
        this.f57452r0 = (TextView) view.findViewById(R.id.tv_success_memo);
        this.f57453s0 = (TextView) view.findViewById(R.id.tv_success_time);
        this.f57454t0.requestFocus();
        g0(true);
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    public void O() {
        o0();
        if (TextUtils.isEmpty(SpUtil.getString(getContext(), "easyconn_active_phone_num", ""))) {
            this.f57459y0.setVisibility(0);
            this.f57460z0.setVisibility(8);
            this.f57450p0.setText(R.string.easyconn_active_title);
        } else {
            this.f57459y0.setVisibility(8);
            this.f57460z0.setVisibility(0);
            this.f57450p0.setText("登录成功");
            j0();
        }
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    protected void P(Bundle bundle) {
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    protected int Q() {
        return R.layout.fragment_easyconn_active_login;
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    protected void R() {
        this.f57447m0 = new a5.c(this, this.f57346g0);
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    public void S() {
        this.f57457w0.setOnClickListener(new a());
        this.f57449o0.setOnClickListener(this.D0);
        this.f57458x0.setOnClickListener(this.D0);
        this.f57456v0.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: c5.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z6) {
                this.f1833a.m0(view, z6);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return E0;
    }

    @Override // d5.a
    public void h() {
        if (y.d()) {
            return;
        }
        y.e(null);
    }

    public boolean h0(boolean z6) {
        Context context = this.f57345f0;
        if (context != null && !NetUtils.isOpenNetWork(context)) {
            e.c(this.f57345f0, "当前网络不可用，请检查网络");
            return false;
        }
        if (f0.c(o())) {
            e.c(this.f57345f0, "请输入手机号码");
            return false;
        }
        if (this.f57447m0.k(o())) {
            this.f57447m0.j();
            return true;
        }
        e.c(this.f57345f0, "手机号码格式不正确");
        return false;
    }

    public void i0() {
        String strO = o();
        if (TextUtils.isEmpty(strO) || strO.length() < 11) {
            e.b(this.f57345f0, R.string.tpl_verify_valid_number);
            return;
        }
        String strL0 = l0();
        if (TextUtils.isEmpty(strL0) || strL0.length() < 6) {
            e.b(this.f57345f0, R.string.tpl_verify_valid_code);
            return;
        }
        String string = this.f57456v0.getText().toString();
        if (TextUtils.isEmpty(string)) {
            e.b(this.f57345f0, R.string.easyconn_active_verify_valid_memo);
            return;
        }
        a5.c cVar = this.f57447m0;
        if (cVar != null) {
            cVar.e(strL0, string);
            Activity activity = this.mActivity;
            if (activity instanceof BaseActivity) {
                ((BaseActivity) activity).i0();
            }
        }
    }

    @Override // d5.a
    public void k(String str) {
        this.f57457w0.setText(str);
    }

    public String l0() {
        return this.f57455u0.getText().toString();
    }

    public void n0() {
        Activity activity = this.mActivity;
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).i0();
            this.mActivity.onBackPressed();
        }
    }

    @Override // d5.a
    public String o() {
        return this.f57454t0.getText().toString();
    }

    public void o0() {
        this.f57450p0.setText(R.string.easyconn_active_title);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a5.c cVar = this.f57447m0;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        a5.c cVar = this.f57447m0;
        if (cVar != null) {
            cVar.l();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        a5.c cVar = this.f57447m0;
        if (cVar != null) {
            cVar.m();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public void onVisibilityChangedToUser(boolean z6, boolean z7) {
        super.onVisibilityChangedToUser(z6, z7);
    }

    @Override // d5.a
    public void y() {
        y.b();
    }

    @Override // d5.a
    public void z() {
        this.f57458x0.setEnabled(true);
    }
}
