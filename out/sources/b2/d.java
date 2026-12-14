package b2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1697a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f1700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f1701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f1702f;

    public static d b(JSONObject jSONObject) {
        try {
            int i7 = jSONObject.getInt("siid");
            String string = jSONObject.getString("name");
            int iOptInt = jSONObject.optInt("controlType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("controlAbility");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("controlRange");
            d dVar = new d();
            dVar.h(i7);
            dVar.g(string);
            dVar.e(iOptInt);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i8);
                    if (jSONObjectOptJSONObject2 != null) {
                        arrayList.add(b.a(jSONObjectOptJSONObject2));
                    }
                }
                dVar.c(arrayList);
            }
            if (jSONObjectOptJSONObject != null) {
                c cVar = new c();
                cVar.a(jSONObjectOptJSONObject.optDouble("max"));
                cVar.b(jSONObjectOptJSONObject.optDouble("min"));
                cVar.c(jSONObjectOptJSONObject.optDouble("step"));
                dVar.d(cVar);
            }
            return dVar;
        } catch (JSONException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public int a() {
        return this.f1697a;
    }

    public void c(List list) {
        this.f1700d = list;
    }

    public void d(c cVar) {
        this.f1701e = cVar;
    }

    public void e(int i7) {
        this.f1699c = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f1697a == ((d) obj).f1697a;
    }

    public void f(List list) {
        this.f1702f = list;
    }

    public void g(String str) {
        this.f1698b = str;
    }

    public void h(int i7) {
        this.f1697a = i7;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1697a));
    }
}
