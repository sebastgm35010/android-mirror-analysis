package com.mapbox.navigation.base.internal.utils;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.options.LongRoutesOptimisationOptions;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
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
import kotlinx.coroutines.sync.b;
import kotlinx.coroutines.sync.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\u0013\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J0\u0010\t\u001a\u00020\u00022\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJE\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR/\u0010\u001e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00058\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/OptimisedRoutesParsingManager;", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "", "prepareForParsing", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "action", "setPrepareForParsingAction", "(Lkotlin/jvm/functions/Function1;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "routeResponseInfo", "Lkotlin/Function2;", "Lcom/mapbox/navigation/base/internal/utils/ParseArguments;", "parsing", "parseRouteResponse", "(Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;", "arguments", "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult;", "parseAlternatives", "(Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$OptimiseNavigationForLongRoutes;", "options", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$OptimiseNavigationForLongRoutes;", "Lkotlinx/coroutines/sync/b;", "mutex", "Lkotlinx/coroutines/sync/b;", "prepareForParsingAction", "Lkotlin/jvm/functions/Function1;", "<init>", "(Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$OptimiseNavigationForLongRoutes;)V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1})
final class OptimisedRoutesParsingManager implements RouteParsingManager {

    @NotNull
    private final b mutex;

    @NotNull
    private final LongRoutesOptimisationOptions.OptimiseNavigationForLongRoutes options;

    @NotNull
    private Function1<? super Continuation<? super Unit>, ? extends Object> prepareForParsingAction;

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager$parseAlternatives$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager", f = "RoutesParsingManager.kt", i = {}, l = {87}, m = "parseAlternatives", n = {}, s = {})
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
            return OptimisedRoutesParsingManager.this.parseAlternatives(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager$parseRouteResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager", f = "RoutesParsingManager.kt", i = {1, 1, 1, 2, 2, 3}, l = {62, 162, 66, 67}, m = "parseRouteResponse", n = {"this", "parsing", "$this$withLock_u24default$iv", "parsing", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class C07371<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C07371(Continuation<? super C07371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OptimisedRoutesParsingManager.this.parseRouteResponse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager$prepareForParsing$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager", f = "RoutesParsingManager.kt", i = {}, l = {99}, m = "prepareForParsing", n = {}, s = {})
    static final class C07381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07381(Continuation<? super C07381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OptimisedRoutesParsingManager.this.prepareForParsing(this);
        }
    }

    public OptimisedRoutesParsingManager(@NotNull LongRoutesOptimisationOptions.OptimiseNavigationForLongRoutes options) {
        Intrinsics.j(options, "options");
        this.options = options;
        this.mutex = d.b(false, 1, null);
        this.prepareForParsingAction = new OptimisedRoutesParsingManager$prepareForParsingAction$1(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object prepareForParsing(Continuation<? super Unit> continuation) throws Throwable {
        C07381 c07381;
        if (continuation instanceof C07381) {
            c07381 = (C07381) continuation;
            int i7 = c07381.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c07381.label = i7 - Integer.MIN_VALUE;
            } else {
                c07381 = new C07381(continuation);
            }
        } else {
            c07381 = new C07381(continuation);
        }
        Object obj = c07381.result;
        Object objC = a.c();
        int i8 = c07381.label;
        if (i8 == 0) {
            ResultKt.b(obj);
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                LoggerProviderKt.logD("Preparing for routes response parsing", "RouteParsingManager");
            }
            Function1<? super Continuation<? super Unit>, ? extends Object> function1 = this.prepareForParsingAction;
            c07381.label = 1;
            if (function1.invoke(c07381) == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD("Preparation for routes parsing completed", "RouteParsingManager");
        }
        return Unit.f48771a;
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
            if (alternativesInfo.getUserTriggeredAlternativesRefresh()) {
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                    LoggerProviderKt.logD("skipping parsing of immediate route alternatives response", "RouteParsingManager");
                }
                return AlternativesParsingResult.NotActual.INSTANCE;
            }
            if (this.mutex.a()) {
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                    LoggerProviderKt.logD("skipping parsing of routes alternatives as a different route is being parsed already", "RouteParsingManager");
                }
                return AlternativesParsingResult.NotActual.INSTANCE;
            }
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

    /* JADX WARN: Code duplicated, block: B:41:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mapbox.navigation.base.internal.utils.RouteParsingManager
    @Nullable
    public <T> Object parseRouteResponse(@NotNull RouteResponseInfo routeResponseInfo, @NotNull Function2<? super ParseArguments, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
        C07371 c07371;
        b bVar;
        OptimisedRoutesParsingManager optimisedRoutesParsingManager;
        if (continuation instanceof C07371) {
            c07371 = (C07371) continuation;
            int i7 = c07371.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c07371.label = i7 - Integer.MIN_VALUE;
            } else {
                c07371 = new C07371(continuation);
            }
        } else {
            c07371 = new C07371(continuation);
        }
        Object objInvoke = c07371.result;
        Object objC = a.c();
        int i8 = c07371.label;
        try {
            if (i8 != 0) {
                if (i8 == 1) {
                    ResultKt.b(objInvoke);
                }
                if (i8 == 2) {
                    bVar = (b) c07371.L$2;
                    function2 = (Function2) c07371.L$1;
                    optimisedRoutesParsingManager = (OptimisedRoutesParsingManager) c07371.L$0;
                    ResultKt.b(objInvoke);
                    c07371.L$0 = function2;
                    c07371.L$1 = bVar;
                    c07371.L$2 = null;
                    c07371.label = 3;
                    if (optimisedRoutesParsingManager.prepareForParsing(c07371) == objC) {
                        return objC;
                    }
                } else if (i8 == 3) {
                    bVar = (b) c07371.L$1;
                    function2 = (Function2) c07371.L$0;
                    ResultKt.b(objInvoke);
                } else {
                    if (i8 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (b) c07371.L$0;
                    ResultKt.b(objInvoke);
                }
                bVar.c(null);
                return objInvoke;
            }
            ResultKt.b(objInvoke);
            if (routeResponseInfo.getSizeBytes() < this.options.getResponseToParseSizeBytes()) {
                ParseArguments parseArguments = new ParseArguments(true);
                c07371.label = 1;
                objInvoke = function2.invoke(parseArguments, c07371);
                return objInvoke == objC ? objC : objInvoke;
            }
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                LoggerProviderKt.logD("Enqueuing routes parsing", "RouteParsingManager");
            }
            bVar = this.mutex;
            c07371.L$0 = this;
            c07371.L$1 = function2;
            c07371.L$2 = bVar;
            c07371.label = 2;
            if (bVar.b(null, c07371) == objC) {
                return objC;
            }
            optimisedRoutesParsingManager = this;
            c07371.L$0 = function2;
            c07371.L$1 = bVar;
            c07371.L$2 = null;
            c07371.label = 3;
            if (optimisedRoutesParsingManager.prepareForParsing(c07371) == objC) {
                return objC;
            }
            ParseArguments parseArguments2 = new ParseArguments(true);
            c07371.L$0 = bVar;
            c07371.L$1 = null;
            c07371.label = 4;
            objInvoke = function2.invoke(parseArguments2, c07371);
            if (objInvoke == objC) {
                return objC;
            }
            bVar.c(null);
            return objInvoke;
        } catch (Throwable th) {
            routeResponseInfo.c(null);
            throw th;
        }
    }

    @Override // com.mapbox.navigation.base.internal.utils.RouteParsingManager
    public void setPrepareForParsingAction(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.j(action, "action");
        this.prepareForParsingAction = action;
    }
}
