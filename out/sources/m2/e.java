package m2;

import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.PSNCache;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes7.dex */
public class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f53542c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f53543a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f53544b = new c();

    private e() {
    }

    public static e b() {
        if (f53542c == null) {
            synchronized (e.class) {
                try {
                    if (f53542c == null) {
                        f53542c = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53542c;
    }

    public static c h() {
        return b().f53544b;
    }

    @Override // m2.f
    public int a() {
        return Config.isSdk() ? this.f53544b.K() : this.f53543a.a();
    }

    public void c(v2.a aVar) {
        this.f53543a = new h();
        if (Config.isSdk()) {
            this.f53544b.n();
        }
    }

    public boolean d() {
        if (Config.isSdk()) {
            return this.f53544b.p();
        }
        return true;
    }

    public boolean e() {
        if (Config.isSdk()) {
            return this.f53544b.q();
        }
        return false;
    }

    public boolean f() {
        if (!Config.isSdk() || Config.isCfMOTO()) {
            return false;
        }
        return this.f53544b.r();
    }

    public void g(String str, a aVar) {
        if (Config.isSdk()) {
            PSNCache.getCache().preInit(str);
            net.easyconn.carman.ecsdk.a.i().l(str);
            this.f53544b.t(str);
            this.f53544b.u(Config.get().getEnvironment().k());
        }
    }

    public boolean i() {
        return Config.isSdk() ? this.f53544b.A() : OverSeaHelper.isShowWebBrowser(x.a());
    }

    public boolean j() {
        int iA = a();
        return (iA & 1) == 1 || (iA & 2) == 2 || (iA & 4) == 4 || iA == 0;
    }

    public boolean k() {
        if (Config.isSdk()) {
            return false;
        }
        return OverSeaHelper.isMirrorLandscape(x.a());
    }

    public boolean l() {
        if (Config.isSdk()) {
            return this.f53544b.U();
        }
        return true;
    }
}
