package com.mapbox.maps.renderer.widget;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"WidgetPosition", "Lcom/mapbox/maps/renderer/widget/WidgetPosition;", "initializer", "Lkotlin/Function1;", "Lcom/mapbox/maps/renderer/widget/WidgetPosition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "sdk_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class WidgetPositionKt {
    public static final /* synthetic */ WidgetPosition WidgetPosition(Function1 initializer) {
        Intrinsics.j(initializer, "initializer");
        WidgetPosition.Builder builder = new WidgetPosition.Builder();
        initializer.invoke(builder);
        return builder.build();
    }
}
