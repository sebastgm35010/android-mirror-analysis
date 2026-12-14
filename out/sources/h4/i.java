package h4;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class i extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47837i = "ECP_C2P_CHECK_APP_NETWORKING_CAPABILITY";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f47838h;

    public i(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67408;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        this.f47838h = new JSONObject();
        try {
            boolean zE0 = this.f57083g.e0();
            this.f47838h.put("status", zE0 ? 1 : 0);
            this.f57080d.j(this.f47838h.toString().getBytes());
            return 0;
        } catch (JSONException e7) {
            L.e(f47837i, e7);
            this.f57082f = e7;
            return C.RATE_UNSET_INT;
        }
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f47838h;
    }
}
