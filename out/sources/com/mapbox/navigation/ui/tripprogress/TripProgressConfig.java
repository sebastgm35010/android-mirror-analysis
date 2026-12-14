package com.mapbox.navigation.ui.tripprogress;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateFormatter;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressConfig;", "", "Lkotlinx/coroutines/flow/e;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "tripOverviewRoutes", "Lkotlinx/coroutines/flow/e;", "getTripOverviewRoutes", "()Lkotlinx/coroutines/flow/e;", "setTripOverviewRoutes", "(Lkotlinx/coroutines/flow/e;)V", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "tripProgressFormatter", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "getTripProgressFormatter", "()Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "setTripProgressFormatter", "(Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;)V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1})
@ExperimentalPreviewMapboxNavigationAPI
public final class TripProgressConfig {

    @NotNull
    private e tripOverviewRoutes;

    @NotNull
    private TripProgressUpdateFormatter tripProgressFormatter;

    public TripProgressConfig(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.tripOverviewRoutes = g.v(f.k());
        this.tripProgressFormatter = new TripProgressUpdateFormatter.Builder(context).build();
    }

    @NotNull
    public final e getTripOverviewRoutes() {
        return this.tripOverviewRoutes;
    }

    @NotNull
    public final TripProgressUpdateFormatter getTripProgressFormatter() {
        return this.tripProgressFormatter;
    }

    public final void setTripOverviewRoutes(@NotNull e eVar) {
        Intrinsics.j(eVar, "<set-?>");
        this.tripOverviewRoutes = eVar;
    }

    public final void setTripProgressFormatter(@NotNull TripProgressUpdateFormatter tripProgressUpdateFormatter) {
        Intrinsics.j(tripProgressUpdateFormatter, "<set-?>");
        this.tripProgressFormatter = tripProgressUpdateFormatter;
    }
}
