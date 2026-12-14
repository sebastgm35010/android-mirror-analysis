package com.carbit.map.sdk.business;

import com.carbit.map.sdk.entity.GroupMember;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u001f\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000f"}, d2 = {"Lcom/carbit/map/sdk/business/GroupObserver;", "", "onGroupInfoChanged", "", "onGroupParamsChanged", "onMembersChanged", "id", "", "onlyMap", "", "(Ljava/lang/Long;Z)V", "onSelectedMemberChanged", "member", "Lcom/carbit/map/sdk/entity/GroupMember;", "onSelectedMemberLocationChanged", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface GroupObserver {
    void onGroupInfoChanged();

    void onGroupParamsChanged();

    void onMembersChanged(@Nullable Long id, boolean onlyMap);

    void onSelectedMemberChanged(@Nullable GroupMember member);

    void onSelectedMemberLocationChanged(@Nullable GroupMember member);
}
