package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
/* synthetic */ class ResourceLoaderExtensionsKt$load$3$requestId$1 extends FunctionReferenceImpl implements Function1<Expected<ResourceLoadError, ResourceLoadResult>, Unit> {
    ResourceLoaderExtensionsKt$load$3$requestId$1(Object obj) {
        super(1, obj, ContinuationKt.class, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Expected<ResourceLoadError, ResourceLoadResult>) obj);
        return Unit.f48771a;
    }

    public final void invoke(@NotNull Expected<ResourceLoadError, ResourceLoadResult> p6) {
        Intrinsics.j(p6, "p0");
        ((Continuation) this.receiver).resumeWith(Result.b(p6));
    }
}
