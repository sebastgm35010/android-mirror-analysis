package net.easyconn.carman.common.httpapi;

import android.util.Log;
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
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.SpUtil;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HttpPsnDeviceApiBase extends HttpApiBase<PsnEasyconnActiveRequest, AcquireRightResponse> {
    protected static final String TAG = "HttpPsnDeviceApiBase";
    private HttpPsnApiBase httpPsnApiBase;
    private g httpResponseCallback;
    private final String sdkKey = PSNCache.getCache().getPsnKey();

    public HttpPsnDeviceApiBase(g gVar) {
        this.httpResponseCallback = gVar;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return EasyDriveProp.DEVICE;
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

    public void getDeviceInfo() {
        LoginconnActivityRequest loginconnActivityRequest = new LoginconnActivityRequest();
        loginconnActivityRequest.setAction_name("get_device_info");
        LoginconnActivityModel loginconnActivityModel = new LoginconnActivityModel();
        loginconnActivityModel.device_id = SpUtil.getPSNActivateDeviceId();
        if (SpUtil.getPSNActivateDeviceId().equals(FileUtils.FILE_EXTENSION_SEPARATOR)) {
            loginconnActivityModel.device_id = "demo." + f2.a.g(x.a());
        }
        loginconnActivityRequest.setData(loginconnActivityModel);
        setBody((BaseRequest) loginconnActivityRequest);
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<Object>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnDeviceApiBase.3
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str) {
                L.e(HttpPsnDeviceApiBase.TAG, "getDeviceInfo: " + str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("code");
                    String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                    if (HttpPsnDeviceApiBase.this.httpResponseCallback != null) {
                        HttpPsnDeviceApiBase.this.httpResponseCallback.e(Integer.valueOf(iOptInt), strOptString);
                    }
                } catch (JSONException e7) {
                    L.e(HttpPsnDeviceApiBase.TAG, "getDeviceInfo: " + e7.getMessage());
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(Object obj, String str) {
                L.cd(HttpPsnDeviceApiBase.TAG, "getDeviceInfo: " + str);
                if (HttpPsnDeviceApiBase.this.httpResponseCallback != null) {
                    HttpPsnDeviceApiBase.this.httpResponseCallback.e(0, str);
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
        String str = getToken() + f2.a.g(x.a()) + "abc123/api/v1.0/device.json" + this.sdkKey + jCurrentTimeMillis;
        L.v(TAG, "Sign:" + str);
        return MD5Utils.Md5(str).toUpperCase() + "," + jCurrentTimeMillis;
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

    public void recordConnectStatus() {
        LoginconnActivityRequest loginconnActivityRequest = new LoginconnActivityRequest();
        loginconnActivityRequest.setAction_name("record_client_connect_status");
        LoginconnActivityModel loginconnActivityModel = new LoginconnActivityModel();
        loginconnActivityModel.device_id = SpUtil.getString(x.a(), "device_id", null);
        loginconnActivityRequest.setData(loginconnActivityModel);
        setBody((BaseRequest) loginconnActivityRequest);
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<Object>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnDeviceApiBase.2
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str) {
                L.e(HttpPsnDeviceApiBase.TAG, "recordConnectStatus:  " + str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("code");
                    String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                    if (HttpPsnDeviceApiBase.this.httpResponseCallback != null) {
                        HttpPsnDeviceApiBase.this.httpResponseCallback.onError(iOptInt, strOptString);
                    }
                    if (iOptInt == 1018 || iOptInt == 1017 || iOptInt == 1019) {
                        HttpPsnDeviceApiBase.this.httpPsnApiBase = new HttpPsnApiBase(HttpPsnDeviceApiBase.this.httpResponseCallback);
                        HttpPsnDeviceApiBase.this.httpPsnApiBase.requestToken(HttpConstants.LOGIN, false);
                    }
                } catch (JSONException e7) {
                    L.e(HttpPsnDeviceApiBase.TAG, "recordConnectStatus: " + e7.getMessage());
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(Object obj, String str) {
                L.cd(HttpPsnDeviceApiBase.TAG, "recordConnectStatus: " + str);
            }
        });
        post();
    }

    public void requestAcquireRight() {
        LoginconnActivityRequest loginconnActivityRequest = new LoginconnActivityRequest();
        loginconnActivityRequest.setAction_name("info");
        LoginconnActivityModel loginconnActivityModel = new LoginconnActivityModel();
        loginconnActivityModel.device_id = SpUtil.getString(x.a(), "device_id", null);
        loginconnActivityRequest.setData(loginconnActivityModel);
        setBody((BaseRequest) loginconnActivityRequest);
        Log.d(TAG, toString());
        setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<AcquireRightResponse>() { // from class: net.easyconn.carman.common.httpapi.HttpPsnDeviceApiBase.1
            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onFailure(Throwable th, String str) {
                L.e(HttpPsnDeviceApiBase.TAG, "requestAcquireRight: " + str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("code");
                    HttpPsnDeviceApiBase.this.httpResponseCallback.onError(iOptInt, jSONObject.optString(CrashHianalyticsData.MESSAGE));
                    if (iOptInt == 1018) {
                        HttpPsnDeviceApiBase.this.httpPsnApiBase = new HttpPsnApiBase(HttpPsnDeviceApiBase.this.httpResponseCallback);
                        HttpPsnDeviceApiBase.this.httpPsnApiBase.requestToken(HttpConstants.LOGIN, false);
                    }
                } catch (JSONException e7) {
                    L.e(HttpPsnDeviceApiBase.TAG, "requestAcquireRight: " + e7.getMessage());
                }
            }

            @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
            public void onSuccess(AcquireRightResponse acquireRightResponse, String str) {
                if (acquireRightResponse != null) {
                    L.cd(HttpPsnDeviceApiBase.TAG, "requestAcquireRight: " + acquireRightResponse);
                } else {
                    L.cd(HttpPsnDeviceApiBase.TAG, "requestAcquireRight: s = " + str);
                }
                L.d(HttpPsnDeviceApiBase.TAG, str);
                HttpPsnDeviceApiBase.this.httpResponseCallback.d(acquireRightResponse, str);
            }
        });
        post();
    }
}
