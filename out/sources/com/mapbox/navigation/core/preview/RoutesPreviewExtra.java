package com.mapbox.navigation.core.preview;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/preview/RoutesPreviewExtra;", "", "()V", RoutesPreviewExtra.PREVIEW_CLEAN_UP, "", RoutesPreviewExtra.PREVIEW_NEW, "RoutePreviewUpdateReason", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesPreviewExtra {

    @NotNull
    public static final RoutesPreviewExtra INSTANCE = new RoutesPreviewExtra();

    @NotNull
    public static final String PREVIEW_CLEAN_UP = "PREVIEW_CLEAN_UP";

    @NotNull
    public static final String PREVIEW_NEW = "PREVIEW_NEW";

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/core/preview/RoutesPreviewExtra$RoutePreviewUpdateReason;", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface RoutePreviewUpdateReason {
    }

    private RoutesPreviewExtra() {
    }
}
