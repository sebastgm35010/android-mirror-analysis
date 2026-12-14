package com.huawei.hms.hatool;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0544r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<q> f43481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f43482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f43483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f43484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43485e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f43486f;

    public C0544r(String str) {
        this.f43486f = str;
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        String str;
        List<q> list = this.f43481a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f43482b == null || this.f43483c == null || this.f43484d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f43482b.a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectA = this.f43484d.a();
            jSONObjectA.put("properties", this.f43483c.a());
            try {
                jSONObjectA.put("events_global_properties", new JSONObject(this.f43485e));
            } catch (JSONException unused) {
                jSONObjectA.put("events_global_properties", this.f43485e);
            }
            jSONObject2.put("events_common", jSONObjectA);
            JSONArray jSONArray = new JSONArray();
            Iterator<q> it = this.f43481a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA2 = it.next().a();
                if (jSONObjectA2 != null) {
                    jSONArray.put(jSONObjectA2);
                } else {
                    y.e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put(com.umeng.analytics.pro.f.ax, jSONArray);
            try {
                String strA = d.a(t0.a(jSONObject2.toString().getBytes("UTF-8")), this.f43486f);
                if (TextUtils.isEmpty(strA)) {
                    y.e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, strA);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        y.e("hmsSdk", str);
        return null;
    }

    public void a(e1 e1Var) {
        this.f43484d = e1Var;
    }

    public void a(o oVar) {
        this.f43482b = oVar;
    }

    public void a(p pVar) {
        this.f43483c = pVar;
    }

    public void a(String str) {
        if (str != null) {
            this.f43485e = str;
        }
    }

    public void a(List<q> list) {
        this.f43481a = list;
    }
}
