package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class v extends x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f48536b = "ECP_P2C_NAVI_STATUS";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48537a;

    public v(Context context) {
        super(context);
    }

    public void a(boolean z6) {
        this.f48537a = z6;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131552;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", this.f48537a);
        } catch (JSONException e7) {
            L.e(f48536b, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        L.d(f48536b, jSONObject.toString());
        return 0;
    }
}
