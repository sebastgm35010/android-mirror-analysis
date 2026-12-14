package m4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends t0 {
    public b(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 196640;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC = this.f57079c.c();
        if (bArrC != null && this.f57079c.d() == 16) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrC, 0, this.f57079c.d());
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            this.f57083g.a(byteBufferWrap.getInt(), byteBufferWrap.getInt());
        }
        return 0;
    }
}
