package net.easyconn.carman.common.base.mirror;

import android.view.View;
import android.view.ViewGroup;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l0 f54499b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VirtualScreenRoot f54500a;

    private l0() {
    }

    public static l0 d() {
        if (f54499b == null) {
            synchronized (l0.class) {
                try {
                    if (f54499b == null) {
                        f54499b = new l0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54499b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        synchronized (l0.class) {
            L.d("VirtualScreenViewManage", "release() onMainThread vScreenRootView: " + this.f54500a);
            VirtualScreenRoot virtualScreenRoot = this.f54500a;
            if (virtualScreenRoot != null) {
                this.f54500a = null;
                virtualScreenRoot.onDestroy();
                try {
                    if (virtualScreenRoot.getParent() instanceof ViewGroup) {
                        ((ViewGroup) virtualScreenRoot.getParent()).removeView(virtualScreenRoot);
                    }
                } catch (Exception e7) {
                    L.e("VirtualScreenViewManage", e7);
                }
            }
        }
    }

    public void c() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.o();
        }
    }

    public View e() {
        return this.f54500a;
    }

    public void f() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54497b.h();
            }
        });
    }

    public boolean g() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            return virtualScreenRoot.p();
        }
        return false;
    }

    public void j() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.onBackPressed();
        }
    }

    public void k() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.r();
        }
    }

    public boolean l(int i7) {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot == null) {
            return false;
        }
        virtualScreenRoot.k(i7);
        return true;
    }

    public boolean m(int i7) {
        L.d("VirtualScreenViewManage", "vScreenRootView = " + this.f54500a);
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot == null) {
            return false;
        }
        virtualScreenRoot.e(i7);
        return true;
    }

    public void n() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.s();
        }
    }

    public synchronized void o() {
        L.d("VirtualScreenViewManage", "onPresentationDismiss() vScreenRootView: " + this.f54500a);
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.onDismiss();
            try {
                if (this.f54500a.getParent() instanceof ViewGroup) {
                    ((ViewGroup) this.f54500a.getParent()).removeView(this.f54500a);
                }
            } catch (Exception e7) {
                L.e("VirtualScreenViewManage", e7);
            }
        }
    }

    public void p() {
        VirtualScreenRoot virtualScreenRoot = this.f54500a;
        if (virtualScreenRoot != null) {
            virtualScreenRoot.a();
        }
    }

    public void q() {
        L.d("VirtualScreenViewManage", "release() ");
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54494b.i();
            }
        });
    }

    public void r(VirtualScreenRoot virtualScreenRoot) {
        this.f54500a = virtualScreenRoot;
    }
}
