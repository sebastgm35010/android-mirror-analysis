package com.mapbox.navigation.core.routealternatives;

import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt;
import com.mapbox.navigation.base.internal.utils.ParseArguments;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.RouteInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "parseArgs", "Lcom/mapbox/navigation/base/internal/utils/ParseArguments;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1", f = "RouteAlternativesController.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
final class RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1 extends SuspendLambda implements Function2<ParseArguments, Continuation<? super Expected<Throwable, List<? extends NavigationRoute>>>, Object> {
    final /* synthetic */ List<RouteInterface> $allAlternatives;
    final /* synthetic */ long $responseTimeElapsedSeconds;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/bindgen/Expected;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1$1", f = "RouteAlternativesController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Expected<Throwable, List<? extends NavigationRoute>>>, Object> {
        final /* synthetic */ List<RouteInterface> $allAlternatives;
        final /* synthetic */ ParseArguments $parseArgs;
        final /* synthetic */ long $responseTimeElapsedSeconds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends RouteInterface> list, long j7, ParseArguments parseArguments, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$allAlternatives = list;
            this.$responseTimeElapsedSeconds = j7;
            this.$parseArgs = parseArguments;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$allAlternatives, this.$responseTimeElapsedSeconds, this.$parseArgs, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return DirectionsResponseUtilsKt.parseRouteInterfaces(this.$allAlternatives, this.$responseTimeElapsedSeconds, this.$parseArgs);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Expected<Throwable, List<NavigationRoute>>> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1(List<? extends RouteInterface> list, long j7, Continuation<? super RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1> continuation) {
        super(2, continuation);
        this.$allAlternatives = list;
        this.$responseTimeElapsedSeconds = j7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1 routeAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1 = new RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1(this.$allAlternatives, this.$responseTimeElapsedSeconds, continuation);
        routeAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1.L$0 = obj;
        return routeAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ParseArguments parseArguments, @Nullable Continuation<? super Expected<Throwable, List<NavigationRoute>>> continuation) {
        return ((RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1) create(parseArguments, continuation)).invokeSuspend(Unit.f48771a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            ParseArguments parseArguments = (ParseArguments) this.L$0;
            j0 defaultDispatcher = ThreadController.INSTANCE.getDefaultDispatcher();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$allAlternatives, this.$responseTimeElapsedSeconds, parseArguments, null);
            this.label = 1;
            obj = j.g(defaultDispatcher, anonymousClass1, this);
            if (obj == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        return obj;
    }
}
