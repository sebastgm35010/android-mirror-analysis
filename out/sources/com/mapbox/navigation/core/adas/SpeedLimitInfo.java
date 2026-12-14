package com.mapbox.navigation.core.adas;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import com.mapbox.navigator.SpeedLimitRestriction;
import com.mapbox.navigator.SpeedLimitUnit;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitInfo, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitInfo;", "", EasyDriveProp.VALUE, "", "speedUnit", "Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "speedLimitType", "restriction", "Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction;", "(ILcom/mapbox/navigation/base/speed/model/SpeedUnit;ILcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction;)V", "getRestriction", "()Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction;", "getSpeedLimitType", "()I", "getSpeedUnit", "()Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "getValue", "equals", "", "other", "hashCode", "toString", "", "Companion", "SpeedLimitType", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class SpeedLimitInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final SpeedLimitRestriction restriction;

    /* JADX INFO: renamed from: speedLimitType, reason: from kotlin metadata and from toString */
    private final int speedLimitInfoType;

    @NotNull
    private final SpeedUnit speedUnit;
    private final int value;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitInfo$Companion, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0003¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitInfo$Companion;", "", "()V", "createFromNativeObject", "Lcom/mapbox/navigation/core/adas/AdasSpeedLimitInfo;", "nativeObj", "Lcom/mapbox/navigator/SpeedLimitInfo;", "createSpeedLimitType", "", "Lcom/mapbox/navigator/SpeedLimitType;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitInfo$Companion$WhenMappings */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[SpeedLimitUnit.values().length];
                iArr[SpeedLimitUnit.KILOMETRES_PER_HOUR.ordinal()] = 1;
                iArr[SpeedLimitUnit.MILES_PER_HOUR.ordinal()] = 2;
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[com.mapbox.navigator.SpeedLimitType.values().length];
                iArr2[com.mapbox.navigator.SpeedLimitType.IMPLICIT.ordinal()] = 1;
                iArr2[com.mapbox.navigator.SpeedLimitType.EXPLICIT.ordinal()] = 2;
                iArr2[com.mapbox.navigator.SpeedLimitType.PROLONGED.ordinal()] = 3;
                iArr2[com.mapbox.navigator.SpeedLimitType.UNKNOWN.ordinal()] = 4;
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SpeedLimitType.Type
        private final /* synthetic */ int createSpeedLimitType(com.mapbox.navigator.SpeedLimitType nativeObj) {
            int i7 = WhenMappings.$EnumSwitchMapping$1[nativeObj.ordinal()];
            if (i7 == 1) {
                return 0;
            }
            if (i7 == 2) {
                return 1;
            }
            if (i7 == 3) {
                return 2;
            }
            if (i7 == 4) {
                return 3;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final /* synthetic */ SpeedLimitInfo createFromNativeObject(com.mapbox.navigator.SpeedLimitInfo nativeObj) {
            SpeedUnit speedUnit;
            Intrinsics.j(nativeObj, "nativeObj");
            int i7 = WhenMappings.$EnumSwitchMapping$0[nativeObj.getUnit().ordinal()];
            if (i7 == 1) {
                speedUnit = SpeedUnit.KILOMETERS_PER_HOUR;
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                speedUnit = SpeedUnit.MILES_PER_HOUR;
            }
            SpeedUnit speedUnit2 = speedUnit;
            int value = nativeObj.getValue();
            com.mapbox.navigator.SpeedLimitType type = nativeObj.getType();
            Intrinsics.i(type, "nativeObj.type");
            int iCreateSpeedLimitType = createSpeedLimitType(type);
            SpeedLimitRestriction.Companion companion = SpeedLimitRestriction.INSTANCE;
            SpeedLimitRestriction restriction = nativeObj.getRestriction();
            Intrinsics.i(restriction, "nativeObj.restriction");
            return new SpeedLimitInfo(value, speedUnit2, iCreateSpeedLimitType, companion.createFromNativeObject(restriction), null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitInfo$SpeedLimitType */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitInfo$SpeedLimitType;", "", "()V", "EXPLICIT", "", "IMPLICIT", "PROLONGED", GrsBaseInfo.CountryCodeSource.UNKNOWN, "Type", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SpeedLimitType {
        public static final int EXPLICIT = 1;
        public static final int IMPLICIT = 0;

        @NotNull
        public static final SpeedLimitType INSTANCE = new SpeedLimitType();
        public static final int PROLONGED = 2;
        public static final int UNKNOWN = 3;

        /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitInfo$SpeedLimitType$Type */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitInfo$SpeedLimitType$Type;", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        @Retention(RetentionPolicy.CLASS)
        @kotlin.annotation.Retention(AnnotationRetention.BINARY)
        public @interface Type {
        }

        private SpeedLimitType() {
        }
    }

    public /* synthetic */ SpeedLimitInfo(int i7, SpeedUnit speedUnit, int i8, SpeedLimitRestriction speedLimitRestriction, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, speedUnit, i8, speedLimitRestriction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SpeedLimitInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasSpeedLimitInfo");
        }
        SpeedLimitInfo speedLimitInfo = (SpeedLimitInfo) other;
        if (this.value == speedLimitInfo.value && this.speedUnit == speedLimitInfo.speedUnit && this.speedLimitInfoType == speedLimitInfo.speedLimitInfoType) {
            return Intrinsics.e(this.restriction, speedLimitInfo.restriction);
        }
        return false;
    }

    @NotNull
    public final SpeedLimitRestriction getRestriction() {
        return this.restriction;
    }

    /* JADX INFO: renamed from: getSpeedLimitType, reason: from getter */
    public final int getSpeedLimitInfoType() {
        return this.speedLimitInfoType;
    }

    @NotNull
    public final SpeedUnit getSpeedUnit() {
        return this.speedUnit;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((this.value * 31) + this.speedUnit.hashCode()) * 31) + Integer.hashCode(this.speedLimitInfoType)) * 31) + this.restriction.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpeedLimitInfo(value=" + this.value + ", speedUnit=" + this.speedUnit + ", speedLimitInfoType=" + this.speedLimitInfoType + ", restriction=" + this.restriction + ')';
    }

    private SpeedLimitInfo(int i7, SpeedUnit speedUnit, @SpeedLimitType.Type int i8, SpeedLimitRestriction speedLimitRestriction) {
        this.value = i7;
        this.speedUnit = speedUnit;
        this.speedLimitInfoType = i8;
        this.restriction = speedLimitRestriction;
    }
}
