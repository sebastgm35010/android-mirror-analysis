package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class p0 extends net.easyconn.carman.sdk_communication.t0 {
    public p0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67184;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        if (str.length() > 0) {
            try {
                this.f57083g.j0(str);
            } catch (Exception e7) {
                L.e(this.f57077a, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
