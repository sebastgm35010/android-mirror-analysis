package net.easyconn.carman.sdk_communication.P2C;

import android.content.Context;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f56881d = "ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f56884c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CallType {
    }

    public ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH(Context context) {
        super(context);
        this.f56882a = 0;
    }

    public void a(String str) {
        this.f56883b = str;
    }

    public void b(String str) {
        this.f56884c = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131200;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.f56882a);
            jSONObject.put("name", this.f56883b);
            jSONObject.put("number", this.f56884c);
        } catch (JSONException e7) {
            L.e(f56881d, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
