package net.easyconn.carman.bridge;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.HttpPsnApiBase;
import net.easyconn.carman.mirror.s2;
import net.easyconn.carman.utils.BleMapPresentation;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.GoogleMapNaviPresentation;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapboxDataHelper;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WifiHotspotUtils;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import q2.h0;

/* JADX INFO: loaded from: classes7.dex */
public class BleProtocolBridgeImpl implements BleProtocolBridgeInterface {
    private static final String TAG = "BleProtocolBridgeImpl";
    public static final AtomicBoolean canSend = new AtomicBoolean(true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f54007i = 0;
    private long lastSetImageDataTimestamp = 0;

    @Nullable
    private Handler mBackgroundHandler;

    @Nullable
    private Handler mBleHand;

    @Nullable
    private HandlerThread mBleHandlerThread;
    private q3.k mGoogleMapNaviInfo;

    @Nullable
    private HandlerThread mHandlerThread;

    @Nullable
    private ImageReader mPresentationImageReader;
    private VirtualDisplay mPresentationVirtualDisplay;
    private s2 presentation;

    public static byte[] bitmapToJpegByteArray(Bitmap bitmap) {
        int length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
        net.easyconn.carman.common.base.f.b().a();
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i7 = 100;
        do {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
            i7 -= 5;
            length = byteArrayOutputStream.toByteArray().length;
        } while (length > 3800);
        L.d(TAG, "bitmap compress end len: " + length + ", cost: " + (SystemClock.uptimeMillis() - jUptimeMillis) + "  imageQuality:" + i7);
        return byteArrayOutputStream.toByteArray();
    }

    private Handler getBackgroundHandler() {
        if (this.mBackgroundHandler == null) {
            HandlerThread handlerThread = new HandlerThread("BleImageReaderHandler", 10);
            this.mHandlerThread = handlerThread;
            handlerThread.start();
            this.mBackgroundHandler = new Handler(this.mHandlerThread.getLooper());
        }
        return this.mBackgroundHandler;
    }

    private boolean googleNavInfoIsSame(q3.k kVar) {
        return this.mGoogleMapNaviInfo != null && kVar != null && kVar.a() == this.mGoogleMapNaviInfo.a() && Objects.equals(kVar.c(), this.mGoogleMapNaviInfo.c()) && kVar.b() == this.mGoogleMapNaviInfo.b() && kVar.d() == this.mGoogleMapNaviInfo.d() && kVar.e() == this.mGoogleMapNaviInfo.e() && Objects.equals(kVar.f(), this.mGoogleMapNaviInfo.f()) && kVar.b() == this.mGoogleMapNaviInfo.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReceiveCreateVirtualView$1() {
        c3.a aVar;
        if (k1.b.c0().j0() && GoogleMapNaviPresentation.canStartSendBleHudInfo && f3.b.j().n() && (aVar = GoogleMapNaviPresentation.googleMapNaviInfo) != null) {
            L.d(TAG, "googleNavInfoSame:" + googleNavInfoIsSame(GoogleMapNaviPresentation.createNaviInfo(aVar)));
            this.mGoogleMapNaviInfo = GoogleMapNaviPresentation.createNaviInfo(GoogleMapNaviPresentation.googleMapNaviInfo);
            net.easyconn.carman.h.c().t(GoogleMapNaviPresentation.createNaviInfo(GoogleMapNaviPresentation.googleMapNaviInfo));
        }
        canSend.set(true);
    }

    private /* synthetic */ void lambda$onReceiveCreateVirtualView$2(ImageReader imageReader) {
        if (imageReader != this.mPresentationImageReader) {
            L.i(TAG, "ImageListener::onImageAvailable reader != mPresentationImageReader");
            return;
        }
        if (imageReader == null) {
            L.e(TAG, "image reader is null!");
            return;
        }
        try {
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            try {
                try {
                    if (canSend.get()) {
                        setImageData(imageAcquireLatestImage);
                        if (imageAcquireLatestImage != null) {
                            imageAcquireLatestImage.close();
                        }
                    } else if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th) {
                            L.e(TAG, th);
                        }
                    }
                } catch (Throwable th2) {
                    L.e(TAG, th2);
                }
            } catch (Throwable th3) {
                try {
                    L.e(TAG, "onImageAvailable: exception " + th3.getMessage());
                    if (imageAcquireLatestImage == null) {
                    } else {
                        imageAcquireLatestImage.close();
                    }
                } catch (Throwable th4) {
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th5) {
                            L.e(TAG, th5);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            L.d(TAG, "onImageAvailable: error " + th6.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReceiveEcBtpNotifyCarNetInfo$0(String str) {
        net.easyconn.carman.ble_net.a.n().w(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setImageData$3(int i7, int i8, int i9, int i10, ByteBuffer byteBuffer, long j7, long j8) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((i8 / i9) + i7, i10, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, i7, i10, true);
            byte[] bArrBitmapToJpegByteArray = bitmapToJpegByteArray(bitmapCreateScaledBitmap);
            StringBuilder sb = new StringBuilder();
            sb.append("setImageData: send ");
            int i11 = this.f54007i;
            this.f54007i = i11 + 1;
            sb.append(i11);
            sb.append(", size = ");
            sb.append(bArrBitmapToJpegByteArray.length);
            sb.append(",w = ");
            sb.append(i7);
            sb.append(", h = ");
            sb.append(i10);
            sb.append(" , interval = ");
            sb.append(j7);
            sb.append("ms,BITMAP:");
            sb.append(bitmapCreateScaledBitmap.getByteCount());
            sb.append("    ");
            sb.append(bitmapCreateScaledBitmap.getWidth());
            L.d(TAG, sb.toString());
            net.easyconn.carman.h.c().D(bArrBitmapToJpegByteArray);
            this.lastSetImageDataTimestamp = j8;
            if ((net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.g) && h0.F().R()) {
                ((net.easyconn.carman.mirror.g) net.easyconn.carman.common.base.mirror.h.f().k()).B();
            }
            bitmapCreateScaledBitmap.recycle();
            bitmapCreateBitmap.recycle();
        } catch (Exception e7) {
            L.e(TAG, "Exception:" + e7);
        }
    }

    private void sendGps() {
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            MapboxDataHelper.getInstance().sendGPS();
        }
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            GoogleMapNaviPresentation.getInstance().sendGPS();
        }
    }

    private synchronized void setImageData(@NonNull Image image) {
        try {
            h0.F().v();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final long j7 = jCurrentTimeMillis - this.lastSetImageDataTimestamp;
            net.easyconn.carman.common.base.f.b().a();
            this.lastSetImageDataTimestamp = jCurrentTimeMillis;
            canSend.set(false);
            final int width = image.getWidth();
            final int height = image.getHeight();
            Image.Plane plane = image.getPlanes()[0];
            final ByteBuffer buffer = plane.getBuffer();
            final int pixelStride = plane.getPixelStride();
            final int rowStride = plane.getRowStride() - (pixelStride * width);
            Handler handler = this.mBleHand;
            if (handler != null) {
                handler.post(new Runnable() { // from class: net.easyconn.carman.bridge.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54010b.lambda$setImageData$3(width, rowStride, pixelStride, height, buffer, j7, jCurrentTimeMillis);
                    }
                });
            } else {
                L.e(TAG, "mBleHand is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public String getBleChannel() {
        return super.getBleChannel();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void init() {
        L.d(TAG, "init : ");
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBleHandShakeResponse(String str, boolean z6) {
        L.d(TAG, "onBleHandShakeResponse: bleHandShakeResponse = " + str);
        if (k1.b.c0().d0() != null) {
            Iterator it = k1.b.c0().d0().iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onReceiveBleConnected(true);
            }
        }
        if (str == null) {
            L.e(TAG, "onBleHandShakeResponse: bleHandShakeResponse is null");
            return;
        }
        net.easyconn.carman.ble_net.a.n().m(z6);
        m1.a.C().E(str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optInt("supportFunction");
            String strOptString = jSONObject.optString("channel");
            String strOptString2 = jSONObject.optString("uuid");
            if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString)) {
                return;
            }
            Application applicationA = net.easyconn.carman.common.base.x.a();
            SpUtil.put(applicationA, SpUtil.BLE_CHANEL_FILE, strOptString);
            SpUtil.put(applicationA, ClientVerify.SP_KEY_BLE_HUID, strOptString2);
            SpUtil.putActiveType(applicationA, "ble");
            if (!Config.isSdk() || !m2.e.b().f()) {
                if (!m2.e.b().e()) {
                    return;
                }
            }
            ChannelUtil.initLinkChannel(applicationA, strOptString);
            L.d(TAG, "onBleHandShakeResponse: init channel = " + strOptString + ", uuid = " + strOptString2);
            new HttpPsnApiBase(h0.F().E().g()).requestToken(HttpConstants.LOGIN, true);
        } catch (Exception e7) {
            L.e(TAG, "onBleHandShakeResponse: error " + e7.getMessage());
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetAuthFail(String str) {
        L.d(TAG, "onBuildNetAuthFail: ");
        net.easyconn.carman.ble_net.a.n().g();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetAuthPending(String str) {
        L.d(TAG, "onBuildNetAuthPending: ");
        net.easyconn.carman.ble_net.a.n().h();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetNeedPhoneBuild(String str) {
        L.d(TAG, "onBuildNetNeedPhoneBuild: ");
        net.easyconn.carman.ble_net.a.n().i(str);
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetSucceed(String str) {
        L.d(TAG, "onBuildNetSucceed: ");
        net.easyconn.carman.ble_net.a.n().j();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetUsePhoneAp() {
        L.d(TAG, "onBuildNetUsePhoneAp: ");
        net.easyconn.carman.ble_net.a.n().k();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onDeviceConnected() {
        L.d(TAG, "onDeviceConnected: ");
        canSend.set(true);
        GoogleMapNaviPresentation.googleMapNaviInfo = null;
        int iW = h0.F().w();
        if (iW > 0) {
            k1.b.c0().X(iW);
        }
        MapboxDataHelper.getInstance().setCanStartSendBleHudInfo(false);
        GoogleMapNaviPresentation.getInstance().setCanStartSendBleHudInfo(false);
        net.easyconn.carman.common.base.f.b().d(null);
        h0.F().I0(false);
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onDeviceDisconnected() throws Throwable {
        L.d(TAG, "onDeviceDisconnected: ");
        Activity activityP = net.easyconn.carman.b.n().p();
        L.d(TAG, "notifyStopNavigation topActivity = " + activityP);
        if ((activityP instanceof HomeActivity) && (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().k0() || h0.F().M0())) {
            ((HomeActivity) activityP).c1();
        }
        h0.F().I0(false);
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            MapboxDataHelper.getInstance().setCanStartSendBleHudInfo(false);
        }
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            GoogleMapNaviPresentation.googleMapNaviInfo = null;
            GoogleMapNaviPresentation.getInstance().setCanStartSendBleHudInfo(false);
            BleMapPresentation.getInstance().hide();
        }
        net.easyconn.carman.common.base.f.b().d(null);
        net.easyconn.carman.h.c().y(null);
        EventBus.getDefault().post(new g2.a(1908));
        try {
            ImageReader imageReader = this.mPresentationImageReader;
            if (imageReader != null) {
                imageReader.close();
                this.mPresentationImageReader = null;
            }
        } catch (Throwable th) {
            L.e(TAG, th);
        }
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mBackgroundHandler = null;
        }
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mHandlerThread = null;
        }
        HandlerThread handlerThread2 = this.mBleHandlerThread;
        if (handlerThread2 != null) {
            handlerThread2.quit();
            this.mBleHandlerThread = null;
        }
        Handler handler2 = this.mBleHand;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.mBleHand = null;
        }
        VirtualDisplay virtualDisplay = this.mPresentationVirtualDisplay;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.mPresentationVirtualDisplay = null;
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveAppMessageConfig(boolean z6, boolean z7, boolean z8, boolean z9) {
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveCallConfig(boolean z6) {
        L.d(TAG, "onReceiveCallConfig: ");
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveConsumeOilHistory(String str) {
        m1.a.C().x(str);
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveCreateVirtualView(String str) {
        L.d(TAG, "onReceiveCreateVirtualView: s = " + str);
        h0.F().I0(true);
        net.easyconn.carman.h.c().y(new s3.a() { // from class: net.easyconn.carman.bridge.c
            @Override // s3.a
            public final void a() {
                this.f54018a.lambda$onReceiveCreateVirtualView$1();
            }
        });
        if (this.mBleHandlerThread == null) {
            HandlerThread handlerThread = new HandlerThread("BleDataCacheHandler", 10);
            this.mBleHandlerThread = handlerThread;
            handlerThread.start();
        }
        if (this.mBleHand == null) {
            this.mBleHand = new Handler(this.mBleHandlerThread.getLooper());
        }
        com.google.android.libraries.navigation.internal.zi.q.a(new Gson().fromJson(str, net.easyconn.carman.common.base.e.class));
        net.easyconn.carman.common.base.f.b().d(null);
        if (((DisplayManager) net.easyconn.carman.common.base.x.a().getSystemService("display")) == null) {
            L.e(TAG, "displayManager is null");
            return;
        }
        this.mPresentationImageReader.getClass();
        this.mPresentationImageReader.getWidth();
        this.mPresentationImageReader.getHeight();
        throw null;
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveDestroyVirtualView() throws Throwable {
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            MapboxDataHelper.getInstance().setCanStartSendBleHudInfo(false);
        }
        Activity activityP = net.easyconn.carman.b.n().p();
        L.d(TAG, "notifyStopNavigation topActivity = " + activityP);
        if ((activityP instanceof HomeActivity) && (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().k0() || h0.F().M0())) {
            ((HomeActivity) activityP).c1();
        }
        h0.F().I0(false);
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            GoogleMapNaviPresentation.googleMapNaviInfo = null;
            GoogleMapNaviPresentation.getInstance().setCanStartSendBleHudInfo(false);
            BleMapPresentation.getInstance().hide();
        }
        net.easyconn.carman.common.base.f.b().d(null);
        net.easyconn.carman.h.c().y(null);
        EventBus.getDefault().post(new g2.a(1908));
        canSend.set(true);
        try {
            ImageReader imageReader = this.mPresentationImageReader;
            if (imageReader != null) {
                imageReader.close();
                this.mPresentationImageReader = null;
            }
        } catch (Throwable th) {
            L.e(TAG, th);
        }
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mBackgroundHandler = null;
        }
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mHandlerThread = null;
        }
        HandlerThread handlerThread2 = this.mBleHandlerThread;
        if (handlerThread2 != null) {
            handlerThread2.quit();
            this.mBleHandlerThread = null;
        }
        Handler handler2 = this.mBleHand;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.mBleHand = null;
        }
        VirtualDisplay virtualDisplay = this.mPresentationVirtualDisplay;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.mPresentationVirtualDisplay = null;
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveEcBtpNotifyCarNetInfo(final String str) {
        L.d(TAG, "onReceiveEcBtpNotifyCarNetInfo: carNetInfo = " + str);
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.bridge.d
            @Override // java.lang.Runnable
            public final void run() {
                BleProtocolBridgeImpl.lambda$onReceiveEcBtpNotifyCarNetInfo$0(str);
            }
        });
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveLocation() {
        L.d(TAG, "onReceiveLocation: ");
        m1.a.C().y();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveNaviHud(boolean z6, int i7, int i8) {
        L.d(TAG, "onReceiveNaviHud: " + z6 + ", maxNaviIcon: " + i7);
        MapboxDataHelper.getInstance().setCanStartSendBleHudInfo(z6);
        GoogleMapNaviPresentation.getInstance().setCanStartSendBleHudInfo(z6);
        MapboxDataHelper.getInstance().setMaxNaviIconBle(i7);
        GoogleMapNaviPresentation.getInstance().setMaxNaviIconBle(i7);
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryAltitude() {
        L.d(TAG, "onReceiveQueryAltitude: ");
        m1.a.C().w();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryGps() {
        L.d(TAG, "onReceiveQueryGps: ");
        sendGps();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryTime() {
        L.d(TAG, "onReceiveQueryTime: ");
        net.easyconn.carman.h.c().u();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryWeather() {
        L.d(TAG, "onReceiveQueryWeather: ");
        m1.a.C().B();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryWeatherNew() {
        L.d(TAG, "onRaceiveQueryWeatherNew: ");
        sendWeatherLive();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveSyncTime() {
        L.d(TAG, "onReceiveSyncTime: ");
        m1.a.C().z();
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveVan(HashMap<Byte, Integer> map) {
        m1.a.C().A(map);
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveVanReportSupportMode() {
        L.d(TAG, "onReceiveVanReportSupportMode: ");
        m1.a.C().F();
    }

    public void sendWeatherLive() {
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void verifyResult(boolean z6, String str) {
        L.d(TAG, "verifyResult:  success  = " + z6);
        if (NetUtils.isOpenNetWork(net.easyconn.carman.common.base.x.a())) {
            if (!z6) {
                k1.b.c0().b0(true);
            }
            m1.a.C().O(z6, str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetUsePhoneAp(int i7) {
        WifiHotspotUtils.setPhoneApFrequency(i7);
        net.easyconn.carman.ble_net.a.n().k();
    }
}
