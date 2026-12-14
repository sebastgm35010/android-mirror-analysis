package j4;

import android.content.Context;
import java.nio.ByteBuffer;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class j extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f48504a;

    public j(Context context) {
        super(context);
    }

    public void a(ByteBuffer byteBuffer, int i7) {
        byte[] bArr = new byte[i7];
        this.f48504a = bArr;
        byteBuffer.get(bArr, 0, i7);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 1610612768;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public x0.a getResponseProcessType() {
        return x0.a.None;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        this.mCmdBaseReq.j(this.f48504a);
        return 0;
    }
}
