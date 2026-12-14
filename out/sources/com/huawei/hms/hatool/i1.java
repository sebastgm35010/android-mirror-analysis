package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i1 f43375c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f43377b = new Object();

    public static i1 a() {
        if (f43375c == null) {
            b();
        }
        return f43375c;
    }

    public static synchronized void b() {
        if (f43375c == null) {
            f43375c = new i1();
        }
    }

    public final JSONObject a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                y.b("hmsSdk", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    public void a(Context context) {
        synchronized (this.f43377b) {
            try {
                if (this.f43376a != null) {
                    return;
                }
                this.f43376a = context;
                h0.a().a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, int i7) {
        h0.a().a(str, i7);
    }

    public void a(String str, int i7, String str2, LinkedHashMap<String, String> linkedHashMap) {
        h0.a().a(str, i7, str2, a(linkedHashMap));
    }

    public void a(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            h0.a().a(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            y.f("hmsSdk", "onEvent():JSON structure Exception!");
        }
    }
}
