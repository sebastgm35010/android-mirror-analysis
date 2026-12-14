package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.g;
import net.easyconn.carman.common.httpapi.model.LoginconnActivityModel;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.common.httpapi.request.LoginconnActivityRequest;
import net.easyconn.carman.common.httpapi.request.PsnEasyconnActiveRequest;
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
public class HttpPsnGetDeviceFunction extends HttpApiBase<PsnEasyconnActiveRequest, GetDeviceFunctionResponse> {
    protected static final String TAG = "HttpPsnGetDeviceFunction";
    private g callback;
    private HttpPsnApiBase httpPsnApiBase;
    private final String sdkKey = PSNCache.getCache().getPsnKey();

    public HttpPsnGetDeviceFunction(g gVar) {
        this.callback = gVar;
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
    protected Class<GetDeviceFunctionResponse> getClazz() {
        return GetDeviceFunctionResponse.class;
    }

    public void getDeviceFuntion() {
        LoginconnActivityRequest loginconnActivityRequest = new LoginconnActivityRequest();
        loginconnActivityRequest.setAction_name("unused_function_list");
        LoginconnActivityModel loginconnActivityModel = new LoginconnActivityModel();
        loginconnActivityModel.device_id = SpUtil.getString(x.a(), "device_id", null);
        loginconnActivityRequest.setData(loginconnActivityModel);
        setBody((BaseRequest) loginconnActivityRequest);
        L.d(TAG, toString());
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<GetDeviceFunctionResponse>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnGetDeviceFunction.1
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("code");
                    String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                    if (HttpPsnGetDeviceFunction.this.callback != null) {
                        HttpPsnGetDeviceFunction.this.callback.onError(iOptInt, strOptString);
                    }
                    if (iOptInt == 1018 || iOptInt == 1017 || iOptInt == 1019) {
                        HttpPsnGetDeviceFunction.this.httpPsnApiBase = new HttpPsnApiBase(HttpPsnGetDeviceFunction.this.callback);
                        HttpPsnGetDeviceFunction.this.httpPsnApiBase.requestToken(HttpConstants.LOGIN, false);
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
                L.d(HttpPsnGetDeviceFunction.TAG, str);
                if (HttpPsnGetDeviceFunction.this.callback != null) {
                    HttpPsnGetDeviceFunction.this.callback.c(getDeviceFunctionResponse, str);
                }
            }
        });
        post();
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
            builderAddHeader.addHeader("X-SDK-KEY", this.sdkKey);
            L.d(TAG, "X-PROJECT:" + xProject);
            L.d(TAG, "X-SDK-KEY:" + this.sdkKey);
        }
        return builderAddHeader;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getSign() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        L.v(TAG, "Sign:" + (getToken() + f2.a.g(x.a()) + "abc123/api/v1.0/device-function.json" + this.sdkKey + jCurrentTimeMillis));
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
}
