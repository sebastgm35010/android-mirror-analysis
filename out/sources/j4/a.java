package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f48441a;

    public a(Context context) {
        super(context);
        this.f48441a = Boolean.FALSE;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131600;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        if (this.f48441a == null) {
            return 0;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sendPlayEvent", this.f48441a);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
