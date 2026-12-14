package com.mapbox.navigation.copilot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEndsType;", "", "()V", "type", "", "getType", "()Ljava/lang/String;", "ApplicationClosed", "Arrived", "CanceledManually", "VehicleParked", "Lcom/mapbox/navigation/copilot/DriveEndsType$ApplicationClosed;", "Lcom/mapbox/navigation/copilot/DriveEndsType$VehicleParked;", "Lcom/mapbox/navigation/copilot/DriveEndsType$CanceledManually;", "Lcom/mapbox/navigation/copilot/DriveEndsType$Arrived;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class DriveEndsType {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEndsType$ApplicationClosed;", "Lcom/mapbox/navigation/copilot/DriveEndsType;", "()V", "type", "", "getType", "()Ljava/lang/String;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ApplicationClosed extends DriveEndsType {

        @NotNull
        public static final ApplicationClosed INSTANCE = new ApplicationClosed();

        @NotNull
        private static final String type = "application_closed";

        private ApplicationClosed() {
            super(null);
        }

        @Override // com.mapbox.navigation.copilot.DriveEndsType
        @NotNull
        public String getType() {
            return type;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEndsType$Arrived;", "Lcom/mapbox/navigation/copilot/DriveEndsType;", "()V", "type", "", "getType", "()Ljava/lang/String;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Arrived extends DriveEndsType {

        @NotNull
        public static final Arrived INSTANCE = new Arrived();

        @NotNull
        private static final String type = "arrived";

        private Arrived() {
            super(null);
        }

        @Override // com.mapbox.navigation.copilot.DriveEndsType
        @NotNull
        public String getType() {
            return type;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEndsType$CanceledManually;", "Lcom/mapbox/navigation/copilot/DriveEndsType;", "()V", "type", "", "getType", "()Ljava/lang/String;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class CanceledManually extends DriveEndsType {

        @NotNull
        public static final CanceledManually INSTANCE = new CanceledManually();

        @NotNull
        private static final String type = "canceled_manually";

        private CanceledManually() {
            super(null);
        }

        @Override // com.mapbox.navigation.copilot.DriveEndsType
        @NotNull
        public String getType() {
            return type;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEndsType$VehicleParked;", "Lcom/mapbox/navigation/copilot/DriveEndsType;", "()V", "type", "", "getType", "()Ljava/lang/String;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class VehicleParked extends DriveEndsType {

        @NotNull
        public static final VehicleParked INSTANCE = new VehicleParked();

        @NotNull
        private static final String type = "vehicle_parked";

        private VehicleParked() {
            super(null);
        }

        @Override // com.mapbox.navigation.copilot.DriveEndsType
        @NotNull
        public String getType() {
            return type;
        }
    }

    public /* synthetic */ DriveEndsType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getType();

    private DriveEndsType() {
    }
}
