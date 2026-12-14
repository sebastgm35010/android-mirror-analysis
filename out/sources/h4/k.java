package h4;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class k extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47841i = "ECP_C2P_CHECK_NETWORK";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f47842h;

    public k(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66576;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        this.f47842h = new JSONObject();
        try {
            this.f47842h.put("status", this.f57083g.i0());
            this.f57080d.j(this.f47842h.toString().getBytes());
            return 0;
        } catch (JSONException e7) {
            L.e(f47841i, e7);
            this.f57082f = e7;
            return C.RATE_UNSET_INT;
        }
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f47842h;
    }
}
