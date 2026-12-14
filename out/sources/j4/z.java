package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class z extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f48542d = "ECP_P2C_PAGE_STATUS";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48545c;

    public z(Context context) {
        super(context);
        this.f48544b = 0;
        this.f48545c = 0;
    }

    public void a(int i7, int i8) {
        b(i7, i8, 0);
    }

    public void b(int i7, int i8, int i9) {
        this.f48543a = i7;
        this.f48544b = i8;
        this.f48545c = i9;
        L.d(f48542d, "setPageStatus: " + this);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 132096;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page", this.f48543a);
            jSONObject.put("status", this.f48544b);
            jSONObject.put("type", this.f48545c);
        } catch (JSONException e7) {
            L.e(f48542d, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + " {page:" + this.f48543a + ",status:0x" + Integer.toHexString(this.f48544b) + ",type:" + this.f48545c + "}";
    }
}
