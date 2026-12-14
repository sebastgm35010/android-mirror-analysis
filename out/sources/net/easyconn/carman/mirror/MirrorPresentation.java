package net.easyconn.carman.mirror;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import java.lang.reflect.Field;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.VirtualScreenRoot;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorPresentation extends MirrorBasePresentation {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Context f55636j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private FrameLayout f55637k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f55638l0;

    private static class a extends ContextThemeWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f55639a;

        public a(Context context, Display display, Context context2, int i7) {
            super(context2, i7);
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            Configuration configuration = new Configuration();
            this.f55639a = new Resources(resources.getAssets(), displayMetrics, configuration);
            configuration.setLocales(resources.getConfiguration().getLocales());
        }

        @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
        public Resources getResources() {
            return this.f55639a;
        }
    }

    public MirrorPresentation(Context context, Display display, int i7) {
        this(context, display, i7, 0);
    }

    private FrameLayout.LayoutParams u() {
        Rect displayRect;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
        if (viewAreaConfigD != null && (displayRect = viewAreaConfigD.getDisplayRect()) != null) {
            int i7 = displayRect.right;
            int i8 = displayRect.left;
            layoutParams.width = i7 - i8;
            int i9 = displayRect.bottom;
            int i10 = displayRect.top;
            layoutParams.height = i9 - i10;
            layoutParams.leftMargin = i8;
            layoutParams.topMargin = i10;
        }
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v() {
        net.easyconn.carman.common.base.mirror.h.f().q();
    }

    private void w(Context context, Display display, int i7) {
        this.f55636j0 = context;
        try {
            L.d(b(), "reflectContext before getContext() :" + getContext());
            a aVar = new a(context, display, getContext(), i7);
            Field declaredField = Dialog.class.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            declaredField.set(this, aVar);
            L.d(b(), "reflectContext after getContext() :" + getContext());
        } catch (Throwable th) {
            L.e(b(), th);
        }
    }

    private void x() {
        Context context = this.f55636j0;
        if (context != null) {
            Resources resources = context.getResources();
            resources.updateConfiguration(resources.getConfiguration(), resources.getDisplayMetrics());
            this.f55636j0 = null;
        }
        try {
            Field declaredField = Dialog.class.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            declaredField.set(this, null);
        } catch (IllegalAccessException e7) {
            e7.printStackTrace();
        } catch (NoSuchFieldException e8) {
            e8.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public String b() {
        return "MirrorPresentation";
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public MirrorDialog c() {
        if (!isShowing()) {
            return null;
        }
        View viewE = net.easyconn.carman.common.base.mirror.l0.d().e();
        if (viewE instanceof VirtualPalaceGridRoot) {
            return ((VirtualPalaceGridRoot) viewE).getCurrentDialog();
        }
        return null;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public View f() {
        return net.easyconn.carman.common.base.mirror.l0.d().e();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public void j() {
        super.j();
        int i7 = MirrorBasePresentation.f54467i0;
        if (i7 != -1) {
            if (i7 == 1) {
                net.easyconn.carman.common.bluetoothpair.p.N().G0();
            } else if (i7 == 2 && net.easyconn.carman.common.base.o0.z().R()) {
                net.easyconn.carman.common.ftp.p.E().g0(new Runnable() { // from class: net.easyconn.carman.mirror.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MirrorPresentation.v();
                    }
                });
            }
            MirrorBasePresentation.f54467i0 = -1;
        }
        L.d(b(), "onResetAttach() sDialogPage: " + MirrorBasePresentation.f54467i0);
        View viewE = net.easyconn.carman.common.base.mirror.l0.d().e();
        if (viewE != null) {
            L.d(b(), "contentView:" + viewE);
            if (!((viewE instanceof VirtualPalaceGridRoot) && OpenMirrorAppBridge.getImpl().isFloatMirror()) && (!(viewE instanceof VirtualScreenRootMirrorPermission) || OpenMirrorAppBridge.getImpl().isFloatMirror())) {
                if (viewE instanceof VirtualScreenRoot) {
                    ((VirtualScreenRoot) viewE).q();
                    return;
                }
                return;
            }
            FrameLayout frameLayout = this.f55637k0;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            ((VirtualScreenRoot) viewE).onDestroy();
            VirtualScreenRoot virtualScreenRootT = t(getContext());
            this.f55637k0.addView(virtualScreenRootT);
            net.easyconn.carman.common.base.mirror.l0.d().r(virtualScreenRootT);
            int i8 = MirrorBasePresentation.f54466h0;
            if (i8 == -1 || i8 == -2) {
                return;
            }
            q(i8);
            MirrorBasePresentation.f54466h0 = -1;
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public void k() {
        super.k();
        net.easyconn.carman.common.base.mirror.l0.d().p();
        View viewE = net.easyconn.carman.common.base.mirror.l0.d().e();
        if ((viewE instanceof VirtualScreenRoot) && this.f55638l0) {
            ((VirtualScreenRoot) viewE).t(getContext());
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public void l() {
        super.l();
        x();
        net.easyconn.carman.common.base.mirror.l0.d().o();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        net.easyconn.carman.common.base.mirror.l0.d().j();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f55637k0 = frameLayout;
        setContentView(frameLayout, u());
        View viewE = net.easyconn.carman.common.base.mirror.l0.d().e();
        L.d(b(), "screenRootView: " + viewE);
        if (viewE == null) {
            VirtualScreenRoot virtualScreenRootT = t(getContext());
            this.f55637k0.addView(virtualScreenRootT);
            net.easyconn.carman.common.base.mirror.l0.d().r(virtualScreenRootT);
            this.f55638l0 = false;
        } else {
            ViewParent parent = viewE.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewE);
            }
            this.f55637k0.addView(viewE);
            this.f55638l0 = true;
        }
        L.d(b(), "onCreate() launchLayerPage: " + MirrorBasePresentation.f54466h0 + " launchDialogPage: " + MirrorBasePresentation.f54467i0);
        if (MirrorBasePresentation.f54466h0 == -1 && net.easyconn.carman.sdk_communication.h0.k(getContext()).m().c0()) {
            MirrorBasePresentation.f54466h0 = 1;
            L.d(b(), "onCreate()-> sLayerPage set default ECP_C2P_SWITCH_TO_APP_PAGE.ECP_APP_PAGE_NAVIGATION");
        }
        int i7 = MirrorBasePresentation.f54466h0;
        if (i7 != -1 && i7 != -2) {
            q(i7);
            MirrorBasePresentation.f54466h0 = -1;
        }
        j();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public boolean q(int i7) {
        super.q(i7);
        return net.easyconn.carman.common.base.mirror.l0.d().l(i7);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public boolean r(int i7) {
        return net.easyconn.carman.common.base.mirror.l0.d().m(i7);
    }

    public VirtualScreenRoot t(Context context) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(context).m();
        L.d(b(), "isDAProduct = " + b0VarM.c0() + ",isFWNCCProduct = " + b0VarM.e0() + ",isFloatMirror =" + OpenMirrorAppBridge.getImpl().isFloatMirror() + ", supportFloatingMirror = " + b0VarM.U0());
        return (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) ? new VirtualScreenRootMirrorPermission(context) : new VirtualPalaceGridRoot(context);
    }

    private MirrorPresentation(Context context, Display display, int i7, int i8) {
        super(context, display, i7);
        this.f55638l0 = false;
        L.d(b(), "MirrorPresentation constructor new instance --> @" + Integer.toHexString(hashCode()));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(8);
            window.addFlags(16777216);
            window.addFlags(268435456);
            window.addFlags(1024);
            window.setType(2030);
            window.clearFlags(131072);
        }
        w(context, display, i7);
    }
}
