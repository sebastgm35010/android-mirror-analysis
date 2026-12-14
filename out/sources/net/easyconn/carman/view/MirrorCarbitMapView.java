package net.easyconn.carman.view;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.enums.ShowGroupMode;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import java.io.File;
import java.util.Iterator;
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
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.ShareUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class MirrorCarbitMapView extends RelativeLayout {
    private BroadcastReceiver mReceiver;
    private CarbitMapView mapView;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.LOCALE_CHANGED") && (MirrorCarbitMapView.this.getContext() instanceof Activity)) {
                ((Activity) MirrorCarbitMapView.this.getContext()).finish();
            }
        }
    }

    class b implements net.easyconn.carman.common.g {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MirrorCarbitMapView mirrorCarbitMapView = MirrorCarbitMapView.this;
                mirrorCarbitMapView.addView(mirrorCarbitMapView.mapView);
            }
        }

        /* JADX INFO: renamed from: net.easyconn.carman.view.MirrorCarbitMapView$b$b, reason: collision with other inner class name */
        class RunnableC0301b implements Runnable {
            RunnableC0301b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MirrorCarbitMapView mirrorCarbitMapView = MirrorCarbitMapView.this;
                mirrorCarbitMapView.addView(mirrorCarbitMapView.mapView);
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
                    net.easyconn.carman.j.p(new RunnableC0301b());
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

    public interface c {
        void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function0 function0, Function0 function1);
    }

    public interface d {
        void a(String str);

        void onDismiss();
    }

    public interface e {
        void a(String str);
    }

    public interface f {
        void a(Boolean bool);
    }

    public MirrorCarbitMapView(Context context) throws Throwable {
        super(context);
        initView();
        registerReceiver();
    }

    private static void init() {
        CarbitMapSDK.INSTANCE.setShowGroupMode(ShowGroupMode.ONLINE);
    }

    private void initView() throws Throwable {
        CarbitMapView carbitMapView = new CarbitMapView(getContext(), null, false, OrientationManager.get().isLand(getContext()));
        this.mapView = carbitMapView;
        carbitMapView.setShowHomeButtonWidget(true);
        this.mapView.setHomeButtonEvent(new Function0() { // from class: net.easyconn.carman.view.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58397b.lambda$initView$0();
            }
        });
        this.mapView.setImmersionBar(false);
        this.mapView.setShowZoomWidget(false);
        this.mapView.checkOnlineNavigationMode(new Function0() { // from class: net.easyconn.carman.view.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MirrorCarbitMapView.lambda$initView$1();
            }
        });
        this.mapView.setSupportSharePlatform(true);
        this.mapView.setOnStyleLoadedListener(new Function0() { // from class: net.easyconn.carman.view.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58195b.lambda$initView$2();
            }
        });
        this.mapView.setShareImageCallback(new Function2() { // from class: net.easyconn.carman.view.c0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.f58199b.lambda$initView$3((File) obj, (Function0) obj2);
            }
        });
        this.mapView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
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
    public static /* synthetic */ Unit lambda$setOnShowConfirmDialogListener$6(c cVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function0 function0, Function0 function1) {
        cVar.a(charSequence, charSequence2, charSequence3, charSequence4, function0, function1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowLoadingListener$7(d dVar, String str) {
        dVar.a(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowLoadingListener$8(d dVar) {
        dVar.onDismiss();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowToastListener$5(e eVar, String str) {
        eVar.a(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$setOnShowToolBarListener$4(f fVar, Boolean bool) {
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

    public boolean onBackPressed() {
        return this.mapView.onBackPressed();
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        if (aVar.b() == 1703) {
            onMapThemeUpdate();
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

    public void setOnShowConfirmDialogListener(final c cVar) {
        CarbitMapSDK.INSTANCE.setShowConfirmDialog(new Function6(cVar) { // from class: net.easyconn.carman.view.x
            @Override // kotlin.jvm.functions.Function6
            public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return MirrorCarbitMapView.lambda$setOnShowConfirmDialogListener$6(null, (CharSequence) obj, (CharSequence) obj2, (CharSequence) obj3, (CharSequence) obj4, (Function0) obj5, (Function0) obj6);
            }
        });
    }

    public void setOnShowLoadingListener(final d dVar) {
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setShowLoadingCallback(new Function1(dVar) { // from class: net.easyconn.carman.view.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MirrorCarbitMapView.lambda$setOnShowLoadingListener$7(null, (String) obj);
            }
        });
        carbitMapSDK.setDismissLoadingCallback(new Function0(dVar) { // from class: net.easyconn.carman.view.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MirrorCarbitMapView.lambda$setOnShowLoadingListener$8(null);
            }
        });
    }

    public void setOnShowToastListener(final e eVar) {
        CarbitMapSDK.INSTANCE.setShowToastCallback(new Function1(eVar) { // from class: net.easyconn.carman.view.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MirrorCarbitMapView.lambda$setOnShowToastListener$5(null, (String) obj);
            }
        });
    }

    public void setOnShowToolBarListener(final f fVar) {
        this.mapView.setOnShowToolBarListener(new Function1(fVar) { // from class: net.easyconn.carman.view.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MirrorCarbitMapView.lambda$setOnShowToolBarListener$4(null, (Boolean) obj);
            }
        });
    }

    public void showTrackMenu() {
        this.mapView.showTrackMenu(getContext().getString(net.easyconn.carman.common.R.string.please_stop_navigation_tips));
    }

    public MirrorCarbitMapView(@NonNull Context context, @Nullable AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        q2.h0.F().K0(true);
        init();
        initView();
        registerReceiver();
    }

    public MirrorCarbitMapView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) throws Throwable {
        super(context, attributeSet, i7);
        initView();
        registerReceiver();
    }
}
