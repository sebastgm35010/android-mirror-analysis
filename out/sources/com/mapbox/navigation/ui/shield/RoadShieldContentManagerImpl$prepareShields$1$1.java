package com.mapbox.navigation.ui.shield;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldOrigin;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.shield.RoadShieldContentManagerImpl$prepareShields$1$1", f = "RoadShieldContentManagerImpl.kt", i = {1, 1}, l = {119, 123, 175}, m = "invokeSuspend", n = {"mapboxDesignShieldResult", "legacyFallback"}, s = {"L$0", "L$3"})
final class RoadShieldContentManagerImpl$prepareShields$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ShieldRequest $request;
    final /* synthetic */ RouteShieldToDownload $toDownload;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ RoadShieldContentManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoadShieldContentManagerImpl$prepareShields$1$1(RouteShieldToDownload routeShieldToDownload, RoadShieldContentManagerImpl roadShieldContentManagerImpl, ShieldRequest shieldRequest, Continuation<? super RoadShieldContentManagerImpl$prepareShields$1$1> continuation) {
        super(2, continuation);
        this.$toDownload = routeShieldToDownload;
        this.this$0 = roadShieldContentManagerImpl;
        this.$request = shieldRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
    public static final Expected m2256invokeSuspend$lambda0(RouteShieldToDownload routeShieldToDownload, Expected expected, RouteShieldToDownload.MapboxLegacy mapboxLegacy, String str) {
        return ExpectedFactory.createError(new RouteShieldError(routeShieldToDownload.getUrl(), kotlin.text.f.h("\n                                                    |original request failed with:\n                                                    |url: " + routeShieldToDownload.getUrl() + "\n                                                    |error: " + expected.getError() + "\n                                                    |\n                                                    |fallback request failed with:\n                                                    |url: " + mapboxLegacy.getUrl() + "\n                                                    |error: " + str + "\n                                                ", null, 1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
    public static final Expected m2257invokeSuspend$lambda1(RouteShieldToDownload routeShieldToDownload, Expected expected, RouteShield legacyShield) {
        Intrinsics.i(legacyShield, "legacyShield");
        String url = routeShieldToDownload.getUrl();
        Object error = expected.getError();
        Intrinsics.g(error);
        Intrinsics.i(error, "mapboxDesignShieldResult.error!!");
        return ExpectedFactory.createValue(new RouteShieldResult(legacyShield, new RouteShieldOrigin(true, url, (String) error)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-2, reason: not valid java name */
    public static final Expected m2258invokeSuspend$lambda2(RouteShieldToDownload routeShieldToDownload, String error) {
        String url = routeShieldToDownload.getUrl();
        Intrinsics.i(error, "error");
        return ExpectedFactory.createError(new RouteShieldError(url, error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-3, reason: not valid java name */
    public static final Expected m2259invokeSuspend$lambda3(RouteShieldToDownload routeShieldToDownload, RouteShield legacyShield) {
        Intrinsics.i(legacyShield, "legacyShield");
        return ExpectedFactory.createValue(new RouteShieldResult(legacyShield, new RouteShieldOrigin(false, routeShieldToDownload.getUrl(), "")));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RoadShieldContentManagerImpl$prepareShields$1$1(this.$toDownload, this.this$0, this.$request, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Map map;
        ShieldRequest shieldRequest;
        Expected expected;
        Map map2;
        ShieldRequest shieldRequest2;
        Expected expectedCreateValue;
        RouteShieldToDownload.MapboxLegacy legacyFallback;
        Object orRequest;
        final RouteShieldToDownload.MapboxLegacy mapboxLegacy;
        final Expected expected2;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 != 0) {
            if (i7 == 1) {
                ResultKt.b(obj);
                expected = (Expected) obj;
                map2 = this.this$0.resultMap;
                shieldRequest2 = this.$request;
                if (expected.isError()) {
                    legacyFallback = ((RouteShieldToDownload.MapboxDesign) this.$toDownload).getLegacyFallback();
                    if (legacyFallback != null) {
                        ShieldResultCache shieldResultCache = this.this$0.shieldResultCache;
                        this.L$0 = expected;
                        this.L$1 = map2;
                        this.L$2 = shieldRequest2;
                        this.L$3 = legacyFallback;
                        this.label = 2;
                        orRequest = shieldResultCache.getOrRequest(legacyFallback, this);
                        if (orRequest == objC) {
                            return objC;
                        }
                        mapboxLegacy = legacyFallback;
                        expected2 = expected;
                        obj = orRequest;
                    } else {
                        String url = this.$toDownload.getUrl();
                        Object error = expected.getError();
                        Intrinsics.g(error);
                        Intrinsics.i(error, "mapboxDesignShieldResult.error!!");
                        expectedCreateValue = ExpectedFactory.createError(new RouteShieldError(url, (String) error));
                    }
                } else {
                    Object value = expected.getValue();
                    Intrinsics.g(value);
                    Intrinsics.i(value, "mapboxDesignShieldResult.value!!");
                    Object value2 = expected.getValue();
                    Intrinsics.g(value2);
                    expectedCreateValue = ExpectedFactory.createValue(new RouteShieldResult((RouteShield) value, new RouteShieldOrigin(false, ((RouteShield) value2).getUrl(), "")));
                }
                Intrinsics.i(expectedCreateValue, "if (mapboxDesignShieldRe…                        }");
                map2.put(shieldRequest2, expectedCreateValue);
            } else if (i7 == 2) {
                mapboxLegacy = (RouteShieldToDownload.MapboxLegacy) this.L$3;
                shieldRequest2 = (ShieldRequest) this.L$2;
                map2 = (Map) this.L$1;
                expected2 = (Expected) this.L$0;
                ResultKt.b(obj);
            } else {
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                shieldRequest = (ShieldRequest) this.L$1;
                map = (Map) this.L$0;
                ResultKt.b(obj);
                final RouteShieldToDownload routeShieldToDownload = this.$toDownload;
                Expected.Transformer transformer = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.c
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public final Object invoke(Object obj2) {
                        return RoadShieldContentManagerImpl$prepareShields$1$1.m2258invokeSuspend$lambda2(routeShieldToDownload, (String) obj2);
                    }
                };
                final RouteShieldToDownload routeShieldToDownload2 = this.$toDownload;
                Object objFold = ((Expected) obj).fold(transformer, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.d
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public final Object invoke(Object obj2) {
                        return RoadShieldContentManagerImpl$prepareShields$1$1.m2259invokeSuspend$lambda3(routeShieldToDownload2, (RouteShield) obj2);
                    }
                });
                Intrinsics.i(objFold, "shieldResultCache.getOrR…                        )");
                map.put(shieldRequest, objFold);
            }
            final RouteShieldToDownload routeShieldToDownload3 = this.$toDownload;
            Expected.Transformer transformer2 = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.a
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RoadShieldContentManagerImpl$prepareShields$1$1.m2256invokeSuspend$lambda0(routeShieldToDownload3, expected2, mapboxLegacy, (String) obj2);
                }
            };
            final RouteShieldToDownload routeShieldToDownload4 = this.$toDownload;
            expectedCreateValue = (Expected) ((Expected) obj).fold(transformer2, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.b
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RoadShieldContentManagerImpl$prepareShields$1$1.m2257invokeSuspend$lambda1(routeShieldToDownload4, expected2, (RouteShield) obj2);
                }
            });
            Intrinsics.i(expectedCreateValue, "if (mapboxDesignShieldRe…                        }");
            map2.put(shieldRequest2, expectedCreateValue);
        } else {
            ResultKt.b(obj);
            RouteShieldToDownload routeShieldToDownload5 = this.$toDownload;
            if (routeShieldToDownload5 instanceof RouteShieldToDownload.MapboxDesign) {
                ShieldResultCache shieldResultCache2 = this.this$0.shieldResultCache;
                RouteShieldToDownload routeShieldToDownload6 = this.$toDownload;
                this.label = 1;
                obj = shieldResultCache2.getOrRequest(routeShieldToDownload6, this);
                if (obj == objC) {
                    return objC;
                }
                expected = (Expected) obj;
                map2 = this.this$0.resultMap;
                shieldRequest2 = this.$request;
                if (expected.isError()) {
                    legacyFallback = ((RouteShieldToDownload.MapboxDesign) this.$toDownload).getLegacyFallback();
                    if (legacyFallback != null) {
                        ShieldResultCache shieldResultCache3 = this.this$0.shieldResultCache;
                        this.L$0 = expected;
                        this.L$1 = map2;
                        this.L$2 = shieldRequest2;
                        this.L$3 = legacyFallback;
                        this.label = 2;
                        orRequest = shieldResultCache3.getOrRequest(legacyFallback, this);
                        if (orRequest == objC) {
                            return objC;
                        }
                        mapboxLegacy = legacyFallback;
                        expected2 = expected;
                        obj = orRequest;
                        final RouteShieldToDownload routeShieldToDownload7 = this.$toDownload;
                        Expected.Transformer transformer3 = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.a
                            @Override // com.mapbox.bindgen.Expected.Transformer
                            public final Object invoke(Object obj2) {
                                return RoadShieldContentManagerImpl$prepareShields$1$1.m2256invokeSuspend$lambda0(routeShieldToDownload7, expected2, mapboxLegacy, (String) obj2);
                            }
                        };
                        final RouteShieldToDownload routeShieldToDownload8 = this.$toDownload;
                        expectedCreateValue = (Expected) ((Expected) obj).fold(transformer3, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.b
                            @Override // com.mapbox.bindgen.Expected.Transformer
                            public final Object invoke(Object obj2) {
                                return RoadShieldContentManagerImpl$prepareShields$1$1.m2257invokeSuspend$lambda1(routeShieldToDownload8, expected2, (RouteShield) obj2);
                            }
                        });
                    } else {
                        String url2 = this.$toDownload.getUrl();
                        Object error2 = expected.getError();
                        Intrinsics.g(error2);
                        Intrinsics.i(error2, "mapboxDesignShieldResult.error!!");
                        expectedCreateValue = ExpectedFactory.createError(new RouteShieldError(url2, (String) error2));
                    }
                } else {
                    Object value3 = expected.getValue();
                    Intrinsics.g(value3);
                    Intrinsics.i(value3, "mapboxDesignShieldResult.value!!");
                    Object value4 = expected.getValue();
                    Intrinsics.g(value4);
                    expectedCreateValue = ExpectedFactory.createValue(new RouteShieldResult((RouteShield) value3, new RouteShieldOrigin(false, ((RouteShield) value4).getUrl(), "")));
                }
                Intrinsics.i(expectedCreateValue, "if (mapboxDesignShieldRe…                        }");
                map2.put(shieldRequest2, expectedCreateValue);
            } else if (routeShieldToDownload5 instanceof RouteShieldToDownload.MapboxLegacy) {
                map = this.this$0.resultMap;
                ShieldRequest shieldRequest3 = this.$request;
                ShieldResultCache shieldResultCache4 = this.this$0.shieldResultCache;
                RouteShieldToDownload routeShieldToDownload9 = this.$toDownload;
                this.L$0 = map;
                this.L$1 = shieldRequest3;
                this.label = 3;
                Object orRequest2 = shieldResultCache4.getOrRequest(routeShieldToDownload9, this);
                if (orRequest2 == objC) {
                    return objC;
                }
                shieldRequest = shieldRequest3;
                obj = orRequest2;
                final RouteShieldToDownload routeShieldToDownload10 = this.$toDownload;
                Expected.Transformer transformer4 = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.c
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public final Object invoke(Object obj2) {
                        return RoadShieldContentManagerImpl$prepareShields$1$1.m2258invokeSuspend$lambda2(routeShieldToDownload10, (String) obj2);
                    }
                };
                final RouteShieldToDownload routeShieldToDownload11 = this.$toDownload;
                Object objFold2 = ((Expected) obj).fold(transformer4, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.d
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public final Object invoke(Object obj2) {
                        return RoadShieldContentManagerImpl$prepareShields$1$1.m2259invokeSuspend$lambda3(routeShieldToDownload11, (RouteShield) obj2);
                    }
                });
                Intrinsics.i(objFold2, "shieldResultCache.getOrR…                        )");
                map.put(shieldRequest, objFold2);
            }
        }
        this.this$0.invalidate();
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((RoadShieldContentManagerImpl$prepareShields$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
