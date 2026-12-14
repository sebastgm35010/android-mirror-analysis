package t5;

import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    JSONObject f60260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    JSONObject f60261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    JSONArray f60262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    JSONObject f60263d;

    private b(String str) {
        this.f60260a = new JSONObject(str);
    }

    public static b a(String str) {
        L.d("EcJsonData", "Instance src = " + str);
        b bVar = null;
        try {
            b bVar2 = new b(str);
            try {
                bVar2.f60263d = bVar2.f60260a.getJSONObject("machineInfo");
                bVar2.f60261b = bVar2.f60260a.getJSONObject("packageInfo");
                bVar2.f60262c = bVar2.f60260a.getJSONArray("ecData");
                return bVar2;
            } catch (Exception unused) {
                bVar = bVar2;
                L.e("EcJsonData", "recevie data error!!");
                return bVar;
            }
        } catch (Exception unused2) {
        }
    }

    public JSONObject b() {
        return this.f60260a;
    }

    public JSONArray c() {
        return this.f60262c;
    }

    public JSONObject d() {
        return this.f60261b;
    }
}
