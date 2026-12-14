package com.mapbox.navigator;

import android.content.Context;
import android.hardware.GeomagneticField;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.OrientationEventListener;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0002\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001HB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0012J\b\u00102\u001a\u00020\u000bH\u0002J\b\u00103\u001a\u00020/H\u0002J\u001a\u00104\u001a\u00020/2\b\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u00106\u001a\u00020\u000bH\u0016J\u0010\u00107\u001a\u00020/2\u0006\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\fH\u0016J\u0010\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000eH\u0016J\u0010\u0010=\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u001bH\u0016J\b\u0010>\u001a\u00020/H\u0002J\b\u0010?\u001a\u00020/H\u0002J\u0010\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020\u000bH\u0016J\u001f\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0002\u0010GR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/mapbox/navigator/IMUServiceImpl;", "Lcom/mapbox/navigator/IMUService;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "accelerometerSensor", "Landroid/hardware/Sensor;", "kotlin.jvm.PlatformType", "altimeterCallbacks", "", "", "Lcom/mapbox/navigator/AltimeterUpdateCallback;", "compassCallbacks", "Lcom/mapbox/navigator/CompassUpdateCallback;", "getContext", "()Landroid/content/Context;", "geomagneticXyz", "", "gravity", "gravitySensor", "gyroscopeSensor", "handler", "Landroid/os/Handler;", "handlerThread", "Landroid/os/HandlerThread;", "imuCallbacks", "Lcom/mapbox/navigator/IMUUpdateCallback;", "lastTimestampNanoseconds", "", "lastTimestampNotifiedNanoseconds", "magneticDeclination", "Ljava/util/concurrent/atomic/AtomicInteger;", "magneticSensor", "nextCallbackId", "orientationEventListener", "Landroid/view/OrientationEventListener;", "orientations", "pressureSensor", "rotationMatrix", "rotationSensor", "rotations", "screenOrientation", "sensorManager", "Landroid/hardware/SensorManager;", "userAccelerationWithGravity", "handlePressure", "", "timestamp", "pressureValues", "makeNextCallbackId", "notifyCallbacks", "onAccuracyChanged", bc.ac, LiveTrackingClientSettings.ACCURACY, "onSensorChanged", NotificationCompat.CATEGORY_EVENT, "Landroid/hardware/SensorEvent;", "registerAltimeterUpdateCallback", "callback", "registerCompassUpdateCallback", "registerIMUUpdateCallback", TtmlNode.START, "stop", "unregisterCallback", "id", "update", "coordinate", "Lcom/mapbox/geojson/Point;", "altitude", "", "(Lcom/mapbox/geojson/Point;Ljava/lang/Float;)V", "Companion", "mapbox-navigation-native_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class IMUServiceImpl implements IMUService, SensorEventListener {
    private static final long CALLBACK_UPDATE_DELAY_MILLIS = 10;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int SENSOR_DELAY_MICROS = 20000;

    @NotNull
    public static final String TAG = "MBNNIMUService";
    private final Sensor accelerometerSensor;

    @NotNull
    private final Map<Integer, AltimeterUpdateCallback> altimeterCallbacks;

    @NotNull
    private final Map<Integer, CompassUpdateCallback> compassCallbacks;

    @NotNull
    private final Context context;

    @NotNull
    private final float[] geomagneticXyz;

    @NotNull
    private final float[] gravity;
    private final Sensor gravitySensor;
    private final Sensor gyroscopeSensor;

    @Nullable
    private Handler handler;

    @Nullable
    private HandlerThread handlerThread;

    @NotNull
    private final Map<Integer, IMUUpdateCallback> imuCallbacks;
    private long lastTimestampNanoseconds;
    private long lastTimestampNotifiedNanoseconds;

    @NotNull
    private final AtomicInteger magneticDeclination;
    private final Sensor magneticSensor;

    @NotNull
    private final AtomicInteger nextCallbackId;

    @Nullable
    private OrientationEventListener orientationEventListener;

    @NotNull
    private final float[] orientations;
    private final Sensor pressureSensor;

    @NotNull
    private final float[] rotationMatrix;
    private final Sensor rotationSensor;

    @NotNull
    private final float[] rotations;
    private int screenOrientation;

    @NotNull
    private final SensorManager sensorManager;

    @NotNull
    private final float[] userAccelerationWithGravity;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigator/IMUServiceImpl$Companion;", "", "()V", "CALLBACK_UPDATE_DELAY_MILLIS", "", "SENSOR_DELAY_MICROS", "", "TAG", "", "createPlatformIMUService", "Lcom/mapbox/navigator/IMUService;", "mapbox-navigation-native_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final IMUService createPlatformIMUService() {
            return new IMUServiceImpl(MapboxNavigationNative.INSTANCE.getAppContext$mapbox_navigation_native_release());
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigator.IMUServiceImpl$start$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/mapbox/navigator/IMUServiceImpl$start$1", "Landroid/view/OrientationEventListener;", "onOrientationChanged", "", ModelSourceWrapper.ORIENTATION, "", "mapbox-navigation-native_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass1 extends OrientationEventListener {
        AnonymousClass1(Context context) {
            super(context, 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onOrientationChanged$lambda-0, reason: not valid java name */
        public static final void m2305onOrientationChanged$lambda0(IMUServiceImpl this$0, int i7) {
            Intrinsics.j(this$0, "this$0");
            this$0.screenOrientation = i7;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(final int orientation) {
            Handler handler = IMUServiceImpl.this.handler;
            Intrinsics.g(handler);
            final IMUServiceImpl iMUServiceImpl = IMUServiceImpl.this;
            handler.post(new Runnable() { // from class: com.mapbox.navigator.e
                @Override // java.lang.Runnable
                public final void run() {
                    IMUServiceImpl.AnonymousClass1.m2305onOrientationChanged$lambda0(iMUServiceImpl, orientation);
                }
            });
        }
    }

    public IMUServiceImpl(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
        Object systemService = context.getSystemService(bc.ac);
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.hardware.SensorManager");
        }
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        this.accelerometerSensor = sensorManager.getDefaultSensor(1);
        this.magneticSensor = sensorManager.getDefaultSensor(2);
        this.rotationSensor = sensorManager.getDefaultSensor(11);
        this.gyroscopeSensor = sensorManager.getDefaultSensor(4);
        this.gravitySensor = sensorManager.getDefaultSensor(9);
        this.pressureSensor = sensorManager.getDefaultSensor(6);
        float[] fArr = new float[3];
        for (int i7 = 0; i7 < 3; i7++) {
            fArr[i7] = -1.0f;
        }
        this.gravity = fArr;
        float[] fArr2 = new float[3];
        for (int i8 = 0; i8 < 3; i8++) {
            fArr2[i8] = -1.0f;
        }
        this.geomagneticXyz = fArr2;
        float[] fArr3 = new float[3];
        for (int i9 = 0; i9 < 3; i9++) {
            fArr3[i9] = -1.0f;
        }
        this.rotations = fArr3;
        float[] fArr4 = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr4[i10] = -1.0f;
        }
        this.orientations = fArr4;
        this.screenOrientation = 1;
        float[] fArr5 = new float[3];
        for (int i11 = 0; i11 < 3; i11++) {
            fArr5[i11] = -1.0f;
        }
        this.userAccelerationWithGravity = fArr5;
        float[] fArr6 = new float[9];
        for (int i12 = 0; i12 < 9; i12++) {
            fArr6[i12] = -1.0f;
        }
        this.rotationMatrix = fArr6;
        this.compassCallbacks = new LinkedHashMap();
        this.imuCallbacks = new LinkedHashMap();
        this.altimeterCallbacks = new LinkedHashMap();
        this.nextCallbackId = new AtomicInteger(0);
        this.magneticDeclination = new AtomicInteger(Float.floatToIntBits(0.0f));
    }

    @JvmStatic
    @NotNull
    public static final IMUService createPlatformIMUService() {
        return INSTANCE.createPlatformIMUService();
    }

    private final int makeNextCallbackId() {
        return this.nextCallbackId.addAndGet(1);
    }

    private final void notifyCallbacks() {
        double dNormalizeAngle = IMUServiceKt.normalizeAngle(Math.toDegrees(this.orientations[0]));
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f49103a;
        double dNormalizeAngle2 = IMUServiceKt.normalizeAngle(((double) Float.intBitsToFloat(this.magneticDeclination.get())) + dNormalizeAngle);
        float[] fArr = this.userAccelerationWithGravity;
        ArrayList arrayList = new ArrayList(fArr.length);
        int length = fArr.length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            arrayList.add(Float.valueOf((fArr[i7] - this.gravity[i8]) / 9.80665f));
            i7++;
            i8++;
        }
        float[] fArrQ0 = CollectionsKt___CollectionsKt.Q0(arrayList);
        float[] fArr2 = this.orientations;
        float f7 = (float) dNormalizeAngle;
        MotionData motionData = new MotionData(new AttitudeData(fArr2[1], fArr2[0], fArr2[2]), IMUServiceKt.toPoint3d(this.rotations), IMUServiceKt.toPoint3d(this.gravity), IMUServiceKt.toPoint3d(fArrQ0), IMUServiceKt.toPoint3d(this.geomagneticXyz), f7, this.lastTimestampNanoseconds);
        CompassData compassData = new CompassData(Float.valueOf((float) dNormalizeAngle2), Float.valueOf(f7), null, IMUServiceKt.toPoint3d(this.geomagneticXyz), this.lastTimestampNanoseconds);
        synchronized (this) {
            try {
                if (this.lastTimestampNanoseconds > this.lastTimestampNotifiedNanoseconds) {
                    Iterator<Map.Entry<Integer, IMUUpdateCallback>> it = this.imuCallbacks.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().run(motionData);
                    }
                    Iterator<Map.Entry<Integer, CompassUpdateCallback>> it2 = this.compassCallbacks.entrySet().iterator();
                    while (it2.hasNext()) {
                        it2.next().getValue().run(compassData);
                    }
                    this.lastTimestampNotifiedNanoseconds = this.lastTimestampNanoseconds;
                }
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.mapbox.navigator.c
            @Override // java.lang.Runnable
            public final void run() {
                IMUServiceImpl.m2303notifyCallbacks$lambda7(this.f45524b);
            }
        }, 10L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyCallbacks$lambda-7, reason: not valid java name */
    public static final void m2303notifyCallbacks$lambda7(IMUServiceImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.notifyCallbacks();
    }

    private final void start() {
        if (this.handlerThread != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("com.mapbox.navnative.imu");
        this.handlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.handlerThread;
        Intrinsics.g(handlerThread2);
        Handler handler = new Handler(handlerThread2.getLooper());
        this.handler = handler;
        SensorManager sensorManager = this.sensorManager;
        Sensor sensor = this.accelerometerSensor;
        Intrinsics.g(handler);
        sensorManager.registerListener(this, sensor, 20000, handler);
        SensorManager sensorManager2 = this.sensorManager;
        Sensor sensor2 = this.magneticSensor;
        Handler handler2 = this.handler;
        Intrinsics.g(handler2);
        sensorManager2.registerListener(this, sensor2, 20000, handler2);
        SensorManager sensorManager3 = this.sensorManager;
        Sensor sensor3 = this.rotationSensor;
        Handler handler3 = this.handler;
        Intrinsics.g(handler3);
        sensorManager3.registerListener(this, sensor3, 20000, handler3);
        SensorManager sensorManager4 = this.sensorManager;
        Sensor sensor4 = this.gravitySensor;
        Handler handler4 = this.handler;
        Intrinsics.g(handler4);
        sensorManager4.registerListener(this, sensor4, 20000, handler4);
        SensorManager sensorManager5 = this.sensorManager;
        Sensor sensor5 = this.gyroscopeSensor;
        Handler handler5 = this.handler;
        Intrinsics.g(handler5);
        sensorManager5.registerListener(this, sensor5, 20000, handler5);
        Sensor sensor6 = this.pressureSensor;
        if (sensor6 != null) {
            SensorManager sensorManager6 = this.sensorManager;
            Handler handler6 = this.handler;
            Intrinsics.g(handler6);
            sensorManager6.registerListener(this, sensor6, 20000, handler6);
        } else {
            Log.i(TAG, "This device has no pressure sensor");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.context);
        this.orientationEventListener = anonymousClass1;
        anonymousClass1.enable();
        Handler handler7 = this.handler;
        if (handler7 == null) {
            return;
        }
        handler7.postDelayed(new Runnable() { // from class: com.mapbox.navigator.d
            @Override // java.lang.Runnable
            public final void run() {
                IMUServiceImpl.m2304start$lambda2(this.f45525b);
            }
        }, 10L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: start$lambda-2, reason: not valid java name */
    public static final void m2304start$lambda2(IMUServiceImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.notifyCallbacks();
    }

    private final void stop() {
        OrientationEventListener orientationEventListener = this.orientationEventListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.orientationEventListener = null;
        this.sensorManager.unregisterListener(this);
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.handler = null;
        this.compassCallbacks.clear();
        this.imuCallbacks.clear();
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.handlerThread = null;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final synchronized void handlePressure(long timestamp, @NotNull float[] pressureValues) {
        Intrinsics.j(pressureValues, "pressureValues");
        AltimeterData altimeterData = new AltimeterData((float) (((double) pressureValues[0]) * 0.1d), timestamp);
        Iterator<Map.Entry<Integer, AltimeterUpdateCallback>> it = this.altimeterCallbacks.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().run(altimeterData);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(@NotNull SensorEvent event) {
        Intrinsics.j(event, "event");
        if (event.accuracy == 0) {
            return;
        }
        if (event.sensor.getType() == 6) {
            long j7 = event.timestamp;
            float[] fArr = event.values;
            Intrinsics.i(fArr, "event.values");
            handlePressure(j7, fArr);
            return;
        }
        synchronized (this) {
            try {
                this.lastTimestampNanoseconds = event.timestamp;
                int type = event.sensor.getType();
                if (type == 1) {
                    float[] fArr2 = this.userAccelerationWithGravity;
                    float[] fArr3 = event.values;
                    Intrinsics.i(fArr3, "event.values");
                    IMUServiceKt.copyFrom$default(fArr2, fArr3, 0, 0, 0, 14, null);
                } else if (type == 2) {
                    float[] fArr4 = this.geomagneticXyz;
                    float[] fArr5 = event.values;
                    Intrinsics.i(fArr5, "event.values");
                    IMUServiceKt.copyFrom$default(fArr4, fArr5, 0, 0, 0, 14, null);
                } else if (type == 4) {
                    float[] fArr6 = this.rotations;
                    float[] fArr7 = event.values;
                    Intrinsics.i(fArr7, "event.values");
                    IMUServiceKt.copyFrom$default(fArr6, fArr7, 0, 0, 0, 14, null);
                } else if (type == 9) {
                    float[] fArr8 = this.gravity;
                    float[] fArr9 = event.values;
                    Intrinsics.i(fArr9, "event.values");
                    IMUServiceKt.copyFrom$default(fArr8, fArr9, 0, 0, 0, 14, null);
                } else if (type != 11) {
                    Unit unit = Unit.f48771a;
                } else {
                    SensorManager.getRotationMatrixFromVector(this.rotationMatrix, event.values);
                    SensorManager.getOrientation(this.rotationMatrix, this.orientations);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mapbox.navigator.IMUService
    public synchronized int registerAltimeterUpdateCallback(@NotNull AltimeterUpdateCallback callback) {
        int iMakeNextCallbackId;
        Intrinsics.j(callback, "callback");
        iMakeNextCallbackId = makeNextCallbackId();
        this.altimeterCallbacks.put(Integer.valueOf(iMakeNextCallbackId), callback);
        start();
        return iMakeNextCallbackId;
    }

    @Override // com.mapbox.navigator.IMUService
    public synchronized int registerCompassUpdateCallback(@NotNull CompassUpdateCallback callback) {
        int iMakeNextCallbackId;
        Intrinsics.j(callback, "callback");
        iMakeNextCallbackId = makeNextCallbackId();
        this.compassCallbacks.put(Integer.valueOf(iMakeNextCallbackId), callback);
        start();
        return iMakeNextCallbackId;
    }

    @Override // com.mapbox.navigator.IMUService
    public synchronized int registerIMUUpdateCallback(@NotNull IMUUpdateCallback callback) {
        int iMakeNextCallbackId;
        Intrinsics.j(callback, "callback");
        iMakeNextCallbackId = makeNextCallbackId();
        this.imuCallbacks.put(Integer.valueOf(iMakeNextCallbackId), callback);
        start();
        return iMakeNextCallbackId;
    }

    @Override // com.mapbox.navigator.IMUService
    public synchronized void unregisterCallback(int id) {
        this.compassCallbacks.remove(Integer.valueOf(id));
        this.imuCallbacks.remove(Integer.valueOf(id));
        this.altimeterCallbacks.remove(Integer.valueOf(id));
        if (this.compassCallbacks.isEmpty() && this.imuCallbacks.isEmpty() && this.altimeterCallbacks.isEmpty()) {
            stop();
        }
    }

    @Override // com.mapbox.navigator.IMUService
    public void update(@NotNull Point coordinate, @Nullable Float altitude) {
        Intrinsics.j(coordinate, "coordinate");
        this.magneticDeclination.set(Float.floatToIntBits(new GeomagneticField((float) coordinate.coordinates().get(1).doubleValue(), (float) coordinate.coordinates().get(0).doubleValue(), altitude == null ? 0.0f : altitude.floatValue(), System.currentTimeMillis()).getDeclination()));
    }
}
