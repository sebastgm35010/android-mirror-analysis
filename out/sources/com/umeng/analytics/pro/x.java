package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f46565c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static JSONArray f46566d = new JSONArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Object f46567e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, Long> f46570f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Stack<String> f46568a = new Stack<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.umeng.analytics.vshelper.a f46569b = PageNameMonitor.getInstance();

    protected int a() {
        return 2;
    }

    public void b(String str) {
        Long l6;
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.f46570f.containsKey(str)) {
            if (UMConfigure.isDebugLog() && this.f46568a.size() == 0) {
                UMLog.aq(l.G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            return;
        }
        synchronized (this.f46570f) {
            l6 = this.f46570f.get(str);
            this.f46570f.remove(str);
        }
        if (l6 == null) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f46568a.size() > 0 && str.equals(this.f46568a.peek())) {
            this.f46568a.pop();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l6.longValue();
        synchronized (f46567e) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(f.f46318v, str);
                jSONObject.put("duration", jCurrentTimeMillis);
                jSONObject.put(f.f46320x, l6);
                jSONObject.put("type", a());
                f46566d.put(jSONObject);
                if (f46566d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                    UMWorkDispatch.sendEvent(appContext, 4099, CoreProtocol.getInstance(appContext), null);
                }
            } catch (Throwable unused) {
            }
        }
        if (!UMConfigure.isDebugLog() || this.f46568a.size() == 0) {
            return;
        }
        UMLog.aq(l.E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
    }

    public static void a(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f46567e) {
                    string = f46566d.toString();
                    f46566d = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put("__a", new JSONArray(string));
                    if (jSONObject.length() > 0) {
                        k.a(context).a(w.a().c(), jSONObject, k.a.PAGE);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f46568a.size() != 0) {
            String[] strArr = {this.f46568a.peek()};
            UMLog.aq(l.F, 0, "\\|", new String[]{"@"}, strArr, null, null);
        }
        this.f46569b.customPageBegin(str);
        synchronized (this.f46570f) {
            try {
                this.f46570f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f46568a.push(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        String key;
        synchronized (this.f46570f) {
            try {
                key = null;
                long j7 = 0;
                for (Map.Entry<String, Long> entry : this.f46570f.entrySet()) {
                    if (entry.getValue().longValue() > j7) {
                        long jLongValue = entry.getValue().longValue();
                        key = entry.getKey();
                        j7 = jLongValue;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (key != null) {
            b(key);
        }
    }
}
