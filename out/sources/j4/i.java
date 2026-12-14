package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class i extends x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f48501b = "ECP_P2C_AUDIO_STOP";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.l f48502a;

    public i(Context context) {
        super(context);
    }

    public net.easyconn.carman.sdk_communication.l a() {
        return this.f48502a;
    }

    public void b(net.easyconn.carman.sdk_communication.l lVar) {
        this.f48502a = lVar;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131280;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.f48502a.f());
        } catch (JSONException e7) {
            L.e(f48501b, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + " send " + this.f48502a;
    }
}
