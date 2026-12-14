package o0;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f58955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f58956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f58957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f58958d;

    b(String str) {
        this(new JSONObject(str));
    }

    b(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("upgrades");
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i7 = 0; i7 < length; i7++) {
            strArr[i7] = jSONArray.getString(i7);
        }
        this.f58955a = jSONObject.getString("sid");
        this.f58956b = strArr;
        this.f58957c = jSONObject.getLong("pingInterval");
        this.f58958d = jSONObject.getLong("pingTimeout");
    }
}
