package com.mapbox.navigation.ui.maps.route.line.api;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J;\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/CompositeClosestRouteHandler;", "Lcom/mapbox/navigation/ui/maps/route/line/api/ClosestRouteHandler;", "handlers", "", "(Ljava/util/List;)V", "handle", "Lcom/mapbox/bindgen/Expected;", "", "", "map", "Lcom/mapbox/maps/MapboxMap;", "clickPoint", "Lcom/mapbox/maps/ScreenCoordinate;", "features", "Lcom/mapbox/geojson/FeatureCollection;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/ScreenCoordinate;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CompositeClosestRouteHandler implements ClosestRouteHandler {

    @NotNull
    private final List<ClosestRouteHandler> handlers;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler$handle$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler", f = "ClosestRouteHandler.kt", i = {0, 0, 0}, l = {43}, m = "handle", n = {"map", "clickPoint", "features"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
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
            return CompositeClosestRouteHandler.this.handle(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeClosestRouteHandler(@NotNull List<? extends ClosestRouteHandler> handlers) {
        Intrinsics.j(handlers, "handlers");
        this.handlers = handlers;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0070 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.mapbox.navigation.ui.maps.route.line.api.ClosestRouteHandler
    @org.jetbrains.annotations.Nullable
    public java.lang.Object handle(@org.jetbrains.annotations.NotNull com.mapbox.maps.MapboxMap r7, @org.jetbrains.annotations.NotNull com.mapbox.maps.ScreenCoordinate r8, @org.jetbrains.annotations.NotNull java.util.List<com.mapbox.geojson.FeatureCollection> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.mapbox.bindgen.Expected<kotlin.Unit, java.lang.Integer>> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler$handle$1 r0 = (com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler$handle$1 r0 = new com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler$handle$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.c()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r7 = r0.L$3
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$2
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.L$1
            com.mapbox.maps.ScreenCoordinate r9 = (com.mapbox.maps.ScreenCoordinate) r9
            java.lang.Object r2 = r0.L$0
            com.mapbox.maps.MapboxMap r2 = (com.mapbox.maps.MapboxMap) r2
            kotlin.ResultKt.b(r10)
            r5 = r0
            r0 = r8
            r8 = r2
        L3b:
            r2 = r5
            goto L74
        L3d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L45:
            kotlin.ResultKt.b(r10)
            java.util.List<com.mapbox.navigation.ui.maps.route.line.api.ClosestRouteHandler> r10 = r6.handlers
            java.util.Iterator r10 = r10.iterator()
            r5 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r5
        L53:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r7.next()
            com.mapbox.navigation.ui.maps.route.line.api.ClosestRouteHandler r2 = (com.mapbox.navigation.ui.maps.route.line.api.ClosestRouteHandler) r2
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r7
            r0.label = r3
            java.lang.Object r2 = r2.handle(r8, r9, r10, r0)
            if (r2 != r1) goto L70
            return r1
        L70:
            r5 = r0
            r0 = r10
            r10 = r2
            goto L3b
        L74:
            com.mapbox.bindgen.Expected r10 = (com.mapbox.bindgen.Expected) r10
            boolean r4 = r10.isValue()
            if (r4 == 0) goto L7d
            return r10
        L7d:
            r10 = r0
            r0 = r2
            goto L53
        L80:
            kotlin.Unit r7 = kotlin.Unit.f48771a
            com.mapbox.bindgen.Expected r7 = com.mapbox.bindgen.ExpectedFactory.createError(r7)
            java.lang.String r8 = "createError(Unit)"
            kotlin.jvm.internal.Intrinsics.i(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.ui.maps.route.line.api.CompositeClosestRouteHandler.handle(com.mapbox.maps.MapboxMap, com.mapbox.maps.ScreenCoordinate, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
