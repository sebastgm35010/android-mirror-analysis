package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class j0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43386a = b.i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f43388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f43391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f43393h;

    public j0(String str, JSONObject jSONObject, String str2, String str3, long j7) {
        this.f43387b = str;
        this.f43388c = jSONObject;
        this.f43389d = str2;
        this.f43390e = str3;
        this.f43391f = String.valueOf(j7);
        if (a.i(str2, "oper")) {
            f0 f0VarA = e0.a().a(str2, j7);
            this.f43392g = f0VarA.a();
            this.f43393h = Boolean.valueOf(f0VarA.b());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        y.c("hmsSdk", "Begin to run EventRecordTask...");
        int iH = b.h();
        int iK = c.k(this.f43389d, this.f43390e);
        if (q0.a(this.f43386a, "stat_v2_1", iH * 1048576)) {
            y.c("hmsSdk", "stat sp file reach max limited size, discard new event");
            h0.a().a("", "alltype");
            return;
        }
        q qVar = new q();
        qVar.b(this.f43387b);
        qVar.a(this.f43388c.toString());
        qVar.d(this.f43390e);
        qVar.c(this.f43391f);
        qVar.f(this.f43392g);
        Boolean bool = this.f43393h;
        qVar.e(bool == null ? null : String.valueOf(bool));
        try {
            JSONObject jSONObjectD = qVar.d();
            String strA = u0.a(this.f43389d, this.f43390e);
            String strA2 = g0.a(this.f43386a, "stat_v2_1", strA, "");
            try {
                jSONArray = !TextUtils.isEmpty(strA2) ? new JSONArray(strA2) : new JSONArray();
            } catch (JSONException unused) {
                y.d("hmsSdk", "Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectD);
            g0.b(this.f43386a, "stat_v2_1", strA, jSONArray.toString());
            if (jSONArray.toString().length() > iK * 1024) {
                h0.a().a(this.f43389d, this.f43390e);
            }
        } catch (JSONException unused2) {
            y.e("hmsSdk", "eventRecord toJson error! The record failed.");
        }
    }
}
