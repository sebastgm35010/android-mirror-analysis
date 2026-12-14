package com.mapbox.search.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.search.common.IsoLanguageCode, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/common/IsoLanguageCode;", "Landroid/os/Parcelable;", "code", "", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Language implements Parcelable {

    @NotNull
    private final String code;

    @NotNull
    public static final Parcelable.Creator<Language> CREATOR = new Creator();

    @JvmField
    @NotNull
    public static final Language ALBANIAN = new Language("sq");

    @JvmField
    @NotNull
    public static final Language ARABIC = new Language(V6Worldview.ARGENTINA);

    @JvmField
    @NotNull
    public static final Language BOSNIAN = new Language("bs");

    @JvmField
    @NotNull
    public static final Language BULGARIAN = new Language("bg");

    @JvmField
    @NotNull
    public static final Language CATALAN = new Language("ca");

    @JvmField
    @NotNull
    public static final Language CHINESE = new Language("zh");

    @JvmField
    @NotNull
    public static final Language CHINESE_SIMPLIFIED = new Language("zh-Hans");

    @JvmField
    @NotNull
    public static final Language CHINESE_TRADITIONAL = new Language("zh-Hant");

    @JvmField
    @NotNull
    public static final Language CZECH = new Language("cs");

    @JvmField
    @NotNull
    public static final Language DANISH = new Language("da");

    @JvmField
    @NotNull
    public static final Language DUTCH = new Language("nl");

    @JvmField
    @NotNull
    public static final Language ENGLISH = new Language("en");

    @JvmField
    @NotNull
    public static final Language FINNISH = new Language("fi");

    @JvmField
    @NotNull
    public static final Language FRENCH = new Language("fr");

    @JvmField
    @NotNull
    public static final Language GEORGIAN = new Language("ka");

    @JvmField
    @NotNull
    public static final Language GERMAN = new Language("de");

    @JvmField
    @NotNull
    public static final Language HEBREW = new Language("he");

    @JvmField
    @NotNull
    public static final Language HUNGARIAN = new Language("hu");

    @JvmField
    @NotNull
    public static final Language ICELANDIC = new Language(bc.ae);

    @JvmField
    @NotNull
    public static final Language INDONESIAN = new Language("id");

    @JvmField
    @NotNull
    public static final Language ITALIAN = new Language("it");

    @JvmField
    @NotNull
    public static final Language JAPANESE = new Language("ja");

    @JvmField
    @NotNull
    public static final Language KAZAKH = new Language("kk");

    @JvmField
    @NotNull
    public static final Language KOREAN = new Language("ko");

    @JvmField
    @NotNull
    public static final Language LATVIAN = new Language("lv");

    @JvmField
    @NotNull
    public static final Language MONGOLIAN = new Language("mn");

    @JvmField
    @NotNull
    public static final Language NORWEGIAN_BOKMAL = new Language("nb");

    @JvmField
    @NotNull
    public static final Language POLISH = new Language(bc.aF);

    @JvmField
    @NotNull
    public static final Language PORTUGUESE = new Language("pt");

    @JvmField
    @NotNull
    public static final Language ROMANIAN = new Language("ro");

    @JvmField
    @NotNull
    public static final Language SERBIAN = new Language("sr");

    @JvmField
    @NotNull
    public static final Language SLOVAK = new Language("sk");

    @JvmField
    @NotNull
    public static final Language SLOVENIAN = new Language("sl");

    @JvmField
    @NotNull
    public static final Language SPANISH = new Language("es");

    @JvmField
    @NotNull
    public static final Language SWEDISH = new Language("sv");

    @JvmField
    @NotNull
    public static final Language TAGALOG = new Language("tl");

    @JvmField
    @NotNull
    public static final Language THAI = new Language("th");

    @JvmField
    @NotNull
    public static final Language TURKISH = new Language(V6Worldview.TURKEY);

    /* JADX INFO: renamed from: com.mapbox.search.common.IsoLanguageCode$Creator */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Language> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Language createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new Language(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Language[] newArray(int i7) {
            return new Language[i7];
        }
    }

    public Language(@NotNull String code) {
        Intrinsics.j(code, "code");
        this.code = code;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Language.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.code, ((Language) other).code);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.IsoLanguageCode");
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public int hashCode() {
        return this.code.hashCode();
    }

    @NotNull
    public String toString() {
        return "Language(code='" + this.code + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.code);
    }
}
