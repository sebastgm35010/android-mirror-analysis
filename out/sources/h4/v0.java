package h4;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.nio.charset.StandardCharsets;
import java.util.List;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class v0 extends net.easyconn.carman.sdk_communication.t0 {
    public v0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67504;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        String str = (iVar == null || (bArrC = iVar.c()) == null) ? null : new String(bArrC, 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                List array = GsonUtils.parseArray(jSONObject.getJSONArray("info").toString(), JSONObject.class);
                int iOptInt = jSONObject.optInt("splitSize");
                this.f57083g.A(array, iOptInt, (long) ((((double) iOptInt) / ((double) jSONObject.optInt(DirectionsCriteria.ANNOTATION_SPEED))) * 1000.0d));
            } catch (Exception e7) {
                L.e(this.f57077a, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
