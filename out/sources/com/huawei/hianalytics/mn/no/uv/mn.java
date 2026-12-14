package com.huawei.hianalytics.mn.no.uv;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.op;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ApplySharedPref"})
public class mn {
    public static String mn(Context context, String str) {
        String packageName = context.getPackageName();
        String strD = op.d("_hms_config_tag", "oper");
        if (TextUtils.isEmpty(strD)) {
            return "hms_" + str + "_" + packageName;
        }
        return "hms_" + str + "_" + packageName + "_" + strD;
    }

    public static long no(Context context, String str, String str2, long j7) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return j7;
        }
        SharedPreferences sharedPreferencesPq = pq(context, str);
        return sharedPreferencesPq != null ? sharedPreferencesPq.getLong(str2, j7) : j7;
    }

    public static void op(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "clearTypeDataByTag() eventTag is null or empty!");
            return;
        }
        if ("_default_config_tag".equals(str)) {
            mn(context, "stat_v2_1", str);
            mn(context, "cached_v2_1", str);
            return;
        }
        String str2 = str + "-oper";
        String str3 = str + "-maint";
        String str4 = str + "-diffprivacy";
        mn(context, "stat_v2_1", str2);
        mn(context, "cached_v2_1", str2);
        mn(context, "stat_v2_1", str3);
        mn(context, "cached_v2_1", str3);
        mn(context, "stat_v2_1", str4);
        mn(context, "cached_v2_1", str4);
    }

    private static SharedPreferences pq(Context context, String str) {
        return context.getSharedPreferences(mn(context, str), 0);
    }

    public static void mn(Context context, String str, String str2, long j7) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesPq = pq(context, str);
        if (sharedPreferencesPq != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesPq.edit();
            editorEdit.putLong(str2, j7);
            editorEdit.commit();
        }
    }

    public static String no(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return str3;
        }
        SharedPreferences sharedPreferencesPq = pq(context, str);
        return sharedPreferencesPq != null ? sharedPreferencesPq.getString(str2, str3) : str3;
    }

    public static void mn(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesPq = pq(context, str);
        if (sharedPreferencesPq != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesPq.edit();
            editorEdit.putString(str2, str3);
            editorEdit.commit();
        }
    }

    public static Map<String, ?> no(Context context, String str) {
        return pq(context, str).getAll();
    }

    public static void mn(Context context, String str, String... strArr) {
        if (context == null || TextUtils.isEmpty(str)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "clearData(): parameter error.context,spname");
            return;
        }
        if (strArr == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "clearData(): No data need to be deleted,keys is null");
            return;
        }
        SharedPreferences sharedPreferencesPq = pq(context, str);
        if (sharedPreferencesPq != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesPq.edit();
            if (strArr.length == 0) {
                editorEdit.clear();
                editorEdit.commit();
                return;
            }
            for (String str2 : strArr) {
                if (sharedPreferencesPq.contains(str2)) {
                    editorEdit.remove(str2);
                    editorEdit.commit();
                }
            }
        }
    }
}
