package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class f extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47827i = "ECP_C2P_CAR_INFO";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f47828h;

    public enum a {
        Undefine,
        OPen,
        Close
    }

    public f(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
        this.f47828h = -1;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66656;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        String str2 = f47827i;
        L.d(str2, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("drivingMode")) {
                    this.f47828h = jSONObject.optInt("drivingMode", -1);
                } else {
                    L.d(str2, "cmd not drivingMode state");
                }
                this.f57083g.m(jSONObject);
            } catch (JSONException e7) {
                L.e(f47827i, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }

    public a h() {
        int i7 = this.f47828h;
        if (i7 == -1) {
            return a.Undefine;
        }
        return i7 == 4112 ? a.OPen : a.Close;
    }
}
