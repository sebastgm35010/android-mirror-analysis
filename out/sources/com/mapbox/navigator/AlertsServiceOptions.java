package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AlertsServiceOptions implements Serializable {

    @Nullable
    private final Boolean collectBridges;

    @Nullable
    private final Boolean collectMergingAreas;

    @Nullable
    private final Boolean collectRestrictedAreas;

    @Nullable
    private final Boolean collectTunnels;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public AlertsServiceOptions(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        this.collectTunnels = bool;
        this.collectBridges = bool2;
        this.collectRestrictedAreas = bool3;
        this.collectMergingAreas = bool4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AlertsServiceOptions alertsServiceOptions = (AlertsServiceOptions) obj;
        return Objects.equals(this.collectTunnels, alertsServiceOptions.collectTunnels) && Objects.equals(this.collectBridges, alertsServiceOptions.collectBridges) && Objects.equals(this.collectRestrictedAreas, alertsServiceOptions.collectRestrictedAreas) && Objects.equals(this.collectMergingAreas, alertsServiceOptions.collectMergingAreas);
    }

    @Nullable
    public Boolean getCollectBridges() {
        return this.collectBridges;
    }

    @Nullable
    public Boolean getCollectMergingAreas() {
        return this.collectMergingAreas;
    }

    @Nullable
    public Boolean getCollectRestrictedAreas() {
        return this.collectRestrictedAreas;
    }

    @Nullable
    public Boolean getCollectTunnels() {
        return this.collectTunnels;
    }

    public int hashCode() {
        return Objects.hash(this.collectTunnels, this.collectBridges, this.collectRestrictedAreas, this.collectMergingAreas);
    }

    public String toString() {
        return "[collectTunnels: " + RecordUtils.fieldToString(this.collectTunnels) + ", collectBridges: " + RecordUtils.fieldToString(this.collectBridges) + ", collectRestrictedAreas: " + RecordUtils.fieldToString(this.collectRestrictedAreas) + ", collectMergingAreas: " + RecordUtils.fieldToString(this.collectMergingAreas) + "]";
    }
}
