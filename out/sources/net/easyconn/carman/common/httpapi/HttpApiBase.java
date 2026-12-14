package net.easyconn.carman.common.httpapi;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.group.callback.Error;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.k;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.SpUtil;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpApiBase<R, T> extends HttpApiUtil {
    private static MediaType MEDIA_TYPE_APPLICATION_JSON = null;
    private static MediaType MEDIA_TYPE_APPLICATION_TEXT = null;
    private static MediaType MEDIA_TYPE_TEXT_PLAIN = null;
    private static final String SP_KEY_USER_ID = "user_id";
    protected static final String TAG = "HttpApiBase";
    private static final int TIMEOUT_CONNECT = 10;
    private static final int TIMEOUT_READ = 10;
    private static final int TIMEOUT_WRITE = 10;
    public static IOkHttpCallback mIOkHttpCallback;
    private static OkHttpClient sClient;
    protected JSONObject mContextJSON;

    @Nullable
    protected JsonHttpResponseListener mListener;
    private long mCacheExpire = 0;
    private boolean needEncode = true;

    public interface IOkHttpCallback {
        RequestBody buildRequestBody(String str, MediaType mediaType);
    }

    protected class JsonCallback implements Callback {
        protected JsonCallback() {
        }

        @Override // okhttp3.Callback
        public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
            String string;
            L.e(HttpApiBase.TAG, iOException, HttpApiBase.this.getApiName() + " onFailure e: " + iOException.getMessage() + " mListener: " + HttpApiBase.this.mListener);
            if (HttpApiBase.this.mListener != null) {
                String message = iOException.getMessage();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", Error.Code.ERROR_SOCKET_DISCONNECT);
                    if (message == null || message.length() <= 0) {
                        message = iOException.getClass().getName();
                    }
                    jSONObject.put(CrashHianalyticsData.MESSAGE, message);
                    string = jSONObject.toString();
                } catch (JSONException e7) {
                    e7.printStackTrace();
                    string = "";
                }
                HttpApiBase.this.mListener.onFailure(iOException, string);
            }
            if ((iOException instanceof SocketTimeoutException) || (iOException instanceof UnknownHostException)) {
                return;
            }
            k.a(iOException);
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x0141 */
        /* JADX WARN: Code duplicated, block: B:96:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // okhttp3.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onResponse(@androidx.annotation.Nullable okhttp3.Call r14, @androidx.annotation.NonNull okhttp3.Response r15) {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: net.easyconn.carman.common.httpapi.HttpApiBase.JsonCallback.onResponse(okhttp3.Call, okhttp3.Response):void");
        }
    }

    public static class JsonHttpResponseException extends Exception {
        int mCode;

        JsonHttpResponseException(int i7, String str) {
            super(str);
            this.mCode = i7;
        }

        public int getCode() {
            return this.mCode;
        }
    }

    public interface JsonHttpResponseListener<T> {
        void onFailure(Throwable th, String str);

        void onSuccess(T t6, String str);
    }

    protected static MediaType getApplicationJsonMediaType() {
        if (MEDIA_TYPE_APPLICATION_JSON == null) {
            MEDIA_TYPE_APPLICATION_JSON = MediaType.parse("application/json;charset=utf-8");
        }
        return MEDIA_TYPE_APPLICATION_JSON;
    }

    protected static MediaType getApplicationTextMediaType() {
        if (MEDIA_TYPE_APPLICATION_TEXT == null) {
            MEDIA_TYPE_APPLICATION_TEXT = MediaType.parse("application/text; charset=utf-8");
        }
        return MEDIA_TYPE_APPLICATION_TEXT;
    }

    private Request getMessageRequest() {
        String string;
        L.p(TAG, "url:" + getURL());
        JSONObject jSONObject = this.mContextJSON;
        if (jSONObject != null) {
            string = jSONObject.toString();
            L.p(TAG, "body:" + string);
        } else {
            string = "{\"context\": {}}";
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("text/plain;charset=utf-8"), Base64Encoder.encode(string));
        String sign = getSign();
        Request.Builder requestBuilder = getRequestBuilder(sign);
        L.p(TAG, "X-SIGN:" + sign);
        String token = getToken();
        requestBuilder.addHeader("X-TOKEN", token);
        L.p(TAG, "X-TOKEN:" + token);
        requestBuilder.addHeader("X-LANGUAGE", f2.a.h(x.a()));
        String encodeXDeviceStr = HttpApiUtil.getEncodeXDeviceStr();
        requestBuilder.addHeader("X-DEVICE", encodeXDeviceStr);
        L.d(TAG, "X-DEVICE:" + encodeXDeviceStr);
        String encodeXClientStr = HttpApiUtil.getEncodeXClientStr();
        requestBuilder.addHeader("X-CLIENT", encodeXClientStr);
        L.d(TAG, "X-CLIENT:" + encodeXClientStr);
        requestBuilder.post(requestBodyCreate);
        return requestBuilder.build();
    }

    private Request getRequestFormDataNew(List<File> list, String str) {
        String string;
        String url = getURL();
        String token = getToken();
        L.d(TAG, "url:" + url);
        JSONObject jSONObject = this.mContextJSON;
        if (jSONObject != null) {
            string = jSONObject.toString();
            L.d(TAG, "body:" + string);
        } else {
            string = "{\"context\": {}}";
        }
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(TtmlNode.TAG_BODY, Base64Encoder.encode(string));
        if (list != null && list.size() > 0) {
            for (File file : list) {
                builderAddFormDataPart.addFormDataPart("file[]", file.getName(), RequestBody.create(MediaType.parse(str), file));
            }
        }
        String formatSignNew = getFormatSignNew();
        Request.Builder builderAddHeader = new Request.Builder().url(url).header("X-BIZ", "android").addHeader("X-USERID", getUserId(x.a())).addHeader("X-SIGN", formatSignNew);
        if (!BuildConfigBridge.getImpl().isStand()) {
            String xProject = getXProject();
            builderAddHeader.addHeader("X-PROJECT", xProject);
            L.d(TAG, "X-PROJECT:" + xProject);
        }
        builderAddHeader.addHeader("X-TOKEN", token);
        builderAddHeader.addHeader("X-LANGUAGE", f2.a.h(x.a()));
        String encodeXDeviceStr = HttpApiUtil.getEncodeXDeviceStr();
        builderAddHeader.addHeader("X-DEVICE", encodeXDeviceStr);
        String encodeXClientStr = HttpApiUtil.getEncodeXClientStr();
        builderAddHeader.addHeader("X-CLIENT", encodeXClientStr);
        L.d(TAG, "X-BIZ:android");
        L.d(TAG, "X-USERID:" + getUserId(x.a()));
        L.d(TAG, "X-SIGN:" + formatSignNew);
        L.d(TAG, "X-TOKEN:" + token);
        L.d(TAG, "X-DEVICE:" + encodeXDeviceStr);
        L.d(TAG, "X-CLIENT:" + encodeXClientStr);
        builderAddHeader.post(builderAddFormDataPart.build());
        return builderAddHeader.build();
    }

    protected static MediaType getTextPlainMediaType() {
        if (MEDIA_TYPE_TEXT_PLAIN == null) {
            MEDIA_TYPE_TEXT_PLAIN = MediaType.parse("text/plain; charset=utf-8");
        }
        return MEDIA_TYPE_TEXT_PLAIN;
    }

    @NonNull
    public static String getUserId(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        try {
            String string = SpUtil.getString(context, "user_id", "");
            return TextUtils.isEmpty(string) ? "" : string;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return "";
        }
    }

    public static void setIOkHttpCallback(IOkHttpCallback iOkHttpCallback) {
        mIOkHttpCallback = iOkHttpCallback;
        L.d(TAG, "setIOkHttpCallback: " + iOkHttpCallback);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[Catch: all -> 0x0023, TryCatch #3 {all -> 0x0023, blocks: (B:6:0x0018, B:8:0x001e, B:11:0x0025, B:14:0x002b, B:21:0x0047, B:20:0x0043, B:22:0x0064), top: B:44:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #3 {all -> 0x0023, blocks: (B:6:0x0018, B:8:0x001e, B:11:0x0025, B:14:0x002b, B:21:0x0047, B:20:0x0043, B:22:0x0064), top: B:44:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #3 {all -> 0x0023, blocks: (B:6:0x0018, B:8:0x001e, B:11:0x0025, B:14:0x002b, B:21:0x0047, B:20:0x0043, B:22:0x0064), top: B:44:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #3 {all -> 0x0023, blocks: (B:6:0x0018, B:8:0x001e, B:11:0x0025, B:14:0x002b, B:21:0x0047, B:20:0x0043, B:22:0x0064), top: B:44:0x0018 }] */
    public synchronized void asyncPost() {
        JsonHttpResponseListener jsonHttpResponseListener;
        ResponseBody responseBodyBody;
        String strString;
        Call callNewCall = getOkHttpClient().newCall(getRequest());
        JsonCallback jsonCallback = new JsonCallback();
        try {
            try {
                Response responseExecute = callNewCall.execute();
                if (responseExecute != null) {
                    try {
                        if (responseExecute.isSuccessful()) {
                            jsonCallback.onResponse(null, responseExecute);
                        } else {
                            jsonHttpResponseListener = this.mListener;
                            if (jsonHttpResponseListener != null) {
                                if (responseExecute != null) {
                                    responseBodyBody = responseExecute.body();
                                    JsonHttpResponseException jsonHttpResponseException = new JsonHttpResponseException(responseExecute.code(), responseExecute.message());
                                    if (responseBodyBody == null) {
                                        strString = "";
                                    } else {
                                        strString = responseBodyBody.string();
                                    }
                                    this.mListener.onFailure(jsonHttpResponseException, strString);
                                    L.e(getApiName(), jsonHttpResponseException, strString);
                                    k.a(new JsonHttpResponseException(responseExecute.code(), responseExecute.message()));
                                } else {
                                    jsonHttpResponseListener.onFailure(new JsonHttpResponseException(-1, "Response is null"), "");
                                    L.e(getApiName(), "Response is null");
                                    k.a(new Exception("Response is null"));
                                }
                            }
                        }
                    } catch (Throwable th) {
                        if (responseExecute != null) {
                            try {
                                responseExecute.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } else {
                    jsonHttpResponseListener = this.mListener;
                    if (jsonHttpResponseListener != null) {
                        if (responseExecute != null) {
                            responseBodyBody = responseExecute.body();
                            JsonHttpResponseException jsonHttpResponseException2 = new JsonHttpResponseException(responseExecute.code(), responseExecute.message());
                            if (responseBodyBody == null) {
                                strString = "";
                            } else {
                                strString = responseBodyBody.string();
                            }
                            this.mListener.onFailure(jsonHttpResponseException2, strString);
                            L.e(getApiName(), jsonHttpResponseException2, strString);
                            k.a(new JsonHttpResponseException(responseExecute.code(), responseExecute.message()));
                        } else {
                            jsonHttpResponseListener.onFailure(new JsonHttpResponseException(-1, "Response is null"), "");
                            L.e(getApiName(), "Response is null");
                            k.a(new Exception("Response is null"));
                        }
                    }
                }
                if (responseExecute != null) {
                    responseExecute.close();
                }
            } catch (IOException e7) {
                L.e(TAG, e7);
                k.a(e7);
            }
        } catch (SocketTimeoutException | UnknownHostException unused) {
        }
    }

    public RequestBody buildRequestBody(String str, MediaType mediaType) {
        IOkHttpCallback iOkHttpCallback = mIOkHttpCallback;
        RequestBody requestBodyBuildRequestBody = iOkHttpCallback != null ? iOkHttpCallback.buildRequestBody(str, mediaType) : RequestBody.INSTANCE.create(str, mediaType);
        L.d(TAG, "buildRequestBody: mIOkHttpCallback=" + mIOkHttpCallback + " ,body=" + requestBodyBuildRequestBody);
        return requestBodyBuildRequestBody;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cmsPost() {
        HttpCache.CacheEntry cacheEntryTryCachedResponse = tryCachedResponse();
        if (cacheEntryTryCachedResponse == null) {
            getOkHttpClient().newCall(getMessageRequest()).enqueue(new JsonCallback());
            return;
        }
        JsonHttpResponseListener jsonHttpResponseListener = this.mListener;
        if (jsonHttpResponseListener != 0) {
            jsonHttpResponseListener.onSuccess(cacheEntryTryCachedResponse.JSonObject, cacheEntryTryCachedResponse.RawString);
        }
    }

    public abstract String getApiName();

    protected String getBaseUrl() {
        return BuildConfigBridge.getImpl().isMotorGy() ? BuildConfigBridge.getImpl().getEnvironment().g() : BuildConfigBridge.getImpl().getEnvironment().b();
    }

    @Nullable
    protected abstract Class<T> getClazz();

    @NonNull
    protected String getFormatSign() {
        String formatUrlParams = getFormatUrlParams();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str = getToken() + f2.a.g(x.a()) + "abc123" + formatUrlParams + jCurrentTimeMillis;
        L.d(TAG, "getFormatSign:" + str);
        return MD5Utils.Md5(str).toUpperCase() + "," + jCurrentTimeMillis;
    }

    @NonNull
    protected String getFormatSignNew() {
        String urlParams = getUrlParams();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str = getToken() + f2.a.g(x.a()) + "abc123" + urlParams + jCurrentTimeMillis;
        L.d(TAG, "getFormatSign:" + str);
        return MD5Utils.Md5(str).toUpperCase() + "," + jCurrentTimeMillis;
    }

    protected String getFormatUrlParams() {
        if (BuildConfigBridge.getImpl().isMotorGy()) {
            return getUrlParams();
        }
        return "/v2.0/" + getApiName() + ".json";
    }

    @NonNull
    public String getHttpCacheKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(getApiName());
        sb.append("\n");
        Object obj = this.mContextJSON;
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        return sb.toString();
    }

    @Nullable
    protected HttpErrorListener getHttpErrorListener() {
        return null;
    }

    @NonNull
    public String getHttpHeader() {
        return "X-BIZ=>android" + ContainerUtils.FIELD_DELIMITER + "X-USERID=>" + getUserId(x.a()) + ContainerUtils.FIELD_DELIMITER + "X-SIGN=>" + getSign() + ContainerUtils.FIELD_DELIMITER + "X-TOKEN=>" + getToken() + ContainerUtils.FIELD_DELIMITER + "X-DEVICE=>" + HttpApiUtil.getEncodeXDeviceStr() + ContainerUtils.FIELD_DELIMITER + "X-CLIENT=>" + HttpApiUtil.getEncodeXClientStr();
    }

    protected MessageConvert getMessageConvert() {
        return null;
    }

    @NonNull
    protected OkHttpClient getOkHttpClient() {
        return getOkHttpClient(10);
    }

    protected Request getRequest() {
        JSONObject jSONObject = this.mContextJSON;
        String string = jSONObject != null ? jSONObject.toString() : "{\"context\": {}}";
        if (this.needEncode) {
            string = Base64Encoder.encode(string);
        }
        RequestBody requestBodyBuildRequestBody = isOTACorrelation() ? buildRequestBody(string, getTextPlainMediaType()) : buildRequestBody(string, getApplicationTextMediaType());
        String sign = getSign();
        Request.Builder requestBuilder = getRequestBuilder(sign);
        StringBuilder sb = new StringBuilder();
        sb.append("body:");
        JSONObject jSONObject2 = this.mContextJSON;
        if (jSONObject2 != null) {
            string = jSONObject2.toString();
        }
        sb.append(string);
        L.d(TAG, sb.toString());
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

    protected Request.Builder getRequestBuilder(@NonNull String str) {
        L.d(TAG, "url:" + getURL());
        Request.Builder builderAddHeader = new Request.Builder().url(getURL()).header("X-BIZ", "android").addHeader("X-USERID", getUserId(x.a())).addHeader("X-SIGN", str);
        if (!BuildConfigBridge.getImpl().isStand()) {
            String xProject = getXProject();
            builderAddHeader.addHeader("X-PROJECT", xProject);
            L.d(TAG, "X-PROJECT:" + xProject);
        }
        return builderAddHeader;
    }

    @Deprecated
    protected Request getRequestFormData(String str, List<File> list) {
        String string;
        String str2 = str + getFormatUrlParams();
        String token = getToken();
        L.d(TAG, "url:" + str2);
        JSONObject jSONObject = this.mContextJSON;
        if (jSONObject != null) {
            string = jSONObject.toString();
            L.d(TAG, "body:" + string);
        } else {
            string = "{\"context\": {}}";
        }
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(TtmlNode.TAG_BODY, Base64Encoder.encode(string));
        if (list != null && list.size() > 0) {
            for (File file : list) {
                builderAddFormDataPart.addFormDataPart("file", file.getName(), RequestBody.create(MediaType.parse("image/*"), file));
            }
        }
        String formatSign = getFormatSign();
        Request.Builder builderAddHeader = new Request.Builder().url(str2).header("X-BIZ", "android").addHeader("X-USERID", getUserId(x.a())).addHeader("X-SIGN", formatSign);
        if (!BuildConfigBridge.getImpl().isStand()) {
            String xProject = getXProject();
            builderAddHeader.addHeader("X-PROJECT", xProject);
            L.d(TAG, "X-PROJECT:" + xProject);
        }
        L.d(TAG, "X-SIGN:" + formatSign);
        builderAddHeader.addHeader("X-TOKEN", token);
        L.d(TAG, "X-TOKEN:" + token);
        builderAddHeader.addHeader("X-LANGUAGE", f2.a.h(x.a()));
        String encodeXDeviceStr = HttpApiUtil.getEncodeXDeviceStr();
        builderAddHeader.addHeader("X-DEVICE", encodeXDeviceStr);
        L.d(TAG, "X-DEVICE:" + encodeXDeviceStr);
        String encodeXClientStr = HttpApiUtil.getEncodeXClientStr();
        builderAddHeader.addHeader("X-CLIENT", encodeXClientStr);
        L.d(TAG, "X-CLIENT:" + encodeXClientStr);
        builderAddHeader.post(builderAddFormDataPart.build());
        return builderAddHeader.build();
    }

    @NonNull
    protected String getSign() {
        String urlParams = getUrlParams();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        return MD5Utils.Md5(getToken() + f2.a.g(x.a()) + "abc123" + urlParams + jCurrentTimeMillis).toUpperCase() + "," + jCurrentTimeMillis;
    }

    @NonNull
    protected String getToken() {
        return SpUtil.getString(x.a(), "X-TOKEN", "");
    }

    @NonNull
    protected String getURL() {
        return getBaseUrl() + getUrlParams();
    }

    protected String getUrlParams() {
        return "/" + getVersion() + "/" + getApiName() + ".json";
    }

    protected String getVersion() {
        return BuildConfigBridge.getImpl().isMotorGy() ? "v1.0" : HttpApiUtil.VERSION;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiUtil
    public String getXProject() {
        return BuildConfigBridge.getImpl().isMotorGy() ? BuildConfigBridge.getImpl().getXProject() : super.getXProject();
    }

    public boolean hasValidCache() {
        return tryCachedResponse() != null;
    }

    public boolean isOTACorrelation() {
        return false;
    }

    public boolean isUploadFile() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void post() {
        HttpCache.CacheEntry cacheEntryTryCachedResponse = tryCachedResponse();
        if (cacheEntryTryCachedResponse == null) {
            getOkHttpClient().newCall(getRequest()).enqueue(new JsonCallback());
            return;
        }
        JsonHttpResponseListener jsonHttpResponseListener = this.mListener;
        if (jsonHttpResponseListener != 0) {
            jsonHttpResponseListener.onSuccess(cacheEntryTryCachedResponse.JSonObject, cacheEntryTryCachedResponse.RawString);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void postByForm(String str, List<File> list) {
        HttpCache.CacheEntry cacheEntryTryCachedResponse = tryCachedResponse();
        if (cacheEntryTryCachedResponse == null) {
            getOkHttpClient().newCall(getRequestFormDataNew(list, str)).enqueue(new JsonCallback());
        } else {
            JsonHttpResponseListener jsonHttpResponseListener = this.mListener;
            if (jsonHttpResponseListener != 0) {
                jsonHttpResponseListener.onSuccess(cacheEntryTryCachedResponse.JSonObject, cacheEntryTryCachedResponse.RawString);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void postFormData(String str, List<File> list) {
        HttpCache.CacheEntry cacheEntryTryCachedResponse = tryCachedResponse();
        if (cacheEntryTryCachedResponse == null) {
            getOkHttpClient().newCall(getRequestFormData(str, list)).enqueue(new JsonCallback());
        } else {
            JsonHttpResponseListener jsonHttpResponseListener = this.mListener;
            if (jsonHttpResponseListener != 0) {
                jsonHttpResponseListener.onSuccess(cacheEntryTryCachedResponse.JSonObject, cacheEntryTryCachedResponse.RawString);
            }
        }
    }

    public void setBody(JSONObject jSONObject) {
        if (this.mContextJSON == null) {
            this.mContextJSON = new JSONObject();
        }
        this.needEncode = true;
        try {
            this.mContextJSON.put("context", jSONObject);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
    }

    public void setCacheExpire(long j7) {
        this.mCacheExpire = j7;
    }

    public void setCustomBody(JSONObject jSONObject) {
        if (this.mContextJSON == null) {
            this.mContextJSON = new JSONObject();
        }
        this.needEncode = false;
        this.mContextJSON = jSONObject;
    }

    public void setOnJsonHttpResponseListener(@Nullable JsonHttpResponseListener jsonHttpResponseListener) {
        this.mListener = jsonHttpResponseListener;
    }

    @Nullable
    public synchronized String syncPost() {
        HttpCache.CacheEntry cacheEntryTryCachedResponse = tryCachedResponse();
        if (cacheEntryTryCachedResponse != null) {
            return cacheEntryTryCachedResponse.RawString;
        }
        try {
            try {
                Response responseExecute = getOkHttpClient().newCall(getRequest()).execute();
                if (responseExecute != null) {
                    try {
                        if (responseExecute.isSuccessful()) {
                            ResponseBody responseBodyBody = responseExecute.body();
                            String strString = responseBodyBody == null ? "" : responseBodyBody.string();
                            L.d(TAG, getApiName() + " response body:" + strString);
                            JSONObject jSONObject = new JSONObject(strString);
                            if (jSONObject.has(CrashHianalyticsData.MESSAGE) && !"OK".equals(jSONObject.optString(CrashHianalyticsData.MESSAGE))) {
                                L.e(getApiName(), strString);
                                k.a(new Exception(strString));
                                responseExecute.close();
                                return null;
                            }
                            if (!jSONObject.has("code") || jSONObject.getInt("code") != 0) {
                                responseExecute.close();
                                return null;
                            }
                            if (this.mCacheExpire > 0) {
                                HttpCache.getInstance().put(this, this.mCacheExpire, null, strString);
                            }
                            responseExecute.close();
                            return strString;
                        }
                    } catch (Throwable th) {
                        try {
                            responseExecute.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (responseExecute != null) {
                    responseExecute.close();
                }
                return null;
            } catch (Exception e7) {
                L.e(TAG, e7);
                k.a(e7);
            }
        } catch (SocketTimeoutException | UnknownHostException unused) {
        }
    }

    protected HttpCache.CacheEntry tryCachedResponse() {
        if (this.mCacheExpire > 0) {
            return HttpCache.getInstance().get(this);
        }
        return null;
    }

    @NonNull
    protected static OkHttpClient getOkHttpClient(int i7) {
        if (sClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            long j7 = i7;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            sClient = builder.connectTimeout(j7, timeUnit).writeTimeout(10L, timeUnit).readTimeout(10L, timeUnit).build();
        }
        return sClient;
    }

    public void setBody(String str) {
        try {
            setBody(new JSONObject(str));
        } catch (Throwable th) {
            L.e(TAG, th);
        }
    }

    public void setBody(R r6) {
        setBody(GsonUtils.toJson(r6));
    }

    public void setBody(BaseRequest baseRequest) {
        try {
            setBody(GsonUtils.toJson(baseRequest));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
