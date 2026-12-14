package com.mapbox.search.utils.serialization;

import com.google.gson.annotations.SerializedName;
import com.mapbox.search.common.metadata.ImageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u0002H\u0016R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0011\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/search/utils/serialization/ImageInfoDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/common/metadata/ImageInfo;", "url", "", "width", "", "height", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getUrl", "()Ljava/lang/String;", "getWidth", "createData", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ImageInfoDAO implements DataAccessObject<ImageInfo> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("height")
    @Nullable
    private final Integer height;

    @SerializedName("url")
    @Nullable
    private final String url;

    @SerializedName("width")
    @Nullable
    private final Integer width;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/ImageInfoDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/ImageInfoDAO;", "imageInfo", "Lcom/mapbox/search/common/metadata/ImageInfo;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ImageInfoDAO create(@NotNull ImageInfo imageInfo) {
            Intrinsics.j(imageInfo, "imageInfo");
            return new ImageInfoDAO(imageInfo.getUrl(), Integer.valueOf(imageInfo.getWidth()), Integer.valueOf(imageInfo.getHeight()));
        }

        private Companion() {
        }
    }

    public ImageInfoDAO() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        Integer num;
        Integer num2;
        String str = this.url;
        return (str == null || StringsKt__StringsKt.c0(str) || (num = this.width) == null || num.intValue() <= 0 || (num2 = this.height) == null || num2.intValue() <= 0) ? false : true;
    }

    public ImageInfoDAO(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this.url = str;
        this.width = num;
        this.height = num2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public ImageInfo createData() {
        String str = this.url;
        Intrinsics.g(str);
        Integer num = this.width;
        Intrinsics.g(num);
        int iIntValue = num.intValue();
        Integer num2 = this.height;
        Intrinsics.g(num2);
        return new ImageInfo(str, iIntValue, num2.intValue());
    }

    public /* synthetic */ ImageInfoDAO(String str, Integer num, Integer num2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : num, (i7 & 4) != 0 ? null : num2);
    }
}
