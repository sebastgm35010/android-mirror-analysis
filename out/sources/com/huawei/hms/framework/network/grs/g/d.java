package com.huawei.hms.framework.network.grs.g;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f43273o = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, List<String>> f43274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f43275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f43277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f43278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f43279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f43280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f43281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f43282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f43283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f43284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f43285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Exception f43286m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f43287n;

    public d(int i7, Map<String, List<String>> map, byte[] bArr, long j7) {
        this.f43281h = 2;
        this.f43282i = 9001;
        this.f43283j = "";
        this.f43284k = 0L;
        this.f43285l = "";
        this.f43276c = i7;
        this.f43274a = map;
        this.f43275b = ByteBuffer.wrap(bArr).array();
        this.f43277d = j7;
        s();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    private void p() {
        int i7;
        if (m()) {
            Logger.i(f43273o, "GRSSDK get httpcode{304} not any changed.");
            c(1);
            return;
        }
        if (!o()) {
            Logger.i(f43273o, "GRSSDK parse server body all failed.");
            c(2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(StringUtils.byte2Str(this.f43275b));
            if (jSONObject.has("isSuccess")) {
                if (jSONObject.getInt("isSuccess") == 1) {
                    i7 = 1;
                } else {
                    i7 = 2;
                }
            } else if (!jSONObject.has("resultCode")) {
                Logger.e(f43273o, "sth. wrong because server errorcode's key.");
                i7 = -1;
            } else if (jSONObject.getInt("resultCode") == 0) {
                i7 = 1;
            } else {
                i7 = 2;
            }
            if (i7 != 1 && jSONObject.has("services")) {
                i7 = 0;
            }
            c(i7);
            if (i7 == 1 || i7 == 0) {
                f(jSONObject.has("services") ? jSONObject.getJSONObject("services").toString() : "");
                e(jSONObject.has("errorList") ? jSONObject.getJSONObject("errorList").toString() : "");
            } else {
                b(jSONObject.has("errorCode") ? jSONObject.getInt("errorCode") : 9001);
                d(jSONObject.has("errorDesc") ? jSONObject.getString("errorDesc") : "");
            }
        } catch (JSONException e7) {
            Logger.w(f43273o, "GrsResponse GrsResponse(String result) JSONException: %s", StringUtils.anonymizeMessage(e7.getMessage()));
            c(2);
        }
    }

    private void q() {
        if (o() || n() || m()) {
            Map<String, String> mapR = r();
            if (mapR.size() <= 0) {
                Logger.w(f43273o, "parseHeader {headers.size() <= 0}");
                return;
            }
            try {
                if (o() || m()) {
                    b(mapR);
                    a(mapR);
                }
                if (n()) {
                    c(mapR);
                }
            } catch (JSONException e7) {
                Logger.w(f43273o, "parseHeader catch JSONException: %s", StringUtils.anonymizeMessage(e7.getMessage()));
            }
        }
    }

    private Map<String, String> r() {
        HashMap map = new HashMap(16);
        Map<String, List<String>> map2 = this.f43274a;
        if (map2 == null || map2.size() <= 0) {
            Logger.v(f43273o, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return map;
        }
        for (Map.Entry<String, List<String>> entry : this.f43274a.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                map.put(key, it.next());
            }
        }
        return map;
    }

    private void s() {
        q();
        p();
    }

    public String a() {
        return this.f43283j;
    }

    public int b() {
        return this.f43276c;
    }

    public int c() {
        return this.f43282i;
    }

    public Exception d() {
        return this.f43286m;
    }

    public String e() {
        return this.f43285l;
    }

    public int f() {
        return this.f43281h;
    }

    public long g() {
        return this.f43279f;
    }

    public long h() {
        return this.f43278e;
    }

    public long i() {
        return this.f43277d;
    }

    public String j() {
        return this.f43280g;
    }

    public long k() {
        return this.f43284k;
    }

    public String l() {
        return this.f43287n;
    }

    public boolean m() {
        return this.f43276c == 304;
    }

    public boolean n() {
        return this.f43276c == 503;
    }

    public boolean o() {
        return this.f43276c == 200;
    }

    public d(Exception exc, long j7) {
        this.f43276c = 0;
        this.f43281h = 2;
        this.f43282i = 9001;
        this.f43283j = "";
        this.f43284k = 0L;
        this.f43285l = "";
        this.f43286m = exc;
        this.f43277d = j7;
    }

    private void b(int i7) {
        this.f43282i = i7;
    }

    private void c(int i7) {
        this.f43281h = i7;
    }

    private void d(String str) {
    }

    private void e(String str) {
    }

    private void f(String str) {
        this.f43280g = str;
    }

    public void a(int i7) {
    }

    private void c(long j7) {
        this.f43284k = j7;
    }

    public void a(long j7) {
        this.f43279f = j7;
    }

    public void b(long j7) {
        this.f43278e = j7;
    }

    private void c(String str) {
        this.f43283j = str;
    }

    public void a(String str) {
        this.f43285l = str;
    }

    public void b(String str) {
        this.f43287n = str;
    }

    private void a(Map<String, String> map) {
        String str;
        String str2;
        if (map.containsKey(HttpHeaders.ETAG)) {
            String str3 = map.get(HttpHeaders.ETAG);
            if (!TextUtils.isEmpty(str3)) {
                Logger.i(f43273o, "success get Etag from server");
                a(str3);
                return;
            } else {
                str = f43273o;
                str2 = "The Response Heads Etag is Empty";
            }
        } else {
            str = f43273o;
            str2 = "Response Heads has not Etag";
        }
        Logger.i(str, str2);
    }

    private void b(Map<String, String> map) {
        long time;
        if (map.containsKey(HttpHeaders.CACHE_CONTROL)) {
            String str = map.get(HttpHeaders.CACHE_CONTROL);
            if (TextUtils.isEmpty(str) || !str.contains("max-age=")) {
                time = 0;
            } else {
                try {
                    time = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                    try {
                        Logger.v(f43273o, "Cache-Control value{%s}", Long.valueOf(time));
                    } catch (NumberFormatException e7) {
                        e = e7;
                        Logger.w(f43273o, "getExpireTime addHeadersToResult NumberFormatException", e);
                    }
                } catch (NumberFormatException e8) {
                    e = e8;
                    time = 0;
                }
            }
        } else {
            if (map.containsKey(HttpHeaders.EXPIRES)) {
                String str2 = map.get(HttpHeaders.EXPIRES);
                Logger.v(f43273o, "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = map.containsKey(HttpHeaders.DATE) ? map.get(HttpHeaders.DATE) : null;
                try {
                    time = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e9) {
                    Logger.w(f43273o, "getExpireTime ParseException.", e9);
                    time = 0;
                }
            } else {
                Logger.i(f43273o, "response headers neither contains Cache-Control nor Expires.");
            }
            time = 0;
        }
        if (time <= 0 || time > 2592000) {
            time = 86400;
        }
        long j7 = time * 1000;
        Logger.i(f43273o, "convert expireTime{%s}", Long.valueOf(j7));
        c(String.valueOf(j7 + System.currentTimeMillis()));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    private void c(Map<String, String> map) {
        long j7;
        if (map.containsKey(HttpHeaders.RETRY_AFTER)) {
            String str = map.get(HttpHeaders.RETRY_AFTER);
            if (TextUtils.isEmpty(str)) {
                j7 = 0;
            } else {
                try {
                    j7 = Long.parseLong(str);
                } catch (NumberFormatException e7) {
                    Logger.w(f43273o, "getRetryAfter addHeadersToResult NumberFormatException", e7);
                    j7 = 0;
                }
            }
        } else {
            j7 = 0;
        }
        long j8 = j7 * 1000;
        Logger.v(f43273o, "convert retry-afterTime{%s}", Long.valueOf(j8));
        c(j8);
    }
}
