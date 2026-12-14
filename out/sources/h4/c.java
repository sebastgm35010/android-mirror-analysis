package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c extends net.easyconn.carman.sdk_communication.t0 {
    public c(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66048;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        String str = (iVar == null || (bArrC = iVar.c()) == null) ? "" : new String(bArrC, 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d("ECP_C2P_CARINFO_NIGHTMODE", "receive:" + str);
        if (str.length() > 0) {
            try {
                this.f57083g.b(Boolean.valueOf(new JSONObject(str).optBoolean("night")));
            } catch (JSONException e7) {
                L.e("ECP_C2P_CARINFO_NIGHTMODE", e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
