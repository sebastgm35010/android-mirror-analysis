package com.huawei.hianalytics.mn.rs;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class no {
    private static no mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private Context f43017no;
    private final Object op = new Object();

    private no() {
    }

    public static no mn() {
        if (mn == null) {
            no();
        }
        return mn;
    }

    private static synchronized void no() {
        if (mn == null) {
            mn = new no();
        }
    }

    private JSONObject mn(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                com.huawei.hianalytics.mn.no.qr.mn.pq("HiAnalyticsEventManager", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    public final void no(String str, int i7, String str2, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, i7, str2, mn(linkedHashMap), System.currentTimeMillis());
    }

    public final void mn(Context context) {
        synchronized (this.op) {
            try {
                if (this.f43017no != null) {
                    return;
                }
                this.f43017no = context;
                com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void no(String str, Context context) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().no(str, context.getClass().getCanonicalName(), new JSONObject());
    }

    public final void mn(String str, int i7) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, i7);
    }

    public final void no(String str, Context context, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().no(str, context.getClass().getCanonicalName(), mn(linkedHashMap));
    }

    public final void mn(String str, int i7, String str2, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, i7, str2, mn(linkedHashMap));
    }

    public final void no(String str, String str2, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().no(str, str2, mn(linkedHashMap));
    }

    public final void mn(String str, Context context) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, context.getClass().getCanonicalName(), new JSONObject());
    }

    public final void mn(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventManager", "onEvent():JSON structure Exception!");
        }
    }

    public final void mn(String str, Context context, LinkedHashMap<String, String> linkedHashMap) {
        JSONObject jSONObjectMn = mn(linkedHashMap);
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, context.getClass().getCanonicalName(), jSONObjectMn);
    }

    public final void mn(String str, String str2, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(str, str2, mn(linkedHashMap));
    }
}
