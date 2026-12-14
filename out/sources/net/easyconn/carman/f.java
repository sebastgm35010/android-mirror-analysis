package net.easyconn.carman;

import android.app.Activity;
import android.app.Application;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f55228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Runnable f55229b = new Runnable() { // from class: net.easyconn.carman.e
        @Override // java.lang.Runnable
        public final void run() {
            f.e();
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b.AbstractC0272b f55230c = new a();

    class a extends b.AbstractC0272b {
        a() {
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityPause(Activity activity) {
            super.onActivityPause(activity);
            L.d("AppStackChecker", "onActivityPause exit = " + j.j() + ", isStart = " + b.n().q());
            j.i().n(f.f55229b);
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityResume(Activity activity) {
            super.onActivityResume(activity);
            L.d("AppStackChecker", "onActivityResume ");
            j.i().n(f.f55229b);
            j.i().g(f.f55229b, 1000);
            net.easyconn.carman.common.bluetoothpair.p.N().C0(true);
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityStop(Activity activity, int i7) {
            boolean zQ = b.n().q();
            L.d("AppStackChecker", "onActivityStop exit = " + j.j() + ", isStart = " + zQ);
            if (j.j() || zQ) {
                return;
            }
            f.d().f();
        }
    }

    private f() {
    }

    public static f d() {
        if (f55228a == null) {
            synchronized (f.class) {
                try {
                    if (f55228a == null) {
                        f55228a = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f55228a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e() {
        net.easyconn.carman.mirror.vm.q.e().f("DelayCheckerRunnable", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.mirror.vm.q.e().i("onAppPause", applicationA.getString(net.easyconn.carman.common.R.string.please_keep_app_open).replace(applicationA.getString(net.easyconn.carman.common.R.string.placeholder_app), AppInfoUtil.getSelfAppName(applicationA)));
    }

    public static void i() {
    }

    public void g() {
        L.d("AppStackChecker", TtmlNode.START);
        b.n().m(f55230c);
    }

    public void h() {
        L.d("AppStackChecker", "stop");
        b.n().x(f55230c);
    }
}
