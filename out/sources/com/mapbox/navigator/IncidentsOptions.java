package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class IncidentsOptions implements Serializable {

    @NonNull
    private final String apiUrl;

    @NonNull
    private final String graph;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public IncidentsOptions(@NonNull String str, @NonNull String str2) {
        this.graph = str;
        this.apiUrl = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IncidentsOptions incidentsOptions = (IncidentsOptions) obj;
        return Objects.equals(this.graph, incidentsOptions.graph) && Objects.equals(this.apiUrl, incidentsOptions.apiUrl);
    }

    @NonNull
    public String getApiUrl() {
        return this.apiUrl;
    }

    @NonNull
    public String getGraph() {
        return this.graph;
    }

    public int hashCode() {
        return Objects.hash(this.graph, this.apiUrl);
    }

    public String toString() {
        return "[graph: " + RecordUtils.fieldToString(this.graph) + ", apiUrl: " + RecordUtils.fieldToString(this.apiUrl) + "]";
    }
}
