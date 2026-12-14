package k3;

import com.blankj.utilcode.util.AppUtils;
import j$.net.URLDecoder;
import j3.e;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.utils.CarbitSignature;
import net.easyconn.carman.utils.EcBase64Encoder;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.UrlEncoderUtils;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements Interceptor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0230a f48691d = new C0230a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f48692a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f48693b = e.Base64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48694c = "C9A97FAED19F55BA430F586122E86E10";

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    public static final class C0230a {
        public /* synthetic */ C0230a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0230a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48695a;

        static {
            int[] iArr = new int[e.valuesCustom().length];
            iArr[e.AES.ordinal()] = 1;
            f48695a = iArr;
        }
    }

    private final String a(Charset charset) {
        String strValueOf = String.valueOf(charset);
        int iA0 = StringsKt__StringsKt.a0(strValueOf, "[", 0, false, 6, null);
        if (iA0 == -1) {
            return strValueOf;
        }
        String strSubstring = strValueOf.substring(iA0 + 1, strValueOf.length() - 1);
        Intrinsics.i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final e b() {
        return this.f48693b;
    }

    public final String c() throws Exception {
        HashMap map = new HashMap();
        String appPackageName = AppUtils.getAppPackageName();
        Intrinsics.i(appPackageName, "getAppPackageName()");
        map.put("package_name", appPackageName);
        String appVersionName = AppUtils.getAppVersionName();
        Intrinsics.i(appVersionName, "getAppVersionName()");
        map.put("version_name", appVersionName);
        map.put("version_code", Integer.valueOf(AppUtils.getAppVersionCode()));
        map.put("build_number", "");
        map.put("channel", "");
        if (b.f48695a[this.f48693b.ordinal()] == 1) {
            String strAesEncrypt = CarbitSignature.aesEncrypt(this.f48694c, GsonUtils.toJson(map));
            Intrinsics.i(strAesEncrypt, "{\n                    CarbitSignature.aesEncrypt(aesKey, GsonUtils.toJson(map))\n                }");
            return strAesEncrypt;
        }
        String strEncode = EcBase64Encoder.encode(GsonUtils.toJson(map));
        Intrinsics.i(strEncode, "{\n                    EcBase64Encoder.encode(GsonUtils.toJson(map))\n                }");
        return strEncode;
    }

    public final String d() {
        try {
            HashMap map = new HashMap();
            map.put("imei", this.f48692a);
            return b.f48695a[this.f48693b.ordinal()] == 1 ? CarbitSignature.aesEncrypt(this.f48694c, GsonUtils.toJson(map)) : EcBase64Encoder.encode(GsonUtils.toJson(map));
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public final String e(String path, String token, String appKey) {
        Intrinsics.j(path, "path");
        Intrinsics.j(token, "token");
        Intrinsics.j(appKey, "appKey");
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        String str = token + this.f48692a + appKey + path + jCurrentTimeMillis;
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

    public final String f(Request request) {
        Intrinsics.j(request, "request");
        try {
            RequestBody requestBodyBody = request.newBuilder().build().body();
            if (requestBodyBody == null) {
                return null;
            }
            f fVar = new f();
            requestBodyBody.writeTo(fVar);
            Charset charsetForName = Charset.forName("UTF-8");
            MediaType mediaTypeContentType = requestBodyBody.getContentType();
            if (mediaTypeContentType != null) {
                charsetForName = mediaTypeContentType.charset(charsetForName);
            }
            Intrinsics.g(charsetForName);
            String strM = fVar.M(charsetForName);
            if (UrlEncoderUtils.hasUrlEncoded(strM)) {
                strM = URLDecoder.decode(strM, a(charsetForName));
                Intrinsics.i(strM, "decode(json, convertCharset(charset))");
            }
            return strM;
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public final void g(String str) {
        Intrinsics.j(str, "<set-?>");
        this.f48692a = str;
    }
}
