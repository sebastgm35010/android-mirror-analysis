package com.huawei.hianalytics.mn.no.pq;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class qr {
    public static Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> mn(Context context, String str) {
        if (context == null) {
            return null;
        }
        Map<String, ?> mapNo = com.huawei.hianalytics.mn.no.uv.mn.no(context, str);
        mn(mapNo);
        return no(mapNo);
    }

    public static Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> no(Context context, String str, String str2) {
        String strNo = com.huawei.hianalytics.mn.no.uv.mn.no(context, str, str2, "");
        HashMap map = new HashMap();
        mn(str2, strNo, map);
        return map;
    }

    public static Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> mn(Context context, String str, String str2) {
        Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> mapMn;
        Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> mapMn2;
        if ("alltype".equals(str2) || TextUtils.isEmpty(str)) {
            com.huawei.hianalytics.mn.no.qr.mn.no("EventManager", "read all event records");
            mapMn = mn(context, "stat_v2_1");
            mapMn2 = mn(context, "cached_v2_1");
        } else {
            String strMn = com.huawei.hianalytics.mn.no.b.qr.mn(str, str2);
            mapMn = no(context, "stat_v2_1", strMn);
            mapMn2 = no(context, "cached_v2_1", strMn);
        }
        return mn(mapMn, mapMn2);
    }

    private static Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> no(Map<String, ?> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue() instanceof String) {
                mn(key, (String) entry.getValue(), map2);
            }
        }
        return map2;
    }

    private static Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> mn(Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> map, Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> map2) {
        if (map.size() == 0 && map2.size() == 0) {
            return new HashMap();
        }
        if (map.size() == 0) {
            return map2;
        }
        if (map2.size() == 0) {
            return map;
        }
        HashMap map3 = new HashMap();
        for (Map.Entry<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<com.huawei.hianalytics.mn.no.op.no.pq> value = entry.getValue();
            value.addAll(map2.get(key));
            map3.put(key, value);
        }
        return map3;
    }

    private static void mn(String str, String str2, Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> map) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str2);
            if (jSONArray.length() == 0) {
                return;
            }
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                com.huawei.hianalytics.mn.no.op.no.pq pqVar = new com.huawei.hianalytics.mn.no.op.no.pq();
                try {
                    pqVar.mn(jSONArray.getJSONObject(i7));
                    arrayList.add(pqVar);
                } catch (JSONException unused) {
                    com.huawei.hianalytics.mn.no.qr.mn.op("EventManager", "JSON Exception happened when create data for report - readDataToRecord");
                }
            }
            map.put(str, arrayList);
        } catch (JSONException unused2) {
            com.huawei.hianalytics.mn.no.qr.mn.op("EventManager", "When events turn to JSONArray,JSON Exception has happened");
        }
    }

    private static void mn(Map<String, ?> map) {
        Iterator<Map.Entry<String, ?>> it = map.entrySet().iterator();
        Set<String> setMn = com.huawei.hianalytics.mn.no.b.qr.mn(com.huawei.hianalytics.mn.mn.no.mn());
        while (it.hasNext()) {
            if (!setMn.contains(it.next().getKey())) {
                it.remove();
            }
        }
    }
}
