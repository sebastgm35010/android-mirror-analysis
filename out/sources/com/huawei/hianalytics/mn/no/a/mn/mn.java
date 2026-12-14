package com.huawei.hianalytics.mn.no.a.mn;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.b.qr;
import com.huawei.hianalytics.mn.no.b.st;
import com.huawei.hianalytics.mn.no.pq.rs;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class mn {
    private static mn mn;
    private static Map<String, Long> op = new HashMap();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private Context f42962no;

    public static mn mn() {
        return no();
    }

    private static synchronized mn no() {
        try {
            if (mn == null) {
                mn = new mn();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mn;
    }

    private static void op(String str, String str2, String str3, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = op.containsKey(str) ? op.get(str).longValue() : 0L;
        mn(str, str3, jCurrentTimeMillis, jLongValue != 0 ? jCurrentTimeMillis - jLongValue : 0L, jSONObject, str2, "OnPause");
    }

    private void no(Context context) {
        String str;
        String strNo = com.huawei.hianalytics.mn.no.no.mn.no(context);
        no.no(strNo);
        if (st.mn().no()) {
            String strNo2 = com.huawei.hianalytics.mn.no.uv.mn.no(context, "global_v2", "app_ver", "");
            com.huawei.hianalytics.mn.no.uv.mn.mn(context, "global_v2", "app_ver", strNo);
            no.op(strNo2);
            if (!TextUtils.isEmpty(strNo2)) {
                if (strNo2.equals(strNo)) {
                    return;
                }
                com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", "the appVers are different!");
                mn().mn("", "alltype", strNo2);
                return;
            }
            str = "app ver is first save!";
        } else {
            str = "userManager.isUserUnlocked() == false";
        }
        com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", str);
    }

    public void mn(Context context) {
        this.f42962no = context;
        no(context);
        com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().op(com.huawei.hianalytics.mn.no.no.mn.mn());
    }

    public void mn(String str, int i7) {
        if (this.f42962no == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventServer", "onReport() null context or SDK was not init.");
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "onReport: Before calling runtaskhandler()");
            mn(str, qr.mn(i7), no.rs());
        }
    }

    public void no(String str, String str2, String str3, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        op.put(str, Long.valueOf(jCurrentTimeMillis));
        mn(str, str3, jCurrentTimeMillis, 0L, jSONObject, str2, "OnResume");
    }

    public void mn(String str, int i7, String str2, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (2 == i7) {
            jCurrentTimeMillis = qr.mn("yyyy-MM-dd", jCurrentTimeMillis);
        }
        com.huawei.hianalytics.mn.no.a.op.no.mn().mn(new com.huawei.hianalytics.mn.no.a.no.no(str2, jSONObject, str, qr.mn(i7), jCurrentTimeMillis));
    }

    public void no(String str, String str2, JSONObject jSONObject) {
        no(str, "$AppOnResume", str2, jSONObject);
    }

    public void mn(String str, int i7, String str2, JSONObject jSONObject, long j7) {
        new rs(str, qr.mn(i7), str2, jSONObject.toString(), j7).mn();
    }

    public void mn(String str, String str2) {
        if (!op.uv(str, str2)) {
            com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", "auto report is closed tag:".concat(String.valueOf(str)));
            return;
        }
        long jE = op.e(str, str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jE <= 30000) {
            com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventServer", "autoReport timeout. interval < 30s ");
            return;
        }
        com.huawei.hianalytics.mn.no.qr.mn.mn("HiAnalyticsEventServer", "begin to call onReport!");
        op.mn(str, str2, jCurrentTimeMillis);
        mn(str, str2, no.rs());
    }

    private static void mn(String str, String str2, long j7, long j8, JSONObject jSONObject, String str3, String str4) {
        com.huawei.hianalytics.mn.no.a.op.no.mn().mn(new com.huawei.hianalytics.mn.no.a.no.no(str3, qr.mn(jSONObject, str2, String.valueOf(j8), str4), str, "oper", j7));
    }

    public void mn(String str, String str2, String str3) {
        if (op.a(str, str2)) {
            String strMn = com.huawei.hianalytics.mn.no.no.op.mn(this.f42962no);
            if (!"WIFI".equals(strMn)) {
                com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", "strNetworkType is :".concat(String.valueOf(strMn)));
                return;
            }
        }
        com.huawei.hianalytics.mn.no.a.op.no.mn().mn(new com.huawei.hianalytics.mn.no.a.no.op(str, str2, str3));
    }

    public void mn(String str, String str2, String str3, JSONObject jSONObject) {
        if (this.f42962no == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventServer", "onPause null context or SDK was not init.");
        } else {
            op(str, str2, str3, jSONObject);
            op.put(str, 0L);
        }
    }

    public void mn(String str, String str2, JSONObject jSONObject) {
        mn(str, "$AppOnPause", str2, jSONObject);
    }
}
