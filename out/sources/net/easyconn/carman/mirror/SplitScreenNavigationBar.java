package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.custom.home.CornerRadiusImageView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002FGB+\u0012\u0006\u0010>\u001a\u00020=\u0012\b\u0010@\u001a\u0004\u0018\u00010?\u0012\u0006\u0010A\u001a\u00020\u0015\u0012\b\b\u0001\u0010B\u001a\u00020\u0015¢\u0006\u0004\bC\u0010DJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\f\u0010\u0005J\u0015\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u0005J\r\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u0005J\u0015\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0018J\r\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u0005R\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010(\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010*\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010,\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010!R\u0018\u00101\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006H"}, d2 = {"Lnet/easyconn/carman/mirror/SplitScreenNavigationBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnet/easyconn/carman/bridge/OpenMirrorAppBridgeInterface$OnAppStatusCallback;", "", bc.aN, "()V", "", bc.aJ, "()Z", "w", "onAttachedToWindow", "onDestroy", "onDetachedFromWindow", "Lnet/easyconn/carman/mirror/SplitScreenNavigationBar$g;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setActionListener", "(Lnet/easyconn/carman/mirror/SplitScreenNavigationBar$g;)V", "", "packageName", "onMirrorAppLaunch", "(Ljava/lang/String;)V", "", "cardId", "onMirrorStatusChange", "(I)V", "onTwinSpaceAppLaunch", "x", "y", "status", "setMirrorStatus", bc.aK, "Lnet/easyconn/custom/home/CornerRadiusImageView;", "b", "Lnet/easyconn/custom/home/CornerRadiusImageView;", "vMap", "f0", "vSpeech", "g0", "vSpeechVip", "h0", "vMirror", "i0", "vTwinSpace", "j0", "vTwinSpaceVip", "k0", "vMenu", "l0", "Lnet/easyconn/carman/mirror/SplitScreenNavigationBar$g;", "mListener", "m0", "I", "mirrorStatus", "Lnet/easyconn/carman/bridge/VMBridge$VmSwitchStatusCallback;", "n0", "Lnet/easyconn/carman/bridge/VMBridge$VmSwitchStatusCallback;", "mVmSwitchStatusCallback", "Lnet/easyconn/carman/bridge/VM2Bridge$VmSwitchStatusCallback;", "o0", "Lnet/easyconn/carman/bridge/VM2Bridge$VmSwitchStatusCallback;", "mVm2SwitchStatusCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "layoutId", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "p0", "f", "g", "module_ec_release"}, k = 1, mv = {1, 9, 0})
public abstract class SplitScreenNavigationBar extends ConstraintLayout implements OpenMirrorAppBridgeInterface.OnAppStatusCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vMap;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vSpeech;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vSpeechVip;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vMirror;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vTwinSpace;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vTwinSpaceVip;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private final CornerRadiusImageView vMenu;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private g mListener;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private int mirrorStatus;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final VMBridge.VmSwitchStatusCallback mVmSwitchStatusCallback;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private final VM2Bridge.VmSwitchStatusCallback mVm2SwitchStatusCallback;

    public static final class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g gVar = SplitScreenNavigationBar.this.mListener;
            if (gVar != null) {
                gVar.a();
            }
        }
    }

    public static final class b extends net.easyconn.carman.common.view.f {
        b() {
            super(600);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g gVar = SplitScreenNavigationBar.this.mListener;
            if (gVar != null) {
                gVar.b();
            }
        }
    }

    public static final class c extends net.easyconn.carman.common.view.f {
        c() {
            super(600);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g gVar = SplitScreenNavigationBar.this.mListener;
            if (gVar != null) {
                gVar.d();
            }
        }
    }

    public static final class d extends net.easyconn.carman.common.view.f {
        d() {
            super(600);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g gVar = SplitScreenNavigationBar.this.mListener;
            if (gVar != null) {
                gVar.c(SplitScreenNavigationBar.this.mirrorStatus);
            }
        }
    }

    public static final class e extends net.easyconn.carman.common.view.f {
        e() {
            super(600);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g gVar = SplitScreenNavigationBar.this.mListener;
            if (gVar != null) {
                gVar.e();
            }
        }
    }

    public interface g {
        void a();

        void b();

        void c(int i7);

        void d();

        void e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitScreenNavigationBar(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        this.mirrorStatus = 11;
        this.mVmSwitchStatusCallback = new VMBridge.VmSwitchStatusCallback() { // from class: net.easyconn.carman.mirror.n2
            @Override // net.easyconn.carman.bridge.VMBridge.VmSwitchStatusCallback
            public final void refreshSupportVmSwitch() {
                SplitScreenNavigationBar.t(this.f55954a);
            }
        };
        this.mVm2SwitchStatusCallback = new VM2Bridge.VmSwitchStatusCallback() { // from class: net.easyconn.carman.mirror.o2
            @Override // net.easyconn.carman.bridge.VM2Bridge.VmSwitchStatusCallback
            public final void refreshSupportVmSwitch() {
                SplitScreenNavigationBar.s(this.f55986a);
            }
        };
        View.inflate(context, i8, this);
        ColorStateList colorStateListA = net.easyconn.custom.home.palace_grid.m.a(getResources());
        CornerRadiusImageView cornerRadiusImageView = (CornerRadiusImageView) findViewById(R.id.iv_mapbox);
        this.vMap = cornerRadiusImageView;
        View viewFindViewById = findViewById(R.id.iv_speech);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        CornerRadiusImageView cornerRadiusImageView2 = (CornerRadiusImageView) viewFindViewById;
        this.vSpeech = cornerRadiusImageView2;
        View viewFindViewById2 = findViewById(R.id.iv_speech_vip);
        Intrinsics.i(viewFindViewById2, "findViewById(...)");
        this.vSpeechVip = (CornerRadiusImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.iv_mirror);
        Intrinsics.i(viewFindViewById3, "findViewById(...)");
        CornerRadiusImageView cornerRadiusImageView3 = (CornerRadiusImageView) viewFindViewById3;
        this.vMirror = cornerRadiusImageView3;
        View viewFindViewById4 = findViewById(R.id.iv_twin_space);
        Intrinsics.i(viewFindViewById4, "findViewById(...)");
        CornerRadiusImageView cornerRadiusImageView4 = (CornerRadiusImageView) viewFindViewById4;
        this.vTwinSpace = cornerRadiusImageView4;
        View viewFindViewById5 = findViewById(R.id.iv_twin_space_vip);
        Intrinsics.i(viewFindViewById5, "findViewById(...)");
        this.vTwinSpaceVip = (CornerRadiusImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.iv_menu);
        Intrinsics.i(viewFindViewById6, "findViewById(...)");
        CornerRadiusImageView cornerRadiusImageView5 = (CornerRadiusImageView) viewFindViewById6;
        this.vMenu = cornerRadiusImageView5;
        if (cornerRadiusImageView != null) {
            cornerRadiusImageView.setImageTintList(colorStateListA);
            cornerRadiusImageView.setImageTintMode(PorterDuff.Mode.SRC_ATOP);
        }
        cornerRadiusImageView2.setImageTintList(colorStateListA);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        cornerRadiusImageView2.setImageTintMode(mode);
        cornerRadiusImageView3.setImageTintList(colorStateListA);
        cornerRadiusImageView3.setImageTintMode(mode);
        cornerRadiusImageView4.setImageTintList(colorStateListA);
        cornerRadiusImageView4.setImageTintMode(mode);
        cornerRadiusImageView5.setImageTintList(colorStateListA);
        cornerRadiusImageView5.setImageTintMode(mode);
        if (cornerRadiusImageView != null) {
            cornerRadiusImageView.setOnClickListener(new b());
        }
        cornerRadiusImageView2.setOnClickListener(new c());
        if (cornerRadiusImageView3 != null) {
            cornerRadiusImageView3.setOnClickListener(new d());
        }
        if (cornerRadiusImageView4 != null) {
            cornerRadiusImageView4.setOnClickListener(new e());
        }
        cornerRadiusImageView5.setOnClickListener(new a());
        u();
        x();
        y();
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(SplitScreenNavigationBar this$0) {
        Intrinsics.j(this$0, "this$0");
        L.d("SplitScreenNavigationBar", "refreshSupportVm2Switch:");
        this$0.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(SplitScreenNavigationBar this$0) {
        Intrinsics.j(this$0, "this$0");
        L.d("SplitScreenNavigationBar", "refreshSupportVmSwitch:");
        this$0.y();
    }

    private final void u() {
        CornerRadiusImageView cornerRadiusImageView = this.vMap;
        if (cornerRadiusImageView == null) {
            return;
        }
        cornerRadiusImageView.setVisibility(q2.h0.F().T() ? 0 : 8);
    }

    private final void w() {
        L.d("SplitScreenNavigationBar", "refreshMirrorVisible:");
        if (getContext() instanceof Activity) {
            L.d("SplitScreenNavigationBar", "refreshMirrorVisible: GONE");
            this.vMirror.setVisibility(8);
        } else {
            L.d("SplitScreenNavigationBar", "refreshMirrorVisible: visibility");
            this.vMirror.setVisibility(0);
            v();
        }
    }

    private final boolean z() {
        if (Config.isSdk()) {
            return false;
        }
        return !net.easyconn.carman.sdk_communication.b0.f0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Config.isSdk()) {
            VMBridge.getImpl().registerVmSwitchStatusCallback(this.mVmSwitchStatusCallback);
        } else {
            VM2Bridge.getImpl().registerVmSwitchStatusCallback(this.mVm2SwitchStatusCallback);
        }
    }

    public void onDestroy() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Config.isSdk()) {
            VMBridge.getImpl().unregisterVmSwitchStatusCallback(this.mVmSwitchStatusCallback);
        } else {
            VM2Bridge.getImpl().unregisterVmSwitchStatusCallback(this.mVm2SwitchStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface.OnAppStatusCallback
    public void onMirrorAppLaunch(String packageName) {
        Intrinsics.j(packageName, "packageName");
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface.OnAppStatusCallback
    public void onMirrorStatusChange(int cardId) {
        L.d("SplitScreenNavigationBar", "cardId:" + cardId);
        SpUtil.put(getContext(), "MIRROR_FLOAT_OR_MIRROR_OVERLAY", Integer.valueOf(cardId));
        v();
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface.OnAppStatusCallback
    public void onTwinSpaceAppLaunch(String packageName) {
        Intrinsics.j(packageName, "packageName");
    }

    public final void setActionListener(@NotNull g listener) {
        Intrinsics.j(listener, "listener");
        this.mListener = listener;
    }

    public final void setMirrorStatus(int status) {
        this.mirrorStatus = status;
        v();
    }

    public final void v() {
        int i7 = SpUtil.getInt(getContext(), "MIRROR_FLOAT_OR_MIRROR_OVERLAY", 0);
        L.d("SplitScreenNavigationBar", "clickMirrorCard:" + i7);
        if (!net.easyconn.carman.common.base.z1.A().p() || i7 != 0) {
            if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().U0() && i7 == 1) {
                this.vMirror.setImageResource(R.drawable.theme_ivi_home_ic_float_mirror);
                return;
            } else {
                this.vMirror.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_phone_mirror);
                return;
            }
        }
        int i8 = this.mirrorStatus;
        if (i8 == 10) {
            this.vMirror.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_img_overlay_mirror_on);
        } else {
            if (i8 != 11) {
                return;
            }
            this.vMirror.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_img_overlay_mirror_off);
        }
    }

    public final void x() {
        L.d("SplitScreenNavigationBar", "refreshSpeechVisible:");
        boolean zN = Config.isSdk() ? m2.e.h().N() : OverSeaHelper.isOverseaSpeechOpen(getContext());
        L.d("SplitScreenNavigationBar", "refreshSpeechVisible show:" + zN);
        this.vSpeech.setVisibility(zN ? 0 : 8);
        this.vSpeechVip.setVisibility(zN && z() ? 0 : 8);
    }

    public final void y() {
        if (MirrorPalaceGridView.g0()) {
            this.vTwinSpace.setVisibility(0);
            this.vTwinSpaceVip.setVisibility(z() ? 0 : 8);
            L.d("SplitScreenNavigationBar", "refreshTwinSpaceVisible: VISIBLE");
        } else {
            this.vTwinSpace.setVisibility(8);
            this.vTwinSpaceVip.setVisibility(8);
            L.d("SplitScreenNavigationBar", "refreshTwinSpaceVisible: GONE");
        }
        if (!(getContext() instanceof Activity) || Config.isSdk()) {
            return;
        }
        this.vTwinSpace.setVisibility(8);
        this.vTwinSpaceVip.setVisibility(8);
    }
}
