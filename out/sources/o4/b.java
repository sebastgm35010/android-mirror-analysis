package o4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f59193d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f59194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f59195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f59196c;

        public void d(String str) {
            this.f59195b = str;
        }

        public void e(String str) {
            this.f59196c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f59194a.equals(aVar.f59194a) && this.f59195b.equals(aVar.f59195b) && this.f59196c.equals(aVar.f59196c);
        }

        public void f(String str) {
            this.f59194a = str;
        }

        public int hashCode() {
            return Objects.hash(this.f59194a, this.f59195b, this.f59196c);
        }
    }

    public b(Context context) {
        super(context);
        this.f59193d = new ArrayList();
    }

    public void a(a aVar) {
        if (this.f59193d.contains(aVar)) {
            return;
        }
        this.f59193d.add(aVar);
    }

    public void b(String str) {
        this.f59192c = str;
    }

    public void c(String str) {
        this.f59190a = str;
    }

    public void d(String str) {
        this.f59191b = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 524304;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phoneType", 0);
        jSONObject.put("phoneID", this.f59190a);
        jSONObject.put("phoneName", this.f59191b);
        jSONObject.put("packageName", this.f59192c);
        JSONArray jSONArray = new JSONArray();
        for (int i7 = 0; i7 < this.f59193d.size(); i7++) {
            a aVar = (a) this.f59193d.get(i7);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", aVar.f59194a);
            jSONObject2.put("addr", aVar.f59195b);
            jSONObject2.put("mask", aVar.f59196c);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("netInterface", jSONArray);
        L.d(x0.TAG, String.format(Locale.getDefault(), "send (0x%08X) >>>>>>>>>>>>>>>>>>>>>>>> :%s", Integer.valueOf(getCMD()), jSONObject.toString(2)));
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
