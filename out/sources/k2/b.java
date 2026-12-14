package k2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import i2.h;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.d;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f48686a = 200;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f48687b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static MirrorStandardDialog f48688c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f48689d = false;

    class a implements MirrorDialog.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f48690a;

        a(Runnable runnable) {
            this.f48690a = runnable;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            L.d("ChangeOrientationHandle", "mDrawOverlayDialog dismiss: " + i7);
            boolean unused = b.f48689d = false;
            Runnable runnable = this.f48690a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    private static void b(Context context) {
        c cVar = f48687b;
        if (cVar != null) {
            cVar.f(context);
        }
    }

    private static void c(Context context) {
        c cVar = f48687b;
        if (cVar != null) {
            cVar.h(context);
        }
    }

    private static void d(Context context) {
        c cVar = f48687b;
        if (cVar != null) {
            cVar.e(context);
        }
    }

    private static void e(Context context) {
        c cVar = f48687b;
        if (cVar != null) {
            cVar.d(context);
        }
    }

    private static void f(Context context) {
        c cVar = f48687b;
        if (cVar != null) {
            cVar.g(context);
        }
    }

    public static boolean h(Context context) {
        if (context == null) {
            context = x.a();
        }
        return Settings.canDrawOverlays(context);
    }

    public static void i() {
        MirrorStandardDialog mirrorStandardDialog = f48688c;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            return;
        }
        f48688c.dismiss();
    }

    public static int j() {
        return f48686a;
    }

    public static boolean k() {
        MirrorStandardDialog mirrorStandardDialog = f48688c;
        return mirrorStandardDialog != null && mirrorStandardDialog.isShowing();
    }

    public static boolean l() {
        c cVar = f48687b;
        if (cVar != null) {
            return cVar.a();
        }
        return false;
    }

    public static boolean m() {
        c cVar = f48687b;
        if (cVar != null) {
            return cVar.b();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(int i7, h hVar, Runnable runnable) {
        if (i7 == 6) {
            f48688c = (MirrorStandardDialog) d.f(MirrorStandardDialog.class);
        } else {
            f48688c = (MirrorStandardDialog) d.d(MirrorStandardDialog.class);
        }
        MirrorStandardDialog mirrorStandardDialog = f48688c;
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setContent(R.string.open_draw_overlays_permission);
            f48688c.setEnterText(R.string.tosetting);
            f48688c.setCancelText(R.string.ec_usb_cancel);
            f48688c.setActionListener(hVar);
            f48688c.setCanceledOnTouchOutside(false);
            f48688c.setDismissClickButton(false);
            f48688c.show();
            f48688c.setOnDismissListener(new a(runnable));
        }
    }

    public static void o(Activity activity) {
        if (activity != null) {
            try {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + activity.getPackageName()));
                intent.putExtra("name", "name");
                activity.startActivityForResult(intent, 10006);
            } catch (Exception e7) {
                L.e("ChangeOrientationHandle", e7);
            }
        }
    }

    public static void p(c cVar) {
        f48687b = cVar;
    }

    public static void q(int i7, Context context) {
        L.ps("ChangeOrientationHandle", "orientation:" + i7);
        f48686a = i7;
        if (o0.z().k()) {
            L.v("ChangeOrientationHandle", "system virtual display show, skip change orientation");
            return;
        }
        if (i7 == 50) {
            e(context);
            return;
        }
        if (i7 == 60) {
            f(context);
            return;
        }
        if (i7 == 100) {
            d(context);
        } else if (i7 != 300) {
            b(context);
        } else {
            c(context);
        }
    }

    public static void r(final h hVar, final int i7, final Runnable runnable) {
        if (f48689d) {
            L.d("ChangeOrientationHandle", "skip mDrawOverlayDialog is showing");
            return;
        }
        MirrorStandardDialog mirrorStandardDialog = f48688c;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            f48689d = true;
            j.q(new Runnable() { // from class: k2.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.n(i7, hVar, runnable);
                }
            }, 100L);
        }
    }

    public static void s(String str) {
        c cVar = f48687b;
        if (cVar != null) {
            cVar.c(str);
        }
    }
}
