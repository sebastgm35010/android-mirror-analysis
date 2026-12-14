package com.mapbox.navigation.base.metrics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/metrics/MetricsObserver;", "", "onMetricUpdated", "", "metricName", "", "jsonStringData", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MetricsObserver {
    void onMetricUpdated(@MetricEvent.Metric @NotNull String metricName, @NotNull String jsonStringData);
}
