package com.mapbox.navigation.base.trip.model.roadobject.incident;

import com.umeng.analytics.AnalyticsConfig;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b)\u0018\u00002\u00020\u0001B\u0089\u0002\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00130\u0015\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010 J\u0013\u0010A\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010C\u001a\u00020\u0005H\u0016J\b\u0010D\u001a\u00020\u0003H\u0016R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010/R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R#\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010'R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b>\u00107R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@¨\u0006E"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/incident/IncidentInfo;", "", "id", "", "type", "", "impact", "congestion", "Lcom/mapbox/navigation/base/trip/model/roadobject/incident/IncidentCongestion;", "isClosed", "", "creationTime", "Ljava/util/Date;", AnalyticsConfig.RTD_START_TIME, "endTime", "description", "subType", "subTypeDescription", "alertcCodes", "", "trafficCodes", "", "countryCodeAlpha2", "countryCodeAlpha3", "lanesBlocked", "longDescription", "lanesClearDesc", "numLanesBlocked", "", "affectedRoadNames", "multilingualAffectedRoadNames", "length", "(Ljava/lang/String;ILjava/lang/String;Lcom/mapbox/navigation/base/trip/model/roadobject/incident/IncidentCongestion;ZLjava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/Map;Ljava/lang/Integer;)V", "getAffectedRoadNames", "()Ljava/util/List;", "getAlertcCodes", "getCongestion", "()Lcom/mapbox/navigation/base/trip/model/roadobject/incident/IncidentCongestion;", "getCountryCodeAlpha2", "()Ljava/lang/String;", "getCountryCodeAlpha3", "getCreationTime", "()Ljava/util/Date;", "getDescription", "getEndTime", "getId", "getImpact", "()Z", "getLanesBlocked", "getLanesClearDesc", "getLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLongDescription", "getMultilingualAffectedRoadNames", "()Ljava/util/Map;", "getNumLanesBlocked", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStartTime", "getSubType", "getSubTypeDescription", "getTrafficCodes", "getType", "()I", "equals", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IncidentInfo {

    @Nullable
    private final List<String> affectedRoadNames;

    @Nullable
    private final List<Integer> alertcCodes;

    @Nullable
    private final IncidentCongestion congestion;

    @Nullable
    private final String countryCodeAlpha2;

    @Nullable
    private final String countryCodeAlpha3;

    @Nullable
    private final Date creationTime;

    @Nullable
    private final String description;

    @Nullable
    private final Date endTime;

    @NotNull
    private final String id;

    @NotNull
    private final String impact;
    private final boolean isClosed;

    @NotNull
    private final List<String> lanesBlocked;

    @Nullable
    private final String lanesClearDesc;

    @Nullable
    private final Integer length;

    @Nullable
    private final String longDescription;

    @NotNull
    private final Map<String, List<String>> multilingualAffectedRoadNames;

    @Nullable
    private final Long numLanesBlocked;

    @Nullable
    private final Date startTime;

    @Nullable
    private final String subType;

    @Nullable
    private final String subTypeDescription;

    @NotNull
    private final Map<String, Integer> trafficCodes;
    private final int type;

    /* JADX WARN: Multi-variable type inference failed */
    public IncidentInfo(@NotNull String id, @com.mapbox.api.directions.v5.models.Incident.IncidentType int i7, @IncidentImpact.Impact @NotNull String impact, @Nullable IncidentCongestion incidentCongestion, boolean z6, @Nullable Date date, @Nullable Date date2, @Nullable Date date3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Integer> list, @NotNull Map<String, Integer> trafficCodes, @Nullable String str4, @Nullable String str5, @NotNull List<String> lanesBlocked, @Nullable String str6, @Nullable String str7, @Nullable Long l6, @Nullable List<String> list2, @NotNull Map<String, ? extends List<String>> multilingualAffectedRoadNames, @Nullable Integer num) {
        Intrinsics.j(id, "id");
        Intrinsics.j(impact, "impact");
        Intrinsics.j(trafficCodes, "trafficCodes");
        Intrinsics.j(lanesBlocked, "lanesBlocked");
        Intrinsics.j(multilingualAffectedRoadNames, "multilingualAffectedRoadNames");
        this.id = id;
        this.type = i7;
        this.impact = impact;
        this.congestion = incidentCongestion;
        this.isClosed = z6;
        this.creationTime = date;
        this.startTime = date2;
        this.endTime = date3;
        this.description = str;
        this.subType = str2;
        this.subTypeDescription = str3;
        this.alertcCodes = list;
        this.trafficCodes = trafficCodes;
        this.countryCodeAlpha2 = str4;
        this.countryCodeAlpha3 = str5;
        this.lanesBlocked = lanesBlocked;
        this.longDescription = str6;
        this.lanesClearDesc = str7;
        this.numLanesBlocked = l6;
        this.affectedRoadNames = list2;
        this.multilingualAffectedRoadNames = multilingualAffectedRoadNames;
        this.length = num;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(IncidentInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.incident.IncidentInfo");
        }
        IncidentInfo incidentInfo = (IncidentInfo) other;
        return this.type == incidentInfo.type && Intrinsics.e(this.id, incidentInfo.id) && Intrinsics.e(this.impact, incidentInfo.impact) && Intrinsics.e(this.congestion, incidentInfo.congestion) && this.isClosed == incidentInfo.isClosed && Intrinsics.e(this.creationTime, incidentInfo.creationTime) && Intrinsics.e(this.startTime, incidentInfo.startTime) && Intrinsics.e(this.endTime, incidentInfo.endTime) && Intrinsics.e(this.description, incidentInfo.description) && Intrinsics.e(this.subType, incidentInfo.subType) && Intrinsics.e(this.subTypeDescription, incidentInfo.subTypeDescription) && Intrinsics.e(this.alertcCodes, incidentInfo.alertcCodes) && Intrinsics.e(this.trafficCodes, incidentInfo.trafficCodes) && Intrinsics.e(this.countryCodeAlpha2, incidentInfo.countryCodeAlpha2) && Intrinsics.e(this.countryCodeAlpha3, incidentInfo.countryCodeAlpha3) && Intrinsics.e(this.lanesBlocked, incidentInfo.lanesBlocked) && Intrinsics.e(this.longDescription, incidentInfo.longDescription) && Intrinsics.e(this.lanesClearDesc, incidentInfo.lanesClearDesc) && Intrinsics.e(this.numLanesBlocked, incidentInfo.numLanesBlocked) && Intrinsics.e(this.affectedRoadNames, incidentInfo.affectedRoadNames) && Intrinsics.e(this.multilingualAffectedRoadNames, incidentInfo.multilingualAffectedRoadNames) && Intrinsics.e(this.length, incidentInfo.length);
    }

    @Nullable
    public final List<String> getAffectedRoadNames() {
        return this.affectedRoadNames;
    }

    @Nullable
    public final List<Integer> getAlertcCodes() {
        return this.alertcCodes;
    }

    @Nullable
    public final IncidentCongestion getCongestion() {
        return this.congestion;
    }

    @Nullable
    public final String getCountryCodeAlpha2() {
        return this.countryCodeAlpha2;
    }

    @Nullable
    public final String getCountryCodeAlpha3() {
        return this.countryCodeAlpha3;
    }

    @Nullable
    public final Date getCreationTime() {
        return this.creationTime;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Date getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImpact() {
        return this.impact;
    }

    @NotNull
    public final List<String> getLanesBlocked() {
        return this.lanesBlocked;
    }

    @Nullable
    public final String getLanesClearDesc() {
        return this.lanesClearDesc;
    }

    @Nullable
    public final Integer getLength() {
        return this.length;
    }

    @Nullable
    public final String getLongDescription() {
        return this.longDescription;
    }

    @NotNull
    public final Map<String, List<String>> getMultilingualAffectedRoadNames() {
        return this.multilingualAffectedRoadNames;
    }

    @Nullable
    public final Long getNumLanesBlocked() {
        return this.numLanesBlocked;
    }

    @Nullable
    public final Date getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final String getSubType() {
        return this.subType;
    }

    @Nullable
    public final String getSubTypeDescription() {
        return this.subTypeDescription;
    }

    @NotNull
    public final Map<String, Integer> getTrafficCodes() {
        return this.trafficCodes;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + this.impact.hashCode()) * 31;
        IncidentCongestion incidentCongestion = this.congestion;
        int iHashCode2 = (((iHashCode + (incidentCongestion != null ? incidentCongestion.hashCode() : 0)) * 31) + Boolean.hashCode(this.isClosed)) * 31;
        Date date = this.creationTime;
        int iHashCode3 = (iHashCode2 + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.startTime;
        int iHashCode4 = (iHashCode3 + (date2 != null ? date2.hashCode() : 0)) * 31;
        Date date3 = this.endTime;
        int iHashCode5 = (iHashCode4 + (date3 != null ? date3.hashCode() : 0)) * 31;
        String str = this.description;
        int iHashCode6 = (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.subType;
        int iHashCode7 = (iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.subTypeDescription;
        int iHashCode8 = (iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<Integer> list = this.alertcCodes;
        int iHashCode9 = (((iHashCode8 + (list != null ? list.hashCode() : 0)) * 31) + this.trafficCodes.hashCode()) * 31;
        String str4 = this.countryCodeAlpha2;
        int iHashCode10 = (iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.countryCodeAlpha3;
        int iHashCode11 = (((iHashCode10 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.lanesBlocked.hashCode()) * 31;
        String str6 = this.longDescription;
        int iHashCode12 = (iHashCode11 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.lanesClearDesc;
        int iHashCode13 = (iHashCode12 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Long l6 = this.numLanesBlocked;
        int iHashCode14 = (iHashCode13 + (l6 != null ? l6.hashCode() : 0)) * 31;
        List<String> list2 = this.affectedRoadNames;
        int iHashCode15 = (((iHashCode14 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.multilingualAffectedRoadNames.hashCode()) * 31;
        Integer num = this.length;
        return iHashCode15 + (num != null ? num.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getIsClosed() {
        return this.isClosed;
    }

    @NotNull
    public String toString() {
        return "IncidentInfo(id='" + this.id + "', type=" + this.type + ", impact='" + this.impact + "', congestion=" + this.congestion + ", isClosed=" + this.isClosed + ", creationTime=" + this.creationTime + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", description=" + ((Object) this.description) + ", subType=" + ((Object) this.subType) + ", subTypeDescription=" + ((Object) this.subTypeDescription) + ", alertcCodes=" + this.alertcCodes + ", trafficCodes=" + this.trafficCodes + ", countryCodeAlpha2=" + ((Object) this.countryCodeAlpha2) + ", countryCodeAlpha3=" + ((Object) this.countryCodeAlpha3) + ", lanesBlocked=" + this.lanesBlocked + ", longDescription=" + ((Object) this.longDescription) + ", lanesClearDesc=" + ((Object) this.lanesClearDesc) + ", numLanesBlocked=" + this.numLanesBlocked + ", affectedRoadNames=" + this.affectedRoadNames + ", multilingualAffectedRoadNames=" + this.multilingualAffectedRoadNames + ", length=" + this.length + ')';
    }
}
