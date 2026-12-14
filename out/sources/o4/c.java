package o4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f59200d;

    public c(Context context) {
        super(context);
    }

    public void a(String str) {
        this.f59199c = str;
    }

    public void b(String str) {
        this.f59200d = str;
    }

    public void c(String str) {
        this.f59198b = str;
    }

    public void d(String str) {
        this.f59197a = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 524352;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ssid", this.f59197a);
        jSONObject.put("pwd", this.f59198b);
        jSONObject.put("auth", this.f59199c);
        jSONObject.put("ip", this.f59200d);
        L.d(x0.TAG, "send:" + jSONObject);
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return "EBT_P2C_NOTIFY_AP_INFO{SSID='" + this.f59197a + "', pwd='" + this.f59198b + "', auth='" + this.f59199c + "', ip='" + this.f59200d + "'}";
    }
}
