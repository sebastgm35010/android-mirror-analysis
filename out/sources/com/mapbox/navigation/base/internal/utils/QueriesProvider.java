package com.mapbox.navigation.base.internal.utils;

import com.mapbox.navigation.core.routeoptions.RouteOptionsExKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/QueriesProvider;", "", "()V", "exclusiveQueries", "", "", "getExclusiveQueries$libnavigation_base_release", "()Ljava/util/Map;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QueriesProvider {

    @NotNull
    public static final QueriesProvider INSTANCE = new QueriesProvider();

    @NotNull
    private static final Map<String, String> exclusiveQueries = s.f(TuplesKt.a(RouteOptionsExKt.ROUTE_OPTIONS_KEY_ENGINE, RouteOptionsExKt.ROUTE_OPTIONS_VALUE_ELECTRIC));

    private QueriesProvider() {
    }

    @NotNull
    public final Map<String, String> getExclusiveQueries$libnavigation_base_release() {
        return exclusiveQueries;
    }
}
