package com.huawei.hianalytics.scankit;

import android.content.Context;
import com.huawei.hianalytics.mn.no.b.st;
import com.huawei.hianalytics.mn.rs.op;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HiAnalytics {
    private static op defaultInstance;

    public static void clearCachedData() {
        if (st.mn().no()) {
            com.huawei.hianalytics.mn.rs.mn.mn().no();
        }
    }

    private static synchronized op getDefaultInstance() {
        try {
            if (defaultInstance == null) {
                defaultInstance = mn.mn().no();
            }
        } catch (Throwable th) {
            throw th;
        }
        return defaultInstance;
    }

    public static boolean getInitFlag() {
        return mn.mn().op();
    }

    public static void onEvent(int i7, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        if (i7 == 1 || i7 == 0) {
            defaultInstance.mn(i7, str, linkedHashMap);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "Data type no longer collects range.type: ".concat(String.valueOf(i7)));
        }
    }

    public static void onPause(Context context) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.mn(context);
    }

    public static void onReport() {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.mn(-1);
    }

    public static void onResume(Context context) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.no(context);
    }

    public static void onStreamEvent(int i7, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        if (i7 == 1 || i7 == 0) {
            defaultInstance.no(i7, str, linkedHashMap);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "Data type no longer collects range.type: ".concat(String.valueOf(i7)));
        }
    }

    public static void setIsOaidTracking(boolean z6) {
        if (getDefaultInstance() != null) {
            defaultInstance.mn(1, z6);
            defaultInstance.mn(0, z6);
        }
    }

    public static void setOAID(String str) {
        if (getDefaultInstance() != null) {
            defaultInstance.no(1, str);
            defaultInstance.no(0, str);
        }
    }

    public static void setUPID(String str) {
        if (getDefaultInstance() != null) {
            defaultInstance.mn(1, str);
            defaultInstance.mn(0, str);
        }
    }

    @Deprecated
    public static void onEvent(Context context, String str, String str2) {
        if (getDefaultInstance() != null) {
            defaultInstance.mn(context, str, str2);
        }
    }

    public static void onPause(Context context, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.mn(context, linkedHashMap);
    }

    @Deprecated
    public static void onReport(Context context) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.mn(context, -1);
    }

    public static void onResume(Context context, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.no(context, linkedHashMap);
    }

    public static void onEvent(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.mn(0, str, linkedHashMap);
    }

    public static void onPause(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.mn(str, linkedHashMap);
    }

    public static void onResume(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (getDefaultInstance() == null || !st.mn().no()) {
            return;
        }
        defaultInstance.no(str, linkedHashMap);
    }
}
