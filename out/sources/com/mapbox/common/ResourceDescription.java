package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ResourceDescription implements Serializable {

    @NonNull
    private final TileDataDomain domain;

    @NonNull
    private final String url;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceDescription(@NonNull String str, @NonNull TileDataDomain tileDataDomain) {
        this.url = str;
        this.domain = tileDataDomain;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceDescription resourceDescription = (ResourceDescription) obj;
        return Objects.equals(this.url, resourceDescription.url) && Objects.equals(this.domain, resourceDescription.domain);
    }

    @NonNull
    public TileDataDomain getDomain() {
        return this.domain;
    }

    @NonNull
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(this.url, this.domain);
    }

    public String toString() {
        return "[url: " + RecordUtils.fieldToString(this.url) + ", domain: " + RecordUtils.fieldToString(this.domain) + "]";
    }
}
