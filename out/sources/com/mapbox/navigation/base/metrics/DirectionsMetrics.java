package com.mapbox.navigation.base.metrics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/base/metrics/DirectionsMetrics;", "", "()V", "ROUTE_RETRIEVAL", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DirectionsMetrics {

    @NotNull
    public static final DirectionsMetrics INSTANCE = new DirectionsMetrics();

    @NotNull
    public static final String ROUTE_RETRIEVAL = "route_retrieval_event";

    private DirectionsMetrics() {
    }
}
