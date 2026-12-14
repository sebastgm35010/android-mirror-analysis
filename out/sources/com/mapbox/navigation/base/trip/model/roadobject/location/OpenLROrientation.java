package com.mapbox.navigation.base.trip.model.roadobject.location;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/OpenLROrientation;", "", "()V", "AGAINST_LINE_DIRECTION", "", "BOTH", "NO_ORIENTATION_OR_UNKNOWN", "WITH_LINE_DIRECTION", "Type", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OpenLROrientation {
    public static final int AGAINST_LINE_DIRECTION = 2;
    public static final int BOTH = 3;

    @NotNull
    public static final OpenLROrientation INSTANCE = new OpenLROrientation();
    public static final int NO_ORIENTATION_OR_UNKNOWN = 0;
    public static final int WITH_LINE_DIRECTION = 1;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/OpenLROrientation$Type;", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface Type {
    }

    private OpenLROrientation() {
    }
}
