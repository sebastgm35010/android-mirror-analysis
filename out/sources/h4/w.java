package h4;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class w extends net.easyconn.carman.sdk_communication.t0 {
    public w(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67440;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                HashMap map = new HashMap();
                ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(this.f57081e).m().M();
                if (ecp_c2p_client_infoM != null) {
                    String strT = ecp_c2p_client_infoM.t();
                    String strW = ecp_c2p_client_infoM.w();
                    L.d("C2P_HARDWARE_AUTH_STATE", "process:channel:" + strT + " huid:" + strW);
                    if (jSONObject.has("state")) {
                        map.put("chuid", jSONObject.getInt("state") + "+" + strT + "+" + strW);
                        i1.onAction(h2.a.HARDWARE_AUTH_STATE, map);
                    } else {
                        L.e("C2P_HARDWARE_AUTH_STATE", "process: json.hasNot(state)");
                    }
                    L.d("C2P_HARDWARE_AUTH_STATE", "process: ECP_HARDWATE_AUTH_STATE " + map.toString());
                } else {
                    L.e("C2P_HARDWARE_AUTH_STATE", "process: clientInfo is null");
                }
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        } else {
            L.d("C2P_HARDWARE_AUTH_STATE", "process:  jsonData is null ");
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return "ECP_C2P_HARDWARE_AUTH_STATE{TAG='C2P_HARDWARE_AUTH_STATE'}";
    }
}
