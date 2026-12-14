package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f47824h = "ECP_C2P_BLUETOOTH_CONNECTED";

    public b(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66448;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(f47824h, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f57083g.v(jSONObject.optString("carBtName"), jSONObject.optString("carBtMac"), jSONObject.optString("phoneBtName"), jSONObject.optString("phoneBtMac"));
            } catch (JSONException e7) {
                L.e(f47824h, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
