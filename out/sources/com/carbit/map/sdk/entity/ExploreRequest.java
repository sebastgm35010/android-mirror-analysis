package com.carbit.map.sdk.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\r¨\u0006+"}, d2 = {"Lcom/carbit/map/sdk/entity/ExploreRequest;", "", "userId", "", "offset", "", "sortName", "category", "sort", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", EasyDriveProp.LOC, "", "", "getLocation", "()[Ljava/lang/Float;", "setLocation", "([Ljava/lang/Float;)V", "[Ljava/lang/Float;", "getOffset", "()I", "setOffset", "(I)V", "getSort", "setSort", "getSortName", "setSortName", "getUserId", "setUserId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ExploreRequest {

    @SerializedName("category")
    @Nullable
    private String category;

    @Nullable
    private Float[] location;

    @SerializedName("offset")
    private int offset;

    @SerializedName("sort")
    @Nullable
    private String sort;

    @SerializedName("sort_name")
    @Nullable
    private String sortName;

    @SerializedName(HttpConstants.USER_ID)
    @Nullable
    private String userId;

    public ExploreRequest() {
        this(null, 0, null, null, null, 31, null);
    }

    public static /* synthetic */ ExploreRequest copy$default(ExploreRequest exploreRequest, String str, int i7, String str2, String str3, String str4, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = exploreRequest.userId;
        }
        if ((i8 & 2) != 0) {
            i7 = exploreRequest.offset;
        }
        int i9 = i7;
        if ((i8 & 4) != 0) {
            str2 = exploreRequest.sortName;
        }
        String str5 = str2;
        if ((i8 & 8) != 0) {
            str3 = exploreRequest.category;
        }
        String str6 = str3;
        if ((i8 & 16) != 0) {
            str4 = exploreRequest.sort;
        }
        return exploreRequest.copy(str, i9, str5, str6, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSortName() {
        return this.sortName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSort() {
        return this.sort;
    }

    @NotNull
    public final ExploreRequest copy(@Nullable String userId, int offset, @Nullable String sortName, @Nullable String category, @Nullable String sort) {
        return new ExploreRequest(userId, offset, sortName, category, sort);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExploreRequest)) {
            return false;
        }
        ExploreRequest exploreRequest = (ExploreRequest) other;
        return Intrinsics.e(this.userId, exploreRequest.userId) && this.offset == exploreRequest.offset && Intrinsics.e(this.sortName, exploreRequest.sortName) && Intrinsics.e(this.category, exploreRequest.category) && Intrinsics.e(this.sort, exploreRequest.sort);
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final Float[] getLocation() {
        return this.location;
    }

    public final int getOffset() {
        return this.offset;
    }

    @Nullable
    public final String getSort() {
        return this.sort;
    }

    @Nullable
    public final String getSortName() {
        return this.sortName;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.offset)) * 31;
        String str2 = this.sortName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sort;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setLocation(@Nullable Float[] fArr) {
        this.location = fArr;
    }

    public final void setOffset(int i7) {
        this.offset = i7;
    }

    public final void setSort(@Nullable String str) {
        this.sort = str;
    }

    public final void setSortName(@Nullable String str) {
        this.sortName = str;
    }

    public final void setUserId(@Nullable String str) {
        this.userId = str;
    }

    @NotNull
    public String toString() {
        return "ExploreRequest(userId=" + ((Object) this.userId) + ", offset=" + this.offset + ", sortName=" + ((Object) this.sortName) + ", category=" + ((Object) this.category) + ", sort=" + ((Object) this.sort) + ')';
    }

    public ExploreRequest(@Nullable String str, int i7, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.userId = str;
        this.offset = i7;
        this.sortName = str2;
        this.category = str3;
        this.sort = str4;
    }

    public /* synthetic */ ExploreRequest(String str, int i7, String str2, String str3, String str4, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? 0 : i7, (i8 & 4) != 0 ? "upload_time" : str2, (i8 & 8) == 0 ? str3 : null, (i8 & 16) != 0 ? "desc" : str4);
    }
}
