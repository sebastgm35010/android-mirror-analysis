package h4;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.maps.android.BuildConfig;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class o0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47851i = "ECP_C2P_REGISTER_CAR_UUID";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.o f47852h;

    public o0(net.easyconn.carman.sdk_communication.q qVar, net.easyconn.carman.sdk_communication.o oVar) {
        super(qVar);
        this.f47852h = oVar;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66512;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(f47851i, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("channel");
                String strOptString2 = jSONObject.optString("uuid");
                String strOptString3 = jSONObject.optString("password");
                if (TextUtils.isEmpty(strOptString3) || BuildConfig.TRAVIS.equalsIgnoreCase(strOptString3)) {
                    strOptString3 = net.easyconn.carman.sdk_communication.w0.c.a("Ch5aKYcBvMv7csvw+PKPpH==");
                }
                String strOptString4 = jSONObject.optString("client_set");
                String str2 = (TextUtils.isEmpty(strOptString4) || BuildConfig.TRAVIS.equalsIgnoreCase(strOptString4)) ? "" : strOptString4;
                String strOptString5 = jSONObject.optString("version_name");
                this.f47852h.a(strOptString, strOptString2, strOptString3, str2, (TextUtils.isEmpty(strOptString5) || BuildConfig.TRAVIS.equalsIgnoreCase(strOptString5)) ? "" : strOptString5);
            } catch (Exception e7) {
                L.e(f47851i, e7);
                this.f57082f = e7;
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "REGISTER-" + e7.getMessage());
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
