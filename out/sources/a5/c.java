package a5;

import android.app.Activity;
import android.text.TextUtils;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.Random;
import java.util.regex.Pattern;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.api.EasyconnActiveHttp;
import net.easyconn.carman.common.httpapi.model.EasyconnActiveModel;
import net.easyconn.carman.common.httpapi.request.EasyconnActiveRequest;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;
import rx.Observer;
import rx.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public class c implements x4.a.InterfaceC0380a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final char[] f1377h = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d5.a f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w4.a f1379b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Subscription f1381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Activity f1382e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f1384g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Pattern f1383f = Pattern.compile("^[12]\\d{10}$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b5.a f1380c = b5.a.a(x.a());

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f1385a;

        a(e eVar) {
            this.f1385a = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Throwable th, e eVar) {
            c.this.f1378a.y();
            if (th instanceof HttpApiBase.JsonHttpResponseException) {
                HttpApiBase.JsonHttpResponseException jsonHttpResponseException = (HttpApiBase.JsonHttpResponseException) th;
                int code = jsonHttpResponseException.getCode();
                l2.e.c(c.this.f1382e, jsonHttpResponseException.getMessage());
                if (eVar != null) {
                    eVar.a(code);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(String str, e eVar) {
            c.this.f1378a.y();
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("client_info");
                if (eVar == null || jSONObjectOptJSONObject == null) {
                    return;
                }
                eVar.b(jSONObjectOptJSONObject);
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(final Throwable th, String str) {
            Activity activity = c.this.f1382e;
            final e eVar = this.f1385a;
            activity.runOnUiThread(new Runnable() { // from class: a5.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1374b.c(th, eVar);
                }
            });
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(Object obj, final String str) {
            Activity activity = c.this.f1382e;
            final e eVar = this.f1385a;
            activity.runOnUiThread(new Runnable() { // from class: a5.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1371b.d(str, eVar);
                }
            });
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Throwable th) {
            c.this.f1378a.y();
            c.this.f1378a.k(c.this.f1380c.f1753g);
            if (th instanceof HttpApiBase.JsonHttpResponseException) {
                HttpApiBase.JsonHttpResponseException jsonHttpResponseException = (HttpApiBase.JsonHttpResponseException) th;
                jsonHttpResponseException.getCode();
                l2.e.c(c.this.f1382e, jsonHttpResponseException.getMessage());
            } else {
                l2.e.c(c.this.f1382e, "验证码获取失败");
            }
            c.this.p();
            c.this.f1378a.L();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            c.this.f1378a.y();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(final Throwable th, String str) {
            c.this.f1382e.runOnUiThread(new Runnable() { // from class: a5.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1392b.c(th);
                }
            });
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(Object obj, String str) {
            c.this.f1382e.runOnUiThread(new Runnable() { // from class: a5.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1391b.d();
                }
            });
        }
    }

    class d implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EasyconnActiveModel f1389a;

        d(EasyconnActiveModel easyconnActiveModel) {
            this.f1389a = easyconnActiveModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Throwable th) {
            c.this.f1378a.z();
            c.this.f1378a.y();
            if (!(th instanceof HttpApiBase.JsonHttpResponseException)) {
                l2.e.c(c.this.f1382e, "登录失败");
                return;
            }
            HttpApiBase.JsonHttpResponseException jsonHttpResponseException = (HttpApiBase.JsonHttpResponseException) th;
            jsonHttpResponseException.getCode();
            l2.e.c(c.this.f1382e, jsonHttpResponseException.getMessage());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(EasyconnActiveModel easyconnActiveModel) {
            c.this.f1378a.z();
            SpUtil.put(c.this.f1382e, "easyconn_active_phone_num", easyconnActiveModel.phone_num);
            f2.a.k(c.this.f1382e, c.this.f1384g);
            c.this.f1378a.K(true);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(final Throwable th, String str) {
            c.this.f1382e.runOnUiThread(new Runnable() { // from class: a5.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1394b.c(th);
                }
            });
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(Object obj, String str) {
            Activity activity = c.this.f1382e;
            final EasyconnActiveModel easyconnActiveModel = this.f1389a;
            activity.runOnUiThread(new Runnable() { // from class: a5.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1396b.d(easyconnActiveModel);
                }
            });
        }
    }

    public interface e {
        void a(int i7);

        void b(JSONObject jSONObject);
    }

    public c(d5.a aVar, BaseActivity baseActivity) {
        this.f1378a = aVar;
        this.f1379b = new x4.a(baseActivity);
        this.f1382e = baseActivity;
        n();
        this.f1384g = f2.a.g(this.f1382e);
    }

    private String h() {
        String hostAddress = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!(inetAddressNextElement instanceof Inet6Address) && !Protocol.DEFAULT_HOST.equals(inetAddressNextElement.getHostAddress())) {
                        hostAddress = inetAddressNextElement.getHostAddress();
                        break;
                    }
                }
            }
        } catch (SocketException e7) {
            L.i("LoginPresent", e7.getMessage());
        }
        return hostAddress;
    }

    public static String i() {
        Random random = new Random(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        char[] cArr = f1377h;
        sb.append(String.valueOf(cArr[random.nextInt(cArr.length)]));
        sb.append(cArr[random.nextInt(cArr.length)]);
        sb.append(cArr[random.nextInt(cArr.length)]);
        sb.append(cArr[random.nextInt(cArr.length)]);
        return sb.toString();
    }

    private void n() {
        w4.a aVar = this.f1379b;
        if (aVar instanceof x4.a) {
            ((x4.a) aVar).b(this);
        }
    }

    private void o() {
        this.f1378a.J();
        this.f1381d = this.f1379b.a().subscribe(new C0002c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        Subscription subscription = this.f1381d;
        if (subscription == null || subscription.isUnsubscribed()) {
            return;
        }
        this.f1381d.unsubscribe();
        this.f1381d = null;
    }

    public void e(String str, String str2) {
        L.d("LoginPresent", "clickBtnLogin");
        this.f1378a.h();
        this.f1378a.B();
        EasyconnActiveRequest easyconnActiveRequest = new EasyconnActiveRequest();
        easyconnActiveRequest.action = HttpConstants.LOGIN;
        EasyconnActiveModel easyconnActiveModel = new EasyconnActiveModel();
        easyconnActiveModel.captcha = str;
        easyconnActiveModel.ip = h();
        easyconnActiveModel.phone_num = this.f1378a.o();
        easyconnActiveModel.device_id = this.f1384g;
        easyconnActiveModel.remark = str2;
        easyconnActiveRequest.data = easyconnActiveModel;
        EasyconnActiveHttp easyconnActiveHttp = new EasyconnActiveHttp();
        easyconnActiveHttp.setBody(easyconnActiveRequest);
        easyconnActiveHttp.setOnJsonHttpResponseListener(new d(easyconnActiveModel));
        easyconnActiveHttp.post();
    }

    public void f() {
        p();
    }

    public void g(e eVar) {
        String string = SpUtil.getString(this.f1382e, "easyconn_active_phone_num", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        EasyconnActiveRequest easyconnActiveRequest = new EasyconnActiveRequest();
        easyconnActiveRequest.action = "get-status";
        EasyconnActiveModel easyconnActiveModel = new EasyconnActiveModel();
        easyconnActiveModel.phone_num = string;
        easyconnActiveModel.device_id = this.f1384g;
        easyconnActiveRequest.data = easyconnActiveModel;
        EasyconnActiveHttp easyconnActiveHttp = new EasyconnActiveHttp();
        easyconnActiveHttp.setBody(easyconnActiveRequest);
        easyconnActiveHttp.setOnJsonHttpResponseListener(new a(eVar));
        easyconnActiveHttp.post();
        this.f1378a.h();
    }

    public void j() {
        String[] strArrSplit;
        o();
        String strO = this.f1378a.o();
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        EasyconnActiveRequest easyconnActiveRequest = new EasyconnActiveRequest();
        easyconnActiveRequest.action = "send_captcha";
        String str = strO + "-" + i();
        String str2 = this.f1384g;
        this.f1384g = str;
        if (str2 != null && (strArrSplit = str2.split("-")) != null && strArrSplit.length > 0 && strO.equals(strArrSplit[0])) {
            this.f1384g = str2;
        }
        EasyconnActiveModel easyconnActiveModel = new EasyconnActiveModel();
        easyconnActiveModel.phone_num = strO;
        easyconnActiveModel.device_id = this.f1384g;
        easyconnActiveRequest.data = easyconnActiveModel;
        EasyconnActiveHttp easyconnActiveHttp = new EasyconnActiveHttp();
        easyconnActiveHttp.setBody(easyconnActiveRequest);
        easyconnActiveHttp.setOnJsonHttpResponseListener(new b());
        easyconnActiveHttp.post();
        this.f1378a.h();
    }

    public boolean k(String str) {
        return this.f1383f.matcher(str).matches();
    }

    /* JADX INFO: renamed from: a5.c$c, reason: collision with other inner class name */
    class C0002c implements Observer {
        C0002c() {
        }

        @Override // rx.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Long l6) {
            long jLongValue = 60 - l6.longValue();
            if (jLongValue < 1) {
                c.this.f1378a.L();
                c.this.f1378a.k(c.this.f1380c.f1753g);
                c.this.p();
            } else {
                c.this.f1378a.J();
                c.this.f1378a.k("" + jLongValue);
            }
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            c.this.f1378a.L();
        }

        @Override // rx.Observer
        public void onCompleted() {
        }
    }

    public void l() {
    }

    public void m() {
    }
}
