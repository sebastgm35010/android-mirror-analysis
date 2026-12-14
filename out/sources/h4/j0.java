package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class j0 extends net.easyconn.carman.sdk_communication.t0 {
    public j0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66784;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
            L.d(this.f57077a, "receive:" + str);
            if (str.length() > 0) {
                JSONObject jSONObject2 = new JSONObject(str);
                this.f57083g.t0(jSONObject2.getString("text"), jSONObject2.optInt(HttpConstants.LEVEL));
            }
            L.d(this.f57077a, "reply:" + jSONObject.toString());
            this.f57080d.j(jSONObject.toString().getBytes());
            return 0;
        } catch (Throwable th) {
            L.e(this.f57077a, th);
            this.f57082f = th;
            return C.RATE_UNSET_INT;
        }
    }
}
