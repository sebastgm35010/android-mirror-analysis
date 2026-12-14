package p4;

import android.R;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class f extends t0 {
    public f(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.dimen.accessibility_window_magnifier_min_size;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        this.f57083g.V(str);
        return 0;
    }
}
