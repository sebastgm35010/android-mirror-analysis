package com.mapbox.navigation.ui.shield.internal.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/shield/internal/model/ShieldSpriteToDownload;", "", "userId", "", "styleId", "(Ljava/lang/String;Ljava/lang/String;)V", "getStyleId", "()Ljava/lang/String;", "getUserId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ShieldSpriteToDownload {

    @NotNull
    private final String styleId;

    @NotNull
    private final String userId;

    public ShieldSpriteToDownload(@NotNull String userId, @NotNull String styleId) {
        Intrinsics.j(userId, "userId");
        Intrinsics.j(styleId, "styleId");
        this.userId = userId;
        this.styleId = styleId;
    }

    public static /* synthetic */ ShieldSpriteToDownload copy$default(ShieldSpriteToDownload shieldSpriteToDownload, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = shieldSpriteToDownload.userId;
        }
        if ((i7 & 2) != 0) {
            str2 = shieldSpriteToDownload.styleId;
        }
        return shieldSpriteToDownload.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStyleId() {
        return this.styleId;
    }

    @NotNull
    public final ShieldSpriteToDownload copy(@NotNull String userId, @NotNull String styleId) {
        Intrinsics.j(userId, "userId");
        Intrinsics.j(styleId, "styleId");
        return new ShieldSpriteToDownload(userId, styleId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShieldSpriteToDownload)) {
            return false;
        }
        ShieldSpriteToDownload shieldSpriteToDownload = (ShieldSpriteToDownload) other;
        return Intrinsics.e(this.userId, shieldSpriteToDownload.userId) && Intrinsics.e(this.styleId, shieldSpriteToDownload.styleId);
    }

    @NotNull
    public final String getStyleId() {
        return this.styleId;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (this.userId.hashCode() * 31) + this.styleId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShieldSpriteToDownload(userId=" + this.userId + ", styleId=" + this.styleId + ')';
    }
}
