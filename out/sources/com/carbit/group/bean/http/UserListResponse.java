package com.carbit.group.bean.http;

import com.carbit.group.bean.GroupUser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/carbit/group/bean/http/UserListResponse;", "", "userSettingList", "", "Lcom/carbit/group/bean/GroupUser;", "(Ljava/util/List;)V", "getUserSettingList", "()Ljava/util/List;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UserListResponse {

    @NotNull
    private final List<GroupUser> userSettingList;

    public UserListResponse(@NotNull List<GroupUser> userSettingList) {
        Intrinsics.j(userSettingList, "userSettingList");
        this.userSettingList = userSettingList;
    }

    @NotNull
    public final List<GroupUser> getUserSettingList() {
        return this.userSettingList;
    }
}
