package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class u extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f48535a;

    public u(Context context) {
        super(context);
    }

    public void a(String str) {
        this.f48535a = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131840;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        if (this.f48535a == null) {
            return 0;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("text", this.f48535a);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
