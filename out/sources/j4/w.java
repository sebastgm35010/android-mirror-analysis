package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class w extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f48538c = "ECP_P2C_NOTIFY_FUNCTION_STATE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f48540b;

    public w(Context context) {
        super(context);
    }

    public void a(int i7, String str) {
        this.f48539a = i7;
        this.f48540b = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 132144;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", this.f48539a);
            String str = this.f48540b;
            if (str == null) {
                str = "";
            }
            jSONObject.put("phoneBtMac", str);
        } catch (JSONException e7) {
            L.e(f48538c, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + " {state:" + this.f48539a + ", phoneBtMac:" + this.f48540b + "}";
    }
}
