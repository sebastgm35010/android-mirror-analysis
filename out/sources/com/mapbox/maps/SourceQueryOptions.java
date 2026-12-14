package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class SourceQueryOptions implements Serializable {

    @NonNull
    private final Value filter;

    @Nullable
    private final List<String> sourceLayerIds;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public SourceQueryOptions(@Nullable List<String> list, @NonNull Value value) {
        this.sourceLayerIds = list;
        this.filter = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SourceQueryOptions.class != obj.getClass()) {
            return false;
        }
        SourceQueryOptions sourceQueryOptions = (SourceQueryOptions) obj;
        return Objects.equals(this.sourceLayerIds, sourceQueryOptions.sourceLayerIds) && Objects.equals(this.filter, sourceQueryOptions.filter);
    }

    @NonNull
    public Value getFilter() {
        return this.filter;
    }

    @Nullable
    public List<String> getSourceLayerIds() {
        return this.sourceLayerIds;
    }

    public int hashCode() {
        return Objects.hash(this.sourceLayerIds, this.filter);
    }

    public String toString() {
        return "[sourceLayerIds: " + RecordUtils.fieldToString(this.sourceLayerIds) + ", filter: " + RecordUtils.fieldToString(this.filter) + "]";
    }
}
