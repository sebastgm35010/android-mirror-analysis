package r4;

import android.R;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.HashMap;
import net.easyconn.carman.i1;
import net.easyconn.carman.m;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.sdk_communication.o;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.sdk_communication.w0;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class b extends t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f60086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f60087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f60088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f60089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f60090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f60091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f60092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o f60093o;

    public b(q qVar, o oVar) {
        super(qVar);
        this.f60093o = oVar;
    }

    private static boolean h(Integer num, String str) {
        return ECP_C2P_CLIENT_INFO.k(String.valueOf(num), str);
    }

    private int n() {
        L.d("MCU_C2P_CLIENT_INFO", "verifyFlavorFailure: ");
        this.f57083g.n0(this.f60090l, this.f60089k.intValue());
        try {
            Thread.sleep(1000L);
            return -2147483642;
        } catch (InterruptedException e7) {
            e7.printStackTrace();
            return -2147483642;
        }
    }

    private int o(m mVar) {
        int iA0 = this.f57083g.a0(this);
        if (iA0 == 0) {
            ChannelUtil.initLinkChannel(this.f57081e, String.valueOf(mVar.q()));
            SpUtil.put(this.f57081e, "sp_flavor", this.f60089k);
            SpUtil.setCarHuid(this.f57081e, this.f60091m);
            h0.k(this.f57081e).n().E(this);
            h0.k(this.f57081e).s(2);
            L.d("MCU_C2P_CLIENT_INFO", "supportOTA:" + l() + ", supportGPS:" + k() + ", supportWeather:" + m());
            SpUtil.putSupportFunction(this.f60088j);
            this.f60093o.b(this.f60090l, this.f60091m, mVar.w(), "");
        }
        return iA0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.drawable.checkbox_on_background;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        m mVarN;
        if (this.f57079c.c() == null || this.f57079c.d() <= 0) {
            mVarN = null;
        } else {
            try {
                mVarN = m.N(c(this.f57079c.c(), this.f57079c.d()));
            } catch (InvalidProtocolBufferException e7) {
                L.e("MCU_C2P_CLIENT_INFO", e7);
                mVarN = null;
            }
        }
        L.d("MCU_C2P_CLIENT_INFO", "receive: " + mVarN);
        if (mVarN == null) {
            return -2147483644;
        }
        this.f60086h = mVarN.x();
        this.f60087i = mVarN.v();
        this.f60088j = mVarN.y();
        this.f60090l = String.valueOf(mVarN.q());
        this.f60089k = Integer.valueOf(mVarN.s());
        this.f60091m = mVarN.u();
        this.f60092n = mVarN.B();
        HashMap map = new HashMap();
        map.put("chuid", mVarN.t() + "+" + this.f60090l + "+" + this.f60091m);
        i1.onAction(h2.a.HARDWARE_AUTH_STATE, map);
        w0.g(j(), this.f60090l);
        return h(this.f60089k, this.f60090l) ? o(mVarN) : n();
    }

    public int i() {
        return 20;
    }

    public boolean j() {
        return this.f60089k.intValue() == 3;
    }

    public boolean k() {
        return (this.f60088j & 4) == 4;
    }

    public boolean l() {
        return (this.f60088j & 1) == 1;
    }

    public boolean m() {
        return (this.f60088j & 2) == 2;
    }
}
