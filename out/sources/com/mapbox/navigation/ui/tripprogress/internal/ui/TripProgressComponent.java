package com.mapbox.navigation.ui.tripprogress.internal.ui;

import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.tripprogress.api.MapboxTripProgressApi;
import com.mapbox.navigation.ui.tripprogress.model.TripOverviewError;
import com.mapbox.navigation.ui.tripprogress.model.TripOverviewValue;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateFormatter;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateValue;
import com.mapbox.navigation.ui.tripprogress.view.MapboxTripProgressView;
import com.mapbox.navigation.ui.utils.internal.Provider;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.l;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/internal/ui/TripProgressComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "tripProgressView", "Lcom/mapbox/navigation/ui/tripprogress/view/MapboxTripProgressView;", "contactProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/tripprogress/internal/ui/TripProgressComponentContract;", "tripProgressFormatter", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "tripProgressApi", "Lcom/mapbox/navigation/ui/tripprogress/api/MapboxTripProgressApi;", "(Lcom/mapbox/navigation/ui/tripprogress/view/MapboxTripProgressView;Lcom/mapbox/navigation/ui/utils/internal/Provider;Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;Lcom/mapbox/navigation/ui/tripprogress/api/MapboxTripProgressApi;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TripProgressComponent extends UIComponent {

    @NotNull
    private final Provider<TripProgressComponentContract> contactProvider;

    @NotNull
    private final MapboxTripProgressApi tripProgressApi;

    @NotNull
    private final MapboxTripProgressView tripProgressView;

    public /* synthetic */ TripProgressComponent(MapboxTripProgressView mapboxTripProgressView, Provider provider, TripProgressUpdateFormatter tripProgressUpdateFormatter, MapboxTripProgressApi mapboxTripProgressApi, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxTripProgressView, provider, tripProgressUpdateFormatter, (i7 & 8) != 0 ? new MapboxTripProgressApi(tripProgressUpdateFormatter) : mapboxTripProgressApi);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        final e previewRoutes = this.contactProvider.get().getPreviewRoutes();
        final e eVar = new e() { // from class: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$filter$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements f {
                final /* synthetic */ f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$filter$1$2", f = "TripProgressComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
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
                    Object objC = a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        f fVar = this.$this_unsafeFlow$inlined;
                        if (!((List) obj).isEmpty()) {
                            anonymousClass1.label = 1;
                            if (fVar.emit(obj, anonymousClass1) == objC) {
                                return objC;
                            }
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
                Object objCollect = previewRoutes.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == a.c() ? objCollect : Unit.f48771a;
            }
        };
        e eVar2 = new e() { // from class: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements f {
                final /* synthetic */ f $this_unsafeFlow$inlined;
                final /* synthetic */ TripProgressComponent this$0;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$1$2", f = "TripProgressComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(f fVar, TripProgressComponent tripProgressComponent) {
                    this.$this_unsafeFlow$inlined = fVar;
                    this.this$0 = tripProgressComponent;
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
                    Object objC = a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        f fVar = this.$this_unsafeFlow$inlined;
                        Expected<TripOverviewError, TripOverviewValue> tripDetails = this.this$0.tripProgressApi.getTripDetails((NavigationRoute) CollectionsKt___CollectionsKt.g0((List) obj));
                        anonymousClass1.label = 1;
                        if (fVar.emit(tripDetails, anonymousClass1) == objC) {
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
                Object objCollect = eVar.collect(new AnonymousClass2(fVar, this), continuation);
                return objCollect == a.c() ? objCollect : Unit.f48771a;
            }
        };
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f48964b;
        l.d(getCoroutineScope(), emptyCoroutineContext, null, new TripProgressComponent$onAttached$$inlined$observe$default$1(eVar2, null, this), 2, null);
        final e eVarFlowRouteProgress = MapboxNavigationExtensions.flowRouteProgress(mapboxNavigation);
        l.d(getCoroutineScope(), emptyCoroutineContext, null, new TripProgressComponent$onAttached$$inlined$observe$default$2(new e() { // from class: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$2

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$2$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements f {
                final /* synthetic */ f $this_unsafeFlow$inlined;
                final /* synthetic */ TripProgressComponent this$0;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent$onAttached$$inlined$map$2$2", f = "TripProgressComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(f fVar, TripProgressComponent tripProgressComponent) {
                    this.$this_unsafeFlow$inlined = fVar;
                    this.this$0 = tripProgressComponent;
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
                    Object objC = a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        f fVar = this.$this_unsafeFlow$inlined;
                        TripProgressUpdateValue tripProgress = this.this$0.tripProgressApi.getTripProgress((RouteProgress) obj);
                        anonymousClass1.label = 1;
                        if (fVar.emit(tripProgress, anonymousClass1) == objC) {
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
                Object objCollect = eVarFlowRouteProgress.collect(new AnonymousClass2(fVar, this), continuation);
                return objCollect == a.c() ? objCollect : Unit.f48771a;
            }
        }, null, this), 2, null);
    }

    public TripProgressComponent(@NotNull MapboxTripProgressView tripProgressView, @NotNull Provider<TripProgressComponentContract> contactProvider, @NotNull TripProgressUpdateFormatter tripProgressFormatter, @NotNull MapboxTripProgressApi tripProgressApi) {
        Intrinsics.j(tripProgressView, "tripProgressView");
        Intrinsics.j(contactProvider, "contactProvider");
        Intrinsics.j(tripProgressFormatter, "tripProgressFormatter");
        Intrinsics.j(tripProgressApi, "tripProgressApi");
        this.tripProgressView = tripProgressView;
        this.contactProvider = contactProvider;
        this.tripProgressApi = tripProgressApi;
    }
}
