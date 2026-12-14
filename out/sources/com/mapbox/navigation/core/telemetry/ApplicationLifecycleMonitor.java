package com.mapbox.navigation.core.telemetry;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\tH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u001a\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001eH\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/ApplicationLifecycleMonitor;", "Landroid/app/Application$ActivityLifecycleCallbacks;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "currentOrientation", "Ljava/util/concurrent/atomic/AtomicInteger;", "pauses", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "portraitStartTime", "Ljava/util/concurrent/atomic/AtomicLong;", "portraitTimeInMillis", "Ljava/util/concurrent/atomic/AtomicReference;", "", "kotlin.jvm.PlatformType", "resumes", "startSessionTime", "calculateForegroundTime", "currentTime", "initCurrentOrientation", "", "obtainForegroundPercentage", "", "obtainPortraitPercentage", "onActivityCreated", EasyDriveProp.ACTIVITY, "Landroid/app/Activity;", "bundle", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ApplicationLifecycleMonitor implements Application.ActivityLifecycleCallbacks {
    private static final int ONE_HUNDRED_PERCENT = 100;

    @NotNull
    private final AtomicInteger currentOrientation;

    @NotNull
    private final ArrayList<Long> pauses;

    @NotNull
    private final AtomicLong portraitStartTime;

    @NotNull
    private final AtomicReference<Double> portraitTimeInMillis;

    @NotNull
    private final ArrayList<Long> resumes;
    private final long startSessionTime;

    public ApplicationLifecycleMonitor(@NotNull Application application) {
        Intrinsics.j(application, "application");
        this.startSessionTime = System.currentTimeMillis();
        this.resumes = new ArrayList<>();
        this.pauses = new ArrayList<>();
        this.currentOrientation = new AtomicInteger(0);
        this.portraitStartTime = new AtomicLong(0L);
        this.portraitTimeInMillis = new AtomicReference<>(Double.valueOf(0.0d));
        application.registerActivityLifecycleCallbacks(this);
        initCurrentOrientation(application);
    }

    private final double calculateForegroundTime(long currentTime) {
        ArrayList arrayList = new ArrayList(this.resumes);
        if (arrayList.size() < this.pauses.size()) {
            arrayList.add(Long.valueOf(currentTime));
        }
        int size = arrayList.size() - 1;
        long jLongValue = 0;
        if (size >= 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 < this.pauses.size()) {
                    long jLongValue2 = ((Number) arrayList.get(i7)).longValue();
                    Long l6 = this.pauses.get(i7);
                    Intrinsics.i(l6, "pauses[i]");
                    jLongValue += jLongValue2 - l6.longValue();
                }
                if (i8 > size) {
                    break;
                }
                i7 = i8;
            }
        }
        return (currentTime - jLongValue) - this.startSessionTime;
    }

    private final void initCurrentOrientation(Application application) {
        this.currentOrientation.set(application.getResources().getConfiguration().orientation);
        if (this.currentOrientation.get() == 1) {
            this.portraitStartTime.set(System.currentTimeMillis());
        }
    }

    public final int obtainForegroundPercentage() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (int) (((double) 100) * (calculateForegroundTime(jCurrentTimeMillis) / (jCurrentTimeMillis - this.startSessionTime)));
    }

    public final int obtainPortraitPercentage() {
        if (this.currentOrientation.get() == 1 && Intrinsics.b(this.portraitTimeInMillis.get(), 0.0d)) {
            return 100;
        }
        return (int) (((double) 100) * (this.portraitTimeInMillis.get().doubleValue() / (System.currentTimeMillis() - this.startSessionTime)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.j(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.j(activity, "activity");
        if (activity.isFinishing()) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.j(activity, "activity");
        this.pauses.add(Long.valueOf(System.currentTimeMillis()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.j(activity, "activity");
        this.resumes.add(Long.valueOf(System.currentTimeMillis()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.j(activity, "activity");
        Intrinsics.j(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.j(activity, "activity");
        int i7 = activity.getResources().getConfiguration().orientation;
        if (this.currentOrientation.compareAndSet(i7, i7)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i8 = this.currentOrientation.get();
        if (i8 == 1) {
            this.portraitStartTime.set(jCurrentTimeMillis);
        } else {
            if (i8 != 2) {
                return;
            }
            this.portraitTimeInMillis.set(Double.valueOf(this.portraitTimeInMillis.get().doubleValue() + (jCurrentTimeMillis - this.portraitStartTime.get())));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.j(activity, "activity");
    }
}
