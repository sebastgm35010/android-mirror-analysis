package com.mapbox.navigation.ui.tripprogress.internal.ui;

import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\t\u0010\nR&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/internal/ui/MapboxTripProgressComponentContract;", "Lcom/mapbox/navigation/ui/tripprogress/internal/ui/TripProgressComponentContract;", "Lkotlinx/coroutines/flow/e;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "previewRoutes", "Lkotlinx/coroutines/flow/e;", "getPreviewRoutes", "()Lkotlinx/coroutines/flow/e;", "<init>", "(Lkotlinx/coroutines/flow/e;)V", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxTripProgressComponentContract implements TripProgressComponentContract {

    @NotNull
    private final e previewRoutes;

    /* JADX WARN: Multi-variable type inference failed */
    public MapboxTripProgressComponentContract() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponentContract
    @NotNull
    public e getPreviewRoutes() {
        return this.previewRoutes;
    }

    public MapboxTripProgressComponentContract(@NotNull e previewRoutes) {
        Intrinsics.j(previewRoutes, "previewRoutes");
        this.previewRoutes = previewRoutes;
    }

    public /* synthetic */ MapboxTripProgressComponentContract(e eVar, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? g.v(f.k()) : eVar);
    }
}
