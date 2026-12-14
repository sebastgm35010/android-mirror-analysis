package com.huawei.agconnect.config.a;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f42945a;

    d(InputStream inputStream) {
        this.f42945a = a(inputStream);
    }

    @Override // com.huawei.agconnect.config.a.b
    public String a(String str, String str2) {
        if (str.endsWith("/")) {
            return str2;
        }
        String[] strArrSplit = str.split("/");
        try {
            JSONObject jSONObject = this.f42945a;
            for (int i7 = 1; i7 < strArrSplit.length; i7++) {
                if (i7 == strArrSplit.length - 1) {
                    str = jSONObject.get(strArrSplit[i7]).toString();
                    return str;
                }
                jSONObject = jSONObject.getJSONObject(strArrSplit[i7]);
            }
        } catch (JSONException unused) {
            Log.w("InputStreamReader", "JSONException when reading 'path': " + str);
        }
        return str2;
    }

    private JSONObject a(InputStream inputStream) {
        String str;
        if (inputStream != null) {
            try {
                return new JSONObject(h.a(inputStream, "UTF-8"));
            } catch (IOException unused) {
                str = "IOException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str);
                return new JSONObject();
            } catch (JSONException unused2) {
                str = "JSONException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }
}
