package com.carbit.map.sdk.utils;

import com.carbit.map.sdk.CarbitMapSDK;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/carbit/map/sdk/utils/GpsWeakUtil;", "", "()V", "TAG", "", "gpsWeakToast", "", "getGpsWeakToast", "()Z", "setGpsWeakToast", "(Z)V", "mTimer", "Ljava/util/Timer;", "mTimerTask", "Ljava/util/TimerTask;", "startTimer", "", "delay", "", "stopTimer", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GpsWeakUtil {

    @NotNull
    public static final GpsWeakUtil INSTANCE = new GpsWeakUtil();

    @NotNull
    private static String TAG = "GpsWeakUtil";
    private static boolean gpsWeakToast;

    @Nullable
    private static Timer mTimer;

    @Nullable
    private static TimerTask mTimerTask;

    private GpsWeakUtil() {
    }

    public static /* synthetic */ void startTimer$default(GpsWeakUtil gpsWeakUtil, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 5000;
        }
        gpsWeakUtil.startTimer(j7);
    }

    public final boolean getGpsWeakToast() {
        return gpsWeakToast;
    }

    public final void setGpsWeakToast(boolean z6) {
        gpsWeakToast = z6;
    }

    public final void startTimer(long delay) {
        stopTimer();
        if (mTimer == null) {
            mTimer = new Timer();
        }
        if (mTimerTask == null) {
            mTimerTask = new TimerTask() { // from class: com.carbit.map.sdk.utils.GpsWeakUtil$startTimer$$inlined$timerTask$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                    if (carbitMapSDK.getFakeNavigation()) {
                        return;
                    }
                    GpsWeakUtil gpsWeakUtil = GpsWeakUtil.INSTANCE;
                    if (gpsWeakUtil.getGpsWeakToast() || new Date().getTime() - carbitMapSDK.getLastLocationTime() <= 5000) {
                        return;
                    }
                    l.d(o0.a(d1.c()), null, null, new GpsWeakUtil$startTimer$1$1(null), 3, null);
                    gpsWeakUtil.setGpsWeakToast(true);
                }
            };
        }
        Timer timer = mTimer;
        Intrinsics.g(timer);
        timer.schedule(mTimerTask, delay, 5000L);
    }

    public final void stopTimer() {
        Timer timer = mTimer;
        if (timer != null) {
            Intrinsics.g(timer);
            timer.cancel();
            mTimer = null;
        }
        TimerTask timerTask = mTimerTask;
        if (timerTask != null) {
            Intrinsics.g(timerTask);
            timerTask.cancel();
            mTimerTask = null;
        }
    }
}
