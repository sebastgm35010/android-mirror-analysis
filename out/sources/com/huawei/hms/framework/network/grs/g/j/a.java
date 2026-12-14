package com.huawei.hms.framework.network.grs.g.j;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.g.k.d;
import com.huawei.hms.framework.network.grs.h.c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43306a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f43307b;

    public static synchronized d a(Context context) {
        try {
            d dVar = f43307b;
            if (dVar != null) {
                return dVar;
            }
            String strA = c.a(GrsApp.getInstance().getBrand("/") + "grs_sdk_server_config.json", context);
            ArrayList arrayList = null;
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(strA).getJSONObject("grs_server");
                JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
                if (jSONArray != null && jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        arrayList.add(jSONArray.get(i7).toString());
                    }
                }
                d dVar2 = new d();
                f43307b = dVar2;
                dVar2.a(arrayList);
                f43307b.b(jSONObject.getString("grs_query_endpoint_1.0"));
                f43307b.a(jSONObject.getString("grs_query_endpoint_2.0"));
                f43307b.a(jSONObject.getInt("grs_query_timeout"));
            } catch (JSONException e7) {
                Logger.w(f43306a, "getGrsServerBean catch JSONException: %s", StringUtils.anonymizeMessage(e7.getMessage()));
            }
            return f43307b;
        } catch (Throwable th) {
            throw th;
        }
    }
}
