package b2;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f1708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1710f;

    public static f f(JSONObject jSONObject) {
        f fVar = new f();
        fVar.i(jSONObject.optString("did"));
        fVar.k(jSONObject.optInt("siid"));
        fVar.g(jSONObject.optInt("aiid"));
        fVar.l(jSONObject.optInt("status"));
        fVar.h(jSONObject.optString("description"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("out");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                arrayList.add(jSONArrayOptJSONArray.opt(i7));
            }
            fVar.j(arrayList);
        }
        return fVar;
    }

    public int a() {
        return this.f1707c;
    }

    public String b() {
        return this.f1710f;
    }

    public String c() {
        return this.f1705a;
    }

    public int d() {
        return this.f1706b;
    }

    public int e() {
        return this.f1709e;
    }

    public void g(int i7) {
        this.f1707c = i7;
    }

    public void h(String str) {
        this.f1710f = str;
    }

    public void i(String str) {
        this.f1705a = str;
    }

    public void j(List list) {
        this.f1708d = list;
    }

    public void k(int i7) {
        this.f1706b = i7;
    }

    public void l(int i7) {
        this.f1709e = i7;
    }
}
