package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class x extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48541a;

    public x(Context context, int i7) {
        super(context);
        this.f48541a = i7;
        L.d(x0.TAG, "ECP_P2C_NOTIFY_PARALLEL_WORLD_AUDIO_SOURCE: audioSourceType=" + i7);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 132208;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("audioSource", this.f48541a);
        } catch (JSONException e7) {
            L.e(x0.TAG, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return "ECP_P2C_NOTIFY_PARALLEL_WORLD_CACHE{noticeType=" + this.f48541a + '}';
    }
}
