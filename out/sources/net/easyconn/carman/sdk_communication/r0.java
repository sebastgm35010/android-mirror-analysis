package net.easyconn.carman.sdk_communication;

import java.util.List;
import java.util.Map;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SystemNotifyManager;
import net.easyconn.carman.utils.WifiNetworkOwner;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f57020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f57021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f57022c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H0() {
        if (net.easyconn.carman.j.j()) {
            return;
        }
        net.easyconn.carman.common.base.o0.z().K0();
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void A(List list, int i7, long j7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.A(list, i7, j7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void A0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.A0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void B() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.B();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void B0(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.B0(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void C(int[] iArr) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.C(iArr);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void C0(boolean z6, boolean z7, boolean z8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.C0(z6, z7, z8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void D(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.D(ecp_c2p_client_info);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void D0(int i7, int i8, int i9) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.D0(i7, i8, i9);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void E(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.E(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void E0(JSONObject jSONObject) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.E0(jSONObject);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void F(byte[] bArr) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.F(bArr);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void F0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.F0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void G() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.G();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void H(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.H(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void I(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.I(str);
        }
    }

    void I0(q qVar) {
        this.f57022c = qVar;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void J(String str, String str2, String str3) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.J(str, str2, str3);
        }
    }

    void J0(b0 b0Var) {
        this.f57021b = b0Var;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void K(l lVar) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.K(lVar);
        }
    }

    void K0(f0 f0Var) {
        this.f57020a = f0Var;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void L() {
        L.d("PxcServiceCallBack", "onReceiveRvMirrorStop()");
        this.f57020a.K(false);
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void M(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.M(str);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void N(int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.N(i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void O(h4.g.a aVar) {
        b0 b0Var = this.f57021b;
        if (b0Var != null) {
            b0Var.M0(aVar);
        }
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.O(aVar);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void P(boolean z6) {
        L.d("PxcServiceCallBack", "onPxcForCarConnectChanged: " + z6);
        if (z6) {
            WifiNetworkOwner.getInstance().dismissMirroringDialog(true);
            a3.i(true, "onPxcForCarConnectChanged");
        } else {
            net.easyconn.carman.common.base.o0.z().j0();
            net.easyconn.carman.common.base.o0.z().m("onPxcForCarConnectChanged disconnect");
            s.A(true);
        }
        if (!BuildConfigBridge.getImpl().isPipeSdk()) {
            if (z6) {
                SystemNotifyManager.getInstance().onEcConnected();
            } else {
                SystemNotifyManager.getInstance().onEcDisconnected();
            }
        }
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.P(z6);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void Q(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.Q(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void R(i4.d dVar) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.R(dVar);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void S(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.S(z6, z7, z8, z9, z10);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void T() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.T();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void U(h4.o oVar) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.U(oVar);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void V(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.V(str);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void W() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.W();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void X() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.X();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void Y(short s6, short s7, short s8, short s9, short s10) {
        int iF = this.f57020a.F();
        int iE = this.f57020a.E();
        L.d("PxcServiceCallBack", "onReceiveRvScreenTouch() width :" + iF + ",height:" + iE + ",pointX:" + ((int) s6) + ",pointY:" + ((int) s7) + ",eventType:" + ((int) s8) + ",keyValue:" + ((int) s9));
        net.easyconn.carman.common.base.o0.z().o(iF, iE, s6, s7, s8, s9, s10);
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void Z() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.Z();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void a(int i7, int i8) {
        L.d("PxcServiceCallBack", "onReceiveRvMirrorStart() width :" + i7 + ",controlType:" + i8);
        this.f57020a.J(i7, i8);
        this.f57020a.K(true);
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public int a0(r4.b bVar) {
        q qVar = this.f57022c;
        if (qVar != null) {
            return qVar.a0(bVar);
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void b(Boolean bool) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.b(bool);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void b0(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.b0(str);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void c() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.c();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void c0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.c0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void d() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.d();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void d0(JSONObject jSONObject) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.d0(jSONObject);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void e(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.e(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public boolean e0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            return qVar.e0();
        }
        return false;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void f() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.f();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void f0(String str, String str2, int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.f0(str, str2, i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void g(int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.g(i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void g0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.g0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void h(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.h(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void h0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.h0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void i() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.i();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public boolean i0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            return qVar.i0();
        }
        return false;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void j() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.j();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void j0(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.j0(str);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void k(boolean z6, int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.k(z6, i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void k0(JSONObject jSONObject) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.k0(jSONObject);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void l(int[] iArr) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.l(iArr);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void l0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.l0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void m(JSONObject jSONObject) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.m(jSONObject);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void m0(List list) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.m0(list);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void n(List list) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.n(list);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void n0(String str, int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.n0(str, i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void o() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.o();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void o0(int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.o0(i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public Map onReceiveQueryGps() {
        q qVar = this.f57022c;
        if (qVar != null) {
            return qVar.onReceiveQueryGps();
        }
        return null;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void onReceiveQueryWeather() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.onReceiveQueryWeather();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public boolean p() {
        q qVar = this.f57022c;
        if (qVar != null) {
            return qVar.p();
        }
        return true;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void p0(int[] iArr) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.p0(iArr);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void q(boolean z6) {
        if (!z6) {
            this.f57020a.K(false);
        }
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.q(z6);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void q0(int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.q0(i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void r() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.r();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void r0(boolean z6) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.r0(z6);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void s(int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.s(i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void s0(boolean z6) {
        L.d("PxcServiceCallBack", "onPxcForMCULiteConnectChanged: " + z6);
        if (!z6) {
            net.easyconn.carman.common.base.o0.z().j0();
            net.easyconn.carman.common.base.o0.z().m("onPxcForMCULiteConnectChanged disconnect");
        }
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.s0(z6);
        }
        if (BuildConfigBridge.getImpl().isPipeSdk()) {
            return;
        }
        if (z6) {
            SystemNotifyManager.getInstance().onEcConnected();
        } else {
            SystemNotifyManager.getInstance().onEcDisconnected();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void t() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.t();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void t0(String str, int i7) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.t0(str, i7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void u(JSONObject jSONObject) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.u(jSONObject);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void u0(int i7, int i8) {
        L.d("PxcServiceCallBack", "onReceiveRvInfo() version :" + i7 + ",controlType:" + i8);
        this.f57020a.L(i7);
        this.f57020a.I(i8);
        if (i7 >= 5000) {
            net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.q0
                @Override // java.lang.Runnable
                public final void run() {
                    r0.H0();
                }
            });
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void v(String str, String str2, String str3, String str4) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.v(str, str2, str3, str4);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void v0(String str, String str2) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.v0(str, str2);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public int w(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        q qVar = this.f57022c;
        if (qVar != null) {
            return qVar.w(ecp_c2p_client_info);
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void w0(List list, int i7, int i8) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.w0(list, i7, i8);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void x() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.x();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void x0() {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.x0();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void y(int[] iArr) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.y(iArr);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void y0(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.y0(str);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void z(int[] iArr) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.z(iArr);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.q
    public void z0(String str) {
        q qVar = this.f57022c;
        if (qVar != null) {
            qVar.z0(str);
        }
    }
}
