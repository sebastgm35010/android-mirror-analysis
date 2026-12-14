package net.easyconn.carman.view;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import java.io.File;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import net.easyconn.carman.common.httpapi.model.AcquireRightModel;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.MapboxDataHelper;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.ShareUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.cover.CoverInputThirdLayout;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class MirrorMapBoxView extends RelativeLayout {
    private static final String TAG = "MirrorMapBoxView";
    private final CoverInputThirdLayout.d callOnBackInputListener;
    private CoverInputThirdLayout mCoverRoot;
    private BroadcastReceiver mReceiver;
    private CarbitMapView mapView;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.LOCALE_CHANGED") && (MirrorMapBoxView.this.getContext() instanceof Activity)) {
                ((Activity) MirrorMapBoxView.this.getContext()).finish();
            }
        }
    }

    class b implements net.easyconn.carman.common.g {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MirrorMapBoxView mirrorMapBoxView = MirrorMapBoxView.this;
                mirrorMapBoxView.addView(mirrorMapBoxView.mapView);
            }
        }

        /* JADX INFO: renamed from: net.easyconn.carman.view.MirrorMapBoxView$b$b, reason: collision with other inner class name */
        class RunnableC0302b implements Runnable {
            RunnableC0302b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MirrorMapBoxView mirrorMapBoxView = MirrorMapBoxView.this;
                mirrorMapBoxView.addView(mirrorMapBoxView.mapView);
            }
        }

        b() {
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void b(OrderListResponse orderListResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void d(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
            Iterator<AcquireRightModel> it = acquireRightResponse.function_list.iterator();
            while (it.hasNext()) {
                if (it.next().function_code.equals(m5.b.MAPBOX_MAP.value)) {
                    net.easyconn.carman.j.p(new RunnableC0302b());
                }
            }
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
            if (i7 == 0) {
                net.easyconn.carman.j.p(new a());
            } else if (q2.h0.F().E() != null) {
                q2.h0.F().E().i(i7, str);
            }
        }
    }

    class c implements CoverInputThirdLayout.d {
        c() {
        }

        @Override // net.easyconn.carman.view.cover.CoverInputThirdLayout.d
        public void a() {
            MirrorMapBoxView.this.removeInputView();
        }
    }

    public MirrorMapBoxView(Context context) throws Throwable {
        super(context);
        this.callOnBackInputListener = new c();
        initView();
        registerReceiver();
    }

    private void initView() throws Throwable {
        CarbitMapView carbitMapView = new CarbitMapView(getContext(), null, false, OrientationManager.get().isLand(getContext()));
        this.mapView = carbitMapView;
        carbitMapView.setShowHomeButtonWidget(true);
        this.mapView.setHomeButtonEvent(new Function0() { // from class: net.easyconn.carman.view.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58330b.lambda$initView$0();
            }
        });
        this.mapView.setImmersionBar(false);
        this.mapView.setShowZoomWidget(false);
        this.mapView.checkOnlineNavigationMode(new Function0() { // from class: net.easyconn.carman.view.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MirrorMapBoxView.lambda$initView$1();
            }
        });
        this.mapView.setSupportSharePlatform(true);
        this.mapView.setOnStyleLoadedListener(new Function0() { // from class: net.easyconn.carman.view.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58340b.lambda$initView$2();
            }
        });
        this.mapView.setShareImageCallback(new Function2() { // from class: net.easyconn.carman.view.n0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.f58344b.lambda$initView$3((File) obj, (Function0) obj2);
            }
        });
        this.mapView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        MapboxDataHelper.getInstance().init(null);
        if (!Config.isSdk()) {
            if (m2.e.h().p()) {
                addView(this.mapView);
                return;
            } else {
                setBackgroundColor(getContext().getColor(R.color.white));
                return;
            }
        }
        if (!q2.h0.F().P()) {
            if (m2.e.h().p() && m2.e.h().I()) {
                addView(this.mapView);
                return;
            } else {
                setBackgroundColor(getContext().getColor(R.color.white));
                return;
            }
        }
        b bVar = new b();
        if (!q2.h0.F().I()) {
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().i(101811, "Please bind the vehicle");
            }
        } else if (q2.h0.F().H()) {
            q2.h0.F().p(new String[]{m5.b.MAPBOX_MAP.value}, bVar);
        } else {
            addView(this.mapView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initView$0() {
        if (!(getContext() instanceof Activity)) {
            return null;
        }
        ((Activity) getContext()).finish();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$initView$1() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initView$2() {
        this.mapView.showTrailOnline();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initView$3(File file, Function0 function0) {
        ShareUtil.shareImageFile(getContext(), file);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowConfirmDialogListener$6(MirrorCarbitMapView.c cVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function0 function0, Function0 function1) {
        cVar.a(charSequence, charSequence2, charSequence3, charSequence4, function0, function1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowLoadingListener$7(MirrorCarbitMapView.d dVar, String str) {
        dVar.a(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowLoadingListener$8(MirrorCarbitMapView.d dVar) {
        dVar.onDismiss();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowToastListener$5(MirrorCarbitMapView.e eVar, String str) {
        eVar.a(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowToolBarListener$4(MirrorCarbitMapView.f fVar, Boolean bool) {
        if (fVar == null) {
            return null;
        }
        fVar.a(bool);
        return null;
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        this.mReceiver = new a();
        if (Build.VERSION.SDK_INT >= 26) {
            getContext().registerReceiver(this.mReceiver, intentFilter, 2);
        } else {
            getContext().registerReceiver(this.mReceiver, intentFilter);
        }
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    public boolean isNavigation() {
        return CarbitMapSDK.INSTANCE.isNavigation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (MapHelper.isGoogleMap()) {
            SpUtil.put(getContext(), MapHelper.EVENT_NAV_MAP_SELECT, Boolean.FALSE);
            EventBus eventBus = EventBus.getDefault();
            int i7 = 23;
            if (m2.e.h().H()) {
                if (!Accounts.isLogin(getContext())) {
                    i7 = 21;
                } else if (!y3.b.f()) {
                    i7 = 22;
                }
            }
            eventBus.post(new g2.a(1901, Integer.valueOf(i7)));
        }
        q2.h0.F().J0(this);
    }

    public boolean onBackPressed() {
        CoverInputThirdLayout coverInputThirdLayout = this.mCoverRoot;
        if (coverInputThirdLayout != null) {
            coverInputThirdLayout.onBackPressed();
            return false;
        }
        CarbitMapView carbitMapView = this.mapView;
        if (carbitMapView != null) {
            return carbitMapView.onBackPressed();
        }
        return true;
    }

    public void onDestroy() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        this.mapView.onDestroy();
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setShowToastCallback(null);
        carbitMapSDK.setShowConfirmDialog(null);
        carbitMapSDK.setShowLoadingCallback(null);
        carbitMapSDK.setDismissLoadingCallback(null);
        if (this.mReceiver != null) {
            getContext().unregisterReceiver(this.mReceiver);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q2.h0.F().J0(null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        L.d(TAG, "onEventMainThread: event = " + aVar.b());
        if (aVar.b() == 1703) {
            onMapThemeUpdate();
            return;
        }
        if (aVar.b() != 1010) {
            if (aVar.b() == 1012) {
                removeInputView();
            }
        } else if (this.mCoverRoot == null) {
            CoverInputThirdLayout coverInputThirdLayout = new CoverInputThirdLayout(getContext());
            this.mCoverRoot = coverInputThirdLayout;
            coverInputThirdLayout.setCallBack(this.callOnBackInputListener);
            addView(this.mCoverRoot, new FrameLayout.LayoutParams(-1, -1));
            this.mCoverRoot.setListenerObject((i2.a) aVar.a());
            this.mCoverRoot.onShow();
        }
    }

    public void onMapThemeUpdate() {
        CarbitMapView carbitMapView = this.mapView;
        if (carbitMapView != null) {
            carbitMapView.onThemeUpdate();
        }
        TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
    }

    public void onResume() {
        this.mapView.onResume();
        TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
    }

    public void onStart() {
        this.mapView.onStart();
    }

    public void onStop() {
        this.mapView.onStop();
    }

    public void openGroupList() {
        this.mapView.openGroupList();
    }

    public void removeInputView() {
        CoverInputThirdLayout coverInputThirdLayout = this.mCoverRoot;
        if (coverInputThirdLayout != null) {
            removeView(coverInputThirdLayout);
            this.mCoverRoot.onHide();
            this.mCoverRoot = null;
        }
    }

    public void setNavigationStateCallback(final Function1<Boolean, Unit> function1) {
        MapboxDataHelper mapboxDataHelper = MapboxDataHelper.getInstance();
        Objects.requireNonNull(function1);
        mapboxDataHelper.registerChangeListener(new MapboxDataHelper.NaviStateChangeListener() { // from class: net.easyconn.carman.view.r0
            @Override // net.easyconn.carman.utils.MapboxDataHelper.NaviStateChangeListener
            public final void onChange(boolean z6) {
                function1.invoke(Boolean.valueOf(z6));
            }
        });
    }

    public void setOnShowConfirmDialogListener(final MirrorCarbitMapView.c cVar) {
        CarbitMapSDK.INSTANCE.setShowConfirmDialog(new Function6(cVar) { // from class: net.easyconn.carman.view.o0
            @Override // kotlin.jvm.functions.Function6
            public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return MirrorMapBoxView.lambda$setOnShowConfirmDialogListener$6(null, (CharSequence) obj, (CharSequence) obj2, (CharSequence) obj3, (CharSequence) obj4, (Function0) obj5, (Function0) obj6);
            }
        });
    }

    public void setOnShowLoadingListener(final MirrorCarbitMapView.d dVar) {
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setShowLoadingCallback(new Function1(dVar) { // from class: net.easyconn.carman.view.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MirrorMapBoxView.lambda$setOnShowLoadingListener$7(null, (String) obj);
            }
        });
        carbitMapSDK.setDismissLoadingCallback(new Function0(dVar) { // from class: net.easyconn.carman.view.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MirrorMapBoxView.lambda$setOnShowLoadingListener$8(null);
            }
        });
    }

    public void setOnShowToastListener(final MirrorCarbitMapView.e eVar) {
        CarbitMapSDK.INSTANCE.setShowToastCallback(new Function1(eVar) { // from class: net.easyconn.carman.view.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MirrorMapBoxView.lambda$setOnShowToastListener$5(null, (String) obj);
            }
        });
    }

    public void setOnShowToolBarListener(final MirrorCarbitMapView.f fVar) {
        this.mapView.setOnShowToolBarListener(new Function1(fVar) { // from class: net.easyconn.carman.view.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MirrorMapBoxView.lambda$setOnShowToolBarListener$4(null, (Boolean) obj);
            }
        });
    }

    public void showTrackMenu() {
        this.mapView.showTrackMenu(getContext().getString(net.easyconn.carman.common.R.string.please_stop_navigation_tips));
    }

    public MirrorMapBoxView(@NonNull Context context, @Nullable AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.callOnBackInputListener = new c();
        initView();
        registerReceiver();
    }

    public MirrorMapBoxView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) throws Throwable {
        super(context, attributeSet, i7);
        this.callOnBackInputListener = new c();
        initView();
        registerReceiver();
    }
}
