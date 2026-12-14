package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.utils.orientation.ScreenOrientation;
import com.mapbox.search.internal.bindgen.ApiType;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\r\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001J\u0019\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/mapbox/search/base/result/SearchRequestContext;", "Landroid/os/Parcelable;", "apiType", "Lcom/mapbox/search/internal/bindgen/ApiType;", "Lcom/mapbox/search/base/core/CoreApiType;", "keyboardLocale", "Ljava/util/Locale;", "screenOrientation", "Lcom/mapbox/search/base/utils/orientation/ScreenOrientation;", "responseUuid", "", "(Lcom/mapbox/search/internal/bindgen/ApiType;Ljava/util/Locale;Lcom/mapbox/search/base/utils/orientation/ScreenOrientation;Ljava/lang/String;)V", "getApiType", "()Lcom/mapbox/search/internal/bindgen/ApiType;", "getKeyboardLocale", "()Ljava/util/Locale;", "getResponseUuid", "()Ljava/lang/String;", "getScreenOrientation", "()Lcom/mapbox/search/base/utils/orientation/ScreenOrientation;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchRequestContext implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchRequestContext> CREATOR = new Creator();

    @NotNull
    private final ApiType apiType;

    @Nullable
    private final Locale keyboardLocale;

    @Nullable
    private final String responseUuid;

    @Nullable
    private final ScreenOrientation screenOrientation;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchRequestContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchRequestContext createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new SearchRequestContext(ApiType.valueOf(parcel.readString()), (Locale) parcel.readSerializable(), parcel.readInt() == 0 ? null : ScreenOrientation.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchRequestContext[] newArray(int i7) {
            return new SearchRequestContext[i7];
        }
    }

    public SearchRequestContext(@NotNull ApiType apiType, @Nullable Locale locale, @Nullable ScreenOrientation screenOrientation, @Nullable String str) {
        Intrinsics.j(apiType, "apiType");
        this.apiType = apiType;
        this.keyboardLocale = locale;
        this.screenOrientation = screenOrientation;
        this.responseUuid = str;
    }

    public static /* synthetic */ SearchRequestContext copy$default(SearchRequestContext searchRequestContext, ApiType apiType, Locale locale, ScreenOrientation screenOrientation, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            apiType = searchRequestContext.apiType;
        }
        if ((i7 & 2) != 0) {
            locale = searchRequestContext.keyboardLocale;
        }
        if ((i7 & 4) != 0) {
            screenOrientation = searchRequestContext.screenOrientation;
        }
        if ((i7 & 8) != 0) {
            str = searchRequestContext.responseUuid;
        }
        return searchRequestContext.copy(apiType, locale, screenOrientation, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApiType getApiType() {
        return this.apiType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Locale getKeyboardLocale() {
        return this.keyboardLocale;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScreenOrientation getScreenOrientation() {
        return this.screenOrientation;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResponseUuid() {
        return this.responseUuid;
    }

    @NotNull
    public final SearchRequestContext copy(@NotNull ApiType apiType, @Nullable Locale keyboardLocale, @Nullable ScreenOrientation screenOrientation, @Nullable String responseUuid) {
        Intrinsics.j(apiType, "apiType");
        return new SearchRequestContext(apiType, keyboardLocale, screenOrientation, responseUuid);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchRequestContext)) {
            return false;
        }
        SearchRequestContext searchRequestContext = (SearchRequestContext) other;
        return this.apiType == searchRequestContext.apiType && Intrinsics.e(this.keyboardLocale, searchRequestContext.keyboardLocale) && this.screenOrientation == searchRequestContext.screenOrientation && Intrinsics.e(this.responseUuid, searchRequestContext.responseUuid);
    }

    @NotNull
    public final ApiType getApiType() {
        return this.apiType;
    }

    @Nullable
    public final Locale getKeyboardLocale() {
        return this.keyboardLocale;
    }

    @Nullable
    public final String getResponseUuid() {
        return this.responseUuid;
    }

    @Nullable
    public final ScreenOrientation getScreenOrientation() {
        return this.screenOrientation;
    }

    public int hashCode() {
        int iHashCode = this.apiType.hashCode() * 31;
        Locale locale = this.keyboardLocale;
        int iHashCode2 = (iHashCode + (locale == null ? 0 : locale.hashCode())) * 31;
        ScreenOrientation screenOrientation = this.screenOrientation;
        int iHashCode3 = (iHashCode2 + (screenOrientation == null ? 0 : screenOrientation.hashCode())) * 31;
        String str = this.responseUuid;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchRequestContext(apiType=" + this.apiType + ", keyboardLocale=" + this.keyboardLocale + ", screenOrientation=" + this.screenOrientation + ", responseUuid=" + ((Object) this.responseUuid) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.apiType.name());
        parcel.writeSerializable(this.keyboardLocale);
        ScreenOrientation screenOrientation = this.screenOrientation;
        if (screenOrientation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(screenOrientation.name());
        }
        parcel.writeString(this.responseUuid);
    }

    public /* synthetic */ SearchRequestContext(ApiType apiType, Locale locale, ScreenOrientation screenOrientation, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiType, (i7 & 2) != 0 ? null : locale, (i7 & 4) != 0 ? null : screenOrientation, (i7 & 8) != 0 ? null : str);
    }
}
