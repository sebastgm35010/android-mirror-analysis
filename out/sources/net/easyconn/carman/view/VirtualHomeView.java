package net.easyconn.carman.view;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.common.dialog.VirtualToast;
import net.easyconn.carman.common.dialog.VirtualToastLayer;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.google.map.view.GoogleMapVirtualView;
import net.easyconn.carman.google.map.view.GoogleNaviVirtualView;
import net.easyconn.carman.inter.IVirtualHomeView;
import net.easyconn.carman.mirror.MirrorPalaceGridView;
import net.easyconn.carman.mirror.PalaceGridItemGoogleMap;
import net.easyconn.carman.music.MusicServiceManager;
import net.easyconn.carman.music.callback.PlayingCallBack;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.modle.PlayModel;
import net.easyconn.carman.music.playing.MusicPlaying;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.SystemStatusMsgManager;
import net.easyconn.carman.utils.WeakReferenceHandler;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class VirtualHomeView extends IVirtualHomeView implements PlayingCallBack {
    private static final long DELAYED_HIDE_TIME = 5000;
    public static final int MAP_TYPE_NORMAL = 23;
    public static final int MAP_TYPE_NO_LOGIN = 21;
    public static final int MAP_TYPE_NO_VIP_VALID = 22;
    private static final int MSG_HIDE_MSG = 5;
    private static final int MSG_HIDE_MUSIC = 2;
    private static final int MSG_SHOW_MSG = 4;
    private static final int MSG_SHOW_MUSIC = 1;
    private static final String NO_NET_WORK = "NULL";
    private static final String TAG = "VirtualHomeView";
    private Context context;
    private int currentMapType;
    private GoogleMapVirtualView googleMapView;
    private GoogleNaviVirtualView googleNaviVirtualView;

    @Nullable
    private ConnectivityManager mConnectivityManager;
    private b mHandler;
    private String mNetworkTypeName;
    private i2.d mPhoneStateListener;
    private Bundle mSavedInstanceState;
    private TelephonyManager mTelephonyManager;
    private CarbitMapView mapView;
    private FrameLayout vContainer;
    private VirtualMessageNotice vMessage;
    private RelativeLayout vMessageContainer;
    private VirtualMusicNotice vMusic;
    private RelativeLayout vMusicContainer;
    private RelativeLayout vPhoneContainer;
    private VirtualPhoneNotice vPhoneNotice;
    private VirtualToastLayer vToastLayer;

    class a implements i2.d {
        a() {
        }

        @Override // i2.d
        public void h(String str) {
            VirtualHomeView.this.showPhone(str);
        }

        @Override // i2.d
        public void i(String str) {
            VirtualHomeView.this.showPhoning();
        }

        @Override // i2.d
        public void m() {
            VirtualHomeView.this.hidePhone();
        }
    }

    private static class b extends WeakReferenceHandler {
        b(VirtualHomeView virtualHomeView) {
            super(virtualHomeView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            VirtualHomeView virtualHomeView = (VirtualHomeView) this.mWeakReferenceInstance.get();
            if (virtualHomeView != null) {
                int i7 = message.what;
                if (i7 == 1) {
                    virtualHomeView.showMusic((AudioInfo) message.obj);
                    sendEmptyMessageDelayed(2, 5000L);
                } else {
                    if (i7 == 2) {
                        virtualHomeView.hideMusic();
                        return;
                    }
                    if (i7 == 4) {
                        virtualHomeView.showMsg((m5.g) message.obj);
                        sendEmptyMessageDelayed(5, 5000L);
                    } else {
                        if (i7 != 5) {
                            return;
                        }
                        virtualHomeView.hideMsg();
                    }
                }
            }
        }
    }

    public VirtualHomeView(@NonNull Context context) {
        int i7;
        int i8;
        int i9;
        super(context);
        this.currentMapType = 21;
        this.mPhoneStateListener = new a();
        this.context = context;
        int originX = 0;
        if (OrientationManager.isScreenCircle() || OrientationManager.isSimpleLayout()) {
            View.inflate(context, R.layout.view_virtual_home_circle, this);
            if (MapBoxNaviBridge.getInstance().enableMapBox()) {
                CarbitMapSDK.INSTANCE.setCircularMeter(true);
            }
            Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
            if (viewAreaConfigD != null) {
                if (MapBoxNaviBridge.getInstance().enableMapBox()) {
                    CarbitMapSDK.INSTANCE.setHudLayoutWidth(viewAreaConfigD.getShowHudWidth());
                }
                int topHudMargin = viewAreaConfigD.getTopHudMargin();
                int disPlayWidth = viewAreaConfigD.getDisPlayWidth() - (viewAreaConfigD.getSafeArea() != null ? viewAreaConfigD.getSafeArea().getOriginX() + viewAreaConfigD.getSafeArea().getWidth() : 0);
                originX = viewAreaConfigD.getSafeArea() != null ? viewAreaConfigD.getSafeArea().getOriginX() : 0;
                if (MapBoxNaviBridge.getInstance().enableMapBox()) {
                    CarbitMapSDK.INSTANCE.setHudLayoutMargin(topHudMargin);
                }
                i9 = originX;
                originX = topHudMargin;
                i8 = originX;
                i7 = disPlayWidth;
            } else {
                L.w(TAG, "showParams and extendArea is null");
                i7 = 0;
                i8 = 0;
                i9 = 0;
            }
            L.d(TAG, "VirtualHomeView: " + String.format("topMargin: %s  endMargin: %s  trackPointTopMargin: %s  trackPointStartMargin: %s", Integer.valueOf(originX), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)));
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.cl_root);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(R.id.music_container, 3, 0, 3, 0);
            int i10 = i7;
            constraintSet.connect(R.id.music_container, 7, 0, 7, i10);
            constraintSet.connect(R.id.phone_container, 3, 0, 3, 0);
            constraintSet.connect(R.id.phone_container, 7, 0, 7, i10);
            constraintSet.connect(R.id.message_container, 3, 0, 3, 0);
            constraintSet.connect(R.id.message_container, 7, 0, 7, i10);
            constraintSet.connect(R.id.iv_track_finish, 3, 0, 3, i8);
            constraintSet.connect(R.id.iv_track_finish, 6, 0, 6, i9);
            constraintSet.applyTo(constraintLayout);
        } else {
            View.inflate(context, R.layout.view_virtual_home, this);
            if (MapBoxNaviBridge.getInstance().enableMapBox()) {
                CarbitMapSDK.INSTANCE.setCircularMeter(false);
            }
        }
        this.vContainer = (FrameLayout) findViewById(R.id.virtual_container);
        this.vPhoneContainer = (RelativeLayout) findViewById(R.id.phone_container);
        this.vPhoneNotice = (VirtualPhoneNotice) findViewById(R.id.phone_notice);
        this.vMusicContainer = (RelativeLayout) findViewById(R.id.music_container);
        this.vMusic = (VirtualMusicNotice) findViewById(R.id.music_notice);
        this.vMessageContainer = (RelativeLayout) findViewById(R.id.message_container);
        this.vMessage = (VirtualMessageNotice) findViewById(R.id.message_notice);
        this.vToastLayer = (VirtualToastLayer) findViewById(R.id.virtual_toast_layer);
        initMusicLayoutTransition();
        initPhoneLayoutTransition();
        this.mHandler = new b(this);
        initMusicMessageNotice();
        initPhoneMessageNotice();
        initNetworkStatus();
    }

    private void checkAudio(@Nullable AudioInfo audioInfo) {
        b bVar = this.mHandler;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            if (audioInfo == null) {
                this.mHandler.sendEmptyMessage(2);
            } else {
                this.mHandler.obtainMessage(1, audioInfo).sendToTarget();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkToastNetwork() {
        post(new Runnable() { // from class: net.easyconn.carman.view.i2
            @Override // java.lang.Runnable
            public final void run() {
                this.f58323b.lambda$checkToastNetwork$0();
            }
        });
    }

    private View createFakeMapbox(int i7) {
        FakeMapboxView fakeMapboxView = new FakeMapboxView(getContext());
        if (i7 == 21) {
            fakeMapboxView.setTvHint(getContext().getString(net.easyconn.carman.common.R.string.please_login_first));
        } else if (i7 == 22) {
            fakeMapboxView.setTvHint(getContext().getString(R.string.need_pay_mapbox));
        }
        return fakeMapboxView;
    }

    private void destroyMusicMessageNotice() {
        MusicPlaying.get().unRegisterCallBack(this);
    }

    private void destroyPhoneMessageNotice() {
        l2.v.m(getContext()).u(this.mPhoneStateListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideMsg() {
        VirtualMessageNotice virtualMessageNotice = this.vMessage;
        if (virtualMessageNotice == null || virtualMessageNotice.getVisibility() == 8) {
            return;
        }
        this.vMessage.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideMusic() {
        VirtualMusicNotice virtualMusicNotice = this.vMusic;
        if (virtualMusicNotice == null || virtualMusicNotice.getVisibility() == 8) {
            return;
        }
        this.vMusic.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hidePhone() {
        VirtualPhoneNotice virtualPhoneNotice = this.vPhoneNotice;
        if (virtualPhoneNotice == null || virtualPhoneNotice.getVisibility() == 8) {
            return;
        }
        this.vPhoneNotice.setVisibility(8);
    }

    private void initMusicLayoutTransition() {
        if (this.vMusicContainer != null) {
            LayoutTransition layoutTransition = new LayoutTransition();
            this.vMusicContainer.setLayoutTransition(layoutTransition);
            Property property = View.TRANSLATION_Y;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, -600.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(layoutTransition.getDuration(2));
            layoutTransition.setAnimator(2, objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 0.0f, -600.0f);
            objectAnimatorOfFloat2.setDuration(layoutTransition.getDuration(3));
            layoutTransition.setAnimator(3, objectAnimatorOfFloat2);
        }
    }

    private void initMusicMessageNotice() {
        if (!Config.isSdk() || m2.e.b().j()) {
            MusicPlaying.get().registerCallBack(this);
            if (MusicServiceManager.get().isPlaying()) {
                checkAudio(MusicPlaying.get().getPlayingInfo());
            }
        }
    }

    private void initNetworkStatus() {
        if (getConnectivityManager() == null) {
            return;
        }
        NetworkInfo activeNetworkInfo = getConnectivityManager().getActiveNetworkInfo();
        this.mNetworkTypeName = (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) ? NO_NET_WORK : activeNetworkInfo.getTypeName();
        postDelayed(new Runnable() { // from class: net.easyconn.carman.view.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f58286b.checkToastNetwork();
            }
        }, 1000L);
    }

    private void initPhoneLayoutTransition() {
        if (this.vPhoneContainer != null) {
            LayoutTransition layoutTransition = new LayoutTransition();
            this.vPhoneContainer.setLayoutTransition(layoutTransition);
            Property property = View.TRANSLATION_Y;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, -600.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(layoutTransition.getDuration(2));
            layoutTransition.setAnimator(2, objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 0.0f, -600.0f);
            objectAnimatorOfFloat2.setDuration(layoutTransition.getDuration(3));
            layoutTransition.setAnimator(3, objectAnimatorOfFloat2);
        }
    }

    private void initPhoneMessageNotice() {
        if (!Config.isSdk() || m2.e.b().j()) {
            l2.v.m(getContext()).i(this.mPhoneStateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkToastNetwork$0() {
        if (TextUtils.equals(this.mNetworkTypeName, NO_NET_WORK)) {
            VirtualToast virtualToast = new VirtualToast(this.vToastLayer);
            virtualToast.setText(getContext().getString(net.easyconn.carman.common.R.string.stander_network_avoid));
            virtualToast.setDuration(1000);
            virtualToast.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMsg(@Nullable m5.g gVar) {
        VirtualMessageNotice virtualMessageNotice = this.vMessage;
        if (virtualMessageNotice != null) {
            virtualMessageNotice.setMessage(gVar);
            this.vMessage.setBackgroundResource(SystemStatusMsgManager.getInstance().getBgImg(gVar.b()));
            if (this.vMessage.getVisibility() != 0) {
                if (Config.isSdk()) {
                    this.vMessage.setVisibility(8);
                } else {
                    this.vMessage.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMusic(@NonNull AudioInfo audioInfo) {
        VirtualMusicNotice virtualMusicNotice = this.vMusic;
        if (virtualMusicNotice != null) {
            virtualMusicNotice.setAudioInfo(audioInfo);
            if (this.vMusic.getVisibility() != 0) {
                if (Config.isSdk()) {
                    this.vMusic.setVisibility(8);
                } else {
                    this.vMusic.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPhone(@Nullable String str) {
        VirtualPhoneNotice virtualPhoneNotice;
        if (Config.isMoto() || (virtualPhoneNotice = this.vPhoneNotice) == null) {
            return;
        }
        virtualPhoneNotice.setPhoneNumber(str);
        if (this.vPhoneNotice.getVisibility() != 0) {
            if (Config.isSdk()) {
                this.vPhoneNotice.setVisibility(8);
            } else {
                this.vPhoneNotice.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPhoning() {
        VirtualPhoneNotice virtualPhoneNotice;
        if (Config.isMoto() || (virtualPhoneNotice = this.vPhoneNotice) == null) {
            return;
        }
        virtualPhoneNotice.setPhoneNumber("通话中......");
        if (this.vPhoneNotice.getVisibility() != 0) {
            if (Config.isSdk()) {
                this.vPhoneNotice.setVisibility(8);
            } else {
                this.vPhoneNotice.setVisibility(0);
            }
        }
    }

    public void cancelAllAnimators() {
        CarbitMapView carbitMapView = this.mapView;
        if (carbitMapView != null) {
            carbitMapView.cancelAllAnimators();
        }
    }

    public void changeMapToNavigation() throws Throwable {
        L.d(TAG, "changeMapToNavigation():" + this.googleNaviVirtualView);
        if (this.googleNaviVirtualView == null && GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            q2.h0.F().B();
            GoogleNaviVirtualView googleNaviVirtualView = new GoogleNaviVirtualView(this.context);
            this.googleNaviVirtualView = googleNaviVirtualView;
            googleNaviVirtualView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
            if (viewAreaConfigD != null) {
                this.googleNaviVirtualView.setSafeArea(viewAreaConfigD.getCommonMarginTop(), viewAreaConfigD.getCommonMarginBottom(), viewAreaConfigD.getCommonMarginStart(), viewAreaConfigD.getCommonMarginENd());
            } else {
                L.w(TAG, "extendArea is null ");
            }
            this.vContainer.removeAllViews();
            this.vContainer.addView(this.googleNaviVirtualView);
            GoogleMapVirtualView googleMapVirtualView = this.googleMapView;
            if (googleMapVirtualView != null) {
                googleMapVirtualView.onPause();
                this.googleMapView.onStop();
            }
            GoogleNaviVirtualView googleNaviVirtualView2 = this.googleNaviVirtualView;
            if (googleNaviVirtualView2 != null) {
                googleNaviVirtualView2.onCreate(null);
                this.googleNaviVirtualView.onStart();
                this.googleNaviVirtualView.onResume();
            }
            GoogleMapVirtualView googleMapVirtualView2 = this.googleMapView;
            if (googleMapVirtualView2 != null) {
                googleMapVirtualView2.onDestroy();
            }
            this.googleMapView = null;
        }
    }

    public void changeMapView(int i7) throws Throwable {
        this.currentMapType = i7;
        L.d(TAG, "changeMapView() currentMapType:" + this.currentMapType);
        if (i7 == 21 || i7 == 22) {
            this.vContainer.addView(createFakeMapbox(i7));
            return;
        }
        if (i7 == 23) {
            L.d(TAG, "changeMapView():" + MapHelper.isGoogleMap());
            if (MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                if (this.googleMapView != null) {
                    return;
                }
                GoogleMapVirtualView googleMapVirtualView = new GoogleMapVirtualView(this.context);
                this.googleMapView = googleMapVirtualView;
                googleMapVirtualView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
                if (viewAreaConfigD != null) {
                    this.googleMapView.setSafeArea(viewAreaConfigD.getCommonMarginTop(), viewAreaConfigD.getCommonMarginBottom(), viewAreaConfigD.getCommonMarginStart(), viewAreaConfigD.getCommonMarginENd());
                } else {
                    L.w(TAG, "extendArea is null ");
                }
                CarbitMapView carbitMapView = this.mapView;
                if (carbitMapView != null) {
                    carbitMapView.onPause();
                    this.mapView.onStop();
                }
                if (this.googleNaviVirtualView != null) {
                    L.d(TAG, "changeMapView: googleNaviVirtualView onPause");
                    this.googleNaviVirtualView.onPause();
                    this.googleNaviVirtualView.onStop();
                }
                this.vContainer.removeAllViews();
                this.vContainer.addView(this.googleMapView);
                GoogleMapVirtualView googleMapVirtualView2 = this.googleMapView;
                if (googleMapVirtualView2 != null) {
                    googleMapVirtualView2.onCreate(null);
                    this.googleMapView.onResume();
                }
                CarbitMapView carbitMapView2 = this.mapView;
                if (carbitMapView2 != null) {
                    carbitMapView2.onDestroy();
                }
                if (this.googleNaviVirtualView != null) {
                    L.d(TAG, "changeMapView: googleNaviVirtualView onDestroy");
                    this.googleNaviVirtualView.onDestroy();
                }
                this.mapView = null;
                this.googleNaviVirtualView = null;
                return;
            }
            if (this.mapView != null) {
                return;
            }
            CarbitMapView carbitMapView3 = new CarbitMapView(this.context, null, true, true);
            this.mapView = carbitMapView3;
            carbitMapView3.setShowZoomWidget(false);
            this.mapView.checkOnlineNavigationMode(null);
            this.mapView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Protocol.ViewAreaConfig viewAreaConfigD2 = net.easyconn.carman.common.base.o0.z().D();
            if (viewAreaConfigD2 != null) {
                this.mapView.setSafeArea(viewAreaConfigD2.getCommonMarginTop(), viewAreaConfigD2.getCommonMarginBottom(), viewAreaConfigD2.getCommonMarginStart(), viewAreaConfigD2.getCommonMarginENd());
            } else {
                L.w(TAG, "extendArea is null ");
            }
            GoogleMapVirtualView googleMapVirtualView3 = this.googleMapView;
            if (googleMapVirtualView3 != null) {
                googleMapVirtualView3.onPause();
                this.googleMapView.onStop();
            }
            GoogleNaviVirtualView googleNaviVirtualView = this.googleNaviVirtualView;
            if (googleNaviVirtualView != null) {
                googleNaviVirtualView.onPause();
                this.googleNaviVirtualView.onStop();
            }
            this.vContainer.removeAllViews();
            this.vContainer.addView(this.mapView);
            CarbitMapView carbitMapView4 = this.mapView;
            if (carbitMapView4 != null) {
                carbitMapView4.onStart();
            }
            GoogleMapVirtualView googleMapVirtualView4 = this.googleMapView;
            if (googleMapVirtualView4 != null) {
                googleMapVirtualView4.onDestroy();
            }
            GoogleNaviVirtualView googleNaviVirtualView2 = this.googleNaviVirtualView;
            if (googleNaviVirtualView2 != null) {
                googleNaviVirtualView2.onDestroy();
            }
            if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                f3.b.j().E();
            }
            this.googleMapView = null;
            this.googleNaviVirtualView = null;
        }
    }

    public void checkMsg(m5.g gVar) {
        b bVar = this.mHandler;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            if (gVar == null) {
                this.mHandler.sendEmptyMessage(5);
            } else {
                this.mHandler.obtainMessage(4, gVar).sendToTarget();
            }
        }
    }

    @Nullable
    ConnectivityManager getConnectivityManager() {
        if (this.mConnectivityManager == null) {
            this.mConnectivityManager = (ConnectivityManager) getContext().getSystemService("connectivity");
        }
        return this.mConnectivityManager;
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void isCollected(String str, boolean z6) {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    @Override // net.easyconn.carman.inter.IVirtualHomeView
    public void onCreate(Bundle bundle) throws Throwable {
        this.mSavedInstanceState = bundle;
        L.d(TAG, "onCreate()");
        int i7 = 21;
        if (Config.isMotoSeries()) {
            if (Accounts.isLogin(getContext())) {
                i7 = z2.m.e() ? 23 : 22;
            }
            setCurrentMapType(i7);
        } else if (Config.isSdk()) {
            if (!m2.e.h().H()) {
                i7 = 23;
            } else if (Accounts.isLogin(getContext())) {
                if (y3.b.f()) {
                    i7 = 23;
                } else {
                    i7 = 22;
                }
            }
            setCurrentMapType(i7);
        } else {
            setCurrentMapType(y3.b.f() ? 23 : 22);
        }
        showMap(this.currentMapType);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // net.easyconn.carman.inter.IVirtualHomeView
    public void onDestroy() {
        L.d(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        destroyMusicMessageNotice();
        destroyPhoneMessageNotice();
        CarbitMapView carbitMapView = this.mapView;
        if (carbitMapView != null) {
            carbitMapView.onDestroy();
        }
        GoogleMapVirtualView googleMapVirtualView = this.googleMapView;
        if (googleMapVirtualView != null) {
            googleMapVirtualView.onDestroy();
            this.googleMapView = null;
        }
        GoogleNaviVirtualView googleNaviVirtualView = this.googleNaviVirtualView;
        if (googleNaviVirtualView != null) {
            googleNaviVirtualView.onDestroy();
            this.googleNaviVirtualView = null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        L.d(TAG, "onEventMainThread: eventCenter = " + aVar.b());
        if (aVar.b() == 1703) {
            onMapThemeUpdate();
        }
    }

    public void onMapThemeUpdate() {
        L.d(TAG, "onMapThemeUpdate isNight：" + MapThemeModeUtils.get().isNight());
        CarbitMapView carbitMapView = this.mapView;
        if (carbitMapView != null) {
            carbitMapView.onThemeUpdate();
        }
        Resources resources = getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        resources.getConfiguration().uiMode = MapThemeModeUtils.get().isNight() ? 32 : 16;
        resources.updateConfiguration(configuration, displayMetrics);
    }

    @Override // net.easyconn.carman.inter.IVirtualHomeView
    public void onNavigationMapFragmentCreate() {
    }

    @Override // net.easyconn.carman.inter.IVirtualHomeView
    public void onResume() {
    }

    @Override // net.easyconn.carman.inter.IVirtualHomeView
    public void onStart() {
    }

    @Override // net.easyconn.carman.inter.IVirtualHomeView
    public void onStop() throws Throwable {
        L.d(TAG, "onStop()");
        CarbitMapView carbitMapView = this.mapView;
        if (carbitMapView != null) {
            carbitMapView.onStop();
        }
        GoogleMapVirtualView googleMapVirtualView = this.googleMapView;
        if (googleMapVirtualView != null) {
            googleMapVirtualView.onPause();
            this.googleMapView.onStop();
        }
        GoogleNaviVirtualView googleNaviVirtualView = this.googleNaviVirtualView;
        if (googleNaviVirtualView != null) {
            googleNaviVirtualView.onPause();
            this.googleNaviVirtualView.onStop();
        }
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingBegin(AudioInfo audioInfo) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingLength(long j7) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingModel(PlayModel playModel) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingPause(boolean z6) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingPosition(int i7) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingProgress(long j7, long j8) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingResume() {
    }

    public void setCurrentMapType(int i7) {
        this.currentMapType = i7;
    }

    public void showMap(int i7) throws Throwable {
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap() && f3.b.j().n()) {
            if (PalaceGridItemGoogleMap.isShowGoogleMaps()) {
                changeMapToNavigation();
                return;
            }
            f3.b.j().E();
        }
        this.currentMapType = i7;
        L.d(TAG, "showMap() currentMapType:" + this.currentMapType);
        this.vContainer.removeAllViews();
        if (i7 == 21 || i7 == 22) {
            this.vContainer.addView(createFakeMapbox(i7));
            return;
        }
        if (i7 == 23) {
            L.d(TAG, "showMap():" + MapHelper.isGoogleMap());
            if ((MapHelper.isGoogleMap() || !MirrorPalaceGridView.d0()) && PalaceGridItemGoogleMap.isShowGoogleMaps()) {
                if ((!(MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap() && PalaceGridItemGoogleMap.isShowGoogleMaps()) && (!PalaceGridItemGoogleMap.isShowGoogleMaps() || MirrorPalaceGridView.d0())) || this.googleMapView != null) {
                    return;
                }
                GoogleMapVirtualView googleMapVirtualView = new GoogleMapVirtualView(this.context);
                this.googleMapView = googleMapVirtualView;
                googleMapVirtualView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
                if (viewAreaConfigD != null) {
                    this.googleMapView.setSafeArea(viewAreaConfigD.getCommonMarginTop(), viewAreaConfigD.getCommonMarginBottom(), viewAreaConfigD.getCommonMarginStart(), viewAreaConfigD.getCommonMarginENd());
                } else {
                    L.w(TAG, "extendArea is null ");
                }
                CarbitMapView carbitMapView = this.mapView;
                if (carbitMapView != null) {
                    carbitMapView.onPause();
                    this.mapView.onStop();
                }
                this.vContainer.removeAllViews();
                this.vContainer.addView(this.googleMapView);
                GoogleMapVirtualView googleMapVirtualView2 = this.googleMapView;
                if (googleMapVirtualView2 != null) {
                    googleMapVirtualView2.onCreate(null);
                    this.googleMapView.onResume();
                }
                CarbitMapView carbitMapView2 = this.mapView;
                if (carbitMapView2 != null) {
                    carbitMapView2.onDestroy();
                }
                this.mapView = null;
                return;
            }
            if (this.mapView != null) {
                return;
            }
            Resources resources = getResources();
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            resources.getConfiguration().uiMode = MapThemeModeUtils.get().isNight() ? 32 : 16;
            resources.updateConfiguration(configuration, displayMetrics);
            CarbitMapView carbitMapView3 = new CarbitMapView(this.context, null, true, true);
            this.mapView = carbitMapView3;
            carbitMapView3.setShowZoomWidget(false);
            this.mapView.checkOnlineNavigationMode(null);
            this.mapView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Protocol.ViewAreaConfig viewAreaConfigD2 = net.easyconn.carman.common.base.o0.z().D();
            if (viewAreaConfigD2 != null) {
                this.mapView.setSafeArea(viewAreaConfigD2.getCommonMarginTop(), viewAreaConfigD2.getCommonMarginBottom(), viewAreaConfigD2.getCommonMarginStart(), viewAreaConfigD2.getCommonMarginENd());
            } else {
                L.w(TAG, "extendArea is null ");
            }
            GoogleMapVirtualView googleMapVirtualView3 = this.googleMapView;
            if (googleMapVirtualView3 != null) {
                googleMapVirtualView3.onPause();
                this.googleMapView.onStop();
            }
            this.vContainer.removeAllViews();
            this.vContainer.addView(this.mapView);
            CarbitMapView carbitMapView4 = this.mapView;
            if (carbitMapView4 != null) {
                carbitMapView4.onStart();
            }
            GoogleMapVirtualView googleMapVirtualView4 = this.googleMapView;
            if (googleMapVirtualView4 != null) {
                googleMapVirtualView4.onDestroy();
            }
            this.googleMapView = null;
        }
    }
}
