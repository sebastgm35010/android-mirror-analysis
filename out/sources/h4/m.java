package h4;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.maps.android.BuildConfig;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class m extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47844i = "ECP_C2P_CHECK_SN";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.o f47845h;

    public m(net.easyconn.carman.sdk_communication.q qVar, net.easyconn.carman.sdk_communication.o oVar) {
        super(qVar);
        this.f47845h = oVar;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66528;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = "";
        String str2 = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(f47844i, "receive:" + str2);
        if (str2.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("client_set");
                if (TextUtils.isEmpty(strOptString) || BuildConfig.TRAVIS.equalsIgnoreCase(strOptString)) {
                    strOptString = "";
                }
                String strOptString2 = jSONObject.optString("sn");
                if (!TextUtils.isEmpty(strOptString2) && !BuildConfig.TRAVIS.equalsIgnoreCase(strOptString2)) {
                    str = strOptString2;
                }
                this.f47845h.d(strOptString, str);
            } catch (Exception e7) {
                L.e(f47844i, e7);
                this.f57082f = e7;
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "CHECK_SN-" + e7.getMessage());
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
