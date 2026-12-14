package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class t extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f47856h = "ECP_C2P_ENABLE_DOWNLOAD_PHONE_HUD";

    public t(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 65600;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        boolean z6;
        boolean z7;
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(f47856h, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("supportFunction")) {
                    int iOptInt = jSONObject.optInt("supportFunction");
                    z7 = (iOptInt & 1) == 1;
                    z6 = (iOptInt & 2) == 2;
                } else {
                    z6 = false;
                    z7 = false;
                }
                if (jSONObject.has("maxNaviIcon")) {
                    this.f57083g.g(jSONObject.optInt("maxNaviIcon"));
                }
            } catch (JSONException e7) {
                e7.printStackTrace();
                return C.RATE_UNSET_INT;
            }
        } else {
            z6 = false;
            z7 = false;
        }
        this.f57083g.C0(true, z7, z6);
        return 0;
    }
}
