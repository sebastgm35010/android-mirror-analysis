package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.actions.SearchIntents;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020\u001cH\u0016J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/mapbox/search/base/result/BaseSuggestAction;", "Landroid/os/Parcelable;", "endpoint", "", FileDownloadModel.PATH, SearchIntents.EXTRA_QUERY, TtmlNode.TAG_BODY, "", "multiRetrievable", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BZ)V", "getBody", "()[B", "getEndpoint", "()Ljava/lang/String;", "getMultiRetrievable", "()Z", "getPath", "getQuery", "setQuery", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseSuggestAction implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BaseSuggestAction> CREATOR = new Creator();

    @Nullable
    private final byte[] body;

    @NotNull
    private final String endpoint;
    private final boolean multiRetrievable;

    @NotNull
    private final String path;

    @Nullable
    private String query;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseSuggestAction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseSuggestAction createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseSuggestAction(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createByteArray(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseSuggestAction[] newArray(int i7) {
            return new BaseSuggestAction[i7];
        }
    }

    public BaseSuggestAction(@NotNull String endpoint, @NotNull String path, @Nullable String str, @Nullable byte[] bArr, boolean z6) {
        Intrinsics.j(endpoint, "endpoint");
        Intrinsics.j(path, "path");
        this.endpoint = endpoint;
        this.path = path;
        this.query = str;
        this.body = bArr;
        this.multiRetrievable = z6;
    }

    public static /* synthetic */ BaseSuggestAction copy$default(BaseSuggestAction baseSuggestAction, String str, String str2, String str3, byte[] bArr, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = baseSuggestAction.endpoint;
        }
        if ((i7 & 2) != 0) {
            str2 = baseSuggestAction.path;
        }
        String str4 = str2;
        if ((i7 & 4) != 0) {
            str3 = baseSuggestAction.query;
        }
        String str5 = str3;
        if ((i7 & 8) != 0) {
            bArr = baseSuggestAction.body;
        }
        byte[] bArr2 = bArr;
        if ((i7 & 16) != 0) {
            z6 = baseSuggestAction.multiRetrievable;
        }
        return baseSuggestAction.copy(str, str4, str5, bArr2, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMultiRetrievable() {
        return this.multiRetrievable;
    }

    @NotNull
    public final BaseSuggestAction copy(@NotNull String endpoint, @NotNull String path, @Nullable String query, @Nullable byte[] body, boolean multiRetrievable) {
        Intrinsics.j(endpoint, "endpoint");
        Intrinsics.j(path, "path");
        return new BaseSuggestAction(endpoint, path, query, body, multiRetrievable);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(BaseSuggestAction.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.base.result.BaseSuggestAction");
        }
        BaseSuggestAction baseSuggestAction = (BaseSuggestAction) other;
        if (!Intrinsics.e(this.endpoint, baseSuggestAction.endpoint) || !Intrinsics.e(this.path, baseSuggestAction.path) || !Intrinsics.e(this.query, baseSuggestAction.query)) {
            return false;
        }
        byte[] bArr = this.body;
        if (bArr != null) {
            byte[] bArr2 = baseSuggestAction.body;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (baseSuggestAction.body != null) {
            return false;
        }
        return this.multiRetrievable == baseSuggestAction.multiRetrievable;
    }

    @Nullable
    public final byte[] getBody() {
        return this.body;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final boolean getMultiRetrievable() {
        return this.multiRetrievable;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final String getQuery() {
        return this.query;
    }

    public int hashCode() {
        int iHashCode = ((this.endpoint.hashCode() * 31) + this.path.hashCode()) * 31;
        String str = this.query;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        byte[] bArr = this.body;
        return ((iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31) + Boolean.hashCode(this.multiRetrievable);
    }

    public final void setQuery(@Nullable String str) {
        this.query = str;
    }

    @NotNull
    public String toString() {
        return "BaseSuggestAction(endpoint=" + this.endpoint + ", path=" + this.path + ", query=" + ((Object) this.query) + ", body=" + Arrays.toString(this.body) + ", multiRetrievable=" + this.multiRetrievable + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.endpoint);
        parcel.writeString(this.path);
        parcel.writeString(this.query);
        parcel.writeByteArray(this.body);
        parcel.writeInt(this.multiRetrievable ? 1 : 0);
    }
}
