package r4;

import android.R;
import com.google.protobuf.InvalidProtocolBufferException;
import net.easyconn.carman.common.base.f1;
import net.easyconn.carman.common.base.l;
import net.easyconn.carman.common.base.s;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.n;
import net.easyconn.carman.o;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.u;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class c extends t0 {
    public c(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.drawable.ic_lock_idle_low_battery;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        n nVarF;
        if (this.f57079c.c() == null || this.f57079c.d() <= 0) {
            nVarF = null;
        } else {
            try {
                nVarF = n.F(c(this.f57079c.c(), this.f57079c.d()));
            } catch (InvalidProtocolBufferException e7) {
                L.e("MCU_C2P_START_MIRROR", e7);
                nVarF = null;
            }
        }
        L.d("MCU_C2P_START_MIRROR", "receive: " + nVarF + ", length:" + this.f57079c.d());
        if (nVarF != null) {
            int iU = nVarF.u();
            int iN = nVarF.n();
            int iT = nVarF.t();
            int iO = nVarF.o();
            u uVarS = nVarF.s();
            int i7 = iU & (-16);
            int i8 = iN & (-16);
            o.b bVarQ = o.q();
            bVarQ.i(i7);
            bVarQ.h(i8);
            bVarQ.g(iT);
            bVarQ.f(uVarS);
            o oVarA = bVarQ.a();
            L.d("MCU_C2P_START_MIRROR", "rly: " + oVarA);
            this.f57080d.j(oVarA.toByteArray());
            l lVar = new l();
            lVar.f54334a = i7;
            lVar.f54335b = i8;
            lVar.f54336c = iT;
            if (iO < 0) {
                iO = 0;
            }
            if (iO > 100) {
                iO = 100;
            }
            lVar.f54337d = iO;
            lVar.f54339f = nVarF.q();
            lVar.f54340g = nVarF.p();
            int iM = nVarF.m();
            if (iM <= 0) {
                lVar.f54338e = f1.k("", Math.min(i7, i8), Math.max(i7, i8), i7 > i8);
            } else {
                lVar.f54338e = iM;
            }
            int i9 = SpUtil.getInt(x.a(), "SP_DPI", 0);
            if (i9 > 0) {
                lVar.f54338e = i9;
                L.d("MCU_C2P_START_MIRROR", " muc debug finalDpi=" + i9);
            }
            L.d("MCU_C2P_START_MIRROR", "mcu lite dpi finalDpi= is: " + lVar.f54338e);
            s.i().t(lVar);
            s.i().m(false);
        }
        return 0;
    }
}
