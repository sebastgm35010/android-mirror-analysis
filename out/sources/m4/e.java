package m4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends t0 {
    public e(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 196672;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC = this.f57079c.c();
        if (bArrC != null && this.f57079c.d() == 10) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrC, 0, this.f57079c.d());
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            short s6 = byteBufferWrap.getShort();
            short s7 = byteBufferWrap.getShort();
            short s8 = byteBufferWrap.getShort();
            short s9 = byteBufferWrap.getShort();
            this.f57083g.Y(s7, s8, s6, byteBufferWrap.getShort(), s9);
        }
        return 0;
    }
}
