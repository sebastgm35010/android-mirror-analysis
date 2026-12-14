package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadProgress;
import com.mapbox.common.ResourceLoadResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a)\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a2\u0010\u0000\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u000b0\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"load", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "(Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onFinished", "Lkotlin/Function1;", "", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ResourceLoaderExtensionsKt {
    public static final long load(@NotNull ResourceLoader resourceLoader, @NotNull ResourceLoadRequest request, @NotNull final Function1<? super Expected<ResourceLoadError, ResourceLoadResult>, Unit> onFinished) {
        Intrinsics.j(resourceLoader, "<this>");
        Intrinsics.j(request, "request");
        Intrinsics.j(onFinished, "onFinished");
        return resourceLoader.load(request, new ResourceLoadCallback() { // from class: com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderExtensionsKt.load.1
            @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadObserver
            public void onFinish(@NotNull ResourceLoadRequest request2, @NotNull Expected<ResourceLoadError, ResourceLoadResult> result) {
                Intrinsics.j(request2, "request");
                Intrinsics.j(result, "result");
                onFinished.invoke(result);
            }

            @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadObserver
            public void onProgress(@NotNull ResourceLoadRequest request2, @NotNull ResourceLoadProgress progress) {
                Intrinsics.j(request2, "request");
                Intrinsics.j(progress, "progress");
            }

            @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadObserver
            public void onStart(@NotNull ResourceLoadRequest request2) {
                Intrinsics.j(request2, "request");
            }
        });
    }

    @Nullable
    public static final Object load(@NotNull final ResourceLoader resourceLoader, @NotNull ResourceLoadRequest resourceLoadRequest, @NotNull Continuation<? super Expected<ResourceLoadError, ResourceLoadResult>> continuation) {
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final long jLoad = load(resourceLoader, resourceLoadRequest, new ResourceLoaderExtensionsKt$load$3$requestId$1(qVar));
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderExtensionsKt$load$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                resourceLoader.cancel(jLoad);
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
