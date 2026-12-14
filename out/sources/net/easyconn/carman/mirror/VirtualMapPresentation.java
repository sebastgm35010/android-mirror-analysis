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
import android.view.Window;
import android.widget.FrameLayout;
import java.lang.reflect.Field;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.inter.IVirtualHomeView;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.view.VirtualHomeView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualMapPresentation extends MirrorBasePresentation {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private IVirtualHomeView f55752j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f55753k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Resources f55754l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Context f55755m0;

    class a extends ContextThemeWrapper {
        a(Context context, int i7) {
            super(context, i7);
        }

        @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
        public Resources getResources() {
            return VirtualMapPresentation.this.f55754l0;
        }
    }

    public VirtualMapPresentation(Context context, Display display, int i7) {
        super(context, display, i7);
        this.f55753k0 = i7;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(8);
            window.setType(2030);
            window.addFlags(16777216);
            window.addFlags(268435456);
            window.addFlags(1024);
        }
        t(context, display, i7);
    }

    private void t(Context context, Display display, int i7) {
        this.f55755m0 = context;
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        this.f55754l0 = new Resources(resources.getAssets(), displayMetrics, new Configuration());
        try {
            L.d(b(), "reflectContext before getContext() :" + getContext());
            a aVar = new a(getContext(), i7);
            Field declaredField = Dialog.class.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            declaredField.set(this, aVar);
            L.d(b(), "reflectContext after getContext() :" + getContext());
        } catch (Throwable th) {
            L.e(b(), th);
        }
    }

    private void u() {
        Context context = this.f55755m0;
        if (context != null) {
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            resources.updateConfiguration(configuration, displayMetrics);
            net.easyconn.carman.common.base.x.a().getResources().updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public String b() {
        return "VirtualMapPresentation";
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public View f() {
        return this.f55752j0;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public void k() {
        super.k();
        u();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation
    public void l() {
        super.l();
        u();
        IVirtualHomeView iVirtualHomeView = this.f55752j0;
        if (iVirtualHomeView != null) {
            iVirtualHomeView.onDestroy();
        }
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().unregister(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        Rect displayRect;
        super.onCreate(bundle);
        setContentView(R.layout.root_virtual_main);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.virtual_root);
        Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
        this.f55752j0 = new VirtualHomeView(getContext());
        if (viewAreaConfigD == null || (displayRect = viewAreaConfigD.getDisplayRect()) == null) {
            frameLayout.addView(this.f55752j0);
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int i7 = displayRect.right;
            int i8 = displayRect.left;
            layoutParams.width = i7 - i8;
            int i9 = displayRect.bottom;
            int i10 = displayRect.top;
            layoutParams.height = i9 - i10;
            layoutParams.leftMargin = i8;
            layoutParams.topMargin = i10;
            L.d(b(), "displayRect = " + displayRect + "width = " + layoutParams.width + ", height = " + layoutParams.height + ", leftMargin = " + layoutParams.leftMargin + ",topMargin = " + layoutParams.topMargin);
            frameLayout.addView(this.f55752j0, layoutParams);
        }
        this.f55752j0.onCreate(bundle);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) throws Throwable {
        if (aVar != null && aVar.b() == 1701) {
            IVirtualHomeView iVirtualHomeView = this.f55752j0;
            if (iVirtualHomeView instanceof VirtualHomeView) {
                ((VirtualHomeView) iVirtualHomeView).checkMsg((m5.g) aVar.a());
                return;
            }
            return;
        }
        if (aVar != null && aVar.b() == 1702) {
            IVirtualHomeView iVirtualHomeView2 = this.f55752j0;
            if (iVirtualHomeView2 instanceof VirtualHomeView) {
                ((VirtualHomeView) iVirtualHomeView2).showMap(((Integer) aVar.a()).intValue());
                return;
            }
            return;
        }
        if (aVar != null && aVar.b() == 1800) {
            IVirtualHomeView iVirtualHomeView3 = this.f55752j0;
            if (iVirtualHomeView3 instanceof VirtualHomeView) {
                ((VirtualHomeView) iVirtualHomeView3).cancelAllAnimators();
                return;
            }
            return;
        }
        if (aVar != null && aVar.b() == 1901) {
            IVirtualHomeView iVirtualHomeView4 = this.f55752j0;
            if (iVirtualHomeView4 instanceof VirtualHomeView) {
                ((VirtualHomeView) iVirtualHomeView4).changeMapView(((Integer) aVar.a()).intValue());
                return;
            }
            return;
        }
        if (aVar == null || aVar.b() != 1902) {
            return;
        }
        IVirtualHomeView iVirtualHomeView5 = this.f55752j0;
        if (iVirtualHomeView5 instanceof VirtualHomeView) {
            ((VirtualHomeView) iVirtualHomeView5).changeMapToNavigation();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation, android.app.Presentation, android.app.Dialog
    protected void onStart() {
        super.onStart();
        IVirtualHomeView iVirtualHomeView = this.f55752j0;
        if (iVirtualHomeView != null) {
            iVirtualHomeView.onStart();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorBasePresentation, android.app.Presentation, android.app.Dialog
    protected void onStop() {
        super.onStop();
        IVirtualHomeView iVirtualHomeView = this.f55752j0;
        if (iVirtualHomeView != null) {
            iVirtualHomeView.onStop();
        }
    }
}
