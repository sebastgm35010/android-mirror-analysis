package net.easyconn.carman;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import net.easyconn.carman.accessibility.AccessibilityResultService;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f58448a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f58450c = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f58449b = new Handler(new b());

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeActivity homeActivity = (HomeActivity) z0.this.f58448a.get();
            if (homeActivity != null) {
                z0.this.k(homeActivity);
            }
            if (z0.this.f58450c != null) {
                z0.this.f58449b.removeCallbacks(z0.this.f58450c);
            }
            z0 z0Var = z0.this;
            z0Var.i(z0Var.f58450c, 1000);
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            return false;
        }
    }

    z0(HomeActivity homeActivity) {
        this.f58448a = new WeakReference(homeActivity);
    }

    private boolean g(BaseActivity baseActivity) {
        return AccessibilityResultService.a() != null ? l2.g.o(baseActivity, AccessibilityResultService.a()) : l2.g.n(baseActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(BaseActivity baseActivity) {
        if (!g(baseActivity) || AccessibilityResultService.a() == null) {
            return;
        }
        k2.b.q(200, baseActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final BaseActivity baseActivity) {
        boolean zG = g(baseActivity);
        if (net.easyconn.carman.sdk_communication.h0.k(baseActivity).m().g0()) {
            L.d("HomeActivityHandler", "startSelfWhenLauncherIsShowing is fix true mirror");
        }
        if (zG && k2.b.l()) {
            i(new Runnable() { // from class: net.easyconn.carman.y0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58442b.h(baseActivity);
                }
            }, System.currentTimeMillis() - k5.f.f48714b < 2000 ? 2000 : 500);
        }
    }

    public Handler f() {
        return this.f58449b;
    }

    public void i(Runnable runnable, int i7) {
        this.f58449b.postDelayed(runnable, i7);
    }

    void j() {
        this.f58449b.post(this.f58450c);
    }
}
