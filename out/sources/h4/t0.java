package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class t0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f47857h = "ECP_C2P_SEND_BTN_EVENT_TO_PHONE";

    public t0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66384;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(f47857h, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f57083g.e(jSONObject.optInt("code"), jSONObject.optInt("type"));
            } catch (JSONException e7) {
                L.e(f47857h, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
