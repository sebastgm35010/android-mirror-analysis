package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.g;
import net.easyconn.carman.common.httpapi.model.LoginconnActivityModel;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.common.httpapi.request.LoginconnActivityRequest;
import net.easyconn.carman.common.httpapi.request.PsnEasyconnActiveRequest;
import net.easyconn.carman.common.httpapi.response.LoginconnectResponse;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.SpUtil;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HttpPsnApiBase extends HttpApiBase<PsnEasyconnActiveRequest, LoginconnectResponse> {
    protected static final String TAG = "HttpPsnApiBase";
    public static String returntoken;
    private g httpResponseCallback;

    public HttpPsnApiBase(g gVar) {
        this.httpResponseCallback = gVar;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    public String getApiName() {
        return HttpConstants.LOGIN;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected String getBaseUrl() {
        return BuildConfigBridge.getImpl().getEnvironment().l();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<LoginconnectResponse> getClazz() {
        return LoginconnectResponse.class;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected Request getRequest() {
        String string;
        L.d(TAG, "url:" + getURL());
        JSONObject jSONObject = this.mContextJSON;
        if (jSONObject != null) {
            string = jSONObject.toString();
            L.d(TAG, "body:" + string);
        } else {
            string = "{\"context\": {}}";
        }
        String strEncode = Base64Encoder.encode(string);
        RequestBody requestBodyBuildRequestBody = isOTACorrelation() ? buildRequestBody(strEncode, HttpApiBase.getTextPlainMediaType()) : buildRequestBody(strEncode, HttpApiBase.getApplicationTextMediaType());
        String sign = getSign();
        Request.Builder requestBuilder = getRequestBuilder(sign);
        L.d(TAG, "X-SIGN:" + sign);
        String token = getToken();
        requestBuilder.addHeader("X-TOKEN", token);
        L.d(TAG, "X-TOKEN:" + token);
        String strH = f2.a.h(x.a());
        requestBuilder.addHeader("X-LANGUAGE", strH);
        L.d(TAG, "X-LANGUAGE:" + strH);
        String encodeXDeviceStr = HttpApiUtil.getEncodeXDeviceStr();
        requestBuilder.addHeader("X-DEVICE", encodeXDeviceStr);
        L.d(TAG, "X-DEVICE:" + encodeXDeviceStr);
        String encodeXClientStr = HttpApiUtil.getEncodeXClientStr();
        requestBuilder.addHeader("X-CLIENT", encodeXClientStr);
        L.d(TAG, "X-CLIENT:" + encodeXClientStr);
        requestBuilder.post(requestBodyBuildRequestBody);
        return requestBuilder.build();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected Request.Builder getRequestBuilder(@NonNull String str) {
        Request.Builder builderAddHeader = new Request.Builder().url(getURL()).header("X-BIZ", "android").addHeader("X-USERID", HttpApiBase.getUserId(x.a())).addHeader("X-SIGN", str);
        if (!BuildConfigBridge.getImpl().isStand()) {
            String xProject = getXProject();
            builderAddHeader.addHeader("X-PROJECT", xProject);
            builderAddHeader.addHeader("X-SDK-KEY", PSNCache.getCache().getPsnKey());
            L.d(TAG, "X-PROJECT:" + xProject);
            L.d(TAG, "X-SDK-KEY:" + PSNCache.getCache().getPsnKey());
        }
        return builderAddHeader;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getSign() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        L.v(TAG, "Sign:" + (getToken() + f2.a.g(x.a()) + "abc123/api/v1.0/login.json" + PSNCache.getCache().getPsnKey() + jCurrentTimeMillis));
        return MD5Utils.Md5(getToken() + f2.a.g(x.a()) + "abc123/api/v1.0/login.json" + PSNCache.getCache().getPsnKey() + jCurrentTimeMillis).toUpperCase() + "," + jCurrentTimeMillis;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getURL() {
        return getBaseUrl() + getUrlParams();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected String getUrlParams() {
        return "/v1.0/" + getApiName() + ".json";
    }

    public void requestToken(String str, final boolean z6) {
        LoginconnActivityRequest loginconnActivityRequest = new LoginconnActivityRequest();
        loginconnActivityRequest.setAction_name(str);
        LoginconnActivityModel loginconnActivityModel = new LoginconnActivityModel();
        loginconnActivityModel.device_id = SpUtil.getPSNActivateDeviceId();
        loginconnActivityRequest.setData(loginconnActivityModel);
        setBody((BaseRequest) loginconnActivityRequest);
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<LoginconnectResponse>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnApiBase.1
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str2) {
                L.e(HttpPsnApiBase.TAG, "requestToken: " + str2);
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    int iOptInt = jSONObject.optInt("code");
                    String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                    if (HttpPsnApiBase.this.httpResponseCallback != null) {
                        HttpPsnApiBase.this.httpResponseCallback.onError(iOptInt, strOptString);
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(LoginconnectResponse loginconnectResponse, String str2) {
                L.cd(HttpPsnApiBase.TAG, "requestToken: " + str2);
                HttpPsnApiBase.returntoken = loginconnectResponse.getToken();
                SpUtil.put(x.a(), "token_psn", loginconnectResponse.getToken());
                SpUtil.put(x.a(), "device_id", loginconnectResponse.getDevice_id());
                if (HttpPsnApiBase.this.httpResponseCallback != null) {
                    HttpPsnApiBase.this.httpResponseCallback.a(0, "ok");
                }
                HttpPsnDeviceApiBase httpPsnDeviceApiBase = new HttpPsnDeviceApiBase(HttpPsnApiBase.this.httpResponseCallback);
                if (z6) {
                    httpPsnDeviceApiBase.recordConnectStatus();
                }
                httpPsnDeviceApiBase.requestAcquireRight();
            }
        });
        post();
    }
}
