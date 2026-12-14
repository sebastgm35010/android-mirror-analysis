package com.mapbox.navigation.ui.voice.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "", "baseUri", "", HttpConstants.GENDER, "(Ljava/lang/String;Ljava/lang/String;)V", "getBaseUri", "()Ljava/lang/String;", "getGender", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions$Builder;", "toString", "Builder", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSpeechApiOptions {

    @NotNull
    private final String baseUri;

    @Nullable
    private final String gender;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\u0005\u001a\u00020\u00002\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions$Builder;", "", "()V", "baseUri", "", HttpConstants.GENDER, "build", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String baseUri = "https://api.mapbox.com";

        @Nullable
        private String gender;

        @NotNull
        public final Builder baseUri(@NotNull String baseUri) {
            Intrinsics.j(baseUri, "baseUri");
            this.baseUri = baseUri;
            return this;
        }

        @NotNull
        public final MapboxSpeechApiOptions build() {
            return new MapboxSpeechApiOptions(this.baseUri, this.gender, null);
        }

        @NotNull
        public final Builder gender(@VoiceGender.Type @Nullable String gender) {
            this.gender = gender;
            return this;
        }
    }

    public /* synthetic */ MapboxSpeechApiOptions(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MapboxSpeechApiOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.voice.options.MapboxSpeechApiOptions");
        }
        MapboxSpeechApiOptions mapboxSpeechApiOptions = (MapboxSpeechApiOptions) other;
        return Intrinsics.e(this.baseUri, mapboxSpeechApiOptions.baseUri) && Intrinsics.e(this.gender, mapboxSpeechApiOptions.gender);
    }

    @NotNull
    public final String getBaseUri() {
        return this.baseUri;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    public int hashCode() {
        int iHashCode = this.baseUri.hashCode() * 31;
        String str = this.gender;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.baseUri(getBaseUri());
        builder.gender(getGender());
        return builder;
    }

    @NotNull
    public String toString() {
        return "MapboxSpeechApiOptions(baseUri=" + this.baseUri + ", gender=" + ((Object) this.gender) + ')';
    }

    private MapboxSpeechApiOptions(String str, @VoiceGender.Type String str2) {
        this.baseUri = str;
        this.gender = str2;
    }
}
