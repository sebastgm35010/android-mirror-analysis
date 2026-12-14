package net.easyconn.carman.mirror.vm;

import android.app.Application;
import net.easyconn.carman.c2;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MirrorUtils;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile q f56214e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VmBackgroundDialog f56215a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f56217c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56216b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c2 f56218d = new a();

    class a implements c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f56219b;

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (q.this.f56216b) {
                q.this.f56216b = false;
                return;
            }
            if (z1.A().b() || l2.v.m(net.easyconn.carman.common.base.x.a()).q()) {
                L.e("VmBackgroundPresenter", "ready show toast but SplitMirrorManager onMirroring or phone call, skip !");
                return;
            }
            net.easyconn.carman.common.base.mirror.v.k(this.f56219b);
            q.this.f56217c = System.currentTimeMillis();
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void f(String str) {
            this.f56219b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56213b.b();
                }
            });
        }
    }

    private q() {
    }

    public static q e() {
        if (f56214e == null) {
            synchronized (q.class) {
                try {
                    if (f56214e == null) {
                        f56214e = new q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f56214e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i7) {
        this.f56215a = null;
    }

    private void h(String str, String str2) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        boolean zIsScreenOffOrLocked = ScreenBrightnessUtils.isScreenOffOrLocked();
        boolean zQ = net.easyconn.carman.b.n().q();
        boolean z6 = SpUtil.getBoolean(applicationA, "sp_show_vm_background", false);
        L.d("VmBackgroundPresenter", "showBackgroundDialog from = " + str + ", content = " + str2 + ", isScreenOff = " + zIsScreenOffOrLocked + ", isBackground = " + zQ + ", spShowDialog = " + z6);
        if (b0VarM.n() && y3.c.b() && !z6) {
            net.easyconn.carman.common.base.mirror.h.f().k();
            if (this.f56215a != null) {
                L.d("VmBackgroundPresenter", "VmBackgroundDialog is already show");
                return;
            }
            if (!VmFlowManager.K().U()) {
                j(str2);
                return;
            }
            VmBackgroundDialog vmBackgroundDialog = (VmBackgroundDialog) net.easyconn.carman.common.base.mirror.d.d(VmBackgroundDialog.class);
            this.f56215a = vmBackgroundDialog;
            if (vmBackgroundDialog != null) {
                vmBackgroundDialog.show();
                this.f56215a.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.mirror.vm.o
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        this.f56202a.g(i7);
                    }
                });
            }
        }
    }

    private void j(String str) {
        L.ps("VmBackgroundPresenter", "toastContent  content = " + str);
        this.f56218d.f(str);
        net.easyconn.carman.j.i().n(this.f56218d);
        net.easyconn.carman.j.i().g(this.f56218d, 500);
    }

    public void f(String str, boolean z6) {
        if ((!z6 && !net.easyconn.carman.b.n().q()) || ScreenBrightnessUtils.isScreenOffOrLocked() || this.f56215a == null) {
            return;
        }
        L.d("VmBackgroundPresenter", "from = " + str);
        this.f56215a.dismiss();
    }

    public void i(String str, String str2) {
        L.d("VmBackgroundPresenter", "showBackgroundDialogOrToast: from=" + str + " ,content=" + str2);
        if (MirrorUtils.isMirroring()) {
            L.d("VmBackgroundPresenter", "MediaProjectService or Split Mirror is already open");
            return;
        }
        if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n() && y3.c.b()) {
            if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof e2) {
                h(str, str2);
            } else {
                j(str2);
            }
        }
    }
}
