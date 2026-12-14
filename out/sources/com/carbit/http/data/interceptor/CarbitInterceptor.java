package com.carbit.http.data.interceptor;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.http.data.RetrofitManager;
import com.carbit.http.data.interceptor.logging.Printer;
import com.carbit.http.util.CarbitSignature;
import com.carbit.http.util.StandardSignature;
import com.carbit.http.util.UrlEncoderUtils;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import j$.net.URLDecoder;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/carbit/http/data/interceptor/CarbitInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CarbitInterceptor implements Interceptor {

    @NotNull
    public static final String AREA = "area";

    @NotNull
    public static final String BLUETOOTH = "bluetooth";

    @NotNull
    public static final String BUILD_NUMBER = "build_number";

    @NotNull
    public static final String CARRIER = "carrier";

    @NotNull
    public static final String CHANNEL = "channel";

    @NotNull
    public static final String DEVICE_ID = "device_id";

    @NotNull
    public static final String IMEI = "imei";

    @NotNull
    public static final String IMSI = "imsi";

    @NotNull
    private static final String LATITUDE = "latitude";

    @NotNull
    private static final String LOCATION = "location";

    @NotNull
    private static final String LONGITUDE = "longitude";

    @NotNull
    public static final String MAC = "mac";

    @NotNull
    public static final String MODEL = "model";

    @NotNull
    public static final String NETWORK = "network";

    @NotNull
    public static final String OS = "OS";

    @NotNull
    public static final String PACKAGE_NAME = "package_name";

    @NotNull
    public static final String PHONE_NUM = "phone_num";

    @NotNull
    public static final String PPI = "ppi";

    @NotNull
    public static final String RESOLUTION = "resolution";

    @NotNull
    public static final String SP_IMEI = "SP_IMEI";

    @NotNull
    public static final String TAG = "CarbitInterceptor";

    @NotNull
    public static final String UUID = "uuid";

    @NotNull
    public static final String VERSION_CODE = "version_code";

    @NotNull
    public static final String VERSION_NAME = "version_name";

    @NotNull
    public static final String XBIZ = "X-BIZ";

    @NotNull
    public static final String XCLIENT = "X-CLIENT";

    @NotNull
    public static final String XDEVICE = "X-DEVICE";

    @NotNull
    public static final String XLANGUAGE = "X-LANGUAGE";

    @NotNull
    public static final String XPROJECT = "X-PROJECT";

    @NotNull
    public static final String XSIGN = "X-SIGN";

    @NotNull
    public static final String XTOKEN = "X-TOKEN";

    @NotNull
    public static final String XUSER = "X-USER";

    @NotNull
    public static final String XUSERID = "X-USERID";

    @NotNull
    public static final String appKey = "abc123";

    @NotNull
    public static final String format = ".json";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static String trackBaseUrl = "";

    @JvmField
    @NotNull
    public static String deviceId = "";

    @JvmField
    @NotNull
    public static String token = "";

    @JvmField
    @NotNull
    public static String userToken = "";

    @JvmField
    @NotNull
    public static String encodeType = "";

    @NotNull
    private static String imei = "";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u00105\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u000107H\u0002J%\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0002\b:J\u0017\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u0010<\u001a\u00020=H\u0000¢\u0006\u0002\b>R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u00020\u00048@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+R\u0016\u00100\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010+R\u0012\u00102\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00103\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/carbit/http/data/interceptor/CarbitInterceptor$Companion;", "", "()V", "AREA", "", "BLUETOOTH", "BUILD_NUMBER", "CARRIER", "CHANNEL", "DEVICE_ID", "IMEI", "IMSI", "LATITUDE", PermissionConstants.LOCATION, "LONGITUDE", "MAC", "MODEL", "NETWORK", "OS", "PACKAGE_NAME", "PHONE_NUM", "PPI", "RESOLUTION", CarbitInterceptor.SP_IMEI, "TAG", "UUID", "VERSION_CODE", "VERSION_NAME", "XBIZ", "XCLIENT", "XDEVICE", "XLANGUAGE", "XPROJECT", "XSIGN", "XTOKEN", "XUSER", "XUSERID", "appKey", "deviceId", "encodeType", "format", "imei", "getImei$module_http_release", "()Ljava/lang/String;", "setImei$module_http_release", "(Ljava/lang/String;)V", "jsonClient", "getJsonClient", "jsonDevice", "getJsonDevice", "token", "trackBaseUrl", "userToken", "convertCharset", "charset", "Ljava/nio/charset/Charset;", "getSign", FileDownloadModel.PATH, "getSign$module_http_release", "parseParams", "request", "Lokhttp3/Request;", "parseParams$module_http_release", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String convertCharset(Charset charset) {
            String strValueOf = String.valueOf(charset);
            int iA0 = StringsKt__StringsKt.a0(strValueOf, "[", 0, false, 6, null);
            if (iA0 == -1) {
                return strValueOf;
            }
            String strSubstring = strValueOf.substring(iA0 + 1, strValueOf.length() - 1);
            Intrinsics.i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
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
            String strAesEncrypt2 = CarbitSignature.aesEncrypt(GsonUtils.toJson(map));
            Intrinsics.i(strAesEncrypt2, "aesEncrypt(GsonUtils.toJson(map))");
            return strAesEncrypt2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getJsonDevice() {
            try {
                HashMap map = new HashMap();
                map.put("imei", getImei$module_http_release());
                if (CarbitInterceptor.encodeType.equals("carbit_map")) {
                    return CarbitSignature.aesEncrypt(GsonUtils.toJson(map));
                }
                return CarbitInterceptor.encodeType.equals("standard") ? StandardSignature.encode(GsonUtils.toJson(map)) : CarbitSignature.aesEncrypt(GsonUtils.toJson(map));
            } catch (Exception e7) {
                e7.printStackTrace();
                return null;
            }
        }

        @NotNull
        public final String getImei$module_http_release() {
            String string = SPUtils.getInstance().getString(CarbitInterceptor.SP_IMEI, null);
            if (string == null || string.length() == 0) {
                string = UUID.randomUUID().toString();
                Intrinsics.i(string, "randomUUID().toString()");
                SPUtils.getInstance().put(CarbitInterceptor.SP_IMEI, string);
            } else {
                Intrinsics.i(string, "{\n                    imei\n                }");
            }
            CarbitInterceptor.imei = string;
            return CarbitInterceptor.imei;
        }

        @SuppressLint({"MissingPermission"})
        @NotNull
        public final String getSign$module_http_release(@NotNull String path, @NotNull String token, @NotNull String appKey) {
            Intrinsics.j(path, "path");
            Intrinsics.j(token, "token");
            Intrinsics.j(appKey, "appKey");
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            String str = token + getImei$module_http_release() + appKey + path + jCurrentTimeMillis;
            L.i(CarbitInterceptor.TAG, Intrinsics.s("Sign:", str));
            StringBuilder sb = new StringBuilder();
            String strMd5 = MD5Utils.Md5(str);
            Intrinsics.i(strMd5, "Md5(s)");
            Locale locale = Locale.getDefault();
            Intrinsics.i(locale, "getDefault()");
            String upperCase = strMd5.toUpperCase(locale);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            sb.append(upperCase);
            sb.append(',');
            sb.append(jCurrentTimeMillis);
            return sb.toString();
        }

        @Nullable
        public final String parseParams$module_http_release(@NotNull Request request) {
            Intrinsics.j(request, "request");
            try {
                RequestBody requestBodyBody = request.newBuilder().build().body();
                if (requestBodyBody == null) {
                    return null;
                }
                f fVar = new f();
                requestBodyBody.writeTo(fVar);
                Charset charsetForName = Charset.forName("UTF-8");
                MediaType contentType = requestBodyBody.get$contentType();
                if (contentType != null) {
                    charsetForName = contentType.charset(charsetForName);
                }
                Intrinsics.g(charsetForName);
                String strM = fVar.M(charsetForName);
                if (UrlEncoderUtils.hasUrlEncoded(strM)) {
                    strM = URLDecoder.decode(strM, convertCharset(charsetForName));
                    Intrinsics.i(strM, "decode(json, convertCharset(charset))");
                }
                return strM;
            } catch (Exception e7) {
                e7.printStackTrace();
                return null;
            }
        }

        public final void setImei$module_http_release(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            CarbitInterceptor.imei = str;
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
        String url = request.url().getUrl();
        String str = RetrofitManager.getsBaseUrl();
        Intrinsics.i(str, "getsBaseUrl()");
        if (m.I(url, str, false, 2, null) || m.I(request.url().getUrl(), trackBaseUrl, false, 2, null)) {
            request.url().encodedPath();
            Companion companion = INSTANCE;
            String params$module_http_release = companion.parseParams$module_http_release(request);
            if (params$module_http_release != null) {
                Printer.printClearTextRequestBody(params$module_http_release);
                if (TextUtils.equals(encodeType, "carbit_map")) {
                    RequestBody.Companion companion2 = RequestBody.INSTANCE;
                    String strAesEncrypt = CarbitSignature.aesEncrypt(params$module_http_release);
                    Intrinsics.i(strAesEncrypt, "aesEncrypt(it)");
                    requestBodyCreate = companion2.create(strAesEncrypt, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                } else if (TextUtils.equals(encodeType, "standard")) {
                    RequestBody.Companion companion3 = RequestBody.INSTANCE;
                    String strEncode = StandardSignature.encode(params$module_http_release);
                    Intrinsics.i(strEncode, "encode(it)");
                    requestBodyCreate = companion3.create(strEncode, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                } else {
                    RequestBody.Companion companion4 = RequestBody.INSTANCE;
                    String strAesEncrypt2 = CarbitSignature.aesEncrypt(params$module_http_release);
                    Intrinsics.i(strAesEncrypt2, "aesEncrypt(it)");
                    requestBodyCreate = companion4.create(strAesEncrypt2, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                }
                builderNewBuilder.post(requestBodyCreate);
            }
            String str2 = StringsKt__StringsKt.N(request.url().getUrl(), "user-track-and-way-point.json", false, 2, null) ? userToken : token;
            builderNewBuilder.addHeader("X-SIGN", companion.getSign$module_http_release(request.url().encodedPath(), str2, "abc123"));
            builderNewBuilder.addHeader("X-TOKEN", str2);
            builderNewBuilder.addHeader("X-BIZ", "android");
            builderNewBuilder.addHeader("X-USERID", "");
            String string = Utils.getApp().getResources().getConfiguration().locale.toString();
            Intrinsics.i(string, "getApp().resources.configuration.locale.toString()");
            builderNewBuilder.addHeader("X-LANGUAGE", string);
            builderNewBuilder.addHeader("X-CLIENT", companion.getJsonClient());
            String jsonDevice = companion.getJsonDevice();
            if (jsonDevice != null) {
                builderNewBuilder.addHeader("X-DEVICE", jsonDevice);
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
