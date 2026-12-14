package com.mapbox.navigation.ui.shield;

import com.mapbox.api.directions.v5.models.ShieldSprites;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/shield/ShieldSpritesCache;", "Lcom/mapbox/navigation/ui/shield/ResourceCache;", "", "Lcom/mapbox/api/directions/v5/models/ShieldSprites;", "()V", "obtainResource", "Lcom/mapbox/bindgen/Expected;", "argument", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShieldSpritesCache extends ResourceCache<String, ShieldSprites> {

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.shield.ShieldSpritesCache$obtainResource$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.shield.ShieldSpritesCache", f = "ShieldsCache.kt", i = {}, l = {223}, m = "obtainResource", n = {}, s = {})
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
            return ShieldSpritesCache.this.obtainResource((String) null, (Continuation<? super Expected<String, ShieldSprites>>) this);
        }
    }

    public ShieldSpritesCache() {
        super(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: obtainResource$lambda-0, reason: not valid java name */
    public static final ShieldSprites m2265obtainResource$lambda0(byte[] data) {
        Intrinsics.j(data, "data");
        ShieldSprites shieldSpritesFromJson = ShieldSprites.fromJson(new String(data, Charsets.UTF_8));
        Intrinsics.i(shieldSpritesFromJson, "fromJson(spriteJson)");
        return shieldSpritesFromJson;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.navigation.ui.shield.ResourceCache
    @Nullable
    public Object obtainResource(@NotNull String str, @NotNull Continuation<? super Expected<String, ShieldSprites>> continuation) throws Throwable {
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
        Object objDownload = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objDownload);
            RoadShieldDownloader roadShieldDownloader = RoadShieldDownloader.INSTANCE;
            anonymousClass1.label = 1;
            objDownload = roadShieldDownloader.download(str, anonymousClass1);
            if (objDownload == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(objDownload);
        }
        Expected expected = (Expected) objDownload;
        try {
            Expected expectedMapValue = expected.mapValue(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.shield.j
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return ShieldSpritesCache.m2265obtainResource$lambda0((byte[]) obj);
                }
            });
            Intrinsics.i(expectedMapValue, "{\n            result.map…s\n            }\n        }");
            return expectedMapValue;
        } catch (Throwable th) {
            byte[] bArr = (byte[]) expected.getValue();
            Expected expectedCreateError = ExpectedFactory.createError(kotlin.text.f.h("\n                    |Error parsing shield sprites:\n                    |exception: " + th + "\n                    |json: " + (bArr == null ? com.google.maps.android.BuildConfig.TRAVIS : new String(bArr, Charsets.UTF_8)) + "\n                ", null, 1, null));
            Intrinsics.i(expectedCreateError, "{\n            val json =…)\n            )\n        }");
            return expectedCreateError;
        }
    }
}
