package j4;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class f extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f48488a;

    public f(Context context) {
        super(context);
    }

    public void a(ByteBuffer byteBuffer, int i7) {
        byte[] bArr = new byte[i7];
        this.f48488a = bArr;
        byteBuffer.get(bArr, 0, i7);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 1610612784;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public x0.a getResponseProcessType() {
        return x0.a.None;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int onResponse() {
        if (this.mCmdResp.c() != null && this.mCmdResp.d() > 0) {
            try {
                if (!"true".equalsIgnoreCase(new JSONObject(new String(this.mCmdResp.c(), 0, this.mCmdResp.d(), StandardCharsets.UTF_8)).optString("accept"))) {
                    return -1;
                }
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        this.mCmdBaseReq.j(this.f48488a);
        return 0;
    }
}
