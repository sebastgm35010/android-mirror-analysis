package com.mapbox.navigation.ui.shield;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.ResourceData;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.common.ResourceLoadStatus;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadRequest;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderExtensionsKt;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\b*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/shield/RoadShieldDownloader;", "", "()V", "resourceLoader", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "getResourceLoader", "()Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "download", "Lcom/mapbox/bindgen/Expected;", "", "", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "(Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadShieldDownloader {

    @NotNull
    public static final RoadShieldDownloader INSTANCE = new RoadShieldDownloader();

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourceLoadStatus.values().length];
            iArr[ResourceLoadStatus.AVAILABLE.ordinal()] = 1;
            iArr[ResourceLoadStatus.UNAUTHORIZED.ordinal()] = 2;
            iArr[ResourceLoadStatus.NOT_FOUND.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.shield.RoadShieldDownloader$download$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.shield.RoadShieldDownloader", f = "RoadShieldDownloader.kt", i = {}, l = {17}, m = "download", n = {}, s = {})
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
            return RoadShieldDownloader.this.download(null, this);
        }
    }

    private RoadShieldDownloader() {
    }

    private final ResourceLoader getResourceLoader() {
        return ResourceLoaderFactory.INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object load(ResourceLoader resourceLoader, String str, Continuation<? super Expected<ResourceLoadError, ResourceLoadResult>> continuation) {
        return ResourceLoaderExtensionsKt.load(resourceLoader, new ResourceLoadRequest(str), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object download(@NotNull String str, @NotNull Continuation<? super Expected<String, byte[]>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String message;
        Expected expectedCreateValue;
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
        Object objLoad = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objLoad);
            ResourceLoader resourceLoader = getResourceLoader();
            anonymousClass1.label = 1;
            objLoad = load(resourceLoader, str, anonymousClass1);
            if (objLoad == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(objLoad);
        }
        Expected expected = (Expected) objLoad;
        ResourceLoadResult resourceLoadResult = (ResourceLoadResult) expected.getValue();
        Expected expected2 = null;
        String str2 = "No data available.";
        if (resourceLoadResult != null) {
            int i9 = WhenMappings.$EnumSwitchMapping$0[resourceLoadResult.getStatus().ordinal()];
            if (i9 == 1) {
                ResourceData data = resourceLoadResult.getData();
                byte[] data2 = data != null ? data.getData() : null;
                if (data2 == null) {
                    data2 = new byte[0];
                }
                expectedCreateValue = (data2.length == 0) ^ true ? ExpectedFactory.createValue(data2) : ExpectedFactory.createError("No data available.");
            } else if (i9 == 2) {
                expectedCreateValue = ExpectedFactory.createError("Your token cannot access this resource.");
            } else if (i9 != 3) {
                expectedCreateValue = ExpectedFactory.createError("Unknown error (status: " + resourceLoadResult.getStatus() + ").");
            } else {
                expectedCreateValue = ExpectedFactory.createError("Resource is missing.");
            }
            expected2 = expectedCreateValue;
        }
        if (expected2 != null) {
            return expected2;
        }
        ResourceLoadError resourceLoadError = (ResourceLoadError) expected.getError();
        if (resourceLoadError != null && (message = resourceLoadError.getMessage()) != null) {
            str2 = message;
        }
        Expected expectedCreateError = ExpectedFactory.createError(str2);
        Intrinsics.i(expectedCreateError, "createError(response.err… ?: \"No data available.\")");
        return expectedCreateError;
    }
}
