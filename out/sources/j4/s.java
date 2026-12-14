package j4;

import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class s extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f48525c = "ECP_P2C_INPUT_SELECTION";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48527b;

    public s(Context context) {
        super(context);
    }

    public void a(int i7) {
        if (i7 >= 0) {
            this.f48526a = i7;
        } else {
            this.f48526a = 0;
        }
    }

    public void b(int i7) {
        if (this.f48527b >= 0) {
            this.f48527b = i7;
        } else {
            this.f48527b = 0;
        }
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 1879048240;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TtmlNode.START, this.f48526a);
            jSONObject.put("stop", this.f48527b);
        } catch (JSONException e7) {
            L.e(f48525c, e7);
        }
        L.d(f48525c, "send:" + jSONObject);
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
