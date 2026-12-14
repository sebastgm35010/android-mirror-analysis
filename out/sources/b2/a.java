package b2;

import com.mapbox.api.geocoding.v6.models.V6Worldview;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f1691d = Collections.singletonList(-1);

    public static a e(JSONObject jSONObject) {
        a aVar = new a();
        aVar.g(jSONObject.optString("did"));
        aVar.i(jSONObject.optInt("siid"));
        aVar.f(jSONObject.optInt("aiid"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(V6Worldview.INDIA);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                arrayList.add(jSONArrayOptJSONArray.opt(i7));
            }
            aVar.h(arrayList);
        }
        return aVar;
    }

    public int a() {
        return this.f1690c;
    }

    public String b() {
        return this.f1688a;
    }

    public List c() {
        return this.f1691d;
    }

    public int d() {
        return this.f1689b;
    }

    public void f(int i7) {
        this.f1690c = i7;
    }

    public void g(String str) {
        this.f1688a = str;
    }

    public void h(List list) {
        this.f1691d = list;
    }

    public void i(int i7) {
        this.f1689b = i7;
    }
}
