package v4;

import android.text.TextUtils;
import android.view.View;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.Logoff;
import net.easyconn.carman.common.httpapi.api.ProductRightsHttp;
import net.easyconn.carman.common.httpapi.request.ProductRightsRequest;
import net.easyconn.carman.common.httpapi.response.ProductResponse;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z2.t;

/* JADX INFO: loaded from: classes8.dex */
public class f extends net.easyconn.carman.common.base.mirror.b {

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (NetUtils.isOpenNetWork(f.this.getContext())) {
                f.this.D();
            } else {
                v.e(R.string.network_error);
            }
        }
    }

    class b extends i2.h {
        b() {
        }

        @Override // i2.h
        public void onEnterClick() {
            f.this.B();
        }
    }

    class c implements HttpApiBase.JsonHttpResponseListener {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            f.this.G();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            f.this.E();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ProductResponse productResponse, String str) {
            t.n();
            net.easyconn.carman.j.p(new Runnable() { // from class: v4.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60677b.d();
                }
            });
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            t.n();
            if ((th instanceof HttpApiBase.JsonHttpResponseException) && ((HttpApiBase.JsonHttpResponseException) th).getCode() == 3044) {
                net.easyconn.carman.j.p(new Runnable() { // from class: v4.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60676b.c();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (!NetUtils.isOpenNetWork(getContext())) {
            v.e(R.string.network_error);
            return;
        }
        new Logoff().post();
        Accounts.clearUserInfo();
        net.easyconn.carman.common.base.mirror.h.f().t("SettingLayer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        ProductRightsRequest productRightsRequest = new ProductRightsRequest();
        productRightsRequest.setAction_name("check_subscription_status");
        JSONObject jSONObject = new JSONObject();
        productRightsRequest.setData(jSONObject);
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("mapbox_monthly");
            jSONArray.put("spotify_monthly");
            jSONObject.put("subscription_ids", jSONArray);
        } catch (JSONException e7) {
            L.e(TAG(), e7);
        }
        ProductRightsHttp productRightsHttp = new ProductRightsHttp();
        productRightsHttp.setBody(productRightsRequest);
        t.x();
        productRightsHttp.setOnJsonHttpResponseListener(new c());
        productRightsHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setTitle(R.string.logoff_dialog_text_3);
            mirrorStandardDialog.setContent(R.string.logoff_dialog_text_4);
            mirrorStandardDialog.setCancelText(R.string.ec_usb_cancel);
            mirrorStandardDialog.setEnterText(R.string.logoff);
            mirrorStandardDialog.setCanceledOnTouchOutside(false);
            mirrorStandardDialog.setActionListener(new b());
            mirrorStandardDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setTitle(R.string.logoff_dialog_text_1);
            mirrorStandardDialog.setContent(R.string.logoff_dialog_text_2);
            mirrorStandardDialog.setCenterEnterText(R.string.i_know);
            mirrorStandardDialog.setCanceledOnTouchOutside(false);
            mirrorStandardDialog.show();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "LogoffLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.system.R.layout.layer_logoff;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        view.findViewById(net.easyconn.carman.system.R.id.tv_logoff).setOnClickListener(new a());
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
