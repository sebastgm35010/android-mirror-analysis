package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RoutingProfile implements Serializable {

    @NonNull
    private final String account;

    @NonNull
    private final RoutingMode mode;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoutingProfile(@NonNull RoutingMode routingMode, @NonNull String str) {
        this.mode = routingMode;
        this.account = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoutingProfile routingProfile = (RoutingProfile) obj;
        return Objects.equals(this.mode, routingProfile.mode) && Objects.equals(this.account, routingProfile.account);
    }

    @NonNull
    public String getAccount() {
        return this.account;
    }

    @NonNull
    public RoutingMode getMode() {
        return this.mode;
    }

    public int hashCode() {
        return Objects.hash(this.mode, this.account);
    }

    public String toString() {
        return "[mode: " + RecordUtils.fieldToString(this.mode) + ", account: " + RecordUtils.fieldToString(this.account) + "]";
    }
}
