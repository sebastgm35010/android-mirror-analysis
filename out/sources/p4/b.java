package p4;

import android.R;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b extends t0 {
    public b(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.dimen.accessibility_magnification_indicator_width;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        if (str.length() > 0) {
            try {
                SpUtil.setDefaultLaunchVirtualMachine(this.f57081e, new JSONObject(str).optBoolean("auto_start_vm", false));
            } catch (Throwable th) {
                L.e(this.f57077a, th);
            }
        }
        return 0;
    }
}
