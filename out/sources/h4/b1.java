package h4;

import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b1 extends net.easyconn.carman.sdk_communication.t0 {
    public b1(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66544;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d("ECP_C2P_SWITCH_TO_APP_PAGE", "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("type")) {
                    this.f57083g.Q(jSONObject.getInt("type"), jSONObject.has("channel") ? jSONObject.getInt("channel") : 0);
                }
            } catch (Exception e7) {
                L.e("ECP_C2P_SWITCH_TO_APP_PAGE", e7);
            }
        }
        return 0;
    }
}
