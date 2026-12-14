package com.mapbox.search.utils.serialization;

import com.google.gson.annotations.SerializedName;
import com.mapbox.search.common.metadata.OpenHours;
import com.mapbox.search.common.metadata.OpenPeriod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \u00112\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0011B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/utils/serialization/OpenHoursDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/common/metadata/OpenHours;", "mode", "Lcom/mapbox/search/utils/serialization/OpenModeDAO;", "periods", "", "Lcom/mapbox/search/utils/serialization/OpenPeriodDAO;", "(Lcom/mapbox/search/utils/serialization/OpenModeDAO;Ljava/util/List;)V", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getMode", "()Lcom/mapbox/search/utils/serialization/OpenModeDAO;", "getPeriods", "()Ljava/util/List;", "createData", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OpenHoursDAO implements DataAccessObject<OpenHours> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("mode")
    @Nullable
    private final OpenModeDAO mode;

    @SerializedName("periods")
    @Nullable
    private final List<OpenPeriodDAO> periods;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/OpenHoursDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/OpenHoursDAO;", "type", "Lcom/mapbox/search/common/metadata/OpenHours;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final OpenHoursDAO create(@Nullable OpenHours type) {
            if (type == null) {
                return null;
            }
            OpenHours.Scheduled scheduled = type instanceof OpenHours.Scheduled ? (OpenHours.Scheduled) type : null;
            List<OpenPeriod> periods = scheduled != null ? scheduled.getPeriods() : null;
            if (periods == null) {
                periods = f.k();
            }
            OpenModeDAO openModeDAOCreate = OpenModeDAO.INSTANCE.create(type);
            List<OpenPeriod> list = periods;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(OpenPeriodDAO.INSTANCE.create((OpenPeriod) it.next()));
            }
            return new OpenHoursDAO(openModeDAOCreate, arrayList);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OpenModeDAO.values().length];
            iArr[OpenModeDAO.ALWAYS_OPEN.ordinal()] = 1;
            iArr[OpenModeDAO.TEMPORARILY_CLOSED.ordinal()] = 2;
            iArr[OpenModeDAO.PERMANENTLY_CLOSED.ordinal()] = 3;
            iArr[OpenModeDAO.SCHEDULED.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OpenHoursDAO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final OpenModeDAO getMode() {
        return this.mode;
    }

    @Nullable
    public final List<OpenPeriodDAO> getPeriods() {
        return this.periods;
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        ArrayList arrayList;
        OpenModeDAO openModeDAO = this.mode;
        if (openModeDAO != null) {
            int i7 = openModeDAO == null ? -1 : WhenMappings.$EnumSwitchMapping$0[openModeDAO.ordinal()];
            if (i7 == 1 || i7 == 2 || i7 == 3) {
                return true;
            }
            if (i7 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            List<OpenPeriodDAO> list = this.periods;
            if (list == null) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((OpenPeriodDAO) obj).isValid()) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public OpenHoursDAO(@Nullable OpenModeDAO openModeDAO, @Nullable List<OpenPeriodDAO> list) {
        this.mode = openModeDAO;
        this.periods = list;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public OpenHours createData() {
        ArrayList arrayList;
        OpenModeDAO openModeDAO = this.mode;
        Intrinsics.g(openModeDAO);
        int i7 = WhenMappings.$EnumSwitchMapping$0[openModeDAO.ordinal()];
        if (i7 == 1) {
            return OpenHours.AlwaysOpen.INSTANCE;
        }
        if (i7 == 2) {
            return OpenHours.TemporaryClosed.INSTANCE;
        }
        if (i7 == 3) {
            return OpenHours.PermanentlyClosed.INSTANCE;
        }
        if (i7 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        List<OpenPeriodDAO> list = this.periods;
        if (list == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((OpenPeriodDAO) obj).isValid()) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(g.v(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((OpenPeriodDAO) it.next()).createData());
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            throw new IllegalStateException("OpenHours.periods must not be empty".toString());
        }
        return new OpenHours.Scheduled(arrayList);
    }

    public /* synthetic */ OpenHoursDAO(OpenModeDAO openModeDAO, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : openModeDAO, (i7 & 2) != 0 ? null : list);
    }
}
