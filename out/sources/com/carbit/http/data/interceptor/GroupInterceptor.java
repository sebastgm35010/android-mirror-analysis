package com.carbit.http.data.interceptor;

import android.text.TextUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.http.data.interceptor.logging.Printer;
import com.carbit.http.util.CarbitSignature;
import com.carbit.http.util.StandardSignature;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/carbit/http/data/interceptor/GroupInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupInterceptor implements Interceptor {

    @NotNull
    public static final String TAG = "GroupInterceptor";

    @NotNull
    public static final String XPROJECT = "X-PROJECT";

    @NotNull
    public static final String XSIGN = "X-SIGN";

    @NotNull
    public static final String XTOKEN = "X-TOKEN";

    @NotNull
    public static final String XUSERID = "X-USERID";

    @NotNull
    public static final String appKey = "abc123";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String baseUrl = "";

    @NotNull
    private static String token = "";

    @NotNull
    private static String project = "";

    @NotNull
    private static String userId = "";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/carbit/http/data/interceptor/GroupInterceptor$Companion;", "", "()V", "TAG", "", "XPROJECT", "XSIGN", "XTOKEN", "XUSERID", "appKey", "baseUrl", "getBaseUrl", "()Ljava/lang/String;", "setBaseUrl", "(Ljava/lang/String;)V", "jsonClient", "getJsonClient", "jsonDevice", "getJsonDevice", "project", "getProject", "setProject", "token", "getToken", "setToken", "userId", "getUserId", "setUserId", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getJsonClient() {
            HashMap map = new HashMap();
            String appPackageName = AppUtils.getAppPackageName();
            Intrinsics.i(appPackageName, "getAppPackageName()");
            map.put("package_name", appPackageName);
            String appVersionName = AppUtils.getAppVersionName();
            Intrinsics.i(appVersionName, "getAppVersionName()");
            map.put("version_name", appVersionName);
            map.put("version_code", Integer.valueOf(AppUtils.getAppVersionCode()));
            map.put("build_number", "Carbit Map");
            map.put("channel", "");
            if (CarbitInterceptor.encodeType.equals("carbit_map")) {
                String strAesEncrypt = CarbitSignature.aesEncrypt(GsonUtils.toJson(map));
                Intrinsics.i(strAesEncrypt, "aesEncrypt(GsonUtils.toJson(map))");
                return strAesEncrypt;
            }
            if (CarbitInterceptor.encodeType.equals("standard")) {
                String strEncode = StandardSignature.encode(GsonUtils.toJson(map));
                Intrinsics.i(strEncode, "encode(GsonUtils.toJson(map))");
                return strEncode;
            }
            String strAesEncryptCommon = CarbitSignature.aesEncryptCommon(GsonUtils.toJson(map));
            Intrinsics.i(strAesEncryptCommon, "aesEncryptCommon(GsonUtils.toJson(map))");
            return strAesEncryptCommon;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getJsonDevice() {
            try {
                HashMap map = new HashMap();
                map.put("imei", CarbitInterceptor.INSTANCE.getImei$module_http_release());
                if (CarbitInterceptor.encodeType.equals("carbit_map")) {
                    return CarbitSignature.aesEncrypt(GsonUtils.toJson(map));
                }
                return CarbitInterceptor.encodeType.equals("standard") ? StandardSignature.encode(GsonUtils.toJson(map)) : CarbitSignature.aesEncryptCommon(GsonUtils.toJson(map));
            } catch (Exception e7) {
                e7.printStackTrace();
                return null;
            }
        }

        @NotNull
        public final String getBaseUrl() {
            return GroupInterceptor.baseUrl;
        }

        @NotNull
        public final String getProject() {
            return GroupInterceptor.project;
        }

        @NotNull
        public final String getToken() {
            return GroupInterceptor.token;
        }

        @NotNull
        public final String getUserId() {
            return GroupInterceptor.userId;
        }

        public final void setBaseUrl(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            GroupInterceptor.baseUrl = str;
        }

        public final void setProject(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            GroupInterceptor.project = str;
        }

        public final void setToken(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            GroupInterceptor.token = str;
        }

        public final void setUserId(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            GroupInterceptor.userId = str;
        }

        private Companion() {
        }
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        RequestBody requestBodyCreate;
        Intrinsics.j(chain, "chain");
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (StringsKt__StringsKt.N(request.url().getUrl(), baseUrl, false, 2, null)) {
            request.url().encodedPath();
            CarbitInterceptor.Companion companion = CarbitInterceptor.INSTANCE;
            String params$module_http_release = companion.parseParams$module_http_release(request);
            if (params$module_http_release != null) {
                Printer.printClearTextRequestBody(params$module_http_release);
                if (TextUtils.equals(CarbitInterceptor.encodeType, "carbit_map")) {
                    RequestBody.Companion companion2 = RequestBody.INSTANCE;
                    String strAesEncrypt = CarbitSignature.aesEncrypt(params$module_http_release);
                    Intrinsics.i(strAesEncrypt, "aesEncrypt(it)");
                    requestBodyCreate = companion2.create(strAesEncrypt, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                } else if (TextUtils.equals(CarbitInterceptor.encodeType, "standard")) {
                    RequestBody.Companion companion3 = RequestBody.INSTANCE;
                    String strEncode = StandardSignature.encode(params$module_http_release);
                    Intrinsics.i(strEncode, "encode(it)");
                    requestBodyCreate = companion3.create(strEncode, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                } else {
                    RequestBody.Companion companion4 = RequestBody.INSTANCE;
                    String strAesEncryptCommon = CarbitSignature.aesEncryptCommon(params$module_http_release);
                    Intrinsics.i(strAesEncryptCommon, "aesEncryptCommon(it)");
                    requestBodyCreate = companion4.create(strAesEncryptCommon, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                }
                builderNewBuilder.post(requestBodyCreate);
            }
            builderNewBuilder.addHeader("X-BIZ", "android");
            String string = Utils.getApp().getResources().getConfiguration().locale.toString();
            Intrinsics.i(string, "getApp().resources.configuration.locale.toString()");
            builderNewBuilder.addHeader("X-LANGUAGE", string);
            Companion companion5 = INSTANCE;
            builderNewBuilder.addHeader("X-CLIENT", companion5.getJsonClient());
            String jsonDevice = companion5.getJsonDevice();
            if (jsonDevice != null) {
                builderNewBuilder.addHeader("X-DEVICE", jsonDevice);
            }
            builderNewBuilder.addHeader("X-TOKEN", token);
            builderNewBuilder.addHeader("X-USERID", userId);
            builderNewBuilder.addHeader("X-PROJECT", project);
            builderNewBuilder.addHeader("X-SIGN", companion.getSign$module_http_release(request.url().encodedPath(), token, "abc123"));
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
