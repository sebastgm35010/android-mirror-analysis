package com.carbit.group.bean.http;

import com.carbit.group.bean.DestinationChangeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/carbit/group/bean/http/GroupSetDestinationRequest;", "", "dest", "", "(Ljava/lang/String;)V", "getDest", "()Ljava/lang/String;", "type", "Lcom/carbit/group/bean/DestinationChangeType;", "getType", "()Lcom/carbit/group/bean/DestinationChangeType;", "setType", "(Lcom/carbit/group/bean/DestinationChangeType;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupSetDestinationRequest {

    @NotNull
    private final String dest;

    @NotNull
    private DestinationChangeType type;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupSetDestinationRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final String getDest() {
        return this.dest;
    }

    @NotNull
    public final DestinationChangeType getType() {
        return this.type;
    }

    public final void setType(@NotNull DestinationChangeType destinationChangeType) {
        Intrinsics.j(destinationChangeType, "<set-?>");
        this.type = destinationChangeType;
    }

    public GroupSetDestinationRequest(@NotNull String dest) {
        Intrinsics.j(dest, "dest");
        this.dest = dest;
        this.type = dest.length() == 0 ? DestinationChangeType.DELETE : DestinationChangeType.EDIT;
    }

    public /* synthetic */ GroupSetDestinationRequest(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str);
    }
}
