package net.easyconn.carman.utils;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ScreenBrightnessUtils {
    public static final String TAG = "ScreenBrightnessUtils";

    @Nullable
    private static Boolean mIsScreenOff;

    @NonNull
    private static final List<OnScreenStateUpdateListener> mListeners = Collections.synchronizedList(new ArrayList());

    @Nullable
    private static ScreenBroadcastReceiver mScreenBroadcastReceiver;

    @Nullable
    private static KeyguardManager sKeyguardManager;

    @Nullable
    private static PowerManager sPowerManager;

    @Nullable
    private static PowerManager.WakeLock sWakeLock;

    public interface OnScreenStateUpdateListener {
        void whenScreenOff();

        void whenScreenUserPresent();
    }

    private static class ScreenBroadcastReceiver extends BroadcastReceiver {
        private ScreenBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, @NonNull Intent intent) {
            String action = intent.getAction();
            L.d(ScreenBrightnessUtils.TAG, "action:" + action);
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                ScreenBrightnessUtils.whenScreenOff("Broadcast");
            } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                ScreenBrightnessUtils.whenScreenUserPresent("Broadcast");
            }
        }
    }

    public static void activateScreenLight() {
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock != null) {
            wakeLock.acquire();
            L.d(TAG, "activateScreenLight()");
        }
    }

    public static void addScreenListener(@NonNull OnScreenStateUpdateListener onScreenStateUpdateListener) {
        List<OnScreenStateUpdateListener> list = mListeners;
        if (list.contains(onScreenStateUpdateListener)) {
            return;
        }
        list.add(onScreenStateUpdateListener);
    }

    public static void dispatchScreenEvent() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.e1
            @Override // java.lang.Runnable
            public final void run() {
                ScreenBrightnessUtils.lambda$dispatchScreenEvent$0();
            }
        });
    }

    public static void initWakeLockAndKeyguardLock(@NonNull Context context) {
        L.d(TAG, "init()");
        if (sWakeLock == null) {
            sKeyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            sPowerManager = powerManager;
            if (powerManager != null) {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(805306394, context.getPackageName() + ":Carman");
                sWakeLock = wakeLockNewWakeLock;
                if (wakeLockNewWakeLock != null) {
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
            registerScreenBroadcastReceiver(net.easyconn.carman.common.base.x.a());
        }
    }

    public static boolean isScreenIsLocked() {
        KeyguardManager keyguardManager = sKeyguardManager;
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    public static boolean isScreenOff() {
        try {
            PowerManager powerManager = sPowerManager;
            return powerManager == null || !powerManager.isInteractive();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isScreenOffOrLocked() {
        return isScreenOff() || isScreenIsLocked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dispatchScreenEvent$0() {
        if (isScreenOffOrLocked()) {
            whenScreenOff("dispatchScreenEvent()");
        } else {
            whenScreenUserPresent("dispatchScreenEvent()");
        }
    }

    public static void lightScreenAndRelease() {
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock == null || wakeLock.isHeld()) {
            return;
        }
        sWakeLock.acquire();
        sWakeLock.release();
        L.d(TAG, "lightScreenAndRelease()");
    }

    public static void onDestroy() {
        L.d(TAG, "onDestroy()");
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock != null) {
            wakeLock.release();
            sWakeLock = null;
        }
        unregisterScreenBroadcastReceiver(net.easyconn.carman.common.base.x.a());
    }

    public static void refreshScreenAlwaysLight(boolean z6) {
        boolean z7 = net.easyconn.carman.common.base.o0.I() || net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n();
        if (z6 || z7) {
            activateScreenLight();
        } else {
            releaseScreenLight();
        }
    }

    private static void registerScreenBroadcastReceiver(Context context) {
        if (mScreenBroadcastReceiver == null) {
            mScreenBroadcastReceiver = new ScreenBroadcastReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.registerReceiver(mScreenBroadcastReceiver, intentFilter);
        }
    }

    public static void releaseScreenLight() {
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        sWakeLock.release();
        L.d(TAG, "releaseScreenLight()");
    }

    public static void removeScreenListener(@NonNull OnScreenStateUpdateListener onScreenStateUpdateListener) {
        mListeners.remove(onScreenStateUpdateListener);
    }

    private static void unregisterScreenBroadcastReceiver(Context context) {
        ScreenBroadcastReceiver screenBroadcastReceiver = mScreenBroadcastReceiver;
        if (screenBroadcastReceiver != null) {
            context.unregisterReceiver(screenBroadcastReceiver);
            mScreenBroadcastReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void whenScreenOff(String str) {
        boolean zIsScreenOffOrLocked = isScreenOffOrLocked();
        L.d(TAG, "from " + str + " screen off  screenOffOrLocked:" + zIsScreenOffOrLocked + " mIsScreenOff:" + mIsScreenOff);
        if (zIsScreenOffOrLocked) {
            Boolean bool = mIsScreenOff;
            if (bool == null || !bool.booleanValue()) {
                mIsScreenOff = Boolean.TRUE;
                List<OnScreenStateUpdateListener> list = mListeners;
                synchronized (list) {
                    try {
                        for (OnScreenStateUpdateListener onScreenStateUpdateListener : list) {
                            if (onScreenStateUpdateListener != null) {
                                onScreenStateUpdateListener.whenScreenOff();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void whenScreenUserPresent(String str) {
        boolean zIsScreenOffOrLocked = isScreenOffOrLocked();
        L.d(TAG, "from " + str + " user present screenOffOrLocked:" + zIsScreenOffOrLocked + " mIsScreenOff:" + mIsScreenOff);
        if (zIsScreenOffOrLocked) {
            return;
        }
        Boolean bool = mIsScreenOff;
        if (bool == null || bool.booleanValue()) {
            mIsScreenOff = Boolean.FALSE;
            List<OnScreenStateUpdateListener> list = mListeners;
            synchronized (list) {
                try {
                    for (OnScreenStateUpdateListener onScreenStateUpdateListener : list) {
                        if (onScreenStateUpdateListener != null) {
                            onScreenStateUpdateListener.whenScreenUserPresent();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
