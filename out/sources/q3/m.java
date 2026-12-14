package q3;

import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f60055a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f60056b;

    public void a(String str) {
        this.f60056b = str;
    }

    public byte[] b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phoneType", (int) this.f60055a);
            jSONObject.put("phoneID", this.f60056b);
            return jSONObject.toString().getBytes(StandardCharsets.UTF_8);
        } catch (JSONException e7) {
            t3.h.a("e = " + e7);
            return new byte[0];
        }
    }

    public String toString() {
        return "PhoneInfo{phoneType=" + ((int) this.f60055a) + ", phoneID='" + this.f60056b + "'}";
    }
}
