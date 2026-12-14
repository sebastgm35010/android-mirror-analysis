package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MovementInfo implements Serializable {

    @NonNull
    private final HashMap<MovementMode, Integer> movementMode;

    @NonNull
    private final MovementModeProvider movementProvider;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MovementInfo(@NonNull HashMap<MovementMode, Integer> map, @NonNull MovementModeProvider movementModeProvider) {
        this.movementMode = map;
        this.movementProvider = movementModeProvider;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MovementInfo movementInfo = (MovementInfo) obj;
        return Objects.equals(this.movementMode, movementInfo.movementMode) && Objects.equals(this.movementProvider, movementInfo.movementProvider);
    }

    @NonNull
    public HashMap<MovementMode, Integer> getMovementMode() {
        return this.movementMode;
    }

    @NonNull
    public MovementModeProvider getMovementProvider() {
        return this.movementProvider;
    }

    public int hashCode() {
        return Objects.hash(this.movementMode, this.movementProvider);
    }

    public String toString() {
        return "[movementMode: " + RecordUtils.fieldToString(this.movementMode) + ", movementProvider: " + RecordUtils.fieldToString(this.movementProvider) + "]";
    }
}
