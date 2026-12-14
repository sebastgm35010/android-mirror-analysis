package com.mapbox.navigation.core.routealternatives;

import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.internal.accounts.MapboxNavigationAccounts;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/OnlineRouteAlternativesSwitch;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onDetached", "", "connectTimeoutMilliseconds", "I", "readTimeoutMilliseconds", "minimumRetryInterval", "avoidManeuverSeconds", "Lkotlinx/coroutines/n0;", "mapboxNavigationScope", "Lkotlinx/coroutines/n0;", "<init>", "(IIII)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class OnlineRouteAlternativesSwitch implements MapboxNavigationObserver {
    private final int avoidManeuverSeconds;
    private final int connectTimeoutMilliseconds;
    private n0 mapboxNavigationScope;
    private final int minimumRetryInterval;
    private final int readTimeoutMilliseconds;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $accessToken;
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ OnlineRouteAlternativesSwitch this$0;

        /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult;", "options", "Lcom/mapbox/api/directions/v5/models/RouteOptions;"}, k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$2", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<RouteOptions, Continuation<? super DirectionsRequestResult>, Object> {
            final /* synthetic */ String $accessToken;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OnlineRouteAlternativesSwitch this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(String str, OnlineRouteAlternativesSwitch onlineRouteAlternativesSwitch, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$accessToken = str;
                this.this$0 = onlineRouteAlternativesSwitch;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$accessToken, this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull RouteOptions routeOptions, @Nullable Continuation<? super DirectionsRequestResult> continuation) {
                return ((AnonymousClass2) create(routeOptions, continuation)).invokeSuspend(Unit.f48771a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    RouteOptions routeOptions = (RouteOptions) this.L$0;
                    String str = this.$accessToken;
                    MapboxNavigationAccounts mapboxNavigationAccounts = MapboxNavigationAccounts.INSTANCE;
                    int i8 = this.this$0.connectTimeoutMilliseconds;
                    int i9 = this.this$0.readTimeoutMilliseconds;
                    this.label = 1;
                    obj = OnlineRouteAlternativesSwitchKt.requestRoutes(routeOptions, str, mapboxNavigationAccounts, i8, i9, this);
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

        /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;"}, k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$3", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<List<? extends NavigationRoute>, Continuation<? super Unit>, Object> {
            final /* synthetic */ MapboxNavigation $mapboxNavigation;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MapboxNavigation mapboxNavigation, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$mapboxNavigation = mapboxNavigation;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$mapboxNavigation, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.c();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                MapboxNavigation.setNavigationRoutes$default(this.$mapboxNavigation, (List) this.L$0, 0, null, 6, null);
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull List<NavigationRoute> list, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(list, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxNavigation mapboxNavigation, OnlineRouteAlternativesSwitch onlineRouteAlternativesSwitch, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = onlineRouteAlternativesSwitch;
            this.$accessToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$mapboxNavigation, this.this$0, this.$accessToken, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final e eVarFlowRoutesUpdated = MapboxNavigationExtensions.flowRoutesUpdated(this.$mapboxNavigation);
                e eVarRequestOnlineRoutes = OnlineRouteAlternativesSwitchKt.requestOnlineRoutes(new e() { // from class: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                    public static final class AnonymousClass2 implements f {
                        final /* synthetic */ f $this_unsafeFlow$inlined;

                        /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                        @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitch$onAttached$1$invokeSuspend$$inlined$map$1$2", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(f fVar) {
                            this.$this_unsafeFlow$inlined = fVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.f
                        @Nullable
                        public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i7 = anonymousClass1.label;
                                if ((i7 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i7 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object objC = kotlin.coroutines.intrinsics.a.c();
                            int i8 = anonymousClass1.label;
                            if (i8 == 0) {
                                ResultKt.b(obj2);
                                f fVar = this.$this_unsafeFlow$inlined;
                                List<NavigationRoute> navigationRoutes = ((RoutesUpdatedResult) obj).getNavigationRoutes();
                                anonymousClass1.label = 1;
                                if (fVar.emit(navigationRoutes, anonymousClass1) == objC) {
                                    return objC;
                                }
                            } else {
                                if (i8 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.f48771a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.e
                    @Nullable
                    public Object collect(@NotNull f fVar, @NotNull Continuation continuation) {
                        Object objCollect = eVarFlowRoutesUpdated.collect(new AnonymousClass2(fVar), continuation);
                        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                    }
                }, MapboxNavigationExtensions.flowLocationMatcherResult(this.$mapboxNavigation), MapboxNavigationExtensions.flowRouteProgress(this.$mapboxNavigation), MapboxNavigationExtensions.flowSetNavigationRoutesStarted(this.$mapboxNavigation), new AnonymousClass2(this.$accessToken, this.this$0, null), this.this$0.minimumRetryInterval, d1.a(), this.this$0.avoidManeuverSeconds);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$mapboxNavigation, null);
                this.label = 1;
                if (g.i(eVarRequestOnlineRoutes, anonymousClass3, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public OnlineRouteAlternativesSwitch() {
        this(0, 0, 0, 0, 15, null);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        n0 n0Var;
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.mapboxNavigationScope = o0.a(d1.c().p().plus(x2.b(null, 1, null)));
        String accessToken = mapboxNavigation.getNavigationOptions().getAccessToken();
        if (accessToken == null) {
            return;
        }
        n0 n0Var2 = this.mapboxNavigationScope;
        if (n0Var2 == null) {
            Intrinsics.B("mapboxNavigationScope");
            n0Var = null;
        } else {
            n0Var = n0Var2;
        }
        l.d(n0Var, null, null, new AnonymousClass1(mapboxNavigation, this, accessToken, null), 3, null);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        n0 n0Var = this.mapboxNavigationScope;
        if (n0Var == null) {
            Intrinsics.B("mapboxNavigationScope");
            n0Var = null;
        }
        o0.d(n0Var, null, 1, null);
    }

    public OnlineRouteAlternativesSwitch(int i7, int i8, int i9, int i10) {
        this.connectTimeoutMilliseconds = i7;
        this.readTimeoutMilliseconds = i8;
        this.minimumRetryInterval = i9;
        this.avoidManeuverSeconds = i10;
    }

    public /* synthetic */ OnlineRouteAlternativesSwitch(int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10000 : i7, (i11 & 2) != 0 ? 30000 : i8, (i11 & 4) != 0 ? 60000 : i9, (i11 & 8) != 0 ? 8 : i10);
    }
}
