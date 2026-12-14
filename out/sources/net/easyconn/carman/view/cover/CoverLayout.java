package net.easyconn.carman.view.cover;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Vector;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.h1;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.mirror.l0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.SystemWindowManager;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import q2.h0;

/* JADX INFO: loaded from: classes8.dex */
public class CoverLayout extends BaseCoverLayout {
    private static final String TAG = "CoverLayout";
    private boolean isFromBack;
    private boolean isShowing;
    private int page;
    private Vector<CoverStateView> viewList;

    class a implements CoverNiView.c {
        a() {
        }

        @Override // net.easyconn.carman.view.cover.CoverNiView.c
        public void a() {
            CoverLayout.this.closeCoverAndMap();
        }

        @Override // net.easyconn.carman.view.cover.CoverNiView.c
        public void b() {
            CoverLayout.this.onHide();
        }

        @Override // net.easyconn.carman.view.cover.CoverNiView.c
        public void c() {
            CoverLayout.this.onHide();
        }
    }

    public CoverLayout(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeCoverAndMap() {
        Context context = getContext();
        this.isFromBack = false;
        if (context instanceof EcBaseActivity) {
            EcBaseActivity ecBaseActivity = (EcBaseActivity) context;
            if ((ecBaseActivity.g0() instanceof BaseFragment) && TextUtils.equals("MapboxCbtFragment", ((BaseFragment) ecBaseActivity.g0()).getSelfTag())) {
                ecBaseActivity.D0(true);
                ecBaseActivity.c1();
            }
            if (h0.F().T()) {
                ecBaseActivity.c1();
                ecBaseActivity.b1();
            } else if (!(net.easyconn.carman.common.base.mirror.h.f().k() instanceof l0) && !(net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.g)) {
                ecBaseActivity.c1();
            } else {
                net.easyconn.carman.common.base.mirror.h.f().p();
                ecBaseActivity.c1();
            }
        }
    }

    private void hideAll() {
        for (CoverStateView coverStateView : this.viewList) {
            if (coverStateView != null) {
                coverStateView.onHide();
            }
        }
        this.viewList.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addToCover$0() {
        if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.g) {
            net.easyconn.carman.common.base.mirror.h.f().q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addToCover$1() {
        k2.b.q(300, getContext());
    }

    private CoverStateView popTo(String str) {
        for (int size = this.viewList.size() - 1; size >= 0; size--) {
            CoverStateView coverStateView = this.viewList.get(size);
            if (coverStateView.tag() != null) {
                if (coverStateView.tag().equals(str)) {
                    coverStateView.onShow();
                    return coverStateView;
                }
                coverStateView.onHide();
                L.d(TAG, "hide view = " + coverStateView.tag());
                this.viewList.remove(coverStateView);
                removeView(coverStateView);
            }
        }
        return null;
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @MainThread
    public void addCoverView(@NonNull CoverStateView coverStateView) {
        ((BaseActivity) getContext()).t().addView(coverStateView, new FrameLayout.LayoutParams(-1, -1));
        this.viewList.add(coverStateView);
        coverStateView.onShow();
        this.isShowing = true;
        L.d(TAG, "show view = " + coverStateView.tag());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @MainThread
    public void addToCover(String str) {
        CoverStateView coverLockLayout;
        if (net.easyconn.carman.sdk_communication.h0.k(getContext()).m().g0()) {
            L.d(TAG, "skip add when fix true mirror");
            return;
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        if (b0VarM.j0()) {
            L.d(TAG, "skip add when pxc not support");
            return;
        }
        L.ps(TAG, "addToCover");
        this.page = -1;
        this.isShowing = true;
        if (b0VarM.k0() || b0VarM.w0() || h0.F().M0()) {
            if (popTo("CoverNiView") == null) {
                CoverNiView coverNiView = new CoverNiView(getContext());
                coverNiView.setActionListener(new a());
                if (((b0VarM.n() && b0VarM.k0()) || h0.F().M0()) && GoogleMapSdkBridge.getInstance().enableGoogleMap() && (getContext() instanceof EcBaseActivity)) {
                    net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.view.cover.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            CoverLayout.lambda$addToCover$0();
                        }
                    }, 2000L);
                }
                coverLockLayout = coverNiView;
            } else {
                coverLockLayout = null;
            }
        } else if (popTo(CoverLockLayout.TAG) == null) {
            coverLockLayout = new CoverLockLayout(getContext());
            if ((getContext() instanceof BaseActivity) && ((BaseActivity) getContext()).x()) {
                k2.b.q(60, getContext());
                postDelayed(new Runnable() { // from class: net.easyconn.carman.view.cover.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58249b.lambda$addToCover$1();
                    }
                }, 500L);
            }
        } else {
            coverLockLayout = null;
        }
        if (coverLockLayout != null) {
            coverLockLayout.setFrom(str);
            addView(coverLockLayout, new FrameLayout.LayoutParams(-1, -1));
            coverLockLayout.onShow();
            this.viewList.add(coverLockLayout);
            L.d(TAG, "show view = " + coverLockLayout.tag());
            postInvalidate();
        }
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @MainThread
    public void addToInput(i2.a aVar) {
        L.d(TAG, "addToInput:");
        if (l2.z.k()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.not_support_operation_unlock_screen);
            return;
        }
        if (getContext() instanceof BaseActivity) {
            ((BaseActivity) getContext()).B();
        }
        if (!l2.g.m(getContext())) {
            l2.g.q("addToInput");
        }
        CoverStateView coverStateViewPopTo = popTo(CoverInputLayout.TAG);
        if (coverStateViewPopTo == null) {
            CoverInputLayout coverInputLayout = new CoverInputLayout(getContext());
            addView(coverInputLayout, new FrameLayout.LayoutParams(-1, -1));
            this.viewList.add(coverInputLayout);
            coverInputLayout.setListenerObject(aVar);
            coverInputLayout.onShow();
            L.d(TAG, "show view = " + coverInputLayout.tag());
        } else if (coverStateViewPopTo instanceof CoverInputLayout) {
            ((CoverInputLayout) coverStateViewPopTo).setListenerObject(aVar);
        }
        this.isShowing = true;
        postInvalidate();
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @Nullable
    public BaseCoverLayout.a getTopPageType() {
        CoverStateView topView = getTopView();
        if (topView != null) {
            return topView.getPage();
        }
        return null;
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    public CoverStateView getTopView() {
        int childCount = getChildCount();
        if (childCount <= 0) {
            return null;
        }
        View childAt = getChildAt(childCount - 1);
        if (childAt instanceof CoverStateView) {
            return (CoverStateView) childAt;
        }
        return null;
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    public void hideCoverByTag(@NonNull String str) {
        View viewFindViewWithTag = findViewWithTag(str);
        if (viewFindViewWithTag instanceof CoverStateView) {
            ((CoverStateView) viewFindViewWithTag).onHide();
            this.viewList.remove(viewFindViewWithTag);
            removeView(viewFindViewWithTag);
        }
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    public boolean isShowing() {
        return this.isShowing;
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @Nullable
    public CoverStateView newCoverLayout(BaseCoverLayout.a aVar) {
        return null;
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout, net.easyconn.carman.common.base.y0
    @MainThread
    public boolean onBackPressed() {
        CoverStateView topView = getTopView();
        if (this.isShowing && topView != null && topView.isAttachedToWindow()) {
            return topView.onBackPressed();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k2.b.q(300, getContext());
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    public void onEasyConnect(boolean z6) {
        if (getTopView() != null) {
            getTopView().onEasyConnect(z6);
        }
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @MainThread
    public void onHide() {
        L.ps(TAG, "onHide() -->>>>");
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            boolean z6 = getTopPageType() != null && getTopPageType() == BaseCoverLayout.a.PAGE_VIRTUAL_MAP;
            if (f3.b.j().n() && this.isFromBack && m2.e.h().m() == h1.VIRTUAL_MAP.f() && z6) {
                net.easyconn.carman.common.base.mirror.h.f().A(new net.easyconn.carman.mirror.g());
            }
        }
        this.isFromBack = true;
        if ((getTopView() instanceof CoverLockLayout) || (getTopView() instanceof CoverInputLayout)) {
            SystemWindowManager.INSTANCE.applyWindowBackground(getContext(), false);
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof HomeActivity) {
                ((HomeActivity) activityO).K1(Boolean.FALSE);
            }
        }
        this.isShowing = false;
        hideAll();
        removeAllViews();
        k2.b.q(300, getContext());
        postInvalidate();
        if (!(net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.e) && !(net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.g) && !(net.easyconn.carman.common.base.mirror.h.f().k() instanceof l0)) {
            TranslucentStatusUtil.setTextDark(getContext(), false);
        } else if (MapHelper.isGoogleMap()) {
            TranslucentStatusUtil.setTextDark(getContext(), !h3.i.f47803a.h());
        } else {
            TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
        }
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    @MainThread
    public boolean popTop() {
        CoverStateView topView = getTopView();
        if (topView != null) {
            L.d(TAG, "popTop tag = " + topView.tag());
        } else {
            L.d(TAG, "popTop tag = null");
        }
        if (topView == null || (topView instanceof CoverLockLayout)) {
            return false;
        }
        topView.onHide();
        L.d(TAG, "hide view = " + topView.tag());
        this.viewList.remove(topView);
        removeView(topView);
        CoverStateView topView2 = getTopView();
        if (topView2 == null) {
            return true;
        }
        topView2.onShow();
        L.d(TAG, "show topView = " + topView2.tag());
        return true;
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    public void sendDatas(ArrayList<Pair<String, String>> arrayList) {
        CoverStateView topView = getTopView();
        if (topView == null || topView.getPage() != BaseCoverLayout.a.PAGE_INPUT) {
            return;
        }
        ((CoverInputLayout) topView).sendDatas(arrayList);
    }

    @Override // net.easyconn.carman.common.view.BaseCoverLayout
    public void showSoftInput() {
        CoverStateView topView = getTopView();
        if (topView == null || topView.getPage() != BaseCoverLayout.a.PAGE_INPUT) {
            return;
        }
        ((CoverInputLayout) topView).showSoftInput();
    }

    public CoverLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CoverLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.viewList = new Vector<>();
        this.isFromBack = true;
    }
}
