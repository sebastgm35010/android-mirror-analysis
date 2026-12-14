package k3;

import j3.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.CarbitSignature;
import net.easyconn.carman.utils.EcBase64Encoder;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends k3.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f48696g = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48697e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f48698f = "";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48699a;

        static {
            int[] iArr = new int[e.valuesCustom().length];
            iArr[e.AES.ordinal()] = 1;
            f48699a = iArr;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        RequestBody requestBodyCreate;
        Intrinsics.j(chain, "chain");
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (StringsKt__StringsKt.N(request.url().getUrl(), "carbit.cn", false, 2, null) && !StringsKt__StringsKt.N(request.url().getUrl(), "talkiesdk", false, 2, null)) {
            request.url().encodedPath();
            String strF = f(request);
            if (strF != null) {
                l3.e.h(strF);
                if (b.f48699a[b().ordinal()] == 1) {
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    String strAesEncrypt = CarbitSignature.aesEncrypt(strF);
                    Intrinsics.i(strAesEncrypt, "aesEncrypt(it)");
                    requestBodyCreate = companion.create(strAesEncrypt, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                } else {
                    RequestBody.Companion companion2 = RequestBody.INSTANCE;
                    String strEncode = EcBase64Encoder.encode(strF);
                    Intrinsics.i(strEncode, "encode(it)");
                    requestBodyCreate = companion2.create(strEncode, MediaType.INSTANCE.parse("text/plain; charset=utf-8"));
                }
                builderNewBuilder.post(requestBodyCreate);
            }
            builderNewBuilder.addHeader("X-SIGN", e(request.url().encodedPath(), this.f48697e, "abc123"));
            builderNewBuilder.addHeader("X-TOKEN", this.f48697e);
            builderNewBuilder.addHeader("X-BIZ", "android");
            builderNewBuilder.addHeader("X-USERID", "");
            String string = x.a().getResources().getConfiguration().locale.toString();
            Intrinsics.i(string, "getInstance().resources.configuration.locale.toString()");
            builderNewBuilder.addHeader("X-LANGUAGE", string);
            builderNewBuilder.addHeader("X-CLIENT", c());
            String strD = d();
            if (strD != null) {
                builderNewBuilder.addHeader("X-DEVICE", strD);
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
