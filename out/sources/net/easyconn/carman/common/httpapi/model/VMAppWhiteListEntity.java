package net.easyconn.carman.common.httpapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0006\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lnet/easyconn/carman/common/httpapi/model/VMAppWhiteListEntity;", "", "appName", "", "packageName", "iconPath", "isFree", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "getIconPath", "setIconPath", "()Ljava/lang/Integer;", "setFree", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPackageName", "setPackageName", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lnet/easyconn/carman/common/httpapi/model/VMAppWhiteListEntity;", "equals", "", "other", "hashCode", "toString", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class VMAppWhiteListEntity {

    @SerializedName("app_name")
    @Nullable
    private String appName;

    @SerializedName("icon_path")
    @Nullable
    private String iconPath;

    @SerializedName("is_free")
    @Nullable
    private Integer isFree;

    @SerializedName("package_name")
    @Nullable
    private String packageName;

    public VMAppWhiteListEntity(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num) {
        this.appName = str;
        this.packageName = str2;
        this.iconPath = str3;
        this.isFree = num;
    }

    public static /* synthetic */ VMAppWhiteListEntity copy$default(VMAppWhiteListEntity vMAppWhiteListEntity, String str, String str2, String str3, Integer num, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = vMAppWhiteListEntity.appName;
        }
        if ((i7 & 2) != 0) {
            str2 = vMAppWhiteListEntity.packageName;
        }
        if ((i7 & 4) != 0) {
            str3 = vMAppWhiteListEntity.iconPath;
        }
        if ((i7 & 8) != 0) {
            num = vMAppWhiteListEntity.isFree;
        }
        return vMAppWhiteListEntity.copy(str, str2, str3, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconPath() {
        return this.iconPath;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIsFree() {
        return this.isFree;
    }

    @NotNull
    public final VMAppWhiteListEntity copy(@Nullable String appName, @Nullable String packageName, @Nullable String iconPath, @Nullable Integer isFree) {
        return new VMAppWhiteListEntity(appName, packageName, iconPath, isFree);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VMAppWhiteListEntity)) {
            return false;
        }
        VMAppWhiteListEntity vMAppWhiteListEntity = (VMAppWhiteListEntity) other;
        return Intrinsics.e(this.appName, vMAppWhiteListEntity.appName) && Intrinsics.e(this.packageName, vMAppWhiteListEntity.packageName) && Intrinsics.e(this.iconPath, vMAppWhiteListEntity.iconPath) && Intrinsics.e(this.isFree, vMAppWhiteListEntity.isFree);
    }

    @Nullable
    public final String getAppName() {
        return this.appName;
    }

    @Nullable
    public final String getIconPath() {
        return this.iconPath;
    }

    @Nullable
    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        String str = this.appName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.isFree;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @Nullable
    public final Integer isFree() {
        return this.isFree;
    }

    public final void setAppName(@Nullable String str) {
        this.appName = str;
    }

    public final void setFree(@Nullable Integer num) {
        this.isFree = num;
    }

    public final void setIconPath(@Nullable String str) {
        this.iconPath = str;
    }

    public final void setPackageName(@Nullable String str) {
        this.packageName = str;
    }

    @NotNull
    public String toString() {
        return "VMAppWhiteListEntity(appName=" + this.appName + ", packageName=" + this.packageName + ", iconPath=" + this.iconPath + ", isFree=" + this.isFree + ')';
    }
}
