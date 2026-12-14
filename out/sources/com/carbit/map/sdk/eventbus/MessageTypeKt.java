package com.carbit.map.sdk.eventbus;

import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isInoperableSupport", "", "Lcom/carbit/map/sdk/eventbus/MessageType;", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MessageTypeKt {
    public static final boolean isInoperableSupport(@NotNull MessageType messageType) {
        Intrinsics.j(messageType, "<this>");
        return f.q(MessageType.START_NAVIGATION_FORM_ROUTE, MessageType.STOP_NAVIGATION, MessageType.CHANGE_MAP_STYLE, MessageType.SWITCH_TRAFFIC, MessageType.CHANGE_DISTANCE_UNIT, MessageType.SWITCH_3D, MessageType.SHOW_TRACKING_ROUTE, MessageType.STOP_TRACKING, MessageType.MODIFY_TRACK_DETAIL, MessageType.MODIFY_TRACK_VISIABLE, MessageType.DELETE_TRACK, MessageType.MODIFY_WAY_POINT_DETAIL, MessageType.MODIFY_WAY_POINT_VISIABLE, MessageType.DELETE_WAY_POINT, MessageType.SHOW_GROUP_MEMBER, MessageType.HIDE_GROUP_MEMBER).contains(messageType);
    }
}
