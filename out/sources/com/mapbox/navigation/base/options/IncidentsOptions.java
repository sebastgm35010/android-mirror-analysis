package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/base/options/IncidentsOptions;", "", "graph", "", "apiUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getApiUrl", "()Ljava/lang/String;", "getGraph", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/IncidentsOptions$Builder;", "toString", "Builder", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IncidentsOptions {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private final String apiUrl;

    @NotNull
    private final String graph;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/base/options/IncidentsOptions$Builder;", "", "()V", "apiUrl", "", "graph", "build", "Lcom/mapbox/navigation/base/options/IncidentsOptions;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String graph = "";

        @NotNull
        private String apiUrl = "";

        @NotNull
        public final Builder apiUrl(@NotNull String apiUrl) {
            Intrinsics.j(apiUrl, "apiUrl");
            this.apiUrl = apiUrl;
            return this;
        }

        @NotNull
        public final IncidentsOptions build() {
            return new IncidentsOptions(this.graph, this.apiUrl, null);
        }

        @NotNull
        public final Builder graph(@NotNull String graph) {
            Intrinsics.j(graph, "graph");
            this.graph = graph;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/base/options/IncidentsOptions$Companion;", "", "()V", "EMPTY_STRING", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ IncidentsOptions(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(IncidentsOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.IncidentsOptions");
        }
        IncidentsOptions incidentsOptions = (IncidentsOptions) other;
        return Intrinsics.e(this.graph, incidentsOptions.graph) && Intrinsics.e(this.apiUrl, incidentsOptions.apiUrl);
    }

    @NotNull
    public final String getApiUrl() {
        return this.apiUrl;
    }

    @NotNull
    public final String getGraph() {
        return this.graph;
    }

    public int hashCode() {
        return (this.graph.hashCode() * 31) + this.apiUrl.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.graph(getGraph());
        builder.apiUrl(getApiUrl());
        return builder;
    }

    @NotNull
    public String toString() {
        return "IncidentsOptions(graph='" + this.graph + "', apiUrl='" + this.apiUrl + "')";
    }

    private IncidentsOptions(String str, String str2) {
        this.graph = str;
        this.apiUrl = str2;
    }
}
