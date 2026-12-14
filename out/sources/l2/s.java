package l2;

import android.view.View;
import net.easyconn.carman.common.view.NiLockFloatLayout;

/* JADX INFO: loaded from: classes7.dex */
public class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static s f53301c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NiLockFloatLayout f53302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f53303b;

    private s() {
    }

    public static s c() {
        if (f53301c == null) {
            synchronized (s.class) {
                try {
                    if (f53301c == null) {
                        f53301c = new s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53301c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        NiLockFloatLayout niLockFloatLayout = this.f53302a;
        if (niLockFloatLayout != null) {
            niLockFloatLayout.setVisibility(8);
            this.f53302a.setLocked(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (this.f53302a != null) {
            if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().k0() && this.f53303b) {
                this.f53302a.setVisibility(0);
            } else {
                this.f53302a.setVisibility(8);
            }
        }
    }

    public View d() {
        NiLockFloatLayout niLockFloatLayout = this.f53302a;
        if (niLockFloatLayout != null) {
            return niLockFloatLayout.getFloatView();
        }
        return null;
    }

    public void g() {
        net.easyconn.carman.j.p(new Runnable() { // from class: l2.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f53300b.e();
            }
        });
    }

    public void h() {
        net.easyconn.carman.j.p(new Runnable() { // from class: l2.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f53299b.f();
            }
        });
    }
}
