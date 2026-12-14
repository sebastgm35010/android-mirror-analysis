package m4;

import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.RSAUtil;

/* JADX INFO: loaded from: classes8.dex */
public class a extends t0 {
    public a(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 196624;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC = this.f57079c.c();
        return (bArrC == null || bArrC.length <= 0 || !RSAUtil.decryptByPrivateKey(this.f57081e, bArrC, this.f57079c.d())) ? -2147483644 : 0;
    }
}
