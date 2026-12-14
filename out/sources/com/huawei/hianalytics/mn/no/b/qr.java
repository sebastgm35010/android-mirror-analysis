package com.huawei.hianalytics.mn.no.b;

import android.util.Pair;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class qr {
    public static long mn(String str, long j7) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
            return simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(j7))).getTime();
        } catch (ParseException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk/stringUtil", "getMillisOfDate(): Time conversion Exception !");
            return 0L;
        }
    }

    public static Pair<String, String> mn(String str) {
        String strSubstring;
        String str2;
        if ("_default_config_tag".equals(str)) {
            return new Pair<>(str, "");
        }
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length > 2) {
            str2 = strArrSplit[strArrSplit.length - 1];
            strSubstring = str.substring(0, (str.length() - str2.length()) - 1);
        } else {
            strSubstring = strArrSplit[0];
            str2 = strArrSplit[1];
        }
        return new Pair<>(strSubstring, str2);
    }

    public static String mn(int i7) {
        if (i7 == 0) {
            return "oper";
        }
        if (i7 == 1) {
            return "maint";
        }
        if (i7 != 2) {
            return i7 != 3 ? "alltype" : "diffprivacy";
        }
        return "preins";
    }

    public static String mn(String str, String str2) {
        if ("_default_config_tag".equals(str)) {
            return str;
        }
        return str + "-" + str2;
    }

    public static String mn(String str, String str2, String str3) {
        if ("_default_config_tag".equals(str)) {
            return "_default_config_tag#".concat(String.valueOf(str3));
        }
        return str + "-" + str2 + "#" + str3;
    }

    public static Set<String> mn(Set<String> set) {
        if (set == null || set.size() == 0) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if ("_default_config_tag".equals(str)) {
                hashSet.add("_default_config_tag");
            } else {
                String str2 = str + "-oper";
                String str3 = str + "-maint";
                hashSet.add(str2);
                hashSet.add(str3);
                hashSet.add(str + "-diffprivacy");
            }
        }
        return hashSet;
    }

    public static JSONObject mn(JSONObject jSONObject, String str, String str2, String str3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if ("OnPause".equals(str3)) {
                jSONObject.put("_event_duration", str2);
            }
            jSONObject.put("_activity_name", str);
        } catch (JSONException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk/stringUtil", "getEventContent(): JSONException");
        }
        return jSONObject;
    }
}
