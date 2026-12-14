package com.carbit.map.sdk.utils;

import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.skin.loader.SkinManager;
import com.luckycatlabs.sunrisesunset.SunriseSunsetCalculator;
import com.luckycatlabs.sunrisesunset.dto.Location;
import com.mapbox.geojson.Point;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.s1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/utils/SunriseSunsetUtil;", "", "()V", "TAG", "", "mSunriseCalendar", "Ljava/util/Calendar;", "mSunsetCalendar", "mTimer", "Ljava/util/Timer;", "mTimerTask", "Ljava/util/TimerTask;", "isNightTime", "", "startTimer", "", "delay", "", "stopTimer", "updateSunTime", EasyDriveProp.LOC, "Lcom/luckycatlabs/sunrisesunset/dto/Location;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SunriseSunsetUtil {

    @NotNull
    public static final SunriseSunsetUtil INSTANCE = new SunriseSunsetUtil();

    @NotNull
    private static String TAG = "SunriseSunsetUtil";

    @Nullable
    private static Calendar mSunriseCalendar;

    @Nullable
    private static Calendar mSunsetCalendar;

    @Nullable
    private static Timer mTimer;

    @Nullable
    private static TimerTask mTimerTask;

    private SunriseSunsetUtil() {
    }

    public static /* synthetic */ void startTimer$default(SunriseSunsetUtil sunriseSunsetUtil, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 5000;
        }
        sunriseSunsetUtil.startTimer(j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSunTime(Location location) {
        SunriseSunsetCalculator sunriseSunsetCalculator = new SunriseSunsetCalculator(location, TimeZone.getDefault());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar officialSunriseCalendarForDate = sunriseSunsetCalculator.getOfficialSunriseCalendarForDate(calendar);
        mSunriseCalendar = officialSunriseCalendarForDate;
        if (officialSunriseCalendarForDate != null) {
            L.d(TAG, "日出时间:" + officialSunriseCalendarForDate.get(1) + '-' + officialSunriseCalendarForDate.get(2) + '-' + officialSunriseCalendarForDate.get(5) + ' ' + officialSunriseCalendarForDate.get(11) + ':' + officialSunriseCalendarForDate.get(12) + ':' + officialSunriseCalendarForDate.get(13));
        }
        Calendar officialSunsetCalendarForDate = sunriseSunsetCalculator.getOfficialSunsetCalendarForDate(calendar);
        mSunsetCalendar = officialSunsetCalendarForDate;
        if (officialSunsetCalendarForDate == null) {
            return;
        }
        L.d(TAG, "日落时间:" + officialSunsetCalendarForDate.get(1) + '-' + officialSunsetCalendarForDate.get(2) + '-' + officialSunsetCalendarForDate.get(5) + ' ' + officialSunsetCalendarForDate.get(11) + ':' + officialSunsetCalendarForDate.get(12) + ':' + officialSunsetCalendarForDate.get(13));
    }

    public final boolean isNightTime() {
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        calendar.setTime(new Date());
        L.d(TAG, "当前时间:" + calendar.get(1) + '-' + calendar.get(2) + '-' + calendar.get(5) + ' ' + calendar.get(11) + ':' + calendar.get(12) + ':' + calendar.get(13));
        Calendar calendar2 = mSunriseCalendar;
        if (calendar2 == null || mSunsetCalendar == null) {
            int i7 = calendar.get(2);
            int i8 = calendar.get(11);
            if (4 > i7 || i7 > 8) {
                if (i8 >= 18 || i8 < 7) {
                    return true;
                }
            } else if (i8 >= 19 || i8 < 6) {
                return true;
            }
        } else {
            Intrinsics.g(calendar2);
            Calendar calendar3 = mSunsetCalendar;
            Intrinsics.g(calendar3);
            if (calendar2.before(calendar3)) {
                Calendar calendar4 = mSunriseCalendar;
                Intrinsics.g(calendar4);
                if (calendar.before(calendar4)) {
                    return true;
                }
                Calendar calendar5 = mSunsetCalendar;
                Intrinsics.g(calendar5);
                if (calendar.after(calendar5)) {
                    return true;
                }
            } else {
                Calendar calendar6 = mSunsetCalendar;
                Intrinsics.g(calendar6);
                if (calendar.after(calendar6) && calendar.before(mSunriseCalendar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void startTimer(long delay) {
        stopTimer();
        if (mTimer == null) {
            mTimer = new Timer();
        }
        if (mTimerTask == null) {
            mTimerTask = new TimerTask() { // from class: com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$$inlined$timerTask$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (XPopupUtil.INSTANCE.isConfirmDismiss()) {
                        Point location = MapSettingUtil.INSTANCE.getLocation();
                        if (location != null) {
                            SunriseSunsetUtil.INSTANCE.updateSunTime(new Location(location.latitude(), location.longitude()));
                        }
                        if (SunriseSunsetUtil.INSTANCE.isNightTime()) {
                            CarbitMapSDKKt.skinChangedListeners(true, new Function0<Unit>() { // from class: com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$1$2

                                /* JADX INFO: renamed from: com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$1$2$1, reason: invalid class name */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                                @DebugMetadata(c = "com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$1$2$1", f = "SunriseSunsetUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                                    int label;

                                    AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @NotNull
                                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                        return new AnonymousClass1(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                        kotlin.coroutines.intrinsics.a.c();
                                        if (this.label != 0) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.b(obj);
                                        SkinManager.getInstance().loadSkin("skinDark.skin", null);
                                        return Unit.f48771a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    @Nullable
                                    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                                        return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1762invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1762invoke() {
                                    if (SkinManager.getInstance().isExternalSkin()) {
                                        return;
                                    }
                                    l.d(s1.f53158b, d1.c(), null, new AnonymousClass1(null), 2, null);
                                }
                            });
                        } else {
                            CarbitMapSDKKt.skinChangedListeners(false, new Function0<Unit>() { // from class: com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$1$3

                                /* JADX INFO: renamed from: com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$1$3$1, reason: invalid class name */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                                @DebugMetadata(c = "com.carbit.map.sdk.utils.SunriseSunsetUtil$startTimer$1$3$1", f = "SunriseSunsetUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                                    int label;

                                    AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @NotNull
                                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                        return new AnonymousClass1(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                        kotlin.coroutines.intrinsics.a.c();
                                        if (this.label != 0) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.b(obj);
                                        SkinManager.getInstance().restoreDefaultTheme();
                                        return Unit.f48771a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    @Nullable
                                    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                                        return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1763invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1763invoke() {
                                    if (SkinManager.getInstance().isExternalSkin()) {
                                        l.d(s1.f53158b, d1.c(), null, new AnonymousClass1(null), 2, null);
                                    }
                                }
                            });
                        }
                    }
                }
            };
        }
        Timer timer = mTimer;
        Intrinsics.g(timer);
        timer.schedule(mTimerTask, delay, 60000L);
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
