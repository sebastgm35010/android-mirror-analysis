package com.mapbox.navigation.navigator.internal;

import com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshResponse;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1", f = "MapboxNativeNavigatorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1 extends SuspendLambda implements Function2<n0, Continuation<? super String>, Object> {
    final /* synthetic */ DirectionsRefreshResponse $refreshResponse;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1(DirectionsRefreshResponse directionsRefreshResponse, Continuation<? super MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1> continuation) {
        super(2, continuation);
        this.$refreshResponse = directionsRefreshResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1(this.$refreshResponse, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        return this.$refreshResponse.toJson();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super String> continuation) {
        return ((MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
