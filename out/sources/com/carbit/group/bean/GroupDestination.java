package com.carbit.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.carbit.group.geohash.GeoHash;
import com.carbit.group.geohash.WGS84Point;
import com.carbit.group.util.CoordinateUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0006\u0010!\u001a\u00020\u000bJ\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020 HÖ\u0001R*\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u000b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u000b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006)"}, d2 = {"Lcom/carbit/group/bean/GroupDestination;", "Landroid/os/Parcelable;", "()V", EasyDriveProp.VALUE, "Lcom/carbit/group/bean/GroupCoordinate;", "coordinate", "getCoordinate", "()Lcom/carbit/group/bean/GroupCoordinate;", "setCoordinate", "(Lcom/carbit/group/bean/GroupCoordinate;)V", "descriptionText", "", "getDescriptionText", "()Ljava/lang/String;", "setDescriptionText", "(Ljava/lang/String;)V", "district", "Lcom/carbit/group/bean/GroupDestination$District;", "getDistrict", "()Lcom/carbit/group/bean/GroupDestination$District;", "setDistrict", "(Lcom/carbit/group/bean/GroupDestination$District;)V", "loc", "getLoc", "setLoc", "name", "getName", "setName", "poiId", "getPoiId", "setPoiId", "describeContents", "", "toRequestJsonString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "District", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupDestination implements Parcelable {

    @Nullable
    private GroupCoordinate coordinate;

    @Nullable
    private District district;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<GroupDestination> CREATOR = new Creator();

    @Nullable
    private String poiId = "";

    @Nullable
    private String name = "";

    @Nullable
    private String loc = "";

    @Nullable
    private String descriptionText = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/carbit/group/bean/GroupDestination$Companion;", "", "()V", "convertInstance", "Lcom/carbit/group/bean/GroupDestination;", "jsonObject", "Lorg/json/JSONObject;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GroupDestination convertInstance(@NotNull JSONObject jsonObject) {
            Intrinsics.j(jsonObject, "jsonObject");
            GroupDestination groupDestination = new GroupDestination();
            groupDestination.setPoiId(jsonObject.optString("poiId"));
            groupDestination.setName(jsonObject.optString("name"));
            groupDestination.setLoc(jsonObject.optString("loc"));
            groupDestination.setDescriptionText(jsonObject.optString("descriptionText"));
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("district");
            if (jSONObjectOptJSONObject != null) {
                District district = new District();
                String strOptString = jSONObjectOptJSONObject.optString("address");
                Intrinsics.i(strOptString, "it.optString(\"address\")");
                district.setAddress(strOptString);
                String strOptString2 = jSONObjectOptJSONObject.optString("locality");
                Intrinsics.i(strOptString2, "it.optString(\"locality\")");
                district.setLocality(strOptString2);
                String strOptString3 = jSONObjectOptJSONObject.optString("place");
                Intrinsics.i(strOptString3, "it.optString(\"place\")");
                district.setPlace(strOptString3);
                String strOptString4 = jSONObjectOptJSONObject.optString("region");
                Intrinsics.i(strOptString4, "it.optString(\"region\")");
                district.setRegion(strOptString4);
                String strOptString5 = jSONObjectOptJSONObject.optString("country");
                Intrinsics.i(strOptString5, "it.optString(\"country\")");
                district.setCountry(strOptString5);
                Unit unit = Unit.f48771a;
                groupDestination.setDistrict(district);
            }
            return groupDestination;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GroupDestination> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final GroupDestination createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            parcel.readInt();
            return new GroupDestination();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final GroupDestination[] newArray(int i7) {
            return new GroupDestination[i7];
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/carbit/group/bean/GroupDestination$District;", "", "()V", "address", "", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "locality", "getLocality", "setLocality", "place", "getPlace", "setPlace", "region", "getRegion", "setRegion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class District {

        @NotNull
        private String address = "";

        @NotNull
        private String locality = "";

        @NotNull
        private String place = "";

        @NotNull
        private String region = "";

        @NotNull
        private String country = "";

        @NotNull
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final String getLocality() {
            return this.locality;
        }

        @NotNull
        public final String getPlace() {
            return this.place;
        }

        @NotNull
        public final String getRegion() {
            return this.region;
        }

        public final void setAddress(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.address = str;
        }

        public final void setCountry(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.country = str;
        }

        public final void setLocality(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.locality = str;
        }

        public final void setPlace(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.place = str;
        }

        public final void setRegion(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.region = str;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final GroupCoordinate getCoordinate() {
        WGS84Point coordinate;
        String loc = getLoc();
        if (loc != null && loc.length() > 0 && (coordinate = GeoHash.getCoordinate(loc)) != null) {
            this.coordinate = new GroupCoordinate(coordinate.getLatitude(), coordinate.getLongitude());
        }
        return this.coordinate;
    }

    @Nullable
    public final String getDescriptionText() {
        String str = this.descriptionText;
        return str == null ? "" : str;
    }

    @Nullable
    public final District getDistrict() {
        return this.district;
    }

    @Nullable
    public final String getLoc() {
        String str = this.loc;
        return str == null ? "" : str;
    }

    @Nullable
    public final String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    @Nullable
    public final String getPoiId() {
        String str = this.poiId;
        return str == null ? "" : str;
    }

    public final void setCoordinate(@Nullable GroupCoordinate groupCoordinate) {
        if (groupCoordinate != null && CoordinateUtil.INSTANCE.isValidCoordinate(groupCoordinate.getLatitude(), groupCoordinate.getLongitude())) {
            setLoc(GeoHash.getGeoHash(groupCoordinate.getLatitude(), groupCoordinate.getLongitude()));
        }
        this.coordinate = groupCoordinate;
    }

    public final void setDescriptionText(@Nullable String str) {
        this.descriptionText = str;
    }

    public final void setDistrict(@Nullable District district) {
        this.district = district;
    }

    public final void setLoc(@Nullable String str) {
        this.loc = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setPoiId(@Nullable String str) {
        this.poiId = str;
    }

    @NotNull
    public final String toRequestJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("poiId", getPoiId());
        jSONObject.put("name", getName());
        jSONObject.put("loc", getLoc());
        jSONObject.put("descriptionText", getDescriptionText());
        District district = this.district;
        if (district != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("address", district.getAddress());
            jSONObject2.put("locality", district.getLocality());
            jSONObject2.put("place", district.getPlace());
            jSONObject2.put("region", district.getRegion());
            jSONObject2.put("country", district.getCountry());
            Unit unit = Unit.f48771a;
            jSONObject.put("district", jSONObject2);
        }
        String string = jSONObject.toString();
        Intrinsics.i(string, "jsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeInt(1);
    }
}
