package com.mapbox.navigation.core;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.internal.RoutesProgressData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/core/RoutesRefreshDataProvider;", "", "routesProgressDataProvider", "Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "(Lcom/mapbox/navigation/core/RoutesProgressDataProvider;)V", "getRoutesRefreshData", "Lcom/mapbox/navigation/core/RoutesRefreshData;", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesRefreshDataProvider {

    @NotNull
    private final RoutesProgressDataProvider routesProgressDataProvider;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.RoutesRefreshDataProvider$getRoutesRefreshData$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.RoutesRefreshDataProvider", f = "RoutesRefreshDataProvider.kt", i = {0}, l = {32}, m = "getRoutesRefreshData", n = {MapExtensionsKt.ROUTES_SOURCE}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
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
            return RoutesRefreshDataProvider.this.getRoutesRefreshData(null, this);
        }
    }

    public RoutesRefreshDataProvider(@NotNull RoutesProgressDataProvider routesProgressDataProvider) {
        Intrinsics.j(routesProgressDataProvider, "routesProgressDataProvider");
        this.routesProgressDataProvider = routesProgressDataProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getRoutesRefreshData(@NotNull List<NavigationRoute> list, @NotNull Continuation<? super RoutesRefreshData> continuation) throws Throwable {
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
        Object routeRefreshRequestDataOrWait = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(routeRefreshRequestDataOrWait);
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Routes must not be empty");
            }
            RoutesProgressDataProvider routesProgressDataProvider = this.routesProgressDataProvider;
            anonymousClass1.L$0 = list;
            anonymousClass1.label = 1;
            routeRefreshRequestDataOrWait = routesProgressDataProvider.getRouteRefreshRequestDataOrWait(anonymousClass1);
            if (routeRefreshRequestDataOrWait == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$0;
            ResultKt.b(routeRefreshRequestDataOrWait);
        }
        RoutesProgressData routesProgressData = (RoutesProgressData) routeRefreshRequestDataOrWait;
        NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.g0(list);
        List<NavigationRoute> listA0 = CollectionsKt___CollectionsKt.a0(list, 1);
        ArrayList arrayList = new ArrayList(g.v(listA0, 10));
        for (NavigationRoute navigationRoute2 : listA0) {
            arrayList.add(TuplesKt.a(navigationRoute2, routesProgressData.getAlternatives().get(navigationRoute2.getId())));
        }
        return new RoutesRefreshData(navigationRoute, routesProgressData.getPrimary(), arrayList);
    }
}
