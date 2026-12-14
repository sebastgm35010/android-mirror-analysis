package i4;

import android.R;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f47956h;

    public b(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.color.system_neutral1_100;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC = this.f57079c.c();
        int iD = this.f57079c.d();
        if (bArrC != null && iD > 0) {
            byte[] bArr = new byte[iD];
            this.f47956h = bArr;
            System.arraycopy(bArrC, 0, bArr, 0, iD);
        }
        byte[] bArr2 = this.f47956h;
        if (bArr2 != null && bArr2.length > 0) {
            this.f57083g.F(bArr2);
        }
        return 0;
    }
}
