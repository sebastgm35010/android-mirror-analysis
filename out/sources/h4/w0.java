package h4;

import android.util.Base64;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.RSAUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class w0 extends net.easyconn.carman.sdk_communication.t0 {
    public w0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66720;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        String str = (iVar == null || (bArrC = iVar.c()) == null) ? "" : new String(bArrC, 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("userName");
                byte[] bArrDecode = Base64.decode(jSONObject.optString("pwd"), 2);
                byte[] bArrDecryptByPrivateKey1 = RSAUtil.decryptByPrivateKey1(this.f57081e, bArrDecode, bArrDecode.length);
                if (bArrDecryptByPrivateKey1 != null) {
                    this.f57083g.f0(strOptString, new String(bArrDecryptByPrivateKey1), jSONObject.optInt("dataPort"), jSONObject.optInt("ctrlPort"));
                } else {
                    L.e(this.f57077a, "ota decrypt error");
                }
            } catch (JSONException e7) {
                L.e(this.f57077a, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
