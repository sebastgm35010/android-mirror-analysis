package r4;

import android.R;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.s;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a extends t0 {
    public a(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.drawable.ic_lock_power_off;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        s sVarH;
        if (this.f57079c.c() == null || this.f57079c.d() <= 0) {
            sVarH = null;
        } else {
            try {
                sVarH = s.h(c(this.f57079c.c(), this.f57079c.d()));
            } catch (InvalidProtocolBufferException e7) {
                L.e("MCU_C2P_CHECK_OTA", e7);
                sVarH = null;
            }
        }
        L.d("MCU_C2P_CHECK_OTA", "receive: " + sVarH);
        if (sVarH == null) {
            return 0;
        }
        List<s.c> listE = sVarH.e();
        if (listE.isEmpty()) {
            L.w("MCU_C2P_CHECK_OTA", "list is empty");
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (s.c cVar : listE) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sid", cVar.f());
                jSONObject.put("vc", cVar.h());
                arrayList.add(jSONObject);
            }
        } catch (JSONException e8) {
            L.e("MCU_C2P_CHECK_OTA", e8);
        }
        this.f57083g.m0(arrayList);
        return 0;
    }
}
