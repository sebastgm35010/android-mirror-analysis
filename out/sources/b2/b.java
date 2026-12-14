package b2;

import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1693b;

    public static b a(JSONObject jSONObject) {
        b bVar = new b();
        bVar.b(jSONObject.optInt("key"));
        bVar.c(jSONObject.optString("name"));
        return bVar;
    }

    public void b(int i7) {
        this.f1692a = i7;
    }

    public void c(String str) {
        this.f1693b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f1692a == ((b) obj).f1692a;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1692a));
    }
}
