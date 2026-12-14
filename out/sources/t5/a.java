package t5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.common.net.HttpHeaders;
import com.google.maps.android.BuildConfig;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.server.PackageService;
import net.easyconn.server.d;
import net.easyconn.server.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    static Context A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f60227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f60228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    File f60229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f60230d = "##divider##";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Boolean f60231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Boolean f60232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    JSONObject f60233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    JSONObject f60234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List f60235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    t5.b f60236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f60237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f60238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final int f60239m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f60240n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f60241o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final long f60242p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f60243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f60244r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f60245s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f60246t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f60247u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f60248v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f60249w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f60250x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BroadcastReceiver f60251y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Thread.UncaughtExceptionHandler f60252z;

    /* JADX INFO: renamed from: t5.a$a, reason: collision with other inner class name */
    class C0359a extends BroadcastReceiver {

        /* JADX INFO: renamed from: t5.a$a$a, reason: collision with other inner class name */
        class C0360a extends Thread {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f60254b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0360a(String str, Context context) {
                super(str);
                this.f60254b = context;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                L.d("InfoManager", "start downloadThread");
                if (PackageService.f58578f1 != 1) {
                    if (PackageService.f58574b1 == null) {
                        PackageService.f58574b1 = new a(this.f60254b);
                    }
                    if (new File(a.this.f60228b + "/net_easyconn_devicesInfo.json").exists()) {
                        L.d("InfoManager", "file exist");
                        try {
                            JSONObject jSONObject = new JSONObject(t5.c.g(a.this.f60228b + "/net_easyconn_devicesInfo.json"));
                            int iOptInt = jSONObject.optInt("channel");
                            int iOptInt2 = jSONObject.optInt("version_code");
                            int iOptInt3 = jSONObject.optInt("platform");
                            String strOptString = jSONObject.optString("version_name");
                            String strOptString2 = jSONObject.optString("package_name");
                            Thread.sleep(WorkRequest.MIN_BACKOFF_MILLIS);
                            JSONObject jSONObjectE = PackageService.f58574b1.e(null, strOptString2, iOptInt, strOptString, iOptInt2);
                            if (jSONObjectE == null) {
                                L.d("InfoManager", "send error");
                                return;
                            } else if (jSONObjectE.optString("code").equals("0") && jSONObjectE.has("context")) {
                                l.g(iOptInt3 == 0 ? "Easyconnected.apk" : "Easyconnected.zip", jSONObjectE.optJSONObject("context").optJSONObject("client_version"));
                            }
                        } catch (Exception e7) {
                            L.e("InfoManager", e7);
                        }
                    }
                }
                a.this.f60249w = System.currentTimeMillis();
            }
        }

        C0359a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getIntExtra("wifi_state", 1) != 3) {
                a.this.f60238l = false;
                return;
            }
            L.d("InfoManager", "wifi open!");
            a aVar = a.this;
            aVar.f60238l = true;
            aVar.f60227a.sendEmptyMessageDelayed(1, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            a.this.f60227a.sendEmptyMessageDelayed(2, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            if (System.currentTimeMillis() - a.this.f60249w > 60000) {
                new C0360a("wifi_open_thread", context).start();
            }
        }
    }

    class b implements Thread.UncaughtExceptionHandler {
        b() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                String string = th.toString();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Exception in thread '" + thread.getName() + "'" + th + " at ");
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    stringBuffer.append(stackTraceElement.getClassName() + FileUtils.FILE_EXTENSION_SEPARATOR + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")\n");
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject.put("name", string);
                    jSONObject.put(EasyDriveProp.DETAIL, stringBuffer);
                    jSONObject.put(EasyDriveProp.ERROR_LEVEL, 1);
                    jSONObject2.put("data", jSONObject);
                    jSONArray.put(jSONObject2);
                    jSONObject3.put(EasyDriveProp.ERRORS, jSONArray);
                    jSONObject4.put("context", jSONObject3);
                    if (a.this.m(jSONObject4)) {
                        a.this.q(jSONObject4.toString(), Boolean.TRUE);
                    } else {
                        a.this.q(jSONObject4.toString(), Boolean.FALSE);
                    }
                } catch (JSONException e7) {
                    L.e("InfoManager", e7);
                }
            } catch (Exception e8) {
                L.e("InfoManager", e8);
            }
            a.this.f60252z.uncaughtException(thread, th);
        }
    }

    private class c extends Handler {

        /* JADX INFO: renamed from: t5.a$c$a, reason: collision with other inner class name */
        class C0361a extends Thread {
            C0361a(String str) {
                super(str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    a aVar = a.this;
                    if (aVar.f60241o >= 10) {
                        aVar.f60241o = 0;
                        Iterator it = aVar.f60235i.iterator();
                        while (it.hasNext()) {
                            a.this.q(((t5.b) it.next()).b().toString(), Boolean.FALSE);
                        }
                        a.this.f60235i.clear();
                        synchronized (a.this.f60231e) {
                            new File(a.this.f60250x + "/EcStats.json").delete();
                        }
                        return;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= a.this.f60235i.size()) {
                            i7 = -1;
                            break;
                        } else {
                            if (!a.this.l((t5.b) a.this.f60235i.get(i7))) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= (i7 == -1 ? a.this.f60235i.size() : i7)) {
                            break;
                        }
                        a aVar2 = a.this;
                        aVar2.q(((t5.b) aVar2.f60235i.get(i8)).b().toString(), Boolean.TRUE);
                        i8++;
                    }
                    if (i7 != -1) {
                        a aVar3 = a.this;
                        List list = aVar3.f60235i;
                        aVar3.f60235i = list.subList(i7, list.size());
                        File file = new File(a.this.f60250x + "/EcStats.json");
                        int i9 = 0;
                        while (true) {
                            boolean z6 = true;
                            if (i9 >= a.this.f60235i.size()) {
                                break;
                            }
                            if (i9 == 0) {
                                z6 = false;
                            }
                            synchronized (a.this.f60231e) {
                                t5.c.h(file, ((t5.b) a.this.f60235i.get(i9)).b().toString(), z6);
                            }
                            i9++;
                        }
                        a.this.f60227a.sendEmptyMessageDelayed(1, 30000L);
                        a.this.f60241o++;
                    } else {
                        a.this.f60235i.clear();
                        a aVar4 = a.this;
                        aVar4.f60241o = 0;
                        synchronized (aVar4.f60231e) {
                            new File(a.this.f60250x + "/EcStats.json").delete();
                        }
                    }
                    a aVar5 = a.this;
                    t5.b bVar = aVar5.f60236j;
                    if (bVar != null) {
                        aVar5.f60235i.add(bVar);
                        a.this.f60236j = null;
                    }
                    a.this.f60237k = false;
                    return;
                } catch (Exception e7) {
                    L.e("InfoManager", e7);
                }
                L.e("InfoManager", e7);
            }
        }

        class b extends Thread {
            b(String str) {
                super(str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    a aVar = a.this;
                    if (aVar.f60241o >= 10) {
                        aVar.f60241o = 0;
                        a.this.q(t5.c.g(a.this.f60250x + "/EsStats.json"), Boolean.FALSE);
                        synchronized (a.this.f60232f) {
                            new File(a.this.f60250x + "/EsStats.json").delete();
                        }
                        return;
                    }
                    if (!aVar.n()) {
                        a.this.f60227a.sendEmptyMessageDelayed(2, 30000L);
                        a.this.f60241o++;
                        return;
                    }
                    a.this.f60241o = 0;
                    a.this.q(t5.c.g(a.this.f60250x + "/EsStats.json"), Boolean.TRUE);
                    synchronized (a.this.f60232f) {
                        new File(a.this.f60250x + "/EsStats.json").delete();
                    }
                    return;
                } catch (Exception e7) {
                    L.e("InfoManager", e7);
                }
                L.e("InfoManager", e7);
            }
        }

        c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                int i7 = message.what;
                if (i7 == 1) {
                    a.this.f60227a.removeMessages(1);
                    a aVar = a.this;
                    aVar.f60237k = true;
                    if (aVar.f60235i.size() > 20) {
                        a.this.f60235i.clear();
                        return;
                    } else {
                        new C0361a("post_old_ecdata").start();
                        return;
                    }
                }
                if (i7 == 2) {
                    a.this.f60227a.removeMessages(2);
                    new b("post_esdata").start();
                    return;
                }
                if (i7 != 3) {
                    return;
                }
                a aVar2 = a.this;
                aVar2.f60235i.add(aVar2.f60236j);
                synchronized (a.this.f60231e) {
                    File file = new File(a.this.f60250x + "/EcStats.json");
                    t5.c.h(file, a.this.f60236j.f60260a.toString(), file.exists());
                }
                a aVar3 = a.this;
                aVar3.f60236j = null;
                aVar3.f60227a.sendEmptyMessage(1);
            } catch (Exception e7) {
                L.e("InfoManager", e7);
            }
        }
    }

    public a(Context context) {
        Boolean bool = Boolean.TRUE;
        this.f60231e = bool;
        this.f60232f = bool;
        this.f60235i = new ArrayList();
        this.f60237k = false;
        this.f60238l = false;
        this.f60239m = 1;
        this.f60240n = 10;
        this.f60241o = 0;
        this.f60242p = 30000L;
        this.f60243q = 1;
        this.f60244r = 2;
        this.f60245s = 3;
        this.f60246t = " {\n        \"device_id\": \"1234567\",\n        \"model\": \"Samsung I9505 Galaxy S4\",\n        \"resolution\": \"1080x1920\",\n        \"chip\":\"A5\",\n        \"sys_version\": \"wince6.0\",\n        \"mac\": \"1F3D2EF4\",\n        \"imei\": \"490154203237512\",\n        \"imsi\": \"404685505601234\",\n        \"phone_num\": \"13888888888\",\n        \"carrier\": \"cmcc\",\n        \"machine_id\": \"33\",\n        \"bluetooth\": \"4.0\",\n        \"area\": \"wuhan\",\n        \"network\": \"wifi\",\n        \"location\": {\n            \"longitude\": 114.51005,\n            \"latitude\": 30.561933\n        }\n    }";
        this.f60247u = " {\n        \"package_name\": \"" + f2.a.i() + "\",\n        \"version_name\": \"" + f2.a.d() + "\",\n        \"version_code\": \"" + f2.a.c() + "\",\n        \"channel\": \"" + SpUtil.getBuildFlavor(x.a()) + "\"\n    }";
        this.f60248v = 0;
        this.f60249w = System.currentTimeMillis();
        this.f60250x = Environment.getExternalStorageDirectory().getAbsolutePath();
        this.f60251y = new C0359a();
        L.d("InfoManager", "construct EasyConnClientInfoManager");
        A = context;
        this.f60250x = context.getDir("my-bins", 0).getAbsolutePath();
        HandlerThread handlerThread = new HandlerThread("post_stats_info_thread");
        handlerThread.start();
        this.f60227a = new c(handlerThread.getLooper());
        this.f60228b = A.getDir("my-bins", 0).getAbsolutePath();
        k();
        if (this.f60235i.size() >= 1) {
            this.f60227a.sendEmptyMessage(1);
        }
        A.getApplicationContext().registerReceiver(this.f60251y, new IntentFilter("android.net.wifi.WIFI_STATE_CHANGED"));
        if (((WifiManager) A.getSystemService("wifi")).getWifiState() == 3) {
            this.f60238l = true;
            this.f60227a.sendEmptyMessage(1);
        }
        this.f60229c = new File(this.f60228b + "/postLog");
        if ("net.easyconn.server".equalsIgnoreCase(context.getPackageName())) {
            r();
        }
    }

    public static JSONObject g(String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        String string;
        try {
            L.d("InfoManager", "[doPostRequest] start url: " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("POST");
            String strB = net.easyconn.server.a.b(str2);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "gzip");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
            httpURLConnection.setRequestProperty("X-SIGN", i(str, (System.currentTimeMillis() / 1000) + ""));
            httpURLConnection.setRequestProperty("X-BIZ", "yl");
            httpURLConnection.setRequestProperty("X-DEVICE", net.easyconn.server.a.b(str3));
            if (str4 != null) {
                httpURLConnection.setRequestProperty("X-CLIENT", net.easyconn.server.a.b(str4));
            } else {
                httpURLConnection.setRequestProperty("X-CLIENT", str4);
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            Charset charset = StandardCharsets.UTF_8;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, charset);
            outputStreamWriter.write(strB);
            outputStreamWriter.close();
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            L.d("InfoManager", "[doPostRequest] body: " + str2);
            L.d("InfoManager", "[doPostRequest] retHttp: " + responseCode);
            if (responseCode == 200) {
                String headerField = httpURLConnection.getHeaderField(HttpHeaders.CONTENT_ENCODING);
                boolean zEqualsIgnoreCase = (headerField == null || headerField.isEmpty()) ? false : "gzip".equalsIgnoreCase(headerField);
                InputStream inputStream = httpURLConnection.getInputStream();
                InputStreamReader inputStreamReader = zEqualsIgnoreCase ? new InputStreamReader(new GZIPInputStream(new BufferedInputStream(inputStream)), charset) : new InputStreamReader(new BufferedInputStream(inputStream), charset);
                char[] cArr = new char[100];
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    int i7 = inputStreamReader.read(cArr);
                    if (i7 <= 0) {
                        break;
                    }
                    stringBuffer.append(cArr, 0, i7);
                }
                String string2 = stringBuffer.toString();
                inputStreamReader.close();
                L.d("InfoManager", "[doPostRequest] response: " + string2);
                if (TextUtils.isEmpty(string2)) {
                    jSONObject = null;
                    string = null;
                } else {
                    try {
                        jSONObject = new JSONObject(string2);
                        try {
                            string = jSONObject.opt("code").toString();
                        } catch (Exception e7) {
                            e = e7;
                            L.e("InfoManager", e);
                            string = null;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        jSONObject = null;
                    }
                }
                if (string != null && !string.isEmpty() && !string.equals("0") && !string.equals("1001") && !string.equals("1002") && !string.equals("1003") && !string.equals("1004") && !string.equals("1005") && !string.equals("1006") && !string.equals("1007") && !string.equals("1008") && !string.equals("1009") && !string.equals("1010")) {
                    string.equals("1011");
                }
                return jSONObject;
            }
        } catch (Exception e9) {
            L.e("InfoManager", e9);
        }
        return null;
    }

    private static String i(String str, String str2) {
        try {
            String strSubstring = str.substring(d.f58653a.length() - 1);
            return l.p(f2.a.g(A) + "sdil23cop" + strSubstring + str2).toUpperCase() + "," + str2;
        } catch (Exception unused) {
            return "getSign wrong";
        }
    }

    private void k() {
        if (this.f60235i.size() > 20) {
            this.f60235i.clear();
        }
        File file = new File(this.f60250x + "/EcStats.json");
        if (file.exists()) {
            String strG = t5.c.g(this.f60250x + "/EcStats.json");
            if (strG != null) {
                String[] strArrSplit = strG.split("##divider##");
                if (strArrSplit.length > 10) {
                    file.delete();
                    return;
                }
                for (String str : strArrSplit) {
                    t5.b bVarA = t5.b.a(str);
                    if (bVarA != null) {
                        this.f60235i.add(bVarA);
                    }
                }
                if (this.f60235i.isEmpty()) {
                    return;
                }
                List list = this.f60235i;
                t5.b bVar = (t5.b) list.get(list.size() - 1);
                this.f60233g = t5.c.d(A, bVar);
                this.f60234h = bVar.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(t5.b bVar) {
        L.d("InfoManager", "EC postEcData start");
        JSONObject jSONObjectD = t5.c.d(A, bVar);
        JSONObject jSONObjectD2 = bVar.d();
        JSONArray jSONArrayC = bVar.c();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObjectD == null || jSONObjectD2 == null) {
            L.d("InfoManager", "EC postEcData info null");
            return true;
        }
        L.d("InfoManager", "EC postEcData deviceInfo:" + jSONObjectD.toString());
        L.d("InfoManager", "EC postEcData clientInfo:" + jSONObjectD2.toString());
        try {
            jSONObject2.put("ecData", jSONArrayC);
            jSONObject.put("context", jSONObject2);
            JSONObject jSONObjectG = g(d.f58653a + "v1.0/yl-record.json", jSONObject.toString(), jSONObjectD.toString(), jSONObjectD2.toString());
            if (jSONObjectG == null) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(jSONObjectG.optInt("code"));
            sb.append("");
            return sb.toString().equals("0");
        } catch (JSONException e7) {
            L.e("InfoManager", e7);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        L.d("InfoManager", "ES postEsData start");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strG = t5.c.g(this.f60250x + "/EsStats.json");
        if (strG == null) {
            return true;
        }
        try {
            jSONObject2.put("ecServerData", t5.c.a(strG).optJSONObject("context").optJSONArray("ecServerData"));
            jSONObject.put("context", jSONObject2);
            JSONObject jSONObjectG = g(d.f58653a + "v1.0/yl-record.json", jSONObject.toString(), t5.c.d(A, null).toString(), t5.c.c(A).toString());
            if (jSONObjectG == null) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(jSONObjectG.optInt("code"));
            sb.append("");
            return sb.toString().equals("0");
        } catch (JSONException e7) {
            L.e("InfoManager", e7);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str, Boolean bool) {
        int i7 = this.f60248v + 1;
        this.f60248v = i7;
        if (i7 > 500) {
            this.f60229c.delete();
            this.f60248v = 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nPost action finish at :");
        sb.append(System.currentTimeMillis());
        if (bool.booleanValue()) {
            sb.append(", result : SUCCESS.\n");
        } else {
            sb.append(", result : FAIL..\n");
        }
        t5.c.h(this.f60229c, "\n" + str + sb.toString(), true);
    }

    private void r() {
        this.f60252z = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new b());
    }

    public JSONObject d() {
        try {
            L.d("InfoManager", " checkBlackList start");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("context", BuildConfig.TRAVIS);
            JSONObject jSONObjectG = g(d.f58653a + "v1.0/yl-eco-black-list.json", jSONObject.toString(), t5.c.d(A, null).toString(), t5.c.c(A).toString());
            if (jSONObjectG == null) {
                return null;
            }
            if ((jSONObjectG.optInt("code") + "").equals("0")) {
                return jSONObjectG;
            }
            return null;
        } catch (JSONException e7) {
            L.e("InfoManager", e7);
            return null;
        }
    }

    public JSONObject e(t5.b bVar, String str, int i7, String str2, int i8) {
        JSONObject jSONObjectOptJSONObject;
        try {
            L.d("InfoManager", " checkECupdate() start");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("package_name", str);
            jSONObject.put("channel", i7);
            jSONObject.put("version_code", i8);
            jSONObject.put("version_name", str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("context", jSONObject);
            JSONObject jSONObjectG = g(d.f58653a + "v1.0/yl-ec-check-for-update.json", jSONObject2.toString(), t5.c.d(A, bVar).toString(), t5.c.c(A).toString());
            if (jSONObjectG == null) {
                return null;
            }
            if (!(jSONObjectG.optInt("code") + "").equals("0")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectG.optJSONObject("context");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("client_version")) != null) {
                String strOptString = jSONObjectOptJSONObject.optString("file_url");
                if (strOptString.length() > 0 && strOptString.startsWith("http:")) {
                    jSONObjectOptJSONObject.put("file_url", strOptString.replace("http:", "https:"));
                    L.d("InfoManager", " checkECupdate() change file_url https: " + jSONObjectG);
                }
            }
            return jSONObjectG;
        } catch (Exception e7) {
            L.e("InfoManager", e7);
            return null;
        }
    }

    public String f(JSONObject jSONObject) {
        try {
            String strOptString = g(d.f58653a + "v1.0/yl-check-uuid.json", jSONObject.toString(), this.f60233g.toString(), this.f60234h.toString()).optJSONObject("context").optString("checked");
            return strOptString != null ? strOptString : "error";
        } catch (Exception unused) {
        }
    }

    public JSONObject h() {
        try {
            L.d("InfoManager", " getMachineCfg start");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("context", BuildConfig.TRAVIS);
            JSONObject jSONObjectG = g(d.f58653a + "v1.0/yl-config.json", jSONObject.toString(), t5.c.d(A, null).toString(), t5.c.c(A).toString());
            if (jSONObjectG == null) {
                return null;
            }
            if ((jSONObjectG.optInt("code") + "").equals("0")) {
                return jSONObjectG;
            }
            return null;
        } catch (Exception e7) {
            L.e("InfoManager", e7);
            return null;
        }
    }

    public void j(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        File file = new File(this.f60250x + "/EsStats.json");
        synchronized (this.f60232f) {
            try {
                if (!file.exists()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(EasyDriveProp.ACTIONS, jSONArray);
                    t5.c.h(file, jSONObject2.toString(), false);
                } else if (str.equals("startConnecting")) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(jSONObject);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(EasyDriveProp.ACTIONS, jSONArray2);
                    t5.c.h(file, t5.c.g(this.f60250x + "/EsStats.json") + "," + jSONObject3.toString(), false);
                } else {
                    String strG = t5.c.g(this.f60250x + "/EsStats.json");
                    StringBuffer stringBuffer = new StringBuffer(strG);
                    stringBuffer.insert(strG.lastIndexOf("]"), "," + jSONObject.toString());
                    t5.c.h(file, stringBuffer.toString(), false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = this.f60233g;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject(this.f60246t);
            }
            JSONObject jSONObject3 = this.f60234h;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject(this.f60247u);
            }
            if (jSONObject == null) {
                return true;
            }
            JSONObject jSONObjectG = g(d.f58653a + "v1.0/yl-error-report.json", jSONObject.toString(), jSONObject2.toString(), jSONObject3.toString());
            if (jSONObjectG == null) {
                return false;
            }
            if ((jSONObjectG.optInt("code") + "").equals("0")) {
                L.d("InfoManager", "post success , data:" + jSONObject.toString());
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void o(String str) {
        t5.b bVarA = t5.b.a(str);
        this.f60236j = bVarA;
        if (bVarA != null) {
            this.f60233g = t5.c.d(A, bVarA);
            this.f60234h = this.f60236j.d();
            this.f60227a.sendEmptyMessage(3);
        }
    }

    public void p() {
        c cVar = this.f60227a;
        if (cVar != null) {
            cVar.getLooper().quit();
        }
        if (this.f60251y != null) {
            A.getApplicationContext().unregisterReceiver(this.f60251y);
            this.f60251y = null;
        }
    }
}
