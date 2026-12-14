package r4;

import android.R;
import com.google.protobuf.InvalidProtocolBufferException;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.t;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d extends t0 {
    public d(q qVar) {
        super(qVar);
    }

    public static String h(byte[] bArr) {
        L.d("MCU_C2P_START_OTA", "byteArray.length: " + bArr.length);
        StringBuilder sb = new StringBuilder();
        for (byte b7 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b7)));
        }
        return sb.toString();
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.drawable.ic_menu_help;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        t tVarO;
        if (this.f57079c.c() == null || this.f57079c.d() <= 0) {
            tVarO = null;
        } else {
            try {
                L.d("MCU_C2P_START_OTA", "data is: " + this.f57079c.d() + SearchAddress.SEPARATOR + h(this.f57079c.c()));
                tVarO = t.o(c(this.f57079c.c(), this.f57079c.d()));
            } catch (InvalidProtocolBufferException e7) {
                L.e("MCU_C2P_START_OTA", e7);
                tVarO = null;
            }
        }
        L.d("MCU_C2P_START_OTA", "receive: " + tVarO);
        if (tVarO == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (t.c cVar : tVarO.i()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sid", cVar.f());
                jSONObject.put("vc", cVar.h());
                arrayList.add(jSONObject);
            }
        } catch (Exception e8) {
            L.e("MCU_C2P_START_OTA", e8);
        }
        this.f57083g.w0(arrayList, tVarO.j(), tVarO.h());
        return 0;
    }
}
