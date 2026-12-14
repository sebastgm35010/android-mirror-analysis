package com.mapbox.navigation.base.trip.model.roadobject.incident;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/incident/IncidentImpact;", "", "()V", "CRITICAL", "", "LOW", "MAJOR", "MINOR", GrsBaseInfo.CountryCodeSource.UNKNOWN, "Impact", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IncidentImpact {

    @NotNull
    public static final String CRITICAL = "critical";

    @NotNull
    public static final IncidentImpact INSTANCE = new IncidentImpact();

    @NotNull
    public static final String LOW = "low";

    @NotNull
    public static final String MAJOR = "major";

    @NotNull
    public static final String MINOR = "minor";

    @NotNull
    public static final String UNKNOWN = "unknown";

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/incident/IncidentImpact$Impact;", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface Impact {
    }

    private IncidentImpact() {
    }
}
