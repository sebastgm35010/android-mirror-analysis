package v3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import androidx.core.content.PermissionChecker;
import com.huawei.hms.framework.common.ContainerUtils;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.Vm2HelpDialog;
import net.easyconn.carman.common.base.mirror.LayerWebViewTitleView;
import net.easyconn.carman.common.view.NormalWebView;
import net.easyconn.carman.sdk_communication.P2C.ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class j extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayerWebViewTitleView f60450b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private NormalWebView f60451f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f60452g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f60453h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f60454i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Vm2HelpDialog.b f60455j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final NormalWebView.d f60456k0 = new a();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.c0 f60457l0 = new b();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.b0 f60458m0 = new c();

    class b implements net.easyconn.carman.common.base.mirror.c0 {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            if (j.this.f60451f0.canGoBack()) {
                j.this.f60451f0.goBack();
            } else {
                net.easyconn.carman.common.base.mirror.h.f().v();
            }
        }
    }

    class c implements net.easyconn.carman.common.base.mirror.b0 {
        c() {
        }

        @Override // net.easyconn.carman.common.base.mirror.b0
        public void onActionClick(View view) {
            net.easyconn.carman.common.base.mirror.h.f().v();
        }
    }

    public class d {
        public d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            j.this.finish();
            if (j.this.f60455j0 != null) {
                j.this.f60455j0.onConfirm();
            }
        }

        @JavascriptInterface
        public void postMessage(String str) {
            try {
                L.d(j.this.TAG(), "param:" + str);
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("func");
                String string2 = jSONObject.getString("status");
                if (string.equals("submit") && string2.equals("success")) {
                    SpUtil.put(j.this.getContext(), Vm2HelpDialog.SUMBIT_HELP_DIALOG, Boolean.TRUE);
                    net.easyconn.carman.j.p(new Runnable() { // from class: v3.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f60464b.b();
                        }
                    });
                }
            } catch (JSONException e7) {
                L.e(j.this.TAG(), "e:" + e7);
            }
        }
    }

    public void E(Vm2HelpDialog.b bVar) {
        this.f60455j0 = bVar;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "NormalWebviewLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_full_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_common_webview;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        LayerWebViewTitleView layerWebViewTitleView = (LayerWebViewTitleView) view.findViewById(R.id.title_view);
        this.f60450b = layerWebViewTitleView;
        layerWebViewTitleView.setOnTitleBackClickListener(this.f60457l0);
        this.f60450b.setOnTitleCloseClickListener(this.f60458m0);
        NormalWebView normalWebView = (NormalWebView) view.findViewById(R.id.normal_web_view);
        this.f60451f0 = normalWebView;
        normalWebView.setOnWebViewActionListener(this.f60456k0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f60453h0 = arguments.getString(H5PersonalNormalWebCover.KEY_TITLE, "");
            this.f60454i0 = arguments.getBoolean("KEY_HIDE_AUTO_TITLE", false);
            this.f60450b.setTitle(this.f60453h0);
            this.f60452g0 = arguments.getString("url");
            if (arguments.getBoolean("KEY_IS_CENTER")) {
                this.f60450b.r();
            }
            L.d(TAG(), "defaultUrl:" + this.f60452g0);
            if (!TextUtils.isEmpty(this.f60452g0)) {
                this.f60451f0.loadUrl(this.f60452g0);
            }
            if (arguments.getBoolean("KEY_JS_BRIDGE", false)) {
                this.f60451f0.getSettings().setJavaScriptEnabled(true);
                this.f60451f0.addJavascriptInterface(new d(), "jsToAndroid");
            }
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        NormalWebView normalWebView = this.f60451f0;
        if (normalWebView != null) {
            normalWebView.onDestroy();
        }
    }

    class a implements NormalWebView.d {
        a() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void a(String str) {
            if (!TextUtils.isEmpty(str) && j.this.f60450b.getVisibility() == 0 && TextUtils.isEmpty(j.this.f60453h0)) {
                j.this.f60450b.setTitle(str);
            }
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public boolean c(NormalWebView normalWebView, String str) {
            if (str.startsWith("tel:")) {
                String strSubstring = str.substring(4);
                net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(j.this.getContext()).m();
                if (b0VarM.q0() && l2.c.a()) {
                    ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH ecp_p2c_car_callout_by_bluetooth = new ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH(j.this.getContext());
                    ecp_p2c_car_callout_by_bluetooth.a(strSubstring);
                    ecp_p2c_car_callout_by_bluetooth.b(strSubstring);
                    b0VarM.e(ecp_p2c_car_callout_by_bluetooth);
                } else {
                    Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + strSubstring));
                    intent.setFlags(268435456);
                    if (PermissionChecker.checkSelfPermission(j.this.getContext(), "android.permission.CALL_PHONE") == 0) {
                        j.this.getContext().startActivity(intent);
                    }
                }
            } else {
                if (str.startsWith("edriveneutral:") && str.contains("addWebStatisticsInfo")) {
                    for (String str2 : str.substring(str.indexOf("?") + 1).split(ContainerUtils.FIELD_DELIMITER)) {
                        String[] strArrSplit = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                        net.easyconn.carman.common.base.mirror.v.j(strArrSplit[0] + ContainerUtils.KEY_VALUE_DELIMITER + strArrSplit[1]);
                    }
                    return true;
                }
                normalWebView.loadUrl(str);
            }
            return true;
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void d(String str, String str2) {
            if (str2.startsWith("http://") || str2.startsWith("https://")) {
                String strReplaceAll = str2.replaceAll("http://", "").replaceAll("https://", "");
                String strReplaceAll2 = j.this.f60452g0;
                if (!TextUtils.isEmpty(strReplaceAll2)) {
                    strReplaceAll2 = strReplaceAll2.replaceAll("http://", "").replaceAll("https://", "");
                }
                if (!strReplaceAll.equalsIgnoreCase(strReplaceAll2)) {
                    j.this.f60450b.setCloseVisibility(true);
                    return;
                }
                if (!j.this.f60454i0) {
                    j.this.f60450b.setTitle(j.this.f60453h0);
                }
                j.this.f60450b.setCloseVisibility(false);
            }
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void b() {
        }
    }
}
