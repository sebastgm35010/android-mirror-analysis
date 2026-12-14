package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<q> f43494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43495e;

    public u(String str, String str2, String str3, List<q> list, String str4) {
        this.f43491a = str;
        this.f43492b = str2;
        this.f43493c = str3;
        this.f43494d = list;
        this.f43495e = str4;
    }

    public final String a(String str, String str2) {
        String str3;
        String strF = c.f(str, str2);
        if (TextUtils.isEmpty(strF)) {
            y.a("hmsSdk", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else {
            if (!"diffprivacy".equals(str2)) {
                return "";
            }
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", strF);
    }

    public final void b() {
        if (q0.a(b.i(), "backup_event", 5242880)) {
            y.d("hmsSdk", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray jSONArrayC = c();
        String strA = u0.a(this.f43491a, this.f43492b, this.f43495e);
        y.c("hmsSdk", "Update data cached into backup,spKey: " + strA);
        g0.b(b.i(), "backup_event", strA, jSONArrayC.toString());
    }

    public final JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<q> it = this.f43494d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                y.c("hmsSdk", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    public final C0544r d() {
        return d1.a(this.f43494d, this.f43491a, this.f43492b, this.f43495e, this.f43493c);
    }

    public void a() {
        n0 l0Var;
        o0 o0VarC;
        String str;
        String strA = a(this.f43491a, this.f43492b);
        if (!TextUtils.isEmpty(strA) || "preins".equals(this.f43492b)) {
            if (!"_hms_config_tag".equals(this.f43491a) && !"_openness_config_tag".equals(this.f43491a)) {
                b();
            }
            C0544r c0544rD = d();
            if (c0544rD != null) {
                byte[] bArrA = a(c0544rD);
                if (bArrA.length == 0) {
                    str = "request body is empty";
                } else {
                    l0Var = new i0(bArrA, strA, this.f43491a, this.f43492b, this.f43495e, this.f43494d);
                    o0VarC = o0.b();
                }
            } else {
                l0Var = new l0(this.f43494d, this.f43491a, this.f43495e, this.f43492b);
                o0VarC = o0.c();
            }
            o0VarC.a(l0Var);
            return;
        }
        str = "collectUrl is empty";
        y.e("hmsSdk", str);
    }

    public final byte[] a(C0544r c0544r) {
        String str;
        try {
            JSONObject jSONObjectA = c0544r.a();
            if (jSONObjectA != null) {
                return t0.a(jSONObjectA.toString().getBytes("UTF-8"));
            }
            y.e("hmsSdk", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "sendData(): getBytes - Unsupported coding format!!";
            y.e("hmsSdk", str);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "uploadEvents to json error";
            y.e("hmsSdk", str);
            return new byte[0];
        }
    }
}
