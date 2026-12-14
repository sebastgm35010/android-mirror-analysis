package j4;

import android.content.Context;
import java.util.List;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f48480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f48481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48482c;

    public d0(Context context) {
        super(context);
        this.f48482c = 1;
    }

    public void a(int i7) {
        this.f48482c = i7;
    }

    public void b(List list) {
        this.f48480a = list;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131728;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.f48482c);
            List list = this.f48480a;
            if (list == null || list.size() == 0) {
                jSONObject.put("cnt", 0);
                jSONObject.put("data", new JSONArray());
            } else {
                jSONObject.put("cnt", this.f48480a.size());
                JSONArray jSONArray = new JSONArray();
                for (int i7 = 0; i7 < this.f48480a.size(); i7++) {
                    JSONObject jSONObjectA = ((net.easyconn.carman.sdk_communication.x) this.f48480a.get(i7)).a();
                    if (jSONObjectA != null) {
                        jSONArray.put(jSONObjectA);
                    }
                }
                jSONObject.put("data", jSONArray);
            }
            if (this.f48481b != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cnt", this.f48481b.size());
                JSONArray jSONArray2 = new JSONArray();
                for (int i8 = 0; i8 < this.f48481b.size(); i8++) {
                    JSONObject jSONObjectA2 = ((net.easyconn.carman.sdk_communication.x) this.f48481b.get(i8)).a();
                    if (jSONObjectA2 != null) {
                        jSONArray2.put(jSONObjectA2);
                    }
                }
                jSONObject2.put("data", jSONArray2);
                jSONObject.put("remote", jSONObject2);
            }
        } catch (JSONException e7) {
            L.e(x0.TAG, e7);
        }
        L.d(x0.TAG, "ECP_P2C_SEND_OTA_RESULT send pxc: " + jSONObject.toString(2));
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
