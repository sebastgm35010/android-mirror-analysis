package com.mapbox.search.utils.serialization;

import com.mapbox.search.common.metadata.WeekDay;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/utils/serialization/WeekDayDAO;", "", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/common/metadata/WeekDay;", "(Ljava/lang/String;I)V", SDKConfigParams.KEY_IS_VALID, "", "()Z", "createData", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum WeekDayDAO implements DataAccessObject<WeekDay> {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/WeekDayDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/WeekDayDAO;", "type", "Lcom/mapbox/search/common/metadata/WeekDay;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WeekDay.values().length];
                iArr[WeekDay.MONDAY.ordinal()] = 1;
                iArr[WeekDay.TUESDAY.ordinal()] = 2;
                iArr[WeekDay.WEDNESDAY.ordinal()] = 3;
                iArr[WeekDay.THURSDAY.ordinal()] = 4;
                iArr[WeekDay.FRIDAY.ordinal()] = 5;
                iArr[WeekDay.SATURDAY.ordinal()] = 6;
                iArr[WeekDay.SUNDAY.ordinal()] = 7;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WeekDayDAO create(@NotNull WeekDay type) {
            Intrinsics.j(type, "type");
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    return WeekDayDAO.MONDAY;
                case 2:
                    return WeekDayDAO.TUESDAY;
                case 3:
                    return WeekDayDAO.WEDNESDAY;
                case 4:
                    return WeekDayDAO.THURSDAY;
                case 5:
                    return WeekDayDAO.FRIDAY;
                case 6:
                    return WeekDayDAO.SATURDAY;
                case 7:
                    return WeekDayDAO.SUNDAY;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WeekDayDAO.values().length];
            iArr[WeekDayDAO.MONDAY.ordinal()] = 1;
            iArr[WeekDayDAO.TUESDAY.ordinal()] = 2;
            iArr[WeekDayDAO.WEDNESDAY.ordinal()] = 3;
            iArr[WeekDayDAO.THURSDAY.ordinal()] = 4;
            iArr[WeekDayDAO.FRIDAY.ordinal()] = 5;
            iArr[WeekDayDAO.SATURDAY.ordinal()] = 6;
            iArr[WeekDayDAO.SUNDAY.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public WeekDay createData() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return WeekDay.MONDAY;
            case 2:
                return WeekDay.TUESDAY;
            case 3:
                return WeekDay.WEDNESDAY;
            case 4:
                return WeekDay.THURSDAY;
            case 5:
                return WeekDay.FRIDAY;
            case 6:
                return WeekDay.SATURDAY;
            case 7:
                return WeekDay.SUNDAY;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
