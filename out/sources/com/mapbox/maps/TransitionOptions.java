package com.mapbox.maps;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class TransitionOptions implements Serializable {

    @Nullable
    private final Long delay;

    @Nullable
    private final Long duration;

    @Nullable
    private final Boolean enablePlacementTransitions;

    public static final class Builder {

        @Nullable
        private Long delay;

        @Nullable
        private Long duration;

        @Nullable
        private Boolean enablePlacementTransitions;

        public TransitionOptions build() {
            return new TransitionOptions(this.duration, this.delay, this.enablePlacementTransitions);
        }

        public Builder delay(@Nullable Long l6) {
            this.delay = l6;
            return this;
        }

        public Builder duration(@Nullable Long l6) {
            this.duration = l6;
            return this;
        }

        public Builder enablePlacementTransitions(@Nullable Boolean bool) {
            this.enablePlacementTransitions = bool;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TransitionOptions.class != obj.getClass()) {
            return false;
        }
        TransitionOptions transitionOptions = (TransitionOptions) obj;
        return Objects.equals(this.duration, transitionOptions.duration) && Objects.equals(this.delay, transitionOptions.delay) && Objects.equals(this.enablePlacementTransitions, transitionOptions.enablePlacementTransitions);
    }

    @Nullable
    public Long getDelay() {
        return this.delay;
    }

    @Nullable
    public Long getDuration() {
        return this.duration;
    }

    @Nullable
    public Boolean getEnablePlacementTransitions() {
        return this.enablePlacementTransitions;
    }

    public int hashCode() {
        return Objects.hash(this.duration, this.delay, this.enablePlacementTransitions);
    }

    public Builder toBuilder() {
        return new Builder().duration(this.duration).delay(this.delay).enablePlacementTransitions(this.enablePlacementTransitions);
    }

    public String toString() {
        return "[duration: " + RecordUtils.fieldToString(this.duration) + ", delay: " + RecordUtils.fieldToString(this.delay) + ", enablePlacementTransitions: " + RecordUtils.fieldToString(this.enablePlacementTransitions) + "]";
    }

    private TransitionOptions(@Nullable Long l6, @Nullable Long l7, @Nullable Boolean bool) {
        this.duration = l6;
        this.delay = l7;
        this.enablePlacementTransitions = bool;
    }
}
