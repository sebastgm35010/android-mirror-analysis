package q2;

import android.content.Context;
import com.carbit.map.sdk.CarbitMapSDK;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.bridge.UmengBridge;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.utils.AppCommonInfoPrinter;
import net.easyconn.carman.utils.CodecTypeUtil;
import net.easyconn.carman.utils.DeviceInfoUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f59961a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f59962b = new AtomicBoolean(false);

    public static void d(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append("destroy() ->>> isPreInit:");
        AtomicBoolean atomicBoolean = f59961a;
        sb.append(atomicBoolean.get());
        sb.append(" isInit: ");
        AtomicBoolean atomicBoolean2 = f59962b;
        sb.append(atomicBoolean2.get());
        L.d("PreInit", sb.toString());
        atomicBoolean.set(false);
        atomicBoolean2.set(false);
        g5.f.D().w();
        net.easyconn.carman.common.h.f();
    }

    public static void e(Context context) {
        AtomicBoolean atomicBoolean = f59962b;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        net.easyconn.carman.speech.x.f().g();
        i(context);
        UmengBridge.getImpl().init(context);
        L.d("PreInit", "init() ->>> ");
        PermissionCheck.init();
        l2.j(context).r();
        long jCurrentTimeMillis = System.currentTimeMillis();
        final g5.f fVarD = g5.f.D();
        fVarD.I(context, new g5.f.n() { // from class: q2.m0
            @Override // g5.f.n
            public final void A() {
                p0.h(fVarD);
            }
        });
        x3.a.i().f();
        net.easyconn.carman.mirror.vm.a.c();
        VmFlowManager.K().P(null);
        L.d("PreInit", "init() ->>> appInfoManager.initAppInfoData() cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        DeviceInfoUtil.checkUpload(2);
        CodecTypeUtil.init(context, false);
        if (h0.K()) {
            CarbitMapSDK.INSTANCE.setSupportAutoTrack(false);
        }
        AppCommonInfoPrinter.printInitInfo();
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0 || !GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            L.d("PreInit", "init() ->>> Google Play Services not available");
        } else {
            a3.c.c(net.easyconn.carman.common.base.x.a());
            a3.c.b(net.easyconn.carman.common.base.x.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f() {
        net.easyconn.carman.mirror.vm.c0.l0().t0(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(g5.f fVar) {
        fVar.L(new g5.f.n() { // from class: q2.o0
            @Override // g5.f.n
            public final void A() {
                p0.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(final g5.f fVar) {
        fVar.J(new g5.f.o() { // from class: q2.n0
            @Override // g5.f.o
            public final void onRefreshThirdApp() {
                p0.g(fVar);
            }
        });
    }

    public static void i(Context context) {
        AtomicBoolean atomicBoolean = f59961a;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        UmengBridge.getImpl().preInit(context);
        L.d("PreInit", "preInit() ->>> EngineManager.onCreate cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
