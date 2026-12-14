package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class f0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f47829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47830i;

    public f0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67376;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        String str = (iVar == null || (bArrC = iVar.c()) == null) ? "" : new String(bArrC, 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d("ECP_C2P_OPEN_ANDROID_APP_VIRTUAL_MACHINE", "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f47829h = jSONObject.optInt("width");
                int iOptInt = jSONObject.optInt("height");
                this.f47830i = iOptInt;
                this.f57083g.E(this.f47829h, iOptInt);
            } catch (JSONException e7) {
                L.e("ECP_C2P_OPEN_ANDROID_APP_VIRTUAL_MACHINE", e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + " {width=" + this.f47829h + ", height=" + this.f47830i + "}";
    }
}
