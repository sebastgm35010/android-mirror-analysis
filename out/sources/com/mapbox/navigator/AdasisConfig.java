package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AdasisConfig implements Serializable {

    @NonNull
    private final AdasisConfigDataSending dataSending;

    @NonNull
    private final AdasisConfigPathOptions pathOptions;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public AdasisConfig(@NonNull AdasisConfigDataSending adasisConfigDataSending, @NonNull AdasisConfigPathOptions adasisConfigPathOptions) {
        this.dataSending = adasisConfigDataSending;
        this.pathOptions = adasisConfigPathOptions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AdasisConfig adasisConfig = (AdasisConfig) obj;
        return Objects.equals(this.dataSending, adasisConfig.dataSending) && Objects.equals(this.pathOptions, adasisConfig.pathOptions);
    }

    @NonNull
    public AdasisConfigDataSending getDataSending() {
        return this.dataSending;
    }

    @NonNull
    public AdasisConfigPathOptions getPathOptions() {
        return this.pathOptions;
    }

    public int hashCode() {
        return Objects.hash(this.dataSending, this.pathOptions);
    }

    public String toString() {
        return "[dataSending: " + RecordUtils.fieldToString(this.dataSending) + ", pathOptions: " + RecordUtils.fieldToString(this.pathOptions) + "]";
    }
}
