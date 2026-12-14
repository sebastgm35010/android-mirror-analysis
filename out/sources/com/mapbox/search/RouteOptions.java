package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Reserved(flags = {Reserved.Flags.SBS})
@Parcelize
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0019\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/RouteOptions;", "Landroid/os/Parcelable;", PlaceTypes.ROUTE, "", "Lcom/mapbox/geojson/Point;", "deviation", "Lcom/mapbox/search/RouteOptions$Deviation;", "(Ljava/util/List;Lcom/mapbox/search/RouteOptions$Deviation;)V", "getDeviation", "()Lcom/mapbox/search/RouteOptions$Deviation;", "getRoute", "()Ljava/util/List;", "timeDeviationMinutes", "", "getTimeDeviationMinutes$mapbox_search_android_ndk27_release", "()D", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Deviation", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RouteOptions> CREATOR = new Creator();

    @NotNull
    private final Deviation deviation;

    @NotNull
    private final List<Point> route;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RouteOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RouteOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            int i7 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList.add(parcel.readSerializable());
            }
            return new RouteOptions(arrayList, (Deviation) parcel.readParcelable(RouteOptions.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RouteOptions[] newArray(int i7) {
            return new RouteOptions[i7];
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/mapbox/search/RouteOptions$Deviation;", "Landroid/os/Parcelable;", "()V", "sarType", "Lcom/mapbox/search/RouteOptions$Deviation$SarType;", "getSarType", "()Lcom/mapbox/search/RouteOptions$Deviation$SarType;", "SarType", "Time", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Reserved(flags = {Reserved.Flags.SBS})
    public static abstract class Deviation implements Parcelable {

        @Parcelize
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/RouteOptions$Deviation$SarType;", "Landroid/os/Parcelable;", "rawName", "", "(Ljava/lang/String;)V", "getRawName", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        @Reserved(flags = {Reserved.Flags.SBS})
        public static final class SarType implements Parcelable {

            @NotNull
            private final String rawName;

            @NotNull
            public static final Parcelable.Creator<SarType> CREATOR = new Creator();

            @JvmField
            @NotNull
            public static final SarType ISOCHROME = new SarType("isochrone");

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SarType> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final SarType createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new SarType(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final SarType[] newArray(int i7) {
                    return new SarType[i7];
                }
            }

            public SarType(@NotNull String rawName) {
                Intrinsics.j(rawName, "rawName");
                this.rawName = rawName;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!Intrinsics.e(SarType.class, other == null ? null : other.getClass())) {
                    return false;
                }
                if (other != null) {
                    return Intrinsics.e(this.rawName, ((SarType) other).rawName);
                }
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.RouteOptions.Deviation.SarType");
            }

            @NotNull
            public final String getRawName() {
                return this.rawName;
            }

            public int hashCode() {
                return this.rawName.hashCode();
            }

            @NotNull
            public String toString() {
                return "SarType(rawName='" + this.rawName + "')";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(@NotNull Parcel parcel, int flags) {
                Intrinsics.j(parcel, "out");
                parcel.writeString(this.rawName);
            }
        }

        @Parcelize
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/mapbox/search/RouteOptions$Deviation$Time;", "Lcom/mapbox/search/RouteOptions$Deviation;", EasyDriveProp.VALUE, "", "unit", "Ljava/util/concurrent/TimeUnit;", "sarType", "Lcom/mapbox/search/RouteOptions$Deviation$SarType;", "(JLjava/util/concurrent/TimeUnit;Lcom/mapbox/search/RouteOptions$Deviation$SarType;)V", "getSarType", "()Lcom/mapbox/search/RouteOptions$Deviation$SarType;", "getUnit", "()Ljava/util/concurrent/TimeUnit;", "getValue", "()J", "describeContents", "", "equals", "", "other", "", "hashCode", "preciseDeviationInMinutes", "", "preciseDeviationInMinutes$mapbox_search_android_ndk27_release", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        @Reserved(flags = {Reserved.Flags.SBS})
        public static final class Time extends Deviation {

            @Nullable
            private final SarType sarType;

            @NotNull
            private final TimeUnit unit;
            private final long value;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            public static final Parcelable.Creator<Time> CREATOR = new Creator();

            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/search/RouteOptions$Deviation$Time$Companion;", "", "()V", "fromMinutes", "Lcom/mapbox/search/RouteOptions$Deviation$Time;", "minutes", "", "sarType", "Lcom/mapbox/search/RouteOptions$Deviation$SarType;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final /* synthetic */ Time fromMinutes(double minutes, SarType sarType) {
                    return Math.floor(minutes) == minutes ? new Time((long) minutes, TimeUnit.MINUTES, sarType) : new Time((long) (minutes * TimeUnit.MINUTES.toNanos(1L)), TimeUnit.NANOSECONDS, sarType);
                }

                private Companion() {
                }
            }

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Time> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Time createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new Time(parcel.readLong(), TimeUnit.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : SarType.CREATOR.createFromParcel(parcel));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Time[] newArray(int i7) {
                    return new Time[i7];
                }
            }

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[TimeUnit.values().length];
                    iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
                    iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
                    iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
                    iArr[TimeUnit.SECONDS.ordinal()] = 4;
                    iArr[TimeUnit.MINUTES.ordinal()] = 5;
                    iArr[TimeUnit.HOURS.ordinal()] = 6;
                    iArr[TimeUnit.DAYS.ordinal()] = 7;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Time(long j7, @NotNull TimeUnit unit) {
                this(j7, unit, null, 4, null);
                Intrinsics.j(unit, "unit");
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!Intrinsics.e(Time.class, other == null ? null : other.getClass())) {
                    return false;
                }
                if (other == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.RouteOptions.Deviation.Time");
                }
                Time time = (Time) other;
                return this.value == time.value && this.unit == time.unit && Intrinsics.e(getSarType(), time.getSarType());
            }

            @Override // com.mapbox.search.RouteOptions.Deviation
            @Nullable
            public SarType getSarType() {
                return this.sarType;
            }

            @NotNull
            public final TimeUnit getUnit() {
                return this.unit;
            }

            public final long getValue() {
                return this.value;
            }

            public int hashCode() {
                int iHashCode = ((Long.hashCode(this.value) * 31) + this.unit.hashCode()) * 31;
                SarType sarType = getSarType();
                return iHashCode + (sarType == null ? 0 : sarType.hashCode());
            }

            public final /* synthetic */ double preciseDeviationInMinutes$mapbox_search_android_ndk27_release() {
                double d7;
                long nanos;
                switch (WhenMappings.$EnumSwitchMapping$0[this.unit.ordinal()]) {
                    case 1:
                        d7 = this.value;
                        nanos = TimeUnit.MINUTES.toNanos(1L);
                        break;
                    case 2:
                        d7 = this.value;
                        nanos = TimeUnit.MINUTES.toMicros(1L);
                        break;
                    case 3:
                        d7 = this.value;
                        nanos = TimeUnit.MINUTES.toMillis(1L);
                        break;
                    case 4:
                        d7 = this.value;
                        nanos = TimeUnit.MINUTES.toSeconds(1L);
                        break;
                    case 5:
                    case 6:
                    case 7:
                        return this.unit.toMinutes(this.value);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return d7 / nanos;
            }

            @NotNull
            public String toString() {
                return "Time(value=" + this.value + ", unit=" + this.unit + ", sarType=" + getSarType() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(@NotNull Parcel parcel, int flags) {
                Intrinsics.j(parcel, "out");
                parcel.writeLong(this.value);
                parcel.writeString(this.unit.name());
                SarType sarType = this.sarType;
                if (sarType == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    sarType.writeToParcel(parcel, flags);
                }
            }

            public /* synthetic */ Time(long j7, TimeUnit timeUnit, SarType sarType, int i7, DefaultConstructorMarker defaultConstructorMarker) {
                this(j7, timeUnit, (i7 & 4) != 0 ? SarType.ISOCHROME : sarType);
            }

            @JvmOverloads
            public Time(long j7, @NotNull TimeUnit unit, @Nullable SarType sarType) {
                Intrinsics.j(unit, "unit");
                this.value = j7;
                this.unit = unit;
                this.sarType = sarType;
            }
        }

        @Nullable
        public abstract SarType getSarType();
    }

    public RouteOptions(@NotNull List<Point> route, @NotNull Deviation deviation) {
        Intrinsics.j(route, "route");
        Intrinsics.j(deviation, "deviation");
        this.route = route;
        this.deviation = deviation;
        if (!(route.size() > 1)) {
            throw new IllegalArgumentException("Route should contain at least 2 points!".toString());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.RouteOptions");
        }
        RouteOptions routeOptions = (RouteOptions) other;
        return Intrinsics.e(this.route, routeOptions.route) && Intrinsics.e(this.deviation, routeOptions.deviation);
    }

    @NotNull
    public final Deviation getDeviation() {
        return this.deviation;
    }

    @NotNull
    public final List<Point> getRoute() {
        return this.route;
    }

    public final /* synthetic */ double getTimeDeviationMinutes$mapbox_search_android_ndk27_release() {
        String simpleName;
        Deviation deviation = this.deviation;
        if (deviation instanceof Deviation.Time) {
            return ((Deviation.Time) deviation).preciseDeviationInMinutes$mapbox_search_android_ndk27_release();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown Deviation subclass: ");
        Class<?> cls = this.deviation.getClass();
        if (cls.isAnonymousClass()) {
            simpleName = cls.getName();
            Intrinsics.i(simpleName, "{\n        name\n    }");
        } else {
            simpleName = cls.getSimpleName();
            Intrinsics.i(simpleName, "{\n        simpleName\n    }");
        }
        sb.append(simpleName);
        sb.append('.');
        throw new IllegalStateException(sb.toString().toString());
    }

    public int hashCode() {
        return (this.route.hashCode() * 31) + this.deviation.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteOptions(route=" + this.route + ", deviation=" + this.deviation + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        List<Point> list = this.route;
        parcel.writeInt(list.size());
        Iterator<Point> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeSerializable(it.next());
        }
        parcel.writeParcelable(this.deviation, flags);
    }
}
