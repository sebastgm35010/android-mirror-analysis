package com.mapbox.navigation.utils.internal;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u0006\u0007J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/utils/internal/Time;", "", "millis", "", "nanoTime", "seconds", "SystemClockImpl", "SystemImpl", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Time {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/utils/internal/Time$SystemClockImpl;", "Lcom/mapbox/navigation/utils/internal/Time;", "()V", "millis", "", "nanoTime", "seconds", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SystemClockImpl implements Time {

        @NotNull
        public static final SystemClockImpl INSTANCE = new SystemClockImpl();

        private SystemClockImpl() {
        }

        @Override // com.mapbox.navigation.utils.internal.Time
        public long millis() {
            return SystemClock.elapsedRealtime();
        }

        @Override // com.mapbox.navigation.utils.internal.Time
        public long nanoTime() {
            return SystemClock.elapsedRealtimeNanos();
        }

        @Override // com.mapbox.navigation.utils.internal.Time
        public long seconds() {
            return TimeUnit.MILLISECONDS.toSeconds(millis());
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/utils/internal/Time$SystemImpl;", "Lcom/mapbox/navigation/utils/internal/Time;", "()V", "millis", "", "nanoTime", "seconds", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SystemImpl implements Time {

        @NotNull
        public static final SystemImpl INSTANCE = new SystemImpl();

        private SystemImpl() {
        }

        @Override // com.mapbox.navigation.utils.internal.Time
        public long millis() {
            return System.currentTimeMillis();
        }

        @Override // com.mapbox.navigation.utils.internal.Time
        public long nanoTime() {
            return System.nanoTime();
        }

        @Override // com.mapbox.navigation.utils.internal.Time
        public long seconds() {
            return TimeUnit.MILLISECONDS.toSeconds(millis());
        }
    }

    long millis();

    long nanoTime();

    long seconds();
}
