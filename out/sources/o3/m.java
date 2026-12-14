package o3;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.work.WorkRequest;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.common.httpapi.HttpApiUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f59123c = new AtomicInteger(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f59124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f59125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f59126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Executor f59127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Handler f59128h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f59129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f59130b;

    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: private */
        public void c(final int i7, final String str, final Throwable th) {
            m.f59128h.post(new Runnable() { // from class: o3.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59119b.g(i7, str, th);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(final JSONObject jSONObject) {
            m.f59128h.post(new Runnable() { // from class: o3.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59117b.h(jSONObject);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public abstract void g(int i7, String str, Throwable th);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public abstract void h(JSONObject jSONObject);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f59124d = iAvailableProcessors;
        int i7 = iAvailableProcessors * 2;
        f59125e = i7;
        int i8 = iAvailableProcessors * 4;
        f59126f = i8;
        f59127g = new ThreadPoolExecutor(i7, i8, 0L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: o3.j
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return m.h(runnable);
            }
        });
        f59128h = new Handler(Looper.getMainLooper());
    }

    m(Context context) {
        this.f59129a = context.getApplicationContext();
    }

    private void d(int i7, String str, Throwable th) {
        a aVar = this.f59130b;
        if (aVar != null) {
            aVar.c(i7, str, th);
        }
    }

    private void e(JSONObject jSONObject) {
        a aVar = this.f59130b;
        if (aVar != null) {
            aVar.d(jSONObject);
        }
    }

    private String f(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str2 = h.b(this.f59129a) + "abc123" + ("/v3.3.3/" + str + ".json") + jCurrentTimeMillis;
        t3.h.d("Sign:" + str2);
        return t3.j.a(str2).toUpperCase() + "," + jCurrentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, String str2, JSONObject jSONObject, int i7) {
        try {
            String str3 = String.format("%s/%s/%s%s", str, HttpApiUtil.VERSION, str2, ".json");
            t3.h.d("url:" + str3);
            t3.h.d("body:" + jSONObject);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(i7);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/text");
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
            httpURLConnection.setRequestProperty("X-BIZ", "android");
            httpURLConnection.setRequestProperty("X-CLIENT", t3.b.a(h.e(this.f59129a).toString()));
            httpURLConnection.setRequestProperty("X-DEVICE", t3.b.a(h.f(this.f59129a).toString()));
            httpURLConnection.setRequestProperty("X-PROJECT", h.g(this.f59129a));
            httpURLConnection.setRequestProperty("X-SIGN", f(str2));
            for (Map.Entry<String, List<String>> entry : httpURLConnection.getRequestProperties().entrySet()) {
                t3.h.d(entry.getKey() + ":" + entry.getValue());
            }
            httpURLConnection.connect();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), StandardCharsets.UTF_8);
            outputStreamWriter.write(t3.b.a(jSONObject.toString()));
            outputStreamWriter.close();
            int responseCode = httpURLConnection.getResponseCode();
            t3.h.a("responseCode: " + responseCode);
            if (responseCode != 200) {
                d(responseCode, "response code error", null);
                return;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i8 = inputStream.read(bArr);
                if (i8 == -1) {
                    break;
                } else {
                    byteArrayOutputStream.write(bArr, 0, i8);
                }
            }
            String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            t3.h.a("response: " + string);
            inputStream.close();
            byteArrayOutputStream.close();
            JSONObject jSONObject2 = new JSONObject(string);
            int iOptInt = jSONObject2.optInt("code");
            if (iOptInt == 0) {
                e(jSONObject2);
            } else {
                d(iOptInt, jSONObject2.optString(CrashHianalyticsData.MESSAGE), null);
            }
        } catch (Exception e7) {
            t3.h.b("request error:" + e7);
            d(-200001, e7.getMessage(), e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread h(Runnable runnable) {
        return new Thread(runnable, "Http-" + f59123c.getAndIncrement());
    }

    void i(final String str, final String str2, final JSONObject jSONObject, long j7) {
        if (j7 < 0 || j7 > WorkRequest.MIN_BACKOFF_MILLIS) {
            j7 = 3000;
        }
        final int i7 = (int) j7;
        f59127g.execute(new Runnable() { // from class: o3.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f59112b.g(str, str2, jSONObject, i7);
            }
        });
    }

    void j(String str, JSONObject jSONObject) {
        k(str, jSONObject, 3000L);
    }

    void k(String str, JSONObject jSONObject, long j7) {
        i(h.a(), str, jSONObject, j7);
    }

    void l(a aVar) {
        this.f59130b = aVar;
    }
}
