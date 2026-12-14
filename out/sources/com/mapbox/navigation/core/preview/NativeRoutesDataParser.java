package com.mapbox.navigation.core.preview;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.RouteInterface;
import com.mapbox.navigator.RouteParser;
import com.mapbox.navigator.RoutesData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/preview/NativeRoutesDataParser;", "Lcom/mapbox/navigation/core/preview/RoutesDataParser;", "()V", "parse", "Lcom/mapbox/navigator/RoutesData;", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NativeRoutesDataParser implements RoutesDataParser {

    /* JADX INFO: renamed from: com.mapbox.navigation.core.preview.NativeRoutesDataParser$parse$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.preview.NativeRoutesDataParser", f = "NativeRoutesDataParser.kt", i = {}, l = {12}, m = "parse", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NativeRoutesDataParser.this.parse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.preview.NativeRoutesDataParser$parse$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigator/RoutesData;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/navigator/RoutesData;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.preview.NativeRoutesDataParser$parse$2", f = "NativeRoutesDataParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super RoutesData>, Object> {
        final /* synthetic */ List<NavigationRoute> $routes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<NavigationRoute> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$routes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$routes, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            RouteInterface routeInterfaceNativeRoute = NavigationRouteEx.nativeRoute((NavigationRoute) CollectionsKt___CollectionsKt.g0(this.$routes));
            List listA0 = CollectionsKt___CollectionsKt.a0(this.$routes, 1);
            ArrayList arrayList = new ArrayList(g.v(listA0, 10));
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                arrayList.add(NavigationRouteEx.nativeRoute((NavigationRoute) it.next()));
            }
            return RouteParser.createRoutesData(routeInterfaceNativeRoute, arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super RoutesData> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.navigation.core.preview.RoutesDataParser
    @Nullable
    public Object parse(@NotNull List<NavigationRoute> list, @NotNull Continuation<? super RoutesData> continuation) throws Throwable {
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
        Object objG = anonymousClass1.result;
        Object objC = a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objG);
            j0 defaultDispatcher = ThreadController.INSTANCE.getDefaultDispatcher();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, null);
            anonymousClass1.label = 1;
            objG = j.g(defaultDispatcher, anonymousClass2, anonymousClass1);
            if (objG == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(objG);
        }
        Intrinsics.i(objG, "routes: List<NavigationR…}\n            )\n        }");
        return objG;
    }
}
