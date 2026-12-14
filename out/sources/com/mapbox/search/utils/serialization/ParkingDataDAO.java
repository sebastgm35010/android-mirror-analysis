package com.mapbox.search.utils.serialization;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.annotations.SerializedName;
import com.mapbox.search.common.metadata.ParkingData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/mapbox/search/utils/serialization/ParkingDataDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/common/metadata/ParkingData;", "totalCapacity", "", "reservedForDisabilities", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getReservedForDisabilities", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCapacity", "createData", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ParkingDataDAO implements DataAccessObject<ParkingData> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("reservedForDisabilities")
    @Nullable
    private final Integer reservedForDisabilities;

    @SerializedName("totalCapacity")
    @Nullable
    private final Integer totalCapacity;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/ParkingDataDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/ParkingDataDAO;", PlaceTypes.PARKING, "Lcom/mapbox/search/common/metadata/ParkingData;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final ParkingDataDAO create(@Nullable ParkingData parking) {
            if (parking == null) {
                return null;
            }
            return new ParkingDataDAO(Integer.valueOf(parking.getTotalCapacity()), Integer.valueOf(parking.getReservedForDisabilities()));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkingDataDAO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final Integer getReservedForDisabilities() {
        return this.reservedForDisabilities;
    }

    @Nullable
    public final Integer getTotalCapacity() {
        return this.totalCapacity;
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        return (this.totalCapacity == null || this.reservedForDisabilities == null) ? false : true;
    }

    public ParkingDataDAO(@Nullable Integer num, @Nullable Integer num2) {
        this.totalCapacity = num;
        this.reservedForDisabilities = num2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public ParkingData createData() {
        Integer num = this.totalCapacity;
        Intrinsics.g(num);
        int iIntValue = num.intValue();
        Integer num2 = this.reservedForDisabilities;
        Intrinsics.g(num2);
        return new ParkingData(iIntValue, num2.intValue());
    }

    public /* synthetic */ ParkingDataDAO(Integer num, Integer num2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : num, (i7 & 2) != 0 ? null : num2);
    }
}
