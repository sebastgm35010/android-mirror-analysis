package l3;

import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes7.dex */
public class d implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f53328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f53329b;

    public static class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static String f53330g = "LoggingI";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f53331a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f53333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f53334d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f53332b = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private l3.b f53335e = l3.b.BASIC;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Headers.Builder f53336f = new Headers.Builder();

        public d b() {
            return new d(this);
        }

        Headers c() {
            return this.f53336f.build();
        }

        l3.b d() {
            return this.f53335e;
        }

        c e() {
            return null;
        }

        String f(boolean z6) {
            if (z6) {
                return TextUtils.isEmpty(this.f53333c) ? f53330g : this.f53333c;
            }
            return TextUtils.isEmpty(this.f53334d) ? f53330g : this.f53334d;
        }

        int g() {
            return this.f53332b;
        }

        public b h(int i7) {
            this.f53332b = i7;
            return this;
        }

        public b i(boolean z6) {
            this.f53331a = true;
            return this;
        }

        public b j(String str) {
            this.f53333c = str;
            return this;
        }

        public b k(String str) {
            this.f53334d = str;
            return this;
        }

        public b l(l3.b bVar) {
            this.f53335e = bVar;
            return this;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (this.f53329b.c().size() > 0) {
            Headers headers = request.headers();
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(this.f53329b.c());
            for (String str : headers.names()) {
                builderNewBuilder.addHeader(str, headers.get(str));
            }
            request = builderNewBuilder.build();
        }
        if (!this.f53328a || this.f53329b.d() == l3.b.NONE) {
            return chain.proceed(request);
        }
        MediaType contentType = request.body() != null ? request.body().getContentType() : null;
        String strSubtype = contentType != null ? contentType.subtype() : null;
        if (strSubtype == null || !(strSubtype.contains("json") || strSubtype.contains("text") || strSubtype.contains("xml") || strSubtype.contains("plain") || strSubtype.contains("html"))) {
            e.i(this.f53329b, request);
        } else {
            e.k(this.f53329b, request);
        }
        long jNanoTime = System.nanoTime();
        Response responseProceed = chain.proceed(request);
        List<String> listEncodedPathSegments = request.url().encodedPathSegments();
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
        String string = responseProceed.headers().toString();
        int iCode = responseProceed.code();
        boolean zIsSuccessful = responseProceed.isSuccessful();
        ResponseBody responseBodyBody = responseProceed.body();
        MediaType mediaType = responseBodyBody.get$contentType();
        String strSubtype2 = mediaType != null ? mediaType.subtype() : null;
        if (strSubtype2 == null || !(strSubtype2.contains("json") || strSubtype2.contains("xml") || strSubtype2.contains("plain") || strSubtype2.contains("html"))) {
            e.j(this.f53329b, millis, zIsSuccessful, iCode, string, listEncodedPathSegments);
            return responseProceed;
        }
        String strString = responseBodyBody.string();
        e.l(this.f53329b, millis, zIsSuccessful, iCode, string, e.c(strString), listEncodedPathSegments);
        return responseProceed.newBuilder().body(ResponseBody.create(mediaType, strString)).build();
    }

    private d(b bVar) {
        this.f53329b = bVar;
        this.f53328a = bVar.f53331a;
    }
}
