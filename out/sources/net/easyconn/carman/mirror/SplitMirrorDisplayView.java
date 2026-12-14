package net.easyconn.carman.mirror;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ProjectionFloatWindowUtil;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class SplitMirrorDisplayView extends ConstraintLayout implements net.easyconn.carman.common.base.a1 {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static int f55670r0 = 300;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f55671b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f55672f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private SplitMirrorImageView f55673g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private SurfaceView f55674h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private SplitMirrorControlLayout f55675i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Rect f55676j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f55677k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private net.easyconn.carman.common.base.b2 f55678l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private e f55679m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ValueAnimator f55680n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ValueAnimator f55681o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f55682p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f55683q0;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55684b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ ConstraintLayout.LayoutParams f55685f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ Rect f55686g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ boolean f55687h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final /* synthetic */ ConstraintLayout.LayoutParams f55688i0;

        a(ConstraintLayout.LayoutParams layoutParams, Rect rect, boolean z6, ConstraintLayout.LayoutParams layoutParams2) {
            this.f55685f0 = layoutParams;
            this.f55686g0 = rect;
            this.f55687h0 = z6;
            this.f55688i0 = layoutParams2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (this.f55684b != iIntValue) {
                this.f55684b = iIntValue;
                ConstraintLayout.LayoutParams layoutParams = this.f55685f0;
                if (layoutParams != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = iIntValue;
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f55686g0.height();
                    if (this.f55687h0) {
                        SplitMirrorDisplayView.this.f55671b.setLayoutParams(this.f55685f0);
                        SplitMirrorDisplayView.this.f55671b.setVisibility(0);
                    } else {
                        SplitMirrorDisplayView.this.f55672f0.setLayoutParams(this.f55685f0);
                        SplitMirrorDisplayView.this.f55672f0.setVisibility(0);
                    }
                    L.d("SplitMirrorDisplayView", "onAnimationUpdate() isStart:" + this.f55687h0 + ", height:" + this.f55686g0.height() + ", layoutParams.width:" + ((ViewGroup.MarginLayoutParams) this.f55688i0).width);
                }
                ConstraintLayout.LayoutParams layoutParams2 = this.f55688i0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.f55684b;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.f55686g0.height();
                SplitMirrorDisplayView.this.setLayoutParams(this.f55688i0);
            }
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f55690b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.common.base.b2 f55691f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ Rect f55692g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ boolean f55693h0;

        b(boolean z6, net.easyconn.carman.common.base.b2 b2Var, Rect rect, boolean z7) {
            this.f55690b = z6;
            this.f55691f0 = b2Var;
            this.f55692g0 = rect;
            this.f55693h0 = z7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Rect rect, boolean z6) {
            SplitMirrorDisplayView.this.L(rect, z6);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            L.d("SplitMirrorDisplayView", "mStartAnimator onAnimationEnd: " + animator);
            super.onAnimationEnd(animator);
            SplitMirrorDisplayView.this.f55675i0.layoutDefault(this.f55692g0, this.f55693h0);
            SplitMirrorControlLayout splitMirrorControlLayout = SplitMirrorDisplayView.this.f55675i0;
            final Rect rect = this.f55692g0;
            final boolean z6 = this.f55693h0;
            splitMirrorControlLayout.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.g2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55899b.b(rect, z6);
                }
            }, SplitMirrorDisplayView.f55670r0);
            if (this.f55693h0) {
                OpenMirrorAppBridge.getImpl().checkShowMirrorControlToast();
            }
            SplitMirrorDisplayView.this.G();
            if (SplitMirrorDisplayView.this.f55679m0 != null) {
                SplitMirrorDisplayView.this.f55679m0.d(this.f55690b, this.f55691f0);
            }
            if (this.f55693h0 || SplitMirrorDisplayView.this.f55673g0 == null) {
                return;
            }
            SplitMirrorDisplayView.this.f55673g0.setOrientation(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            L.d("SplitMirrorDisplayView", "mStartAnimator onAnimationStart: " + animator);
            super.onAnimationStart(animator);
            SplitMirrorDisplayView.this.f55675i0.setVisibility(8);
            ProjectionFloatWindowUtil.get().checkAddFloatView();
            if (SplitMirrorDisplayView.this.f55679m0 != null) {
                SplitMirrorDisplayView.this.f55679m0.a(this.f55690b, this.f55691f0, this.f55692g0);
            }
            if (this.f55693h0 && SplitMirrorDisplayView.this.f55673g0 != null) {
                SplitMirrorDisplayView.this.f55673g0.setOrientation(true);
            }
            SplitMirrorDisplayView.this.H();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55695b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ ConstraintLayout.LayoutParams f55696f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ boolean f55697g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ ConstraintLayout.LayoutParams f55698h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final /* synthetic */ int f55699i0;

        c(ConstraintLayout.LayoutParams layoutParams, boolean z6, ConstraintLayout.LayoutParams layoutParams2, int i7) {
            this.f55696f0 = layoutParams;
            this.f55697g0 = z6;
            this.f55698h0 = layoutParams2;
            this.f55699i0 = i7;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (this.f55695b != iIntValue) {
                this.f55695b = iIntValue;
                ConstraintLayout.LayoutParams layoutParams = this.f55696f0;
                if (layoutParams != null && iIntValue <= ((ViewGroup.MarginLayoutParams) layoutParams).width) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = iIntValue;
                    if (this.f55697g0) {
                        SplitMirrorDisplayView.this.f55671b.setLayoutParams(this.f55696f0);
                    } else {
                        SplitMirrorDisplayView.this.f55672f0.setLayoutParams(this.f55696f0);
                    }
                    ConstraintLayout.LayoutParams layoutParams2 = this.f55698h0;
                    boolean z6 = this.f55697g0;
                    layoutParams2.startToStart = z6 ? this.f55699i0 : -1;
                    int i7 = this.f55699i0;
                    layoutParams2.topToTop = i7;
                    layoutParams2.endToEnd = z6 ? -1 : i7;
                    layoutParams2.bottomToBottom = i7;
                }
                ConstraintLayout.LayoutParams layoutParams3 = this.f55698h0;
                ((ViewGroup.MarginLayoutParams) layoutParams3).width = this.f55695b;
                SplitMirrorDisplayView.this.setLayoutParams(layoutParams3);
            }
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f55701b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.common.base.b2 f55702f0;

        d(boolean z6, net.easyconn.carman.common.base.b2 b2Var) {
            this.f55701b = z6;
            this.f55702f0 = b2Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            L.d("SplitMirrorDisplayView", "mEndAnimator onAnimationEnd: " + animator);
            super.onAnimationEnd(animator);
            net.easyconn.carman.common.base.a2 a2VarA = net.easyconn.carman.common.base.z1.A();
            if (a2VarA instanceof net.easyconn.carman.common.base.z1) {
                ((net.easyconn.carman.common.base.z1) a2VarA).I();
            }
            SplitMirrorDisplayView.this.I();
            if (SplitMirrorDisplayView.this.f55679m0 != null) {
                SplitMirrorDisplayView.this.f55679m0.c(this.f55701b, this.f55702f0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            L.d("SplitMirrorDisplayView", "mEndAnimator onAnimationStart: " + animator);
            super.onAnimationStart(animator);
            SplitMirrorDisplayView.this.f55675i0.setVisibility(8);
            SplitMirrorDisplayView.this.J();
            if (SplitMirrorDisplayView.this.f55679m0 != null) {
                SplitMirrorDisplayView.this.f55679m0.b(this.f55701b, this.f55702f0);
            }
        }
    }

    public interface e {
        void a(boolean z6, net.easyconn.carman.common.base.b2 b2Var, Rect rect);

        void b(boolean z6, net.easyconn.carman.common.base.b2 b2Var);

        void c(boolean z6, net.easyconn.carman.common.base.b2 b2Var);

        void d(boolean z6, net.easyconn.carman.common.base.b2 b2Var);

        void onSwitchPosition();
    }

    private class f implements SplitMirrorControlLayout.a {
        private f() {
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorControlLayout.a
        public void a(Rect rect) {
            if (SplitMirrorDisplayView.this.f55676j0 != null) {
                SplitMirrorDisplayView splitMirrorDisplayView = SplitMirrorDisplayView.this;
                splitMirrorDisplayView.L(splitMirrorDisplayView.f55676j0, SplitMirrorDisplayView.this.f55677k0);
            }
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorControlLayout.a
        public void b() {
            if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
                net.easyconn.carman.common.base.mirror.v.f(SplitMirrorDisplayView.this.getContext(), R.string.not_support_operation_unlock_screen);
                return;
            }
            if (net.easyconn.carman.b.n().q()) {
                net.easyconn.carman.common.base.mirror.v.f(SplitMirrorDisplayView.this.getContext(), R.string.not_support_operation);
                return;
            }
            if (SplitMirrorDisplayView.this.N()) {
                L.w("SplitMirrorDisplayView", "return by destroyVoice()");
                return;
            }
            int rotation = ((WindowManager) net.easyconn.carman.common.base.x.a().getSystemService("window")).getDefaultDisplay().getRotation();
            L.d("SplitMirrorDisplayView", "ECP_BTN_ENFORCE_OR_CANCEL_LANDSCAPE displayRotation:" + net.easyconn.carman.common.base.z1.z(rotation));
            ActivityBridge.getImpl().enforceLandscapeOrPortrait((rotation == 1 || rotation == 3) ? false : true, 0);
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorControlLayout.a
        public void c() {
            net.easyconn.carman.common.base.mirror.h.f().q();
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorControlLayout.a
        public void d() {
            if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
                net.easyconn.carman.common.base.mirror.v.f(SplitMirrorDisplayView.this.getContext(), R.string.not_support_operation_unlock_screen);
            } else if (SplitMirrorDisplayView.this.N()) {
                L.w("SplitMirrorDisplayView", "return by destroyVoice()");
            } else {
                OpenMirrorAppBridge.getImpl().toPhoneLauncher();
            }
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorControlLayout.a
        public void onSwitchPosition() {
            if (SplitMirrorDisplayView.this.f55679m0 != null) {
                SplitMirrorDisplayView.this.f55679m0.onSwitchPosition();
                SplitMirrorDisplayView splitMirrorDisplayView = SplitMirrorDisplayView.this;
                if (splitMirrorDisplayView.O(splitMirrorDisplayView.f55678l0)) {
                    SplitMirrorDisplayView.this.f55671b.setVisibility(0);
                    SplitMirrorDisplayView.this.f55672f0.setVisibility(8);
                } else {
                    SplitMirrorDisplayView.this.f55671b.setVisibility(8);
                    SplitMirrorDisplayView.this.f55672f0.setVisibility(0);
                }
            }
        }

        /* synthetic */ f(SplitMirrorDisplayView splitMirrorDisplayView, a aVar) {
            this();
        }
    }

    public SplitMirrorDisplayView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        net.easyconn.carman.common.base.mirror.f fVarS;
        net.easyconn.carman.common.base.mirror.q qVarH = net.easyconn.carman.common.base.mirror.h.f().h();
        if (qVarH == null || (fVarS = qVarH.s()) == null) {
            return;
        }
        fVarS.onSplitMirrorStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        net.easyconn.carman.common.base.mirror.f fVarS;
        net.easyconn.carman.common.base.mirror.q qVarH = net.easyconn.carman.common.base.mirror.h.f().h();
        if (qVarH == null || (fVarS = qVarH.s()) == null) {
            return;
        }
        fVarS.onSplitMirrorStartBegin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        net.easyconn.carman.common.base.mirror.f fVarS;
        net.easyconn.carman.common.base.mirror.q qVarH = net.easyconn.carman.common.base.mirror.h.f().h();
        if (qVarH == null || (fVarS = qVarH.s()) == null) {
            return;
        }
        fVarS.onSplitMirrorStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        net.easyconn.carman.common.base.mirror.f fVarS;
        net.easyconn.carman.common.base.mirror.q qVarH = net.easyconn.carman.common.base.mirror.h.f().h();
        if (qVarH == null || (fVarS = qVarH.s()) == null) {
            return;
        }
        fVarS.onSplitMirrorStopBegin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0 A[PHI: r10
  0x00e0: PHI (r10v2 int) = (r10v0 int), (r10v6 int), (r10v6 int), (r10v6 int) binds: [B:52:0x00df, B:41:0x00c2, B:29:0x009c, B:26:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    public void L(Rect rect, boolean z6) {
        int i7;
        int i8;
        int iWidth;
        int i9;
        int iWidth2;
        MirrorBasePresentation mirrorBasePresentationA;
        q2.r rVarA = q2.h0.F().A();
        MirrorDialog mirrorDialogC = (rVarA == null || (mirrorBasePresentationA = rVarA.A()) == null) ? null : mirrorBasePresentationA.c();
        int i10 = 0;
        boolean z7 = (mirrorDialogC == null || mirrorDialogC.supportControlSplitMirror()) ? false : true;
        if (rect == null || z7) {
            net.easyconn.carman.common.base.o0.z().z0(null, null, null, null);
            return;
        }
        Rect rect2 = new Rect();
        this.f55675i0.getHitRect(rect2);
        Point point = new Point(rect2.left, rect2.top);
        Rect rect3 = new Rect();
        this.f55675i0.getLocalVisibleRect(rect3);
        int dimensionPixelSize = getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.L_d);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        boolean zA = l2.x.a(getContext(), this);
        boolean zO = O(this.f55678l0);
        int iT = b0VarM.T();
        if (z6) {
            Point point2 = new Point();
            if (getDisplay() == null) {
                L.d("SplitMirrorDisplayView", "checkSetMirrorOverlayPosition() getDisplay() is null, cannot set mirror overlay position");
                return;
            }
            getDisplay().getRealSize(point2);
            i7 = this.f55682p0;
            if (iT == 0) {
                if (zO) {
                    if (zA) {
                        i8 = point2.x;
                        iWidth = rect.width();
                        i10 = i8 - iWidth;
                    } else {
                        i10 = dimensionPixelSize;
                    }
                } else if (zA) {
                    i10 = dimensionPixelSize;
                } else {
                    i8 = point2.x;
                    iWidth = rect.width();
                    i10 = i8 - iWidth;
                }
            } else if (iT == 1) {
                if (zO) {
                    if (zA) {
                        i9 = point2.x;
                        iWidth2 = rect.width();
                        i10 = (i9 - iWidth2) - dimensionPixelSize;
                    }
                } else if (!zA) {
                    i9 = point2.x;
                    iWidth2 = rect.width();
                    i10 = (i9 - iWidth2) - dimensionPixelSize;
                }
            } else if (zO) {
                if (zA) {
                    i9 = point2.x;
                    iWidth2 = rect.width();
                    i10 = (i9 - iWidth2) - dimensionPixelSize;
                } else {
                    i10 = dimensionPixelSize;
                }
            } else if (!zA) {
                i8 = point2.x;
                iWidth = rect.width();
                i10 = i8 - iWidth;
            }
        } else if (iT != 0 && (iT == 1 || zA)) {
            i7 = 0;
        } else {
            i7 = 0;
            i10 = dimensionPixelSize;
        }
        L.d("SplitMirrorDisplayView", "checkSetMirrorOverlayPosition() pointX:" + i10 + ", isRTL:" + zA + ", isPortrait:" + z6 + ", size:" + rect + ", splitMirrorPosition:" + this.f55678l0 + ", uncoveredRect:" + rect3 + ", uncoveredPoint:" + point);
        net.easyconn.carman.common.base.o0.z().z0(new Point(i10, i7), rect, point, rect3);
    }

    private net.easyconn.carman.common.base.r1 M(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) net.easyconn.carman.common.base.x.a().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        L.d("SplitMirrorDisplayView", "phoneRealDisplayMetrics:" + displayMetrics + ", splitDisplayMetrics:" + displayMetrics2);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        double dimension = (double) DimenUtil.getDimension(context, net.easyconn.carman.theme.dark.R.dimen.r_4);
        this.f55682p0 = (int) dimension;
        double d7 = ((double) iMin) / ((double) iMax);
        double d8 = ((double) displayMetrics2.heightPixels) - (dimension * 2.0d);
        Rect rect = new Rect(0, 0, (int) Math.round(d7 * d8), (int) Math.round(d8));
        Rect rect2 = new Rect(0, 0, displayMetrics2.widthPixels - context.getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.L_d), displayMetrics2.heightPixels);
        net.easyconn.carman.permission.s.f56454o0 = rect.width();
        L.d("SplitMirrorDisplayView", "ratio:" + d7 + ", portrait:" + rect + ", landscape:" + rect2);
        return new net.easyconn.carman.common.base.r1.a().c(rect).b(rect2).d(displayMetrics2).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(net.easyconn.carman.common.base.b2 b2Var) {
        return b2Var == net.easyconn.carman.common.base.b2.START;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        if (net.easyconn.carman.common.base.z1.A().b()) {
            L(this.f55676j0, this.f55677k0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void R(Context context) {
        removeAllViews();
        if (f2.b.e().z()) {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.view_split_mirror_display_surface, this);
            this.f55674h0 = (SurfaceView) findViewById(net.easyconn.carman.ec.R.id.display_view);
            f55670r0 = 1;
        } else {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.view_split_mirror_display_image, this);
            this.f55673g0 = (SplitMirrorImageView) findViewById(net.easyconn.carman.ec.R.id.display_view);
            f55670r0 = 300;
        }
        SplitMirrorControlLayout splitMirrorControlLayout = (SplitMirrorControlLayout) findViewById(net.easyconn.carman.ec.R.id.v_split_mirror_control);
        this.f55675i0 = splitMirrorControlLayout;
        splitMirrorControlLayout.setOnActionListener(new f(this, 0 == true ? 1 : 0));
        SurfaceView surfaceView = this.f55674h0;
        L.d("SplitMirrorDisplayView", "setPalaceHolderView() vDisplaySurfaceView:" + this.f55674h0 + ", surface:" + (surfaceView != null ? surfaceView.getHolder().getSurface() : null));
        net.easyconn.carman.common.base.z1.A().i(M(context));
        net.easyconn.carman.common.base.z1.A().k(this);
        V();
    }

    private void V() {
        L.d("SplitMirrorDisplayView", "onResumeMirror() onMirroring: " + net.easyconn.carman.common.base.z1.A().b() + " mMirrorSize:" + this.f55676j0 + ", isPortrait:" + this.f55677k0 + ", splitMirrorPosition:" + this.f55678l0);
        if (!net.easyconn.carman.common.base.z1.A().b() || this.f55676j0 == null) {
            return;
        }
        net.easyconn.carman.common.base.z1.A().l(false);
    }

    public void K() {
        postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55881b.Q();
            }
        }, 600L);
    }

    public boolean P() {
        ValueAnimator valueAnimator = this.f55680n0;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public void S() {
        K();
    }

    public void T(MirrorDialog mirrorDialog) {
        K();
    }

    public void U(Context context, View view, View view2) {
        ((net.easyconn.carman.common.base.z1) net.easyconn.carman.common.base.z1.A()).H(M(context));
        W(context, view, view2);
    }

    public void W(final Context context, View view, View view2) {
        this.f55671b = view;
        this.f55672f0 = view2;
        L.d("SplitMirrorDisplayView", "setPalaceHolderView");
        net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.f2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55889b.R(context);
            }
        }, 10L);
    }

    public void a() {
    }

    @Override // net.easyconn.carman.common.base.a1
    public void g(Bitmap bitmap) {
        SplitMirrorImageView splitMirrorImageView = this.f55673g0;
        if (splitMirrorImageView != null) {
            splitMirrorImageView.setImageBitmap(bitmap);
        }
    }

    @Override // net.easyconn.carman.common.base.a1
    public void j(boolean z6, net.easyconn.carman.common.base.b2 b2Var, boolean z7) {
        this.f55676j0 = null;
        this.f55677k0 = z6;
        L.d("SplitMirrorDisplayView", "onStopMirror() isPortrait:" + z6 + ", position:" + b2Var);
        boolean zO = O(b2Var);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) (zO ? this.f55671b : this.f55672f0).getLayoutParams();
        int id = (zO ? this.f55671b : this.f55672f0).getId();
        ValueAnimator valueAnimator = this.f55680n0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f55680n0 = null;
        }
        ValueAnimator valueAnimator2 = this.f55681o0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f55681o0 = null;
        }
        ValueAnimator duration = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams).width, 0).setDuration(z7 ? f55670r0 : 1L);
        this.f55681o0 = duration;
        duration.addUpdateListener(new c(layoutParams2, zO, layoutParams, id));
        this.f55681o0.addListener(new d(z7, b2Var));
        this.f55681o0.start();
        L(null, z6);
    }

    @Override // net.easyconn.carman.common.base.a1
    public void m(Rect rect, boolean z6, net.easyconn.carman.common.base.b2 b2Var, boolean z7) {
        ConstraintLayout.LayoutParams layoutParams;
        L.d("SplitMirrorDisplayView", "onStartMirror() size:" + rect + ", isPortrait:" + z6 + ", position:" + b2Var);
        this.f55676j0 = rect;
        this.f55677k0 = z6;
        this.f55678l0 = b2Var;
        boolean zO = O(b2Var);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) getLayoutParams();
        getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.L_d);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        int id = (zO ? this.f55671b : this.f55672f0).getId();
        int iT = b0VarM.T();
        SplitMirrorControlLayout splitMirrorControlLayout = this.f55675i0;
        if (splitMirrorControlLayout != null) {
            splitMirrorControlLayout.initSettings();
        }
        if (z6) {
            layoutParams2.startToStart = zO ? id : -1;
            layoutParams2.topToTop = id;
            layoutParams2.endToEnd = zO ? -1 : id;
            layoutParams2.bottomToBottom = id;
            L.d("SplitMirrorDisplayView", "onStartMirror() width:" + rect.width() + ", layoutParams.width:" + ((ViewGroup.MarginLayoutParams) layoutParams2).width + ",tmpPortrait = " + this.f55683q0);
            ConstraintLayout.LayoutParams layoutParams3 = zO ? (ConstraintLayout.LayoutParams) this.f55671b.getLayoutParams() : (ConstraintLayout.LayoutParams) this.f55672f0.getLayoutParams();
            this.f55675i0.setToHomeVisibility(0);
            layoutParams = layoutParams3;
        } else {
            layoutParams2.startToStart = -1;
            layoutParams2.endToEnd = -1;
            if (iT == 0) {
                layoutParams2.leftToLeft = -1;
                layoutParams2.rightToRight = 0;
            } else if (iT == 1 || l2.x.a(getContext(), this)) {
                layoutParams2.leftToLeft = 0;
                layoutParams2.rightToRight = -1;
            } else {
                layoutParams2.leftToLeft = -1;
                layoutParams2.rightToRight = 0;
            }
            layoutParams2.topToTop = 0;
            layoutParams2.bottomToBottom = 0;
            this.f55675i0.setToHomeVisibility(8);
            layoutParams = null;
        }
        ValueAnimator valueAnimator = this.f55681o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f55681o0 = null;
        }
        ValueAnimator valueAnimator2 = this.f55680n0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f55680n0 = null;
        }
        ValueAnimator duration = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams2).width, rect.width()).setDuration((z7 && z6) ? f55670r0 : 1L);
        this.f55680n0 = duration;
        duration.addUpdateListener(new a(layoutParams, rect, zO, layoutParams2));
        this.f55680n0.addListener(new b(z7, b2Var, rect, z6));
        this.f55680n0.start();
        this.f55683q0 = z6;
    }

    public void onDestroy() {
        net.easyconn.carman.common.base.z1.A().k(null);
        if (!net.easyconn.carman.sdk_communication.h0.k(getContext()).m().n()) {
            net.easyconn.carman.common.base.z1.A().release();
        }
        this.f55679m0 = null;
    }

    public void onDismiss() {
    }

    public void setOnSplitMirrorStatusListener(@Nullable e eVar) {
        this.f55679m0 = eVar;
    }

    public SplitMirrorDisplayView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55682p0 = 0;
        this.f55683q0 = true;
        setClickable(true);
    }
}
