package com.carbit.group.core.socket;

import android.location.Location;
import com.carbit.group.bean.DestinationChangeType;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.JoinType;
import com.carbit.group.bean.socket.bcst.GroupDestinationChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupNameChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupParamsChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupPasswordChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberLocationSharingBcst;
import com.carbit.group.bean.socket.bcst.MemberSettingChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberStatusBcst;
import com.carbit.group.bean.socket.bcst.ReportLocationBcst;
import com.carbit.group.bean.socket.ntf.DisconnectNtf;
import com.carbit.group.geohash.GeoHash;
import com.carbit.group.geohash.WGS84Point;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/carbit/group/core/socket/ParseUtil;", "", "()V", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ParseUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0019"}, d2 = {"Lcom/carbit/group/core/socket/ParseUtil$Companion;", "", "()V", "parseDestinationChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupDestinationChangedBcst;", "json", "Lorg/json/JSONObject;", "parseDisconnectNtf", "Lcom/carbit/group/bean/socket/ntf/DisconnectNtf;", "parseLocationSharingBcst", "Lcom/carbit/group/bean/socket/bcst/MemberLocationSharingBcst;", "locationSharing", "", "parseMemberSettingChangedBcst", "Lcom/carbit/group/bean/socket/bcst/MemberSettingChangedBcst;", "parseMemberStatusBcst", "Lcom/carbit/group/bean/socket/bcst/MemberStatusBcst;", "parseNameChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupNameChangedBcst;", "parseParamsChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupParamsChangedBcst;", "parsePasswordChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupPasswordChangedBcst;", "parseReportLocationBcst", "Lcom/carbit/group/bean/socket/bcst/MemberReportLocationBcst;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GroupDestinationChangedBcst parseDestinationChangedBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            GroupDestinationChangedBcst groupDestinationChangedBcst = new GroupDestinationChangedBcst();
            groupDestinationChangedBcst.setRoomId(json.optLong("roomId"));
            groupDestinationChangedBcst.setUserId(json.optLong("userId"));
            String strOptString = json.optString("type");
            Intrinsics.i(strOptString, "json.optString(\"type\")");
            groupDestinationChangedBcst.setType(DestinationChangeType.valueOf(strOptString));
            try {
                String dest = json.optString("dest");
                Intrinsics.i(dest, "dest");
                if (dest.length() > 0) {
                    groupDestinationChangedBcst.setDest(GroupDestination.INSTANCE.convertInstance(new JSONObject(dest)));
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return groupDestinationChangedBcst;
        }

        @NotNull
        public final DisconnectNtf parseDisconnectNtf(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            DisconnectNtf disconnectNtf = new DisconnectNtf();
            disconnectNtf.setUserId(json.optLong("userId"));
            String strOptString = json.optString("type");
            Intrinsics.i(strOptString, "json.optString(\"type\")");
            disconnectNtf.setType(strOptString);
            return disconnectNtf;
        }

        @NotNull
        public final MemberLocationSharingBcst parseLocationSharingBcst(@NotNull JSONObject json, long locationSharing) {
            Intrinsics.j(json, "json");
            MemberLocationSharingBcst memberLocationSharingBcst = new MemberLocationSharingBcst();
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("user");
            if (jSONObjectOptJSONObject != null) {
                GroupUser groupUser = new GroupUser();
                groupUser.setUserId(jSONObjectOptJSONObject.optLong("userId"));
                String strOptString = jSONObjectOptJSONObject.optString("nickName");
                Intrinsics.i(strOptString, "it.optString(\"nickName\")");
                groupUser.setNickName(strOptString);
                String strOptString2 = jSONObjectOptJSONObject.optString(HttpConstants.AVATAR);
                Intrinsics.i(strOptString2, "it.optString(\"avatar\")");
                groupUser.setAvatar(strOptString2);
                Unit unit = Unit.f48771a;
                memberLocationSharingBcst.setGroupUser(groupUser);
            }
            memberLocationSharingBcst.setLocationSharing(locationSharing);
            return memberLocationSharingBcst;
        }

        @NotNull
        public final MemberSettingChangedBcst parseMemberSettingChangedBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            MemberSettingChangedBcst memberSettingChangedBcst = new MemberSettingChangedBcst();
            memberSettingChangedBcst.setUserId(json.optLong("userId"));
            String strOptString = json.optString("nickName");
            Intrinsics.i(strOptString, "json.optString(\"nickName\")");
            memberSettingChangedBcst.setNickName(strOptString);
            String strOptString2 = json.optString(HttpConstants.AVATAR);
            Intrinsics.i(strOptString2, "json.optString(\"avatar\")");
            memberSettingChangedBcst.setAvatar(strOptString2);
            return memberSettingChangedBcst;
        }

        @NotNull
        public final MemberStatusBcst parseMemberStatusBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            MemberStatusBcst memberStatusBcst = new MemberStatusBcst();
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("user");
            if (jSONObjectOptJSONObject != null) {
                GroupUser groupUser = new GroupUser();
                groupUser.setUserId(jSONObjectOptJSONObject.optLong("userId"));
                String strOptString = jSONObjectOptJSONObject.optString("nickName");
                Intrinsics.i(strOptString, "it.optString(\"nickName\")");
                groupUser.setNickName(strOptString);
                String strOptString2 = jSONObjectOptJSONObject.optString(HttpConstants.AVATAR);
                Intrinsics.i(strOptString2, "it.optString(\"avatar\")");
                groupUser.setAvatar(strOptString2);
                Unit unit = Unit.f48771a;
                memberStatusBcst.setGroupUser(groupUser);
            }
            JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("roomInfo");
            if (jSONObjectOptJSONObject2 != null) {
                memberStatusBcst.setRoomId(jSONObjectOptJSONObject2.optLong("roomId"));
            }
            return memberStatusBcst;
        }

        @NotNull
        public final GroupNameChangedBcst parseNameChangedBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            GroupNameChangedBcst groupNameChangedBcst = new GroupNameChangedBcst();
            groupNameChangedBcst.setRoomId(json.optLong("roomId"));
            groupNameChangedBcst.setUserId(json.optLong("userId"));
            String strOptString = json.optString("name");
            Intrinsics.i(strOptString, "json.optString(\"name\")");
            groupNameChangedBcst.setName(strOptString);
            return groupNameChangedBcst;
        }

        @NotNull
        public final GroupParamsChangedBcst parseParamsChangedBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            GroupParamsChangedBcst groupParamsChangedBcst = new GroupParamsChangedBcst();
            groupParamsChangedBcst.setRoomId(json.optLong("roomId"));
            groupParamsChangedBcst.setUserId(json.optLong("userId"));
            groupParamsChangedBcst.setParams(json.optString("params"));
            return groupParamsChangedBcst;
        }

        @NotNull
        public final GroupPasswordChangedBcst parsePasswordChangedBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            GroupPasswordChangedBcst groupPasswordChangedBcst = new GroupPasswordChangedBcst();
            groupPasswordChangedBcst.setRoomId(json.optLong("roomId"));
            String strOptString = json.optString("joinType");
            Intrinsics.i(strOptString, "json.optString(\"joinType\")");
            groupPasswordChangedBcst.setJoinType(JoinType.valueOf(strOptString));
            String strOptString2 = json.optString("joinPasswd");
            Intrinsics.i(strOptString2, "json.optString(\"joinPasswd\")");
            groupPasswordChangedBcst.setJoinPasswd(strOptString2);
            return groupPasswordChangedBcst;
        }

        @NotNull
        public final ReportLocationBcst parseReportLocationBcst(@NotNull JSONObject json) {
            Intrinsics.j(json, "json");
            ReportLocationBcst reportLocationBcst = new ReportLocationBcst();
            long jOptLong = json.optLong(bc.aN);
            String strOptString = json.optString("l");
            double dOptDouble = json.optDouble("d");
            double dOptDouble2 = json.optDouble(bc.aH);
            Location location = new Location("gps");
            WGS84Point coordinate = GeoHash.getCoordinate(strOptString);
            if (coordinate != null) {
                location.setLatitude(coordinate.getLatitude());
                location.setLongitude(coordinate.getLongitude());
            }
            location.setBearing((float) dOptDouble);
            location.setSpeed((float) dOptDouble2);
            reportLocationBcst.setUserId(jOptLong);
            reportLocationBcst.setLocation(location);
            return reportLocationBcst;
        }

        private Companion() {
        }
    }
}
