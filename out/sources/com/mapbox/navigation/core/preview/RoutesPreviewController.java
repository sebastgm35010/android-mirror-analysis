package com.mapbox.navigation.core.preview;

import androidx.annotation.UiThread;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesControllerKt;
import com.mapbox.navigator.RouteAlternative;
import com.mapbox.navigator.RoutesData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.sync.b;
import kotlinx.coroutines.sync.d;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b8\u00109J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010!\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R(\u00101\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0016058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006:"}, d2 = {"Lcom/mapbox/navigation/core/preview/RoutesPreviewController;", "", "Lcom/mapbox/navigation/core/preview/RoutesPreview;", "preview", "", "setNewRoutesPreview", "(Lcom/mapbox/navigation/core/preview/RoutesPreview;)V", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routesToPreview", "", "primaryRouteIndex", "previewRoutesInternal", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "movePrimaryRouteToTheBeginning", "(ILjava/util/List;)Ljava/util/List;", MapExtensionsKt.ROUTES_SOURCE, "Lcom/mapbox/navigator/RoutesData;", "routesData", "originalRoutes", "createRoutesPreview", "(Ljava/util/List;Lcom/mapbox/navigator/RoutesData;Ljava/util/List;)Lcom/mapbox/navigation/core/preview/RoutesPreview;", "Lcom/mapbox/navigation/core/preview/RoutesPreviewObserver;", "observer", "registerRoutesPreviewObserver", "(Lcom/mapbox/navigation/core/preview/RoutesPreviewObserver;)V", "unregisterRoutesPreviewObserver", "unregisterAllRoutesPreviewObservers", "()V", "getRoutesPreview", "()Lcom/mapbox/navigation/core/preview/RoutesPreview;", "Lkotlin/Function0;", "onCompleted", "previewNavigationRoutes", "(Ljava/util/List;ILkotlin/jvm/functions/Function0;)V", PlaceTypes.ROUTE, "changeRoutesPreviewPrimaryRoute", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "Lcom/mapbox/navigation/core/preview/RoutesDataParser;", "routesDataParser", "Lcom/mapbox/navigation/core/preview/RoutesDataParser;", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/n0;", "Lkotlinx/coroutines/sync/b;", "mutex", "Lkotlinx/coroutines/sync/b;", "Lcom/mapbox/navigation/core/preview/RoutesPreviewUpdate;", EasyDriveProp.VALUE, "lastUpdate", "Lcom/mapbox/navigation/core/preview/RoutesPreviewUpdate;", "setLastUpdate", "(Lcom/mapbox/navigation/core/preview/RoutesPreviewUpdate;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "observers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "(Lcom/mapbox/navigation/core/preview/RoutesDataParser;Lkotlinx/coroutines/n0;)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@UiThread
public final class RoutesPreviewController {

    @Nullable
    private RoutesPreviewUpdate lastUpdate;

    @NotNull
    private final b mutex;

    @NotNull
    private final CopyOnWriteArrayList<RoutesPreviewObserver> observers;

    @NotNull
    private final RoutesDataParser routesDataParser;

    @NotNull
    private final n0 scope;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.preview.RoutesPreviewController$changeRoutesPreviewPrimaryRoute$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.preview.RoutesPreviewController$changeRoutesPreviewPrimaryRoute$3", f = "RoutesPreviewController.kt", i = {0, 1}, l = {157, 79}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<NavigationRoute> $originalRoutes;
        final /* synthetic */ List<NavigationRoute> $routes;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(List<NavigationRoute> list, List<NavigationRoute> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$routes = list;
            this.$originalRoutes = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RoutesPreviewController.this.new AnonymousClass3(this.$routes, this.$originalRoutes, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            b bVar;
            List<NavigationRoute> list;
            RoutesPreviewController routesPreviewController;
            List<NavigationRoute> list2;
            b bVar2;
            Throwable th;
            List<NavigationRoute> list3;
            List<NavigationRoute> list4;
            RoutesPreviewController routesPreviewController2;
            Object objC = a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    bVar = RoutesPreviewController.this.mutex;
                    RoutesPreviewController routesPreviewController3 = RoutesPreviewController.this;
                    List<NavigationRoute> list5 = this.$routes;
                    List<NavigationRoute> list6 = this.$originalRoutes;
                    this.L$0 = bVar;
                    this.L$1 = routesPreviewController3;
                    this.L$2 = list5;
                    this.L$3 = list6;
                    this.label = 1;
                    if (bVar.b(null, this) == objC) {
                        return objC;
                    }
                    list = list5;
                    routesPreviewController = routesPreviewController3;
                    list2 = list6;
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list3 = (List) this.L$3;
                        list4 = (List) this.L$2;
                        routesPreviewController2 = (RoutesPreviewController) this.L$1;
                        bVar2 = (b) this.L$0;
                        try {
                            ResultKt.b(obj);
                            routesPreviewController2.setNewRoutesPreview(routesPreviewController2.createRoutesPreview(list4, (RoutesData) obj, list3));
                            Unit unit = Unit.f48771a;
                            bVar2.c(null);
                            return Unit.f48771a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar2.c(null);
                            throw th;
                        }
                    }
                    list2 = (List) this.L$3;
                    list = (List) this.L$2;
                    routesPreviewController = (RoutesPreviewController) this.L$1;
                    b bVar3 = (b) this.L$0;
                    ResultKt.b(obj);
                    bVar = bVar3;
                }
                RoutesDataParser routesDataParser = routesPreviewController.routesDataParser;
                this.L$0 = bVar;
                this.L$1 = routesPreviewController;
                this.L$2 = list;
                this.L$3 = list2;
                this.label = 2;
                Object obj2 = routesDataParser.parse(list, this);
                if (obj2 == objC) {
                    return objC;
                }
                list3 = list2;
                list4 = list;
                bVar2 = bVar;
                obj = obj2;
                routesPreviewController2 = routesPreviewController;
                routesPreviewController2.setNewRoutesPreview(routesPreviewController2.createRoutesPreview(list4, (RoutesData) obj, list3));
                Unit unit2 = Unit.f48771a;
                bVar2.c(null);
                return Unit.f48771a;
            } catch (Throwable th3) {
                bVar2 = bVar;
                th = th3;
                bVar2.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.preview.RoutesPreviewController$previewNavigationRoutes$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.preview.RoutesPreviewController$previewNavigationRoutes$2", f = "RoutesPreviewController.kt", i = {0, 1}, l = {157, 59}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onCompleted;
        final /* synthetic */ int $primaryRouteIndex;
        final /* synthetic */ List<NavigationRoute> $routesToPreview;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0<Unit> function0, List<NavigationRoute> list, int i7, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onCompleted = function0;
            this.$routesToPreview = list;
            this.$primaryRouteIndex = i7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RoutesPreviewController.this.new AnonymousClass2(this.$onCompleted, this.$routesToPreview, this.$primaryRouteIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            b bVar;
            RoutesPreviewController routesPreviewController;
            List<NavigationRoute> list;
            int i7;
            b bVar2;
            Throwable th;
            Object objC = a.c();
            int i8 = this.label;
            try {
                if (i8 == 0) {
                    ResultKt.b(obj);
                    bVar = RoutesPreviewController.this.mutex;
                    routesPreviewController = RoutesPreviewController.this;
                    List<NavigationRoute> list2 = this.$routesToPreview;
                    int i9 = this.$primaryRouteIndex;
                    this.L$0 = bVar;
                    this.L$1 = routesPreviewController;
                    this.L$2 = list2;
                    this.I$0 = i9;
                    this.label = 1;
                    if (bVar.b(null, this) == objC) {
                        return objC;
                    }
                    list = list2;
                    i7 = i9;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (b) this.L$0;
                        try {
                            ResultKt.b(obj);
                            Unit unit = Unit.f48771a;
                            bVar2.c(null);
                            this.$onCompleted.invoke();
                            return Unit.f48771a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar2.c(null);
                            throw th;
                        }
                    }
                    i7 = this.I$0;
                    list = (List) this.L$2;
                    routesPreviewController = (RoutesPreviewController) this.L$1;
                    b bVar3 = (b) this.L$0;
                    ResultKt.b(obj);
                    bVar = bVar3;
                }
                this.L$0 = bVar;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (routesPreviewController.previewRoutesInternal(list, i7, this) == objC) {
                    return objC;
                }
                bVar2 = bVar;
                Unit unit2 = Unit.f48771a;
                bVar2.c(null);
                this.$onCompleted.invoke();
                return Unit.f48771a;
            } catch (Throwable th3) {
                bVar2 = bVar;
                th = th3;
                bVar2.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.preview.RoutesPreviewController$previewRoutesInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.preview.RoutesPreviewController", f = "RoutesPreviewController.kt", i = {0, 0}, l = {108}, m = "previewRoutesInternal", n = {"this", "routesToPreview"}, s = {"L$0", "L$1"})
    static final class C07711 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C07711(Continuation<? super C07711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoutesPreviewController.this.previewRoutesInternal(null, 0, this);
        }
    }

    public RoutesPreviewController(@NotNull RoutesDataParser routesDataParser, @NotNull n0 scope) {
        Intrinsics.j(routesDataParser, "routesDataParser");
        Intrinsics.j(scope, "scope");
        this.routesDataParser = routesDataParser;
        this.scope = scope;
        this.mutex = d.b(false, 1, null);
        this.observers = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RoutesPreview createRoutesPreview(List<NavigationRoute> routes, RoutesData routesData, List<NavigationRoute> originalRoutes) {
        NavigationRoute navigationRoute;
        List<RouteAlternative> listAlternativeRoutes = routesData.alternativeRoutes();
        Intrinsics.i(listAlternativeRoutes, "routesData.alternativeRoutes()");
        List<RouteAlternative> list = listAlternativeRoutes;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (RouteAlternative nativeAlternative : list) {
            Iterator<T> it = originalRoutes.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                navigationRoute = (NavigationRoute) it.next();
            } while (!Intrinsics.e(navigationRoute.getId(), nativeAlternative.getRoute().getRouteId()));
            Intrinsics.i(nativeAlternative, "nativeAlternative");
            arrayList.add(RouteAlternativesControllerKt.mapToMetadata(nativeAlternative, navigationRoute));
        }
        return new RoutesPreview(routes, arrayList, originalRoutes, originalRoutes.indexOf(CollectionsKt___CollectionsKt.g0(routes)));
    }

    private final List<NavigationRoute> movePrimaryRouteToTheBeginning(int primaryRouteIndex, List<NavigationRoute> routesToPreview) {
        if (primaryRouteIndex == 0) {
            return routesToPreview;
        }
        List<NavigationRoute> listU0 = CollectionsKt___CollectionsKt.U0(routesToPreview);
        listU0.add(0, listU0.remove(primaryRouteIndex));
        return listU0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void previewNavigationRoutes$default(RoutesPreviewController routesPreviewController, List list, int i7, Function0 function0, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.preview.RoutesPreviewController.previewNavigationRoutes.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2017invoke() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2017invoke();
                    return Unit.f48771a;
                }
            };
        }
        routesPreviewController.previewNavigationRoutes(list, i7, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object previewRoutesInternal(List<NavigationRoute> list, int i7, Continuation<? super Unit> continuation) throws Throwable {
        C07711 c07711;
        RoutesPreviewController routesPreviewController;
        List<NavigationRoute> list2;
        List<NavigationRoute> list3;
        RoutesPreviewController routesPreviewController2;
        if (continuation instanceof C07711) {
            c07711 = (C07711) continuation;
            int i8 = c07711.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c07711.label = i8 - Integer.MIN_VALUE;
            } else {
                c07711 = new C07711(continuation);
            }
        } else {
            c07711 = new C07711(continuation);
        }
        Object obj = c07711.result;
        Object objC = a.c();
        int i9 = c07711.label;
        if (i9 == 0) {
            ResultKt.b(obj);
            if (list.isEmpty()) {
                setLastUpdate(new RoutesPreviewUpdate(RoutesPreviewExtra.PREVIEW_CLEAN_UP, null));
                return Unit.f48771a;
            }
            List<NavigationRoute> listMovePrimaryRouteToTheBeginning = movePrimaryRouteToTheBeginning(i7, list);
            RoutesDataParser routesDataParser = this.routesDataParser;
            c07711.L$0 = this;
            c07711.L$1 = list;
            c07711.L$2 = this;
            c07711.L$3 = listMovePrimaryRouteToTheBeginning;
            c07711.label = 1;
            obj = routesDataParser.parse(listMovePrimaryRouteToTheBeginning, c07711);
            if (obj == objC) {
                return objC;
            }
            routesPreviewController = this;
            list2 = list;
            list3 = listMovePrimaryRouteToTheBeginning;
            routesPreviewController2 = routesPreviewController;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) c07711.L$3;
            routesPreviewController2 = (RoutesPreviewController) c07711.L$2;
            list2 = (List) c07711.L$1;
            routesPreviewController = (RoutesPreviewController) c07711.L$0;
            ResultKt.b(obj);
        }
        routesPreviewController.setNewRoutesPreview(routesPreviewController2.createRoutesPreview(list3, (RoutesData) obj, list2));
        return Unit.f48771a;
    }

    private final void setLastUpdate(RoutesPreviewUpdate routesPreviewUpdate) {
        if (Intrinsics.e(routesPreviewUpdate, this.lastUpdate)) {
            return;
        }
        this.lastUpdate = routesPreviewUpdate;
        if (routesPreviewUpdate != null) {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((RoutesPreviewObserver) it.next()).routesPreviewUpdated(routesPreviewUpdate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNewRoutesPreview(RoutesPreview preview) {
        setLastUpdate(new RoutesPreviewUpdate(RoutesPreviewExtra.PREVIEW_NEW, preview));
    }

    public final void changeRoutesPreviewPrimaryRoute(@NotNull NavigationRoute route) throws IllegalArgumentException {
        RoutesPreview routesPreview;
        Intrinsics.j(route, "route");
        RoutesPreviewUpdate routesPreviewUpdate = this.lastUpdate;
        List<NavigationRoute> originalRoutesList = (routesPreviewUpdate == null || (routesPreview = routesPreviewUpdate.getRoutesPreview()) == null) ? null : routesPreview.getOriginalRoutesList();
        if (!(originalRoutesList != null)) {
            throw new IllegalArgumentException("no previewed routes are set".toString());
        }
        List listU0 = CollectionsKt___CollectionsKt.U0(originalRoutesList);
        if (listU0.remove(route)) {
            listU0.add(0, route);
            l.d(this.scope, null, null, new AnonymousClass3(listU0, originalRoutesList, null), 3, null);
        } else {
            throw new IllegalArgumentException(("route " + route.getId() + " isn't found among the list of previewed routes").toString());
        }
    }

    @Nullable
    public final RoutesPreview getRoutesPreview() {
        RoutesPreviewUpdate routesPreviewUpdate = this.lastUpdate;
        if (routesPreviewUpdate == null) {
            return null;
        }
        return routesPreviewUpdate.getRoutesPreview();
    }

    public final void previewNavigationRoutes(@NotNull List<NavigationRoute> routesToPreview, int primaryRouteIndex, @NotNull Function0<Unit> onCompleted) {
        Intrinsics.j(routesToPreview, "routesToPreview");
        Intrinsics.j(onCompleted, "onCompleted");
        l.d(this.scope, null, null, new AnonymousClass2(onCompleted, routesToPreview, primaryRouteIndex, null), 3, null);
    }

    public final void registerRoutesPreviewObserver(@NotNull RoutesPreviewObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.add(observer);
        RoutesPreviewUpdate routesPreviewUpdate = this.lastUpdate;
        if (routesPreviewUpdate == null) {
            return;
        }
        observer.routesPreviewUpdated(routesPreviewUpdate);
    }

    public final void unregisterAllRoutesPreviewObservers() {
        this.observers.clear();
    }

    public final void unregisterRoutesPreviewObserver(@NotNull RoutesPreviewObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
    }
}
