package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class q0 extends net.easyconn.carman.sdk_communication.t0 {
    public q0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67248;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d("ECP_C2P_REQUEST_INSTALL_PAGE", "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("page")) {
                    int iOptInt = jSONObject.optInt("action", 0);
                    JSONArray jSONArray = jSONObject.getJSONArray("page");
                    int[] iArr = new int[jSONArray.length()];
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        iArr[i7] = jSONArray.getInt(i7);
                    }
                    if (iOptInt == 0) {
                        this.f57083g.l(iArr);
                    } else if (iOptInt == 1) {
                        this.f57083g.p0(iArr);
                    } else if (iOptInt == 2) {
                        this.f57083g.y(iArr);
                    }
                }
            } catch (JSONException e7) {
                L.e("ECP_C2P_REQUEST_INSTALL_PAGE", e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
