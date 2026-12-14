package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class NavigatorConfig implements Serializable {

    @Nullable
    private Float avoidManeuverSeconds;

    @Nullable
    private ElectronicHorizonOptions electronicHorizonOptions;

    @Nullable
    private IncidentsOptions incidentsOptions;

    @Nullable
    private Boolean noSignalSimulationEnabled;

    @Nullable
    private PollingConfig polling;

    @Nullable
    private Boolean useSensors;

    @Nullable
    private Float voiceInstructionThreshold;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public NavigatorConfig(@Nullable Float f7, @Nullable ElectronicHorizonOptions electronicHorizonOptions, @Nullable PollingConfig pollingConfig, @Nullable IncidentsOptions incidentsOptions, @Nullable Boolean bool, @Nullable Float f8, @Nullable Boolean bool2) {
        this.voiceInstructionThreshold = f7;
        this.electronicHorizonOptions = electronicHorizonOptions;
        this.polling = pollingConfig;
        this.incidentsOptions = incidentsOptions;
        this.noSignalSimulationEnabled = bool;
        this.avoidManeuverSeconds = f8;
        this.useSensors = bool2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NavigatorConfig navigatorConfig = (NavigatorConfig) obj;
        return Objects.equals(this.voiceInstructionThreshold, navigatorConfig.voiceInstructionThreshold) && Objects.equals(this.electronicHorizonOptions, navigatorConfig.electronicHorizonOptions) && Objects.equals(this.polling, navigatorConfig.polling) && Objects.equals(this.incidentsOptions, navigatorConfig.incidentsOptions) && Objects.equals(this.noSignalSimulationEnabled, navigatorConfig.noSignalSimulationEnabled) && Objects.equals(this.avoidManeuverSeconds, navigatorConfig.avoidManeuverSeconds) && Objects.equals(this.useSensors, navigatorConfig.useSensors);
    }

    @Nullable
    public Float getAvoidManeuverSeconds() {
        return this.avoidManeuverSeconds;
    }

    @Nullable
    public ElectronicHorizonOptions getElectronicHorizonOptions() {
        return this.electronicHorizonOptions;
    }

    @Nullable
    public IncidentsOptions getIncidentsOptions() {
        return this.incidentsOptions;
    }

    @Nullable
    public Boolean getNoSignalSimulationEnabled() {
        return this.noSignalSimulationEnabled;
    }

    @Nullable
    public PollingConfig getPolling() {
        return this.polling;
    }

    @Nullable
    public Boolean getUseSensors() {
        return this.useSensors;
    }

    @Nullable
    public Float getVoiceInstructionThreshold() {
        return this.voiceInstructionThreshold;
    }

    public int hashCode() {
        return Objects.hash(this.voiceInstructionThreshold, this.electronicHorizonOptions, this.polling, this.incidentsOptions, this.noSignalSimulationEnabled, this.avoidManeuverSeconds, this.useSensors);
    }

    public void setAvoidManeuverSeconds(@Nullable Float f7) {
        this.avoidManeuverSeconds = f7;
    }

    public void setElectronicHorizonOptions(@Nullable ElectronicHorizonOptions electronicHorizonOptions) {
        this.electronicHorizonOptions = electronicHorizonOptions;
    }

    public void setIncidentsOptions(@Nullable IncidentsOptions incidentsOptions) {
        this.incidentsOptions = incidentsOptions;
    }

    public void setNoSignalSimulationEnabled(@Nullable Boolean bool) {
        this.noSignalSimulationEnabled = bool;
    }

    public void setPolling(@Nullable PollingConfig pollingConfig) {
        this.polling = pollingConfig;
    }

    public void setUseSensors(@Nullable Boolean bool) {
        this.useSensors = bool;
    }

    public void setVoiceInstructionThreshold(@Nullable Float f7) {
        this.voiceInstructionThreshold = f7;
    }

    public String toString() {
        return "[voiceInstructionThreshold: " + RecordUtils.fieldToString(this.voiceInstructionThreshold) + ", electronicHorizonOptions: " + RecordUtils.fieldToString(this.electronicHorizonOptions) + ", polling: " + RecordUtils.fieldToString(this.polling) + ", incidentsOptions: " + RecordUtils.fieldToString(this.incidentsOptions) + ", noSignalSimulationEnabled: " + RecordUtils.fieldToString(this.noSignalSimulationEnabled) + ", avoidManeuverSeconds: " + RecordUtils.fieldToString(this.avoidManeuverSeconds) + ", useSensors: " + RecordUtils.fieldToString(this.useSensors) + "]";
    }
}
