package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class VanishingRouteLine$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0 implements RouteLineExpressionProvider, FunctionAdapter {
    private final /* synthetic */ Function0 function;

    public VanishingRouteLine$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(Function0 function0) {
        this.function = function0;
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof RouteLineExpressionProvider) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
    public final /* synthetic */ Expression generateExpression() {
        return (Expression) this.function.invoke();
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
