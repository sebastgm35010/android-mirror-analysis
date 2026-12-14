package com.carbit.map.sdk.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f¨\u0006\""}, d2 = {"Lcom/carbit/map/sdk/entity/RateOrLikeRequest;", "", "category", "", "userId", "itemId", "rateNum", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getItemId", "setItemId", "getRateNum", "()Ljava/lang/Float;", "setRateNum", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getUserId", "setUserId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lcom/carbit/map/sdk/entity/RateOrLikeRequest;", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RateOrLikeRequest {

    @Nullable
    private String category;

    @SerializedName("item_id")
    @Nullable
    private String itemId;

    @SerializedName("rate_num")
    @Nullable
    private Float rateNum;

    @SerializedName(HttpConstants.USER_ID)
    @Nullable
    private String userId;

    public RateOrLikeRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Float f7) {
        this.category = str;
        this.userId = str2;
        this.itemId = str3;
        this.rateNum = f7;
    }

    public static /* synthetic */ RateOrLikeRequest copy$default(RateOrLikeRequest rateOrLikeRequest, String str, String str2, String str3, Float f7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = rateOrLikeRequest.category;
        }
        if ((i7 & 2) != 0) {
            str2 = rateOrLikeRequest.userId;
        }
        if ((i7 & 4) != 0) {
            str3 = rateOrLikeRequest.itemId;
        }
        if ((i7 & 8) != 0) {
            f7 = rateOrLikeRequest.rateNum;
        }
        return rateOrLikeRequest.copy(str, str2, str3, f7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getRateNum() {
        return this.rateNum;
    }

    @NotNull
    public final RateOrLikeRequest copy(@Nullable String category, @Nullable String userId, @Nullable String itemId, @Nullable Float rateNum) {
        return new RateOrLikeRequest(category, userId, itemId, rateNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RateOrLikeRequest)) {
            return false;
        }
        RateOrLikeRequest rateOrLikeRequest = (RateOrLikeRequest) other;
        return Intrinsics.e(this.category, rateOrLikeRequest.category) && Intrinsics.e(this.userId, rateOrLikeRequest.userId) && Intrinsics.e(this.itemId, rateOrLikeRequest.itemId) && Intrinsics.e(this.rateNum, rateOrLikeRequest.rateNum);
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    public final Float getRateNum() {
        return this.rateNum;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f7 = this.rateNum;
        return iHashCode3 + (f7 != null ? f7.hashCode() : 0);
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setItemId(@Nullable String str) {
        this.itemId = str;
    }

    public final void setRateNum(@Nullable Float f7) {
        this.rateNum = f7;
    }

    public final void setUserId(@Nullable String str) {
        this.userId = str;
    }

    @NotNull
    public String toString() {
        return "RateOrLikeRequest(category=" + ((Object) this.category) + ", userId=" + ((Object) this.userId) + ", itemId=" + ((Object) this.itemId) + ", rateNum=" + this.rateNum + ')';
    }

    public /* synthetic */ RateOrLikeRequest(String str, String str2, String str3, Float f7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i7 & 8) != 0 ? null : f7);
    }
}
