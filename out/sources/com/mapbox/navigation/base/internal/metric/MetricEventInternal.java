package com.mapbox.navigation.base.internal.metric;

import com.mapbox.bindgen.Value;
import com.mapbox.navigation.base.metrics.MetricEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mapbox/navigation/base/internal/metric/MetricEventInternal;", "Lcom/mapbox/navigation/base/metrics/MetricEvent;", "toValue", "Lcom/mapbox/bindgen/Value;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MetricEventInternal extends MetricEvent {
    @NotNull
    Value toValue();
}
