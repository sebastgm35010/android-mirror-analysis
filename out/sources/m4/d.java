package m4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends t0 {
    public d(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 1610809424;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC = this.f57079c.c();
        if (bArrC != null && this.f57079c.d() >= 8) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrC, 0, this.f57079c.d());
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            this.f57083g.u0(byteBufferWrap.getInt(), byteBufferWrap.getInt());
        }
        return 0;
    }
}
