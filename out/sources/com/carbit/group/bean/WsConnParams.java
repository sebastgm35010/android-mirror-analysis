package com.carbit.group.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/carbit/group/bean/WsConnParams;", "", "wsServers", "", "", "token", "(Ljava/util/List;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getWsServers", "()Ljava/util/List;", "setWsServers", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class WsConnParams {

    @NotNull
    private final String token;

    @NotNull
    private List<String> wsServers;

    public WsConnParams(@NotNull List<String> wsServers, @NotNull String token) {
        Intrinsics.j(wsServers, "wsServers");
        Intrinsics.j(token, "token");
        this.wsServers = wsServers;
        this.token = token;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WsConnParams copy$default(WsConnParams wsConnParams, List list, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = wsConnParams.wsServers;
        }
        if ((i7 & 2) != 0) {
            str = wsConnParams.token;
        }
        return wsConnParams.copy(list, str);
    }

    @NotNull
    public final List<String> component1() {
        return this.wsServers;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final WsConnParams copy(@NotNull List<String> wsServers, @NotNull String token) {
        Intrinsics.j(wsServers, "wsServers");
        Intrinsics.j(token, "token");
        return new WsConnParams(wsServers, token);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WsConnParams)) {
            return false;
        }
        WsConnParams wsConnParams = (WsConnParams) other;
        return Intrinsics.e(this.wsServers, wsConnParams.wsServers) && Intrinsics.e(this.token, wsConnParams.token);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final List<String> getWsServers() {
        return this.wsServers;
    }

    public int hashCode() {
        return (this.wsServers.hashCode() * 31) + this.token.hashCode();
    }

    public final void setWsServers(@NotNull List<String> list) {
        Intrinsics.j(list, "<set-?>");
        this.wsServers = list;
    }

    @NotNull
    public String toString() {
        return "WsConnParams(wsServers=" + this.wsServers + ", token=" + this.token + ')';
    }
}
