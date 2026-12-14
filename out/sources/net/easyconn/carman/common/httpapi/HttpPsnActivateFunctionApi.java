package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.g;
import net.easyconn.carman.common.httpapi.model.ActivateEquityModel;
import net.easyconn.carman.common.httpapi.model.LoginconnActivityModel;
import net.easyconn.carman.common.httpapi.request.ActivateEquityRequest;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.common.httpapi.request.LoginconnActivityRequest;
import net.easyconn.carman.common.httpapi.request.PsnEasyconnActiveRequest;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.SpUtil;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HttpPsnActivateFunctionApi extends HttpApiBase<PsnEasyconnActiveRequest, AcquireRightResponse> {
    private g callback;
    private HttpPsnApiBase httpPsnApiBase;
    private String TAG = "HttpPsnActivateFunctionApi";
    private String sdkKey = PSNCache.getCache().getPsnKey();

    public HttpPsnActivateFunctionApi(g gVar) {
        this.callback = gVar;
    }

    public void activateFunction(final String[] strArr) {
        ActivateEquityRequest activateEquityRequest = new ActivateEquityRequest();
        activateEquityRequest.setAction("activate_function");
        ActivateEquityModel activateEquityModel = new ActivateEquityModel();
        activateEquityModel.device_id = SpUtil.getString(x.a(), "device_id", null);
        activateEquityModel.function_codes = strArr;
        activateEquityRequest.setActivateEquityMode(activateEquityModel);
        setBody((BaseRequest) activateEquityRequest);
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<AcquireRightResponse>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi.1
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str) {
                L.e(HttpPsnActivateFunctionApi.this.TAG, str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("code");
                    String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                    if (iOptInt == 1018 || iOptInt == 1017 || iOptInt == 1019) {
                        HttpPsnActivateFunctionApi.this.httpPsnApiBase = new HttpPsnApiBase(HttpPsnActivateFunctionApi.this.callback);
                        HttpPsnActivateFunctionApi.this.httpPsnApiBase.requestToken(HttpConstants.LOGIN, false);
                    } else if (HttpPsnActivateFunctionApi.this.callback != null) {
                        HttpPsnActivateFunctionApi.this.callback.onError(iOptInt, strOptString);
                    }
                    for (String str2 : strArr) {
                        SpUtil.put(x.a(), str2, Boolean.TRUE);
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(AcquireRightResponse acquireRightResponse, String str) {
                L.d(HttpPsnActivateFunctionApi.this.TAG, str);
                if (HttpPsnActivateFunctionApi.this.callback != null) {
                    HttpPsnActivateFunctionApi.this.callback.f(acquireRightResponse, str);
                }
                for (String str2 : strArr) {
                    SpUtil.put(x.a(), str2, Boolean.FALSE);
                }
            }
        });
        post();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "device-function";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected String getBaseUrl() {
        return BuildConfigBridge.getImpl().getEnvironment().l();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<AcquireRightResponse> getClazz() {
        return AcquireRightResponse.class;
    }

    public void getDeviceFunctionInfo(String str, String[] strArr) {
        ActivateEquityRequest activateEquityRequest = new ActivateEquityRequest();
        activateEquityRequest.setAction("device_function_info");
        ActivateEquityModel activateEquityModel = new ActivateEquityModel();
        activateEquityModel.device_id = str;
        activateEquityModel.function_codes = strArr;
        activateEquityRequest.setActivateEquityMode(activateEquityModel);
        setBody((BaseRequest) activateEquityRequest);
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<AcquireRightResponse>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi.2
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str2) {
                L.e(HttpPsnActivateFunctionApi.this.TAG, str2);
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    int iOptInt = jSONObject.optInt("code");
                    String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                    if (HttpPsnActivateFunctionApi.this.callback != null) {
                        HttpPsnActivateFunctionApi.this.callback.onError(iOptInt, strOptString);
                    }
                    if (iOptInt == 1018) {
                        HttpPsnActivateFunctionApi.this.httpPsnApiBase = new HttpPsnApiBase(HttpPsnActivateFunctionApi.this.callback);
                        HttpPsnActivateFunctionApi.this.httpPsnApiBase.requestToken(HttpConstants.LOGIN, false);
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(AcquireRightResponse acquireRightResponse, String str2) {
                L.d(HttpPsnActivateFunctionApi.this.TAG, str2);
                L.d(HttpPsnActivateFunctionApi.this.TAG, acquireRightResponse.toString());
                if (HttpPsnActivateFunctionApi.this.callback != null) {
                    HttpPsnActivateFunctionApi.this.callback.f(acquireRightResponse, str2);
                }
            }
        });
        post();
    }

    public void getDeviceFunctions() {
        LoginconnActivityRequest loginconnActivityRequest = new LoginconnActivityRequest();
        loginconnActivityRequest.setAction_name("unuse_function_list");
        LoginconnActivityModel loginconnActivityModel = new LoginconnActivityModel();
        loginconnActivityModel.device_id = SpUtil.getPSNActivateDeviceId();
        loginconnActivityRequest.setData(loginconnActivityModel);
        setBody((BaseRequest) loginconnActivityRequest);
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<GetDeviceFunctionResponse>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi.3
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str) {
                L.e(HttpPsnActivateFunctionApi.this.TAG, str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("code");
                    HttpPsnActivateFunctionApi.this.callback.onError(iOptInt, jSONObject.optString(CrashHianalyticsData.MESSAGE));
                    if (iOptInt == 1018) {
                        HttpPsnActivateFunctionApi.this.httpPsnApiBase = new HttpPsnApiBase(HttpPsnActivateFunctionApi.this.callback);
                        HttpPsnActivateFunctionApi.this.httpPsnApiBase.requestToken(HttpConstants.LOGIN, false);
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
                L.d(HttpPsnActivateFunctionApi.this.TAG, str);
                L.d(HttpPsnActivateFunctionApi.this.TAG, getDeviceFunctionResponse.toString());
                HttpPsnActivateFunctionApi.this.callback.c(getDeviceFunctionResponse, str);
            }
        });
        post();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected Request getRequest() {
        String string;
        String str = this.TAG;
        L.d(str, "url:" + getURL());
        JSONObject jSONObject = this.mContextJSON;
        if (jSONObject != null) {
            string = jSONObject.toString();
            L.d(str, "body:" + string);
        } else {
            string = "{\"context\": {}}";
        }
        String strEncode = Base64Encoder.encode(string);
        RequestBody requestBodyBuildRequestBody = isOTACorrelation() ? buildRequestBody(strEncode, HttpApiBase.getTextPlainMediaType()) : buildRequestBody(strEncode, HttpApiBase.getApplicationTextMediaType());
        String sign = getSign();
        Request.Builder requestBuilder = getRequestBuilder(sign);
        L.d(str, "X-SIGN:" + sign);
        String token = getToken();
        requestBuilder.addHeader("X-TOKEN", token);
        L.d(str, "X-TOKEN:" + token);
        String strH = f2.a.h(x.a());
        requestBuilder.addHeader("X-LANGUAGE", strH);
        L.d(str, "X-LANGUAGE:" + strH);
        String encodeXDeviceStr = HttpApiUtil.getEncodeXDeviceStr();
        requestBuilder.addHeader("X-DEVICE", encodeXDeviceStr);
        L.d(str, "X-DEVICE:" + encodeXDeviceStr);
        String encodeXClientStr = HttpApiUtil.getEncodeXClientStr();
        requestBuilder.addHeader("X-CLIENT", encodeXClientStr);
        L.d(str, "X-CLIENT:" + encodeXClientStr);
        requestBuilder.post(requestBodyBuildRequestBody);
        return requestBuilder.build();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected Request.Builder getRequestBuilder(@NonNull String str) {
        Request.Builder builderAddHeader = new Request.Builder().url(getURL()).header("X-BIZ", "android").addHeader("X-USERID", HttpApiBase.getUserId(x.a())).addHeader("X-SIGN", str);
        if (!BuildConfigBridge.getImpl().isStand()) {
            String xProject = getXProject();
            builderAddHeader.addHeader("X-PROJECT", xProject);
            builderAddHeader.addHeader("X-SDK-KEY", this.sdkKey);
            L.d(this.TAG, "X-PROJECT:" + xProject);
            L.d(this.TAG, "X-SDK-KEY:" + this.sdkKey);
        }
        return builderAddHeader;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getSign() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str = getToken() + f2.a.g(x.a()) + "abc123/api/v1.0/device-function.json" + this.sdkKey + jCurrentTimeMillis;
        L.v(this.TAG, "Sign:" + str);
        return MD5Utils.Md5(getToken() + f2.a.g(x.a()) + "abc123/api/v1.0/device-function.json" + this.sdkKey + jCurrentTimeMillis).toUpperCase() + "," + jCurrentTimeMillis;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getToken() {
        return SpUtil.getString(x.a(), "token_psn", BuildConfig.TRAVIS);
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

    public HttpPsnActivateFunctionApi() {
    }
}
