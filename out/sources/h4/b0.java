package h4;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f47825h;

    public b0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
        this.f47825h = "";
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67424;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        if (iVar != null && (bArrC = iVar.c()) != null) {
            this.f47825h = new String(bArrC, 0, this.f57079c.d(), StandardCharsets.UTF_8);
        }
        if (this.f47825h.length() > 0) {
            try {
                this.f57083g.s(new JSONObject(this.f47825h).optInt("status"));
            } catch (JSONException e7) {
                L.e("ECP_C2P_NOTIFY_BLE_HID_STATUS", e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f47825h;
    }
}
