package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class g extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f47831h = "ECP_C2P_CAR_ROUND_SCREEN_MIRROR_POS";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f47834c;

        public a(int i7, int i8, int i9) {
            this.f47832a = i7;
            this.f47833b = i8;
            this.f47834c = i9;
        }
    }

    public g(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67232;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(f47831h, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f57083g.O(new a(jSONObject.optInt("screenRadius"), jSONObject.optInt("mirrorOffsetX"), jSONObject.optInt("mirrorOffsetY")));
            } catch (JSONException e7) {
                L.e(f47831h, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
