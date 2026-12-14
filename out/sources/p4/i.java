package p4;

import android.R;
import com.google.android.exoplayer2.C;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class i extends t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f59839h;

    public i(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.dimen.accessibility_autoclick_type_panel_divider_width;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        if (str.length() > 0) {
            try {
                this.f59839h = new JSONObject(str).optString(WiseOpenHianalyticsData.UNION_VERSION);
            } catch (JSONException e7) {
                L.e(this.f57077a, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("useVirtualMachine", SpUtil.isDefaultLaunchVirtualMachine(this.f57081e));
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        this.f57080d.j(jSONObject.toString().getBytes());
        return 0;
    }
}
