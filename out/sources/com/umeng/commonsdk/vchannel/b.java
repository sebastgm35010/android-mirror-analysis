package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47212b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47211a = "_$unknown";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f47213c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f47214d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47215e = a.f47210j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, Object> f47216f = null;

    public b(Context context) {
        this.f47212b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    public String a() {
        return this.f47211a;
    }

    public long b() {
        return this.f47213c;
    }

    public Map<String, Object> c() {
        return this.f47216f;
    }

    public JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f47211a);
            jSONObject.put("pn", this.f47212b);
            jSONObject.put("ds", this.f47214d);
            jSONObject.put("ts", this.f47213c);
            Map<String, Object> map = this.f47216f;
            if (map != null && map.size() > 0) {
                for (String str : this.f47216f.keySet()) {
                    jSONObject.put(str, this.f47216f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f47215e, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ekv", jSONArray2);
            return jSONObject3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append("id:" + this.f47211a + ",");
        sb.append("pn:" + this.f47212b + ",");
        sb.append("ts:" + this.f47213c + ",");
        Map<String, Object> map = this.f47216f;
        if (map != null && map.size() > 0) {
            for (String str : this.f47216f.keySet()) {
                Object obj = this.f47216f.get(str);
                sb.append(obj == null ? str + ": null," : str + ": " + obj.toString() + ",");
            }
        }
        sb.append("ds:" + this.f47214d + "]");
        return sb.toString();
    }

    public void a(String str) {
        this.f47211a = str;
    }

    public void a(long j7) {
        this.f47213c = j7;
    }

    public void a(Map<String, Object> map) {
        this.f47216f = map;
    }
}
