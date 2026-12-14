package com.mapbox.search.common.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/common/metadata/OpenHours;", "Landroid/os/Parcelable;", "()V", "AlwaysOpen", "PermanentlyClosed", "Scheduled", "TemporaryClosed", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class OpenHours implements Parcelable {

    @Parcelize
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/common/metadata/OpenHours$AlwaysOpen;", "Lcom/mapbox/search/common/metadata/OpenHours;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AlwaysOpen extends OpenHours {

        @NotNull
        public static final AlwaysOpen INSTANCE = new AlwaysOpen();

        @NotNull
        public static final Parcelable.Creator<AlwaysOpen> CREATOR = new Creator();

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AlwaysOpen> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AlwaysOpen createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return AlwaysOpen.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AlwaysOpen[] newArray(int i7) {
                return new AlwaysOpen[i7];
            }
        }

        private AlwaysOpen() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/common/metadata/OpenHours$PermanentlyClosed;", "Lcom/mapbox/search/common/metadata/OpenHours;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PermanentlyClosed extends OpenHours {

        @NotNull
        public static final PermanentlyClosed INSTANCE = new PermanentlyClosed();

        @NotNull
        public static final Parcelable.Creator<PermanentlyClosed> CREATOR = new Creator();

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PermanentlyClosed> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final PermanentlyClosed createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return PermanentlyClosed.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final PermanentlyClosed[] newArray(int i7) {
                return new PermanentlyClosed[i7];
            }
        }

        private PermanentlyClosed() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\tHÖ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/common/metadata/OpenHours$Scheduled;", "Lcom/mapbox/search/common/metadata/OpenHours;", "periods", "", "Lcom/mapbox/search/common/metadata/OpenPeriod;", "(Ljava/util/List;)V", "getPeriods", "()Ljava/util/List;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Scheduled extends OpenHours {

        @NotNull
        public static final Parcelable.Creator<Scheduled> CREATOR = new Creator();

        @NotNull
        private final List<OpenPeriod> periods;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Scheduled> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Scheduled createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                int i7 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(OpenPeriod.CREATOR.createFromParcel(parcel));
                }
                return new Scheduled(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Scheduled[] newArray(int i7) {
                return new Scheduled[i7];
            }
        }

        public Scheduled(@NotNull List<OpenPeriod> periods) {
            Intrinsics.j(periods, "periods");
            this.periods = periods;
            if (!(!periods.isEmpty())) {
                throw new IllegalArgumentException("List of time periods should not be empty!".toString());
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
            if (!Intrinsics.e(Scheduled.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.periods, ((Scheduled) other).periods);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.metadata.OpenHours.Scheduled");
        }

        @NotNull
        public final List<OpenPeriod> getPeriods() {
            return this.periods;
        }

        public int hashCode() {
            return this.periods.hashCode();
        }

        @NotNull
        public String toString() {
            return "Scheduled(periods=" + this.periods + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            List<OpenPeriod> list = this.periods;
            parcel.writeInt(list.size());
            Iterator<OpenPeriod> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/common/metadata/OpenHours$TemporaryClosed;", "Lcom/mapbox/search/common/metadata/OpenHours;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class TemporaryClosed extends OpenHours {

        @NotNull
        public static final TemporaryClosed INSTANCE = new TemporaryClosed();

        @NotNull
        public static final Parcelable.Creator<TemporaryClosed> CREATOR = new Creator();

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TemporaryClosed> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final TemporaryClosed createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return TemporaryClosed.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final TemporaryClosed[] newArray(int i7) {
                return new TemporaryClosed[i7];
            }
        }

        private TemporaryClosed() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeInt(1);
        }
    }
}
