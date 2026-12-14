package com.mapbox.search.utils.serialization;

import com.google.gson.annotations.SerializedName;
import com.mapbox.search.common.metadata.OpenPeriod;
import com.mapbox.search.common.metadata.WeekDay;
import com.mapbox.search.common.metadata.WeekTimestamp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0002H\u0016R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\rR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0016\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/utils/serialization/OpenPeriodDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/common/metadata/OpenPeriod;", "openWeekDay", "Lcom/mapbox/search/utils/serialization/WeekDayDAO;", "openHour", "", "openMinute", "closedWeekDay", "closedHour", "closedMinute", "(Lcom/mapbox/search/utils/serialization/WeekDayDAO;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/mapbox/search/utils/serialization/WeekDayDAO;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getClosedHour", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClosedMinute", "getClosedWeekDay", "()Lcom/mapbox/search/utils/serialization/WeekDayDAO;", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getOpenHour", "getOpenMinute", "getOpenWeekDay", "createData", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OpenPeriodDAO implements DataAccessObject<OpenPeriod> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("closedHour")
    @Nullable
    private final Integer closedHour;

    @SerializedName("closedMinute")
    @Nullable
    private final Integer closedMinute;

    @SerializedName("closedWeekDay")
    @Nullable
    private final WeekDayDAO closedWeekDay;

    @SerializedName("openHour")
    @Nullable
    private final Integer openHour;

    @SerializedName("openMinute")
    @Nullable
    private final Integer openMinute;

    @SerializedName("openWeekDay")
    @Nullable
    private final WeekDayDAO openWeekDay;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/OpenPeriodDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/OpenPeriodDAO;", "openPeriod", "Lcom/mapbox/search/common/metadata/OpenPeriod;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OpenPeriodDAO create(@NotNull OpenPeriod openPeriod) {
            Intrinsics.j(openPeriod, "openPeriod");
            WeekDayDAO.Companion companion = WeekDayDAO.INSTANCE;
            return new OpenPeriodDAO(companion.create(openPeriod.getOpen().getDay()), Integer.valueOf(openPeriod.getOpen().getHour()), Integer.valueOf(openPeriod.getOpen().getMinute()), companion.create(openPeriod.getClosed().getDay()), Integer.valueOf(openPeriod.getClosed().getHour()), Integer.valueOf(openPeriod.getClosed().getMinute()));
        }

        private Companion() {
        }
    }

    public OpenPeriodDAO() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Nullable
    public final Integer getClosedHour() {
        return this.closedHour;
    }

    @Nullable
    public final Integer getClosedMinute() {
        return this.closedMinute;
    }

    @Nullable
    public final WeekDayDAO getClosedWeekDay() {
        return this.closedWeekDay;
    }

    @Nullable
    public final Integer getOpenHour() {
        return this.openHour;
    }

    @Nullable
    public final Integer getOpenMinute() {
        return this.openMinute;
    }

    @Nullable
    public final WeekDayDAO getOpenWeekDay() {
        return this.openWeekDay;
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        return (this.openWeekDay == null || this.openHour == null || this.openMinute == null || this.closedWeekDay == null || this.closedHour == null || this.closedMinute == null) ? false : true;
    }

    public OpenPeriodDAO(@Nullable WeekDayDAO weekDayDAO, @Nullable Integer num, @Nullable Integer num2, @Nullable WeekDayDAO weekDayDAO2, @Nullable Integer num3, @Nullable Integer num4) {
        this.openWeekDay = weekDayDAO;
        this.openHour = num;
        this.openMinute = num2;
        this.closedWeekDay = weekDayDAO2;
        this.closedHour = num3;
        this.closedMinute = num4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public OpenPeriod createData() {
        WeekDayDAO weekDayDAO = this.openWeekDay;
        Intrinsics.g(weekDayDAO);
        WeekDay weekDayCreateData = weekDayDAO.createData();
        Integer num = this.openHour;
        Intrinsics.g(num);
        int iIntValue = num.intValue();
        Integer num2 = this.openMinute;
        Intrinsics.g(num2);
        WeekTimestamp weekTimestamp = new WeekTimestamp(weekDayCreateData, iIntValue, num2.intValue());
        WeekDayDAO weekDayDAO2 = this.closedWeekDay;
        Intrinsics.g(weekDayDAO2);
        WeekDay weekDayCreateData2 = weekDayDAO2.createData();
        Integer num3 = this.closedHour;
        Intrinsics.g(num3);
        int iIntValue2 = num3.intValue();
        Integer num4 = this.closedMinute;
        Intrinsics.g(num4);
        return new OpenPeriod(weekTimestamp, new WeekTimestamp(weekDayCreateData2, iIntValue2, num4.intValue()));
    }

    public /* synthetic */ OpenPeriodDAO(WeekDayDAO weekDayDAO, Integer num, Integer num2, WeekDayDAO weekDayDAO2, Integer num3, Integer num4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : weekDayDAO, (i7 & 2) != 0 ? null : num, (i7 & 4) != 0 ? null : num2, (i7 & 8) != 0 ? null : weekDayDAO2, (i7 & 16) != 0 ? null : num3, (i7 & 32) != 0 ? null : num4);
    }
}
