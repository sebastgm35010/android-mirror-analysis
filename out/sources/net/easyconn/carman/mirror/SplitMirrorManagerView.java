package net.easyconn.carman.mirror;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.view.PalaceGridIndicatorView;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PalaceGridSizeUtil;
import net.easyconn.carman.utils.StackBlurUtil;
import net.easyconn.custom.home.palace_grid.OnPageChangeAdapter;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;
import net.easyconn.custom.home.palace_grid.PalaceGridLayout;

/* JADX INFO: loaded from: classes7.dex */
public class SplitMirrorManagerView extends ConstraintLayout implements x3.c.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f55711b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f55712f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ImageView f55713g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private PalaceGridHolder f55714h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private PalaceGridIndicatorView f55715i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private x3.c f55716j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private d f55717k0;

    class a extends OnPageChangeAdapter {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            SplitMirrorManagerView.this.f55715i0.onPageSelected(i7);
        }

        @Override // net.easyconn.custom.home.palace_grid.OnPageChangeAdapter, net.easyconn.custom.home.palace_grid.e
        public void onPageSelected(final int i7) {
            if (SplitMirrorManagerView.this.f55715i0 != null) {
                SplitMirrorManagerView.this.f55715i0.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.m2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55949b.b(i7);
                    }
                }, 50L);
            }
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f55719b;

        b(Runnable runnable) {
            this.f55719b = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f55719b.run();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f55721b;

        c(Runnable runnable) {
            this.f55721b = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f55721b.run();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            SplitMirrorManagerView.this.setVisibility(0);
        }
    }

    public interface d {
        void a();

        void onDismiss();
    }

    public SplitMirrorManagerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final int i7, final int i8) {
        PalaceGridIndicatorView palaceGridIndicatorView = this.f55715i0;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.post(new Runnable() { // from class: net.easyconn.carman.mirror.j2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55915b.z(i7, i8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        d dVar = this.f55717k0;
        if (dVar != null) {
            dVar.a();
        }
        t();
        C(true);
        setVisibility(0);
    }

    private void C(boolean z6) {
        if (!z6) {
            this.f55713g0.setBackgroundColor(0);
            this.f55713g0.setImageDrawable(new ColorDrawable(0));
            return;
        }
        Bitmap bitmapDecodeResource = OrientationManager.get().isMirrorLand() ? BitmapFactory.decodeResource(getResources(), R.drawable.theme_ivi_home_img_horizontalbg) : BitmapFactory.decodeResource(getResources(), R.drawable.theme_ivi_home_img_verticalbg);
        if (bitmapDecodeResource == null) {
            L.ps("SplitMirrorManagerView", "refreshBackground() wallpaper not found ");
        } else {
            this.f55713g0.setBackground(new BitmapDrawable(getResources(), StackBlurUtil.rsBlur(getContext(), 15, 0.125f, bitmapDecodeResource)));
            this.f55713g0.setImageDrawable(new ColorDrawable(ContextCompat.getColor(getContext(), R.color.c_card_d)));
        }
    }

    private void F(int i7) {
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.l2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55940b.B();
            }
        };
        if (i7 <= 0) {
            setTranslationX(this.f55712f0);
            runnable.run();
            return;
        }
        b bVar = new b(runnable);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SplitMirrorManagerView, Float>) View.TRANSLATION_X, this.f55711b, this.f55712f0);
        objectAnimatorOfFloat.setDuration(i7);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addListener(bVar);
        objectAnimatorOfFloat.start();
    }

    private List<net.easyconn.custom.home.palace_grid.g> getAppInfoPalaceGridList() {
        List<AppInfo> listY = g5.f.D().y();
        if (listY == null || listY.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AppInfo appInfo : listY) {
            if (!"blank".equals(appInfo.getPackage_name())) {
                String package_name = appInfo.getPackage_name();
                net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(package_name + PalaceGridItemMirrorApp.KEY_MIRROR_APP, appInfo.getName(), PalaceGridItemMirrorApp.class);
                gVar.c(appInfo);
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    private void initView() {
        this.f55713g0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_background);
        PalaceGridHolder holder = ((PalaceGridLayout) findViewById(net.easyconn.carman.ec.R.id.view_pager)).getHolder();
        this.f55714h0 = holder;
        if (holder != null) {
            Rect palaceGridSize = PalaceGridSizeUtil.getPalaceGridSize(getContext());
            this.f55714h0.setItemSize(palaceGridSize.width(), palaceGridSize.height());
            this.f55714h0.setHorizontalMinPageOffset(0.01f);
            this.f55714h0.setOnLayoutChangedListener(new net.easyconn.custom.home.palace_grid.d() { // from class: net.easyconn.carman.mirror.h2
                @Override // net.easyconn.custom.home.palace_grid.d
                public final void a(int i7, int i8) {
                    this.f55906a.A(i7, i8);
                }
            });
            this.f55714h0.setOnPageChangeListener(new a());
        }
        PalaceGridIndicatorView palaceGridIndicatorView = (PalaceGridIndicatorView) findViewById(net.easyconn.carman.ec.R.id.indicator_view);
        this.f55715i0 = palaceGridIndicatorView;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.setOnSelectedIndexChanged(new PalaceGridIndicatorView.a() { // from class: net.easyconn.carman.mirror.i2
            });
        }
    }

    private void t() {
        ArrayList arrayList = new ArrayList();
        if (MirrorPalaceGridView.b0()) {
            net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_BROWSE, x(net.easyconn.carman.common.R.string.title_browse), R.drawable.theme_ivi_home_ic_web, PalaceGridItemLocal.class);
            gVar.c(Boolean.FALSE);
            arrayList.add(gVar);
        }
        if (MirrorPalaceGridView.d0()) {
            net.easyconn.custom.home.palace_grid.g gVar2 = new net.easyconn.custom.home.palace_grid.g("mapbox", x(net.easyconn.carman.common.R.string.title_navi), R.drawable.theme_ivi_home_ic_mapbox, PalaceGridItemMapbox.class);
            gVar2.c(new PalaceGridItemMapbox.b(0, null));
            arrayList.add(gVar2);
        }
        if (MirrorPalaceGridView.f0(getContext())) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemSpotify.KEY_SPOTIFY, x(net.easyconn.carman.common.R.string.title_spotify), R.drawable.theme_ivi_home_ic_spotify, PalaceGridItemSpotify.class));
        }
        List<net.easyconn.custom.home.palace_grid.g> appInfoPalaceGridList = getAppInfoPalaceGridList();
        if (appInfoPalaceGridList != null && appInfoPalaceGridList.size() > 0) {
            arrayList.addAll(appInfoPalaceGridList);
        }
        arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_PHONE_MIRROR_MANAGER, x(net.easyconn.carman.common.R.string.split_mirror_setting), R.drawable.theme_ivi_home_img_overlay_mirror_manage, PalaceGridItemLocal.class));
        PalaceGridHolder palaceGridHolder = this.f55714h0;
        if (palaceGridHolder != null) {
            palaceGridHolder.addPalaceGridList(arrayList);
        }
        x3.c cVar = new x3.c(getContext(), 2);
        this.f55716j0 = cVar;
        cVar.f(this);
    }

    private void u() {
        x3.c cVar = this.f55716j0;
        if (cVar != null) {
            cVar.g();
            this.f55716j0 = null;
        }
        PalaceGridHolder palaceGridHolder = this.f55714h0;
        if (palaceGridHolder != null) {
            palaceGridHolder.release();
        }
    }

    private void w(int i7) {
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.k2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55920b.y();
            }
        };
        if (i7 <= 0) {
            setTranslationX(this.f55711b);
            runnable.run();
            return;
        }
        c cVar = new c(runnable);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SplitMirrorManagerView, Float>) View.TRANSLATION_X, this.f55712f0, this.f55711b);
        objectAnimatorOfFloat.setDuration(i7);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(cVar);
        objectAnimatorOfFloat.start();
    }

    private String x(int i7) {
        return getContext().getString(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        d dVar = this.f55717k0;
        if (dVar != null) {
            dVar.onDismiss();
        }
        u();
        setVisibility(8);
        C(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(int i7, int i8) {
        this.f55715i0.createIndicators(i7, i8);
    }

    public void D(float f7, float f8) {
        this.f55711b = f7;
        this.f55712f0 = f8;
        L.d("SplitMirrorManagerView", "setAnimParams() _startX:" + this.f55711b + ", _toX:" + this.f55712f0);
    }

    public void E(boolean z6) {
        L.d("SplitMirrorManagerView", "show() useAnim:" + z6 + ", isShown:" + isShown());
        if (isShown()) {
            return;
        }
        F(z6 ? 300 : 0);
    }

    @Override // x3.c.d
    public void f(List list) {
        if (this.f55714h0 != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                this.f55714h0.removePalaceGrid(appInfo.getPackage_name() + PalaceGridItemMirrorApp.KEY_MIRROR_APP);
            }
        }
    }

    @Override // x3.c.d
    public void l(List list) {
        PalaceGridHolder palaceGridHolder = this.f55714h0;
        if (palaceGridHolder != null) {
            int iFindPositionWithPalaceGrid = palaceGridHolder.findPositionWithPalaceGrid(PalaceGridItemLocal.KEY_PHONE_MIRROR_MANAGER);
            L.d("SplitMirrorManagerView", "onInsertAppInfo() position:" + iFindPositionWithPalaceGrid);
            if (iFindPositionWithPalaceGrid > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AppInfo appInfo = (AppInfo) it.next();
                    String package_name = appInfo.getPackage_name();
                    net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(package_name + PalaceGridItemMirrorApp.KEY_MIRROR_APP, appInfo.getName(), PalaceGridItemMirrorApp.class);
                    gVar.c(appInfo);
                    arrayList.add(gVar);
                }
                this.f55714h0.addPalaceGridList(iFindPositionWithPalaceGrid, arrayList);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    OpenMirrorAppBridge.getImpl().status(((AppInfo) it2.next()).getPackage_name());
                }
            }
        }
    }

    public void onDestroy() {
        u();
    }

    public void setOnPageStatusChangedListener(d dVar) {
        this.f55717k0 = dVar;
    }

    public void v(boolean z6) {
        L.d("SplitMirrorManagerView", "dismiss() useAnim:" + z6 + ", isShown:" + isShown());
        if (isShown()) {
            w(z6 ? 300 : 0);
        }
    }

    public SplitMirrorManagerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_split_mirror_manager, this);
        setVisibility(8);
        OutlineProvider.clipRoundRect((View) this, R.dimen.r_2);
        initView();
    }
}
