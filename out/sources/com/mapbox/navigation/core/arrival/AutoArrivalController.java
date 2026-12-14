package com.mapbox.navigation.core.arrival;

import android.os.SystemClock;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/arrival/AutoArrivalController;", "Lcom/mapbox/navigation/core/arrival/ArrivalController;", "()V", "currentRouteLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "routeLegCompletedTime", "", "Ljava/lang/Long;", "navigateNextRouteLeg", "", "routeLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AutoArrivalController implements ArrivalController {

    @Nullable
    private RouteLeg currentRouteLeg;

    @Nullable
    private Long routeLegCompletedTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long AUTO_ARRIVAL_NANOS = TimeUnit.SECONDS.toNanos(5);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/arrival/AutoArrivalController$Companion;", "", "()V", "AUTO_ARRIVAL_NANOS", "", "getAUTO_ARRIVAL_NANOS", "()J", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getAUTO_ARRIVAL_NANOS() {
            return AutoArrivalController.AUTO_ARRIVAL_NANOS;
        }

        private Companion() {
        }
    }

    @Override // com.mapbox.navigation.core.arrival.ArrivalController
    public boolean navigateNextRouteLeg(@NotNull RouteLegProgress routeLegProgress) {
        Intrinsics.j(routeLegProgress, "routeLegProgress");
        if (!Intrinsics.e(this.currentRouteLeg, routeLegProgress.getRouteLeg())) {
            this.currentRouteLeg = routeLegProgress.getRouteLeg();
            this.routeLegCompletedTime = Long.valueOf(SystemClock.elapsedRealtimeNanos());
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        Long l6 = this.routeLegCompletedTime;
        boolean z6 = jElapsedRealtimeNanos - (l6 == null ? 0L : l6.longValue()) >= AUTO_ARRIVAL_NANOS;
        if (z6) {
            this.currentRouteLeg = null;
            this.routeLegCompletedTime = null;
        }
        return z6;
    }
}
