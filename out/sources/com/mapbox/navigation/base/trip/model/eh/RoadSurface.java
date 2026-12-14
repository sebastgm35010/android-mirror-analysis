package com.mapbox.navigation.base.trip.model.eh;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/RoadSurface;", "", "()V", RoadSurface.COMPACTED, "", RoadSurface.DIRT, RoadSurface.GRAVEL, RoadSurface.IMPASSABLE, RoadSurface.PATH, RoadSurface.PAVED, RoadSurface.PAVED_ROUGH, RoadSurface.PAVED_SMOOTH, "Type", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadSurface {

    @NotNull
    public static final String COMPACTED = "COMPACTED";

    @NotNull
    public static final String DIRT = "DIRT";

    @NotNull
    public static final String GRAVEL = "GRAVEL";

    @NotNull
    public static final String IMPASSABLE = "IMPASSABLE";

    @NotNull
    public static final RoadSurface INSTANCE = new RoadSurface();

    @NotNull
    public static final String PATH = "PATH";

    @NotNull
    public static final String PAVED = "PAVED";

    @NotNull
    public static final String PAVED_ROUGH = "PAVED_ROUGH";

    @NotNull
    public static final String PAVED_SMOOTH = "PAVED_SMOOTH";

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/RoadSurface$Type;", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface Type {
    }

    private RoadSurface() {
    }
}
