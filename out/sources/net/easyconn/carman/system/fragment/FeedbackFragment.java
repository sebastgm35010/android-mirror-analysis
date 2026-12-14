package net.easyconn.carman.system.fragment;

import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import l2.e;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.FeedBackHttp;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.common.httpapi.request.FeedBackRequest;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.common.utils.CarmanDialogUtil;
import net.easyconn.carman.common.view.CommonTitleView;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.j;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationHelper;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackFragment extends BaseSystemFragment implements CommonTitleView.e {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private LinearLayout f57391m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    protected EditText f57392n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected EditText f57393o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected Button f57394p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private CommonTitleView f57395q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private TextView f57396r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f57397s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f57398t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Runnable f57399u0 = new a();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private f f57400v0 = new c();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseActivity baseActivity = FeedbackFragment.this.f57346g0;
            if (baseActivity != null) {
                baseActivity.onBackPressed();
            }
        }
    }

    class b implements LocationHelper.OnLocationListener {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str, String str2) {
            FeedbackFragment.this.f57396r0.setText(str);
            FeedbackFragment.this.f57397s0.setText(str2);
        }

        @Override // net.easyconn.carman.utils.LocationHelper.OnLocationListener
        public void onLocation(final String str, final String str2) {
            FeedbackFragment.this.f57398t0 = true;
            j.p(new Runnable() { // from class: net.easyconn.carman.system.fragment.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57407b.b(str, str2);
                }
            });
        }
    }

    class c extends f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.btn_submit) {
                if (FeedbackFragment.this.getActivity() == null || !NetUtils.isOpenNetWork(FeedbackFragment.this.getActivity())) {
                    e.b(((BaseFragment) FeedbackFragment.this).mActivity, net.easyconn.carman.common.R.string.network_error);
                } else {
                    FeedbackFragment.this.f0();
                }
            }
        }
    }

    class d implements HttpApiBase.JsonHttpResponseListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.b(((BaseFragment) FeedbackFragment.this).mActivity, net.easyconn.carman.common.R.string.feedback_success_submit);
                CarmanDialogUtil.f();
                j.i().g(FeedbackFragment.this.f57399u0, 100);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.b(((BaseFragment) FeedbackFragment.this).mActivity, net.easyconn.carman.common.R.string.feedback_failure_submit);
                CarmanDialogUtil.f();
            }
        }

        d() {
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            if (FeedbackFragment.this.getActivity() == null) {
                return;
            }
            FeedbackFragment.this.getActivity().runOnUiThread(new b());
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(Object obj, String str) {
            if (FeedbackFragment.this.getActivity() == null) {
                return;
            }
            FeedbackFragment.this.getActivity().runOnUiThread(new a());
        }
    }

    private String c0() {
        Date date = new Date();
        String.valueOf(date);
        return new SimpleDateFormat(EasyDriveProp.DATEFORMATE).format(date);
    }

    private void d0() {
        this.f57395q0.setCancleVisible(true);
        this.f57395q0.setTitleText(this.f57347h0.f1747a);
        this.f57395q0.setTvDoneInvisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0() {
        if (this.f57398t0) {
            return;
        }
        this.f57396r0.setText(net.easyconn.carman.common.R.string.feedback_cannot_location);
        this.f57397s0.setText(net.easyconn.carman.common.R.string.feedback_cannot_location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0() {
        String strTrim = this.f57392n0.getText().toString().trim();
        String strTrim2 = this.f57393o0.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            e.b(this.mActivity, net.easyconn.carman.common.R.string.feedback_request_content);
            this.f57392n0.requestFocus();
            return;
        }
        if (!TextUtils.isEmpty(strTrim2)) {
            if (!Patterns.EMAIL_ADDRESS.matcher(strTrim2).matches() && !PhoneNumberUtils.isGlobalPhoneNumber(strTrim2)) {
                e.b(this.mActivity, net.easyconn.carman.common.R.string.feedback_error_contact);
                this.f57393o0.requestFocus();
                return;
            }
            L.d(getSelfTag(), "contacts is valid");
        }
        try {
            CarmanDialogUtil.i(getString(net.easyconn.carman.common.R.string.feedback_uploading));
            FeedBackHttp feedBackHttp = new FeedBackHttp();
            FeedBackRequest feedBackRequest = new FeedBackRequest();
            feedBackRequest.setTime(c0());
            feedBackRequest.setName("feedback");
            FeedBackRequest.Data data = new FeedBackRequest.Data();
            data.setContent(strTrim);
            data.setContract(strTrim2);
            if (this.f57398t0) {
                data.setCountry_name(this.f57396r0.getText().toString());
                data.setArea(this.f57397s0.getText().toString());
            }
            feedBackRequest.setData(data);
            feedBackHttp.setBody((BaseRequest) feedBackRequest);
            feedBackHttp.setOnJsonHttpResponseListener(new d());
            feedBackHttp.post();
        } catch (ParseException e7) {
            L.e(getSelfTag(), e7);
        }
    }

    @Override // net.easyconn.carman.common.view.CommonTitleView.e
    public void D() {
    }

    @Override // net.easyconn.carman.common.view.CommonTitleView.e
    public void H() {
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    public void M(View view) {
        this.f57391m0 = (LinearLayout) view.findViewById(R.id.ll_root);
        this.f57392n0 = (EditText) view.findViewById(R.id.et_feed_content);
        this.f57393o0 = (EditText) view.findViewById(R.id.et_contact);
        this.f57394p0 = (Button) view.findViewById(R.id.btn_submit);
        this.f57395q0 = (CommonTitleView) view.findViewById(R.id.ctv_title_feecback);
        this.f57396r0 = (TextView) view.findViewById(R.id.tv_country);
        this.f57397s0 = (TextView) view.findViewById(R.id.tv_city);
        d0();
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    public void O() {
        LocationHelper.getInstance().setOnLocationListener(new b());
        this.f57396r0.postDelayed(new Runnable() { // from class: u4.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f60344b.e0();
            }
        }, 5000L);
        LocationHelper.getInstance().requestLocation();
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    protected void P(Bundle bundle) {
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    protected int Q() {
        return R.layout.fragment_system_feedback;
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    protected void R() {
    }

    @Override // net.easyconn.carman.system.fragment.BaseSystemFragment
    public void S() {
        this.f57394p0.setOnClickListener(this.f57400v0);
        this.f57395q0.setOnTitleClickListener(this);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "FeedbackFragment";
    }

    @Override // net.easyconn.carman.common.view.CommonTitleView.e
    public void l() {
        BaseActivity baseActivity = this.f57346g0;
        if (baseActivity != null) {
            baseActivity.onBackPressed();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        LocationHelper.getInstance().release();
    }
}
