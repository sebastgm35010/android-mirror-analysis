package h4;

import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class u0 extends net.easyconn.carman.sdk_communication.t0 {
    public u0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67472;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d("ECP_C2P_SEND_CLIPBOARD_DATA", "receive:" + str);
        if (!str.isEmpty()) {
            try {
                this.f57083g.M(new JSONObject(str).optString("plainText"));
                L.d("ECP_C2P_SEND_CLIPBOARD_DATA", "receive2:" + str);
            } catch (JSONException e7) {
                L.e("ECP_C2P_SEND_CLIPBOARD_DATA", e7);
            }
        }
        return 0;
    }
}
