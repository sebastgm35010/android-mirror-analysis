package m5;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53564d;

    public e(int i7, int i8, int i9, int i10) {
        this.f53561a = i7;
        this.f53562b = i8;
        this.f53563c = i9;
        this.f53564d = i10;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("colCount", this.f53561a);
            jSONObject.put("rowCount", this.f53562b);
            jSONObject.put("horizontalSpace", this.f53563c);
            jSONObject.put("verticalSpace", this.f53564d);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f53561a == eVar.f53561a && this.f53562b == eVar.f53562b && this.f53563c == eVar.f53563c && this.f53564d == eVar.f53564d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f53561a), Integer.valueOf(this.f53562b), Integer.valueOf(this.f53563c), Integer.valueOf(this.f53564d));
    }

    public String toString() {
        return a().toString();
    }
}
