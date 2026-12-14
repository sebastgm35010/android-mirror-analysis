package p4;

import android.R;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class c extends t0 {
    public c(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.dimen.accessibility_magnification_thumbnail_padding;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        SpUtil.setDefaultLaunchVirtualMachine(x.a(), false);
        o0.z().C0(false);
        this.f57083g.W();
        return 0;
    }
}
