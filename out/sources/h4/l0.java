package h4;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class l0 extends net.easyconn.carman.sdk_communication.t0 {
    public l0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66640;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        JSONObject jSONObject = new JSONObject();
        try {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(this.f57081e).m().M();
            boolean zH0 = ecp_c2p_client_infoM != null ? ecp_c2p_client_infoM.h0() : false;
            jSONObject.put("time", Calendar.getInstance(DesugarTimeZone.getTimeZone("GMT")).getTime().getTime());
            TimeZone timeZone = TimeZone.getDefault();
            long timeInMillis = Calendar.getInstance(timeZone).getTimeInMillis();
            jSONObject.put("currentTime", timeInMillis + ((long) timeZone.getOffset(timeInMillis)));
            jSONObject.put("currentTimeZone", timeZone.getID());
            if (zH0) {
                jSONObject.put("dateTime", ((TextUtils.equals(ecp_c2p_client_infoM.t(), "21312") || TextUtils.equals(ecp_c2p_client_infoM.t(), "21313")) ? new SimpleDateFormat("dd:MM:yyyy HH:mm:ss:SSS", Locale.getDefault()) : new SimpleDateFormat("dd.MM.yyyy HH:mm:ss:SSS", Locale.getDefault())).format(new Date()));
            }
            try {
                L.d(this.f57077a, String.format("supportSyncCorrectTime:%s, reply:%s", Boolean.valueOf(zH0), jSONObject));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            this.f57080d.j(jSONObject.toString().getBytes());
            return 0;
        } catch (JSONException e8) {
            L.e(this.f57077a, e8);
            this.f57082f = e8;
            return C.RATE_UNSET_INT;
        }
    }
}
