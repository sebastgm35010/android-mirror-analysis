package h4;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.maps.android.BuildConfig;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class j extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47839i = "ECP_C2P_CHECK_CAR_UUID";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.o f47840h;

    public j(net.easyconn.carman.sdk_communication.q qVar, net.easyconn.carman.sdk_communication.o oVar) {
        super(qVar);
        this.f47840h = oVar;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66480;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = "";
        String str2 = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        String str3 = f47839i;
        L.d(str3, "receive:" + str2);
        if (str2.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("channel");
                String strOptString2 = jSONObject.optString("uuid");
                String strOptString3 = jSONObject.optString("password");
                if (TextUtils.isEmpty(strOptString3) || BuildConfig.TRAVIS.equalsIgnoreCase(strOptString3)) {
                    strOptString3 = net.easyconn.carman.sdk_communication.w0.c.a("Ch5aKYcBvMv7csvw+PKPpH==");
                }
                String strOptString4 = jSONObject.optString("client_set");
                if (!TextUtils.isEmpty(strOptString4) && !BuildConfig.TRAVIS.equalsIgnoreCase(strOptString4)) {
                    str = strOptString4;
                }
                L.d(str3, "activateCallBack:" + this.f47840h);
                this.f47840h.b(strOptString, strOptString2, strOptString3, str);
            } catch (Exception e7) {
                L.e(f47839i, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
