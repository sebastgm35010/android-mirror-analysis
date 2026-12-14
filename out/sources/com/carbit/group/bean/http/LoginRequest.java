package com.carbit.group.bean.http;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/carbit/group/bean/http/LoginRequest;", "", "user", "Lcom/carbit/group/bean/http/LoginUser;", "appProject", "", "(Lcom/carbit/group/bean/http/LoginUser;Ljava/lang/String;)V", "getAppProject", "()Ljava/lang/String;", "setAppProject", "(Ljava/lang/String;)V", "getUser", "()Lcom/carbit/group/bean/http/LoginUser;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LoginRequest {

    @NotNull
    private String appProject;

    @NotNull
    private final LoginUser user;

    public LoginRequest(@NotNull LoginUser user, @NotNull String appProject) {
        Intrinsics.j(user, "user");
        Intrinsics.j(appProject, "appProject");
        this.user = user;
        this.appProject = appProject;
    }

    public static /* synthetic */ LoginRequest copy$default(LoginRequest loginRequest, LoginUser loginUser, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            loginUser = loginRequest.user;
        }
        if ((i7 & 2) != 0) {
            str = loginRequest.appProject;
        }
        return loginRequest.copy(loginUser, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LoginUser getUser() {
        return this.user;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppProject() {
        return this.appProject;
    }

    @NotNull
    public final LoginRequest copy(@NotNull LoginUser user, @NotNull String appProject) {
        Intrinsics.j(user, "user");
        Intrinsics.j(appProject, "appProject");
        return new LoginRequest(user, appProject);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginRequest)) {
            return false;
        }
        LoginRequest loginRequest = (LoginRequest) other;
        return Intrinsics.e(this.user, loginRequest.user) && Intrinsics.e(this.appProject, loginRequest.appProject);
    }

    @NotNull
    public final String getAppProject() {
        return this.appProject;
    }

    @NotNull
    public final LoginUser getUser() {
        return this.user;
    }

    public int hashCode() {
        return (this.user.hashCode() * 31) + this.appProject.hashCode();
    }

    public final void setAppProject(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.appProject = str;
    }

    @NotNull
    public String toString() {
        return "LoginRequest(user=" + this.user + ", appProject=" + this.appProject + ')';
    }

    public /* synthetic */ LoginRequest(LoginUser loginUser, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(loginUser, (i7 & 2) != 0 ? "" : str);
    }
}
