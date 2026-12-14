package com.mapbox.navigation.base.internal.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002JI\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\t2\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJC\u0010\u000f\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0010\u001a\u00020\u00112\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u00020\u00142\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0016H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/NotOptimisedRoutesParsingManager;", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "()V", "getParsingArgs", "Lcom/mapbox/navigation/base/internal/utils/ParseArguments;", "parseAlternatives", "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult;", ExifInterface.GPS_DIRECTION_TRUE, "arguments", "Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;", "parsing", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseRouteResponse", "routeResponseInfo", "Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "(Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPrepareForParsingAction", "", "action", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class NotOptimisedRoutesParsingManager implements RouteParsingManager {

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.utils.NotOptimisedRoutesParsingManager$parseAlternatives$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.NotOptimisedRoutesParsingManager", f = "RoutesParsingManager.kt", i = {}, l = {123}, m = "parseAlternatives", n = {}, s = {})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return NotOptimisedRoutesParsingManager.this.parseAlternatives(null, null, this);
        }
    }

    private final ParseArguments getParsingArgs() {
        return new ParseArguments(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.navigation.base.internal.utils.RouteParsingManager
    @Nullable
    public <T> Object parseAlternatives(@NotNull AlternativesInfo alternativesInfo, @NotNull Function2<? super ParseArguments, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super AlternativesParsingResult<? extends T>> continuation) throws Throwable {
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
        Object routeResponse = anonymousClass1.result;
        Object objC = a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(routeResponse);
            RouteResponseInfo routeResponseInfo = alternativesInfo.getRouteResponseInfo();
            anonymousClass1.label = 1;
            routeResponse = parseRouteResponse(routeResponseInfo, function2, anonymousClass1);
            if (routeResponse == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(routeResponse);
        }
        return new AlternativesParsingResult.Parsed(routeResponse);
    }

    @Override // com.mapbox.navigation.base.internal.utils.RouteParsingManager
    @Nullable
    public <T> Object parseRouteResponse(@NotNull RouteResponseInfo routeResponseInfo, @NotNull Function2<? super ParseArguments, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return function2.invoke(getParsingArgs(), continuation);
    }

    @Override // com.mapbox.navigation.base.internal.utils.RouteParsingManager
    public void setPrepareForParsingAction(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.j(action, "action");
    }
}
