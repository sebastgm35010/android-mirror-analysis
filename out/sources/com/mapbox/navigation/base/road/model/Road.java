package com.mapbox.navigation.base.road.model;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/base/road/model/Road;", "", "components", "", "Lcom/mapbox/navigation/base/road/model/RoadComponent;", "name", "", "shieldUrl", "shieldName", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponents", "()Ljava/util/List;", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "getShieldName$annotations", "getShieldName", "getShieldUrl$annotations", "getShieldUrl", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Road {

    @NotNull
    private final List<RoadComponent> components;

    @Nullable
    private final String name;

    @Nullable
    private final String shieldName;

    @Nullable
    private final String shieldUrl;

    public Road(@NotNull List<RoadComponent> components, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.j(components, "components");
        this.components = components;
        this.name = str;
        this.shieldUrl = str2;
        this.shieldName = str3;
    }

    @Deprecated(message = "Use RoadComponent.text instead.", replaceWith = @ReplaceWith(expression = "RoadComponent.text", imports = {}))
    public static /* synthetic */ void getName$annotations() {
    }

    @Deprecated(message = "Use RoadComponent.shield.name() instead.", replaceWith = @ReplaceWith(expression = "RoadComponent.shield.name()", imports = {}))
    public static /* synthetic */ void getShieldName$annotations() {
    }

    @Deprecated(message = "Use RoadComponent.shield.baseUrl() instead.", replaceWith = @ReplaceWith(expression = "RoadComponent.shield.baseUrl()", imports = {}))
    public static /* synthetic */ void getShieldUrl$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Road.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.road.model.Road");
        }
        Road road = (Road) other;
        return Intrinsics.e(this.components, road.components) && Intrinsics.e(this.name, road.name) && Intrinsics.e(this.shieldUrl, road.shieldUrl) && Intrinsics.e(this.shieldName, road.shieldName);
    }

    @NotNull
    public final List<RoadComponent> getComponents() {
        return this.components;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getShieldName() {
        return this.shieldName;
    }

    @Nullable
    public final String getShieldUrl() {
        return this.shieldUrl;
    }

    public int hashCode() {
        int iHashCode = this.components.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shieldUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shieldName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Road(components=" + this.components + ", name=" + ((Object) this.name) + ", shieldUrl=" + ((Object) this.shieldUrl) + ", shieldName=" + ((Object) this.shieldName) + ')';
    }

    public /* synthetic */ Road(List list, String str, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i7 & 2) != 0 ? null : str, (i7 & 4) != 0 ? null : str2, (i7 & 8) != 0 ? null : str3);
    }
}
