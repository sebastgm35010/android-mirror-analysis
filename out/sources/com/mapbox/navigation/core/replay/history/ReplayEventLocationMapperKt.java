package com.mapbox.navigation.core.replay.history;

import android.location.Location;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a*\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\bH\u0000\u001a\f\u0010\n\u001a\u00020\b*\u00020\u0001H\u0002\u001a\f\u0010\u000b\u001a\u00020\b*\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"MILLIS_PER_SECOND", "", "NANOS_PER_SECOND", "mapToLocation", "Landroid/location/Location;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventLocation;", "eventTimeOffset", "currentTimeMilliseconds", "", "elapsedTimeNano", "secToMillis", "secToNanos", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ReplayEventLocationMapperKt {
    private static final double MILLIS_PER_SECOND = 1000.0d;
    private static final double NANOS_PER_SECOND = 1.0E9d;

    @NotNull
    public static final Location mapToLocation(@NotNull ReplayEventLocation replayEventLocation, double d7, @VisibleForTesting long j7, @VisibleForTesting long j8) {
        Intrinsics.j(replayEventLocation, "<this>");
        Location location = new Location(replayEventLocation.getProvider());
        location.setLongitude(replayEventLocation.getLon());
        location.setLatitude(replayEventLocation.getLat());
        location.setTime(j7 + secToMillis(d7));
        location.setElapsedRealtimeNanos(j8 + secToNanos(d7));
        Double accuracyHorizontal = replayEventLocation.getAccuracyHorizontal();
        if (accuracyHorizontal != null) {
            location.setAccuracy((float) accuracyHorizontal.doubleValue());
        }
        Double bearing = replayEventLocation.getBearing();
        if (bearing != null) {
            location.setBearing((float) bearing.doubleValue());
        }
        Double altitude = replayEventLocation.getAltitude();
        if (altitude != null) {
            location.setAltitude(altitude.doubleValue());
        }
        Double speed = replayEventLocation.getSpeed();
        if (speed != null) {
            location.setSpeed((float) speed.doubleValue());
        }
        return location;
    }

    public static /* synthetic */ Location mapToLocation$default(ReplayEventLocation replayEventLocation, double d7, long j7, long j8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            Double time = replayEventLocation.getTime();
            d7 = time == null ? 0.0d : time.doubleValue();
        }
        double d8 = d7;
        if ((i7 & 2) != 0) {
            j7 = new Date().getTime();
        }
        long j9 = j7;
        if ((i7 & 4) != 0) {
            j8 = SystemClock.elapsedRealtimeNanos();
        }
        return mapToLocation(replayEventLocation, d8, j9, j8);
    }

    private static final long secToMillis(double d7) {
        return (long) (d7 * 1000.0d);
    }

    private static final long secToNanos(double d7) {
        return (long) (d7 * NANOS_PER_SECOND);
    }
}
