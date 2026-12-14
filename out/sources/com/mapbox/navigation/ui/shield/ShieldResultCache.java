package com.mapbox.navigation.ui.shield;

import com.mapbox.api.directions.v5.models.ShieldSprite;
import com.mapbox.api.directions.v5.models.ShieldSprites;
import com.mapbox.api.directions.v5.models.ShieldSvg;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownloadKt;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.m;
import org.apache.ftpserver.ftplet.FtpReply;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J%\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J%\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J%\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0016\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/shield/ShieldResultCache;", "Lcom/mapbox/navigation/ui/shield/ResourceCache;", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "shieldSpritesCache", "Lcom/mapbox/navigation/ui/shield/ShieldSpritesCache;", "shieldByteArrayCache", "Lcom/mapbox/navigation/ui/shield/ShieldByteArrayCache;", "(Lcom/mapbox/navigation/ui/shield/ShieldSpritesCache;Lcom/mapbox/navigation/ui/shield/ShieldByteArrayCache;)V", "appendTextToShield", "", "text", "shieldSvg", "textColor", "placeholder", "", "", "obtainResource", "Lcom/mapbox/bindgen/Expected;", "argument", "(Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareMapboxDesignShield", "toDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxDesign;", "(Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxDesign;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareMapboxLegacyShield", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;", "(Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShieldResultCache extends ResourceCache<RouteShieldToDownload, RouteShield> {

    @NotNull
    private final ShieldByteArrayCache shieldByteArrayCache;

    @NotNull
    private final ShieldSpritesCache shieldSpritesCache;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.shield.ShieldResultCache$prepareMapboxDesignShield$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.shield.ShieldResultCache", f = "ShieldsCache.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {128, 154}, m = "prepareMapboxDesignShield", n = {"this", "toDownload", "spriteUrl", "this", "toDownload", "sprite", "placeholder", "mapboxShieldUrl"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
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
            return ShieldResultCache.this.prepareMapboxDesignShield(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.shield.ShieldResultCache$prepareMapboxLegacyShield$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.shield.ShieldResultCache", f = "ShieldsCache.kt", i = {0}, l = {FtpReply.REPLY_211_SYSTEM_STATUS_REPLY}, m = "prepareMapboxLegacyShield", n = {"toDownload"}, s = {"L$0"})
    static final class C08251 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08251(Continuation<? super C08251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShieldResultCache.this.prepareMapboxLegacyShield(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShieldResultCache() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final String appendTextToShield(String text, String shieldSvg, String textColor, List<Double> placeholder) {
        return m.E(shieldSvg, "</svg>", Intrinsics.s("\t<text x=\"" + (placeholder.get(0).doubleValue() + (placeholder.get(2).doubleValue() / ((double) 2))) + "\" y=\"" + placeholder.get(3).doubleValue() + "\" font-family=\"Arial, Helvetica, sans-serif\" font-weight=\"bold\" text-anchor=\"middle\" font-size=\"" + ((placeholder.get(3).doubleValue() - placeholder.get(1).doubleValue()) + ((double) 3)) + "\" fill=\"" + textColor + "\">" + text + "</text>", "</svg>"), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object prepareMapboxDesignShield(RouteShieldToDownload.MapboxDesign mapboxDesign, Continuation<? super Expected<String, RouteShield>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ShieldResultCache shieldResultCache;
        RouteShieldToDownload.MapboxDesign mapboxDesign2;
        String str;
        final List<Double> list;
        final ShieldSprite shieldSprite;
        final RouteShieldToDownload.MapboxDesign mapboxDesign3;
        final ShieldResultCache shieldResultCache2;
        final String str2;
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
        Object obj = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 != 0) {
            if (i8 == 1) {
                str = (String) anonymousClass1.L$2;
                mapboxDesign2 = (RouteShieldToDownload.MapboxDesign) anonymousClass1.L$1;
                shieldResultCache = (ShieldResultCache) anonymousClass1.L$0;
                ResultKt.b(obj);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = (String) anonymousClass1.L$4;
                List<Double> list2 = (List) anonymousClass1.L$3;
                ShieldSprite shieldSprite2 = (ShieldSprite) anonymousClass1.L$2;
                RouteShieldToDownload.MapboxDesign mapboxDesign4 = (RouteShieldToDownload.MapboxDesign) anonymousClass1.L$1;
                ShieldResultCache shieldResultCache3 = (ShieldResultCache) anonymousClass1.L$0;
                ResultKt.b(obj);
                str2 = str3;
                shieldResultCache2 = shieldResultCache3;
                list = list2;
                shieldSprite = shieldSprite2;
                mapboxDesign3 = mapboxDesign4;
            }
            Object objFold = ((Expected) obj).fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.f
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return ShieldResultCache.m2260prepareMapboxDesignShield$lambda0((String) obj2);
                }
            }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.g
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return ShieldResultCache.m2261prepareMapboxDesignShield$lambda3(this.f45472a, mapboxDesign3, list, str2, shieldSprite, (byte[]) obj2);
                }
            });
            Intrinsics.i(objFold, "shieldByteArrayCache.get…)\n            }\n        )");
            return objFold;
        }
        ResultKt.b(obj);
        String strGenerateSpriteSheetUrl = RouteShieldToDownloadKt.generateSpriteSheetUrl(mapboxDesign);
        ShieldSpritesCache shieldSpritesCache = this.shieldSpritesCache;
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = mapboxDesign;
        anonymousClass1.L$2 = strGenerateSpriteSheetUrl;
        anonymousClass1.label = 1;
        Object orRequest = shieldSpritesCache.getOrRequest(strGenerateSpriteSheetUrl, anonymousClass1);
        if (orRequest == objC) {
            return objC;
        }
        shieldResultCache = this;
        mapboxDesign2 = mapboxDesign;
        str = strGenerateSpriteSheetUrl;
        obj = orRequest;
        Expected expected = (Expected) obj;
        if (!expected.isValue()) {
            StringBuilder sb = new StringBuilder();
            sb.append("\n                    Error when downloading image sprite.\n                    url: ");
            sb.append(str);
            sb.append("\n                    result: ");
            Object error = expected.getError();
            Intrinsics.g(error);
            sb.append((String) error);
            sb.append("\n                ");
            Expected expectedCreateError = ExpectedFactory.createError(kotlin.text.f.f(sb.toString()));
            Intrinsics.i(expectedCreateError, "createError(\n           …rimIndent()\n            )");
            return expectedCreateError;
        }
        Object value = expected.getValue();
        Intrinsics.g(value);
        ShieldSprites shieldSprites = (ShieldSprites) value;
        Intrinsics.i(shieldSprites, "if (shieldSpritesResult.…)\n            )\n        }");
        ShieldSprite spriteFrom = RouteShieldToDownloadKt.getSpriteFrom(mapboxDesign2, shieldSprites);
        if (spriteFrom == null) {
            Expected expectedCreateError2 = ExpectedFactory.createError("Sprite not found for " + ((Object) mapboxDesign2.getMapboxShield().name()) + " in " + shieldSprites + '.');
            Intrinsics.i(expectedCreateError2, "createError(\n           …ldSprites.\"\n            )");
            return expectedCreateError2;
        }
        List<Double> listPlaceholder = spriteFrom.spriteAttributes().placeholder();
        List<Double> list3 = listPlaceholder;
        if (list3 == null || list3.isEmpty()) {
            Expected expectedCreateError3 = ExpectedFactory.createError(kotlin.text.f.f("\n                    Mapbox shield sprite placeholder was null or empty in: " + spriteFrom + "\n                "));
            Intrinsics.i(expectedCreateError3, "createError(\n           …rimIndent()\n            )");
            return expectedCreateError3;
        }
        String url = mapboxDesign2.getUrl();
        ShieldByteArrayCache shieldByteArrayCache = shieldResultCache.shieldByteArrayCache;
        anonymousClass1.L$0 = shieldResultCache;
        anonymousClass1.L$1 = mapboxDesign2;
        anonymousClass1.L$2 = spriteFrom;
        anonymousClass1.L$3 = listPlaceholder;
        anonymousClass1.L$4 = url;
        anonymousClass1.label = 2;
        Object orRequest2 = shieldByteArrayCache.getOrRequest(url, anonymousClass1);
        if (orRequest2 == objC) {
            return objC;
        }
        list = listPlaceholder;
        shieldSprite = spriteFrom;
        obj = orRequest2;
        mapboxDesign3 = mapboxDesign2;
        shieldResultCache2 = shieldResultCache;
        str2 = url;
        Object objFold2 = ((Expected) obj).fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.f
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return ShieldResultCache.m2260prepareMapboxDesignShield$lambda0((String) obj2);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.g
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return ShieldResultCache.m2261prepareMapboxDesignShield$lambda3(this.f45472a, mapboxDesign3, list, str2, shieldSprite, (byte[]) obj2);
            }
        });
        Intrinsics.i(objFold2, "shieldByteArrayCache.get…)\n            }\n        )");
        return objFold2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareMapboxDesignShield$lambda-0, reason: not valid java name */
    public static final Expected m2260prepareMapboxDesignShield$lambda0(String throwable) {
        Intrinsics.j(throwable, "throwable");
        return ExpectedFactory.createError(throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareMapboxDesignShield$lambda-3, reason: not valid java name */
    public static final Expected m2261prepareMapboxDesignShield$lambda3(final ShieldResultCache this$0, final RouteShieldToDownload.MapboxDesign toDownload, final List list, final String mapboxShieldUrl, final ShieldSprite sprite, byte[] shieldByteArray) {
        Expected expectedCreateError;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(toDownload, "$toDownload");
        Intrinsics.j(mapboxShieldUrl, "$mapboxShieldUrl");
        Intrinsics.j(sprite, "$sprite");
        Intrinsics.j(shieldByteArray, "shieldByteArray");
        try {
            expectedCreateError = ExpectedFactory.createValue(ShieldSvg.fromJson(new String(shieldByteArray, Charsets.UTF_8)).svg());
            Intrinsics.i(expectedCreateError, "{\n                    Ex….svg())\n                }");
        } catch (Throwable th) {
            expectedCreateError = ExpectedFactory.createError(th);
            Intrinsics.i(expectedCreateError, "{\n                    Ex…ror(ex)\n                }");
        }
        return (Expected) expectedCreateError.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.h
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return ShieldResultCache.m2262prepareMapboxDesignShield$lambda3$lambda1((Throwable) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.i
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return ShieldResultCache.m2263prepareMapboxDesignShield$lambda3$lambda2(this.f45477a, toDownload, list, mapboxShieldUrl, sprite, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareMapboxDesignShield$lambda-3$lambda-1, reason: not valid java name */
    public static final Expected m2262prepareMapboxDesignShield$lambda3$lambda1(Throwable svgError) {
        Intrinsics.j(svgError, "svgError");
        return ExpectedFactory.createError(Intrinsics.s("Error parsing shield svg: ", svgError.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareMapboxDesignShield$lambda-3$lambda-2, reason: not valid java name */
    public static final Expected m2263prepareMapboxDesignShield$lambda3$lambda2(ShieldResultCache this$0, RouteShieldToDownload.MapboxDesign toDownload, List list, String mapboxShieldUrl, ShieldSprite sprite, String value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(toDownload, "$toDownload");
        Intrinsics.j(mapboxShieldUrl, "$mapboxShieldUrl");
        Intrinsics.j(sprite, "$sprite");
        Intrinsics.j(value, "value");
        String strDisplayRef = toDownload.getMapboxShield().displayRef();
        Intrinsics.i(strDisplayRef, "toDownload.mapboxShield.displayRef()");
        String strTextColor = toDownload.getMapboxShield().textColor();
        Intrinsics.i(strTextColor, "toDownload.mapboxShield.textColor()");
        String strAppendTextToShield = this$0.appendTextToShield(strDisplayRef, value, strTextColor, list);
        Charset charset = Charsets.UTF_8;
        if (strAppendTextToShield == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strAppendTextToShield.getBytes(charset);
        Intrinsics.i(bytes, "(this as java.lang.String).getBytes(charset)");
        return ExpectedFactory.createValue(new RouteShield.MapboxDesignedShield(mapboxShieldUrl, bytes, toDownload.getMapboxShield(), sprite));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object prepareMapboxLegacyShield(final RouteShieldToDownload.MapboxLegacy mapboxLegacy, Continuation<? super Expected<String, RouteShield>> continuation) throws Throwable {
        C08251 c08251;
        if (continuation instanceof C08251) {
            c08251 = (C08251) continuation;
            int i7 = c08251.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08251.label = i7 - Integer.MIN_VALUE;
            } else {
                c08251 = new C08251(continuation);
            }
        } else {
            c08251 = new C08251(continuation);
        }
        Object orRequest = c08251.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08251.label;
        if (i8 == 0) {
            ResultKt.b(orRequest);
            String url = mapboxLegacy.getUrl();
            ShieldByteArrayCache shieldByteArrayCache = this.shieldByteArrayCache;
            c08251.L$0 = mapboxLegacy;
            c08251.label = 1;
            orRequest = shieldByteArrayCache.getOrRequest(url, c08251);
            if (orRequest == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mapboxLegacy = (RouteShieldToDownload.MapboxLegacy) c08251.L$0;
            ResultKt.b(orRequest);
        }
        Expected expectedMapValue = ((Expected) orRequest).mapValue(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.e
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return ShieldResultCache.m2264prepareMapboxLegacyShield$lambda4(mapboxLegacy, (byte[]) obj);
            }
        });
        Intrinsics.i(expectedMapValue, "shieldByteArrayCache.get…l\n            )\n        }");
        return expectedMapValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareMapboxLegacyShield$lambda-4, reason: not valid java name */
    public static final RouteShield m2264prepareMapboxLegacyShield$lambda4(RouteShieldToDownload.MapboxLegacy toDownload, byte[] byteArray) {
        Intrinsics.j(toDownload, "$toDownload");
        Intrinsics.j(byteArray, "byteArray");
        return new RouteShield.MapboxLegacyShield(toDownload.getUrl(), byteArray, toDownload.getInitialUrl());
    }

    public /* synthetic */ ShieldResultCache(ShieldSpritesCache shieldSpritesCache, ShieldByteArrayCache shieldByteArrayCache, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new ShieldSpritesCache() : shieldSpritesCache, (i7 & 2) != 0 ? new ShieldByteArrayCache() : shieldByteArrayCache);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.navigation.ui.shield.ResourceCache
    @Nullable
    public Object obtainResource(@NotNull RouteShieldToDownload routeShieldToDownload, @NotNull Continuation<? super Expected<String, RouteShield>> continuation) {
        if (routeShieldToDownload instanceof RouteShieldToDownload.MapboxDesign) {
            return prepareMapboxDesignShield((RouteShieldToDownload.MapboxDesign) routeShieldToDownload, continuation);
        }
        if (routeShieldToDownload instanceof RouteShieldToDownload.MapboxLegacy) {
            return prepareMapboxLegacyShield((RouteShieldToDownload.MapboxLegacy) routeShieldToDownload, continuation);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShieldResultCache(@NotNull ShieldSpritesCache shieldSpritesCache, @NotNull ShieldByteArrayCache shieldByteArrayCache) {
        super(40);
        Intrinsics.j(shieldSpritesCache, "shieldSpritesCache");
        Intrinsics.j(shieldByteArrayCache, "shieldByteArrayCache");
        this.shieldSpritesCache = shieldSpritesCache;
        this.shieldByteArrayCache = shieldByteArrayCache;
    }
}
