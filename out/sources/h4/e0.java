package h4;

import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends net.easyconn.carman.sdk_communication.t0 {
    public e0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67456;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        String str = (iVar == null || (bArrC = iVar.c()) == null) ? "" : new String(bArrC, 0, this.f57079c.d(), StandardCharsets.UTF_8);
        if (!str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                L.d("ECP_C2P_NOTIFY_RUNNING_LOG", "receive:" + jSONObject);
                this.f57083g.z0(jSONObject.optString("log"));
            } catch (JSONException e7) {
                L.e("ECP_C2P_NOTIFY_RUNNING_LOG", e7);
                this.f57083g.z0(str);
            }
        }
        return 0;
    }
}
