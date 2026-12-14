package com.mapbox.navigation.metrics;

import com.mapbox.navigation.base.metrics.MetricEvent;
import com.mapbox.navigation.base.metrics.MetricsObserver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.metrics.MapboxMetricsReporter$addEvent$1$2", f = "MapboxMetricsReporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxMetricsReporter$addEvent$1$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MetricEvent $metricEvent;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxMetricsReporter$addEvent$1$2(MetricEvent metricEvent, Continuation<? super MapboxMetricsReporter$addEvent$1$2> continuation) {
        super(2, continuation);
        this.$metricEvent = metricEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxMetricsReporter$addEvent$1$2(this.$metricEvent, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        MetricsObserver metricsObserver = MapboxMetricsReporter.metricsObserver;
        if (metricsObserver != null) {
            metricsObserver.onMetricUpdated(this.$metricEvent.getMetricName(), this.$metricEvent.toJson(MapboxMetricsReporter.gson));
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxMetricsReporter$addEvent$1$2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
