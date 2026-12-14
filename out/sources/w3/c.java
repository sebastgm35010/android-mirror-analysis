package w3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.j;
import net.easyconn.carman.meter.httpapi.MotorCustomMadeHttp;
import net.easyconn.carman.meter.httpapi.request.MotorCustomMadeRequest;
import net.easyconn.carman.meter.httpapi.response.MotorCustomMadeResponse;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f60791e = "c";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f60792f = x.a().getCacheDir() + "/motofun-custom-logo.png";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f60793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Gson f60794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Semaphore f60795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f60796d;

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HttpApiBase.JsonHttpResponseListener f60798b;

        a(String str, HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener) {
            this.f60797a = str;
            this.f60798b = jsonHttpResponseListener;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(MotorCustomMadeResponse motorCustomMadeResponse, String str) {
            L.d(c.f60791e, "getCustomMade -- onSuccess : " + str);
            c.this.f60793a.put(this.f60797a, motorCustomMadeResponse);
            c.this.f60795c.release();
            c.this.p(motorCustomMadeResponse);
            HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener = this.f60798b;
            if (jsonHttpResponseListener != null) {
                jsonHttpResponseListener.onSuccess(motorCustomMadeResponse, str);
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.e(c.f60791e, "getCustomMade -- onFailure : " + str);
            c.this.q(str);
            c.this.f60795c.release();
            HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener = this.f60798b;
            if (jsonHttpResponseListener != null) {
                jsonHttpResponseListener.onFailure(th, str);
            }
        }
    }

    public interface b {
        void a();
    }

    /* JADX INFO: renamed from: w3.c$c, reason: collision with other inner class name */
    private static class C0377c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f60800a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    public static c h() {
        return C0377c.f60800a;
    }

    private void j(HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener, String str, String str2, String str3) {
        String str4 = f60791e;
        L.d(str4, "getCustomMade");
        String str5 = String.format("%s-%s-%s", str, str2, str3);
        if (!NetUtils.isOpenNetWork(x.a())) {
            L.e(str4, "getCustomMade : no network");
            this.f60795c.release();
            if (jsonHttpResponseListener != null) {
                jsonHttpResponseListener.onFailure(new Throwable("NetWork offline error"), "");
                return;
            }
            return;
        }
        MotorCustomMadeRequest motorCustomMadeRequest = new MotorCustomMadeRequest();
        motorCustomMadeRequest.setModel_id(str);
        motorCustomMadeRequest.setCar_brand(str2);
        motorCustomMadeRequest.setCar_model(str3);
        MotorCustomMadeHttp motorCustomMadeHttp = new MotorCustomMadeHttp();
        motorCustomMadeHttp.setBody(motorCustomMadeRequest);
        motorCustomMadeHttp.setOnJsonHttpResponseListener(new a(str5, jsonHttpResponseListener));
        motorCustomMadeHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(String str, HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener, String str2, String str3, String str4) {
        try {
            if (!this.f60795c.tryAcquire(3L, TimeUnit.SECONDS)) {
                L.e(f60791e, "getResponse : acquire semaphore TimeOut");
                if (jsonHttpResponseListener != null) {
                    jsonHttpResponseListener.onFailure(new Throwable("acquire semaphore TimeOut"), "acquire semaphore TimeOut");
                    return;
                }
                return;
            }
            MotorCustomMadeResponse motorCustomMadeResponse = (MotorCustomMadeResponse) this.f60793a.get(str);
            if (motorCustomMadeResponse == null) {
                j(jsonHttpResponseListener, str2, str3, str4);
                return;
            }
            this.f60795c.release();
            String json = this.f60794b.toJson(motorCustomMadeResponse);
            L.d(f60791e, "getResponse : acquire semaphore succeed and return cache response = " + json);
            if (jsonHttpResponseListener != null) {
                jsonHttpResponseListener.onSuccess(motorCustomMadeResponse, json);
            }
            p(motorCustomMadeResponse);
        } catch (InterruptedException e7) {
            L.e(f60791e, "getCustomMade : " + e7.getMessage());
            if (jsonHttpResponseListener != null) {
                jsonHttpResponseListener.onFailure(e7, e7.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(String str) {
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str).openStream());
            String str2 = f60792f;
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            L.e(f60791e, String.format("logo %s saved to local %s", str, str2));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private void n() {
        synchronized (this.f60796d) {
            try {
                for (b bVar : this.f60796d) {
                    if (bVar != null) {
                        bVar.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(MotorCustomMadeResponse motorCustomMadeResponse) {
        if (motorCustomMadeResponse != null) {
            SpUtil.put(x.a(), "key_motor_custom", this.f60794b.toJson(motorCustomMadeResponse));
            final String index_logo = motorCustomMadeResponse.getCustomer_info().getIndex_logo();
            Runnable runnable = new Runnable() { // from class: w3.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.m(index_logo);
                }
            };
            if (!"".equals(index_logo)) {
                new Thread(runnable).start();
            }
        } else {
            SpUtil.remove(x.a(), "key_motor_custom");
        }
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str) {
        L.d(f60791e, "saveErrorCustomData = " + str);
        if (str != null) {
            SpUtil.remove(x.a(), "key_motor_custom");
        }
        n();
    }

    public MotorCustomMadeResponse i() {
        String string = SpUtil.getString(x.a(), "key_motor_custom", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (MotorCustomMadeResponse) this.f60794b.fromJson(string, MotorCustomMadeResponse.class);
        } catch (JsonSyntaxException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public void k(final HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener, final String str, final String str2, final String str3) {
        final String str4 = String.format("%s-%s-%s", str, str2, str3);
        String str5 = f60791e;
        L.d(str5, "getResponse : key = " + str4);
        MotorCustomMadeResponse motorCustomMadeResponse = (MotorCustomMadeResponse) this.f60793a.get(str4);
        if (motorCustomMadeResponse == null) {
            j.i().f(new Runnable() { // from class: w3.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60784b.l(str4, jsonHttpResponseListener, str, str2, str3);
                }
            });
            return;
        }
        String json = this.f60794b.toJson(motorCustomMadeResponse);
        L.d(str5, "getResponse : return cache response = " + json);
        if (jsonHttpResponseListener != null) {
            jsonHttpResponseListener.onSuccess(motorCustomMadeResponse, json);
        }
        p(motorCustomMadeResponse);
    }

    public void o(b bVar) {
        if (bVar == null || this.f60796d.contains(bVar)) {
            return;
        }
        synchronized (this.f60796d) {
            this.f60796d.add(bVar);
        }
    }

    private c() {
        this.f60793a = Collections.synchronizedMap(new HashMap());
        this.f60794b = new Gson();
        this.f60795c = new Semaphore(1);
        this.f60796d = Collections.synchronizedList(new ArrayList());
    }
}
