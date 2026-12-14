package com.mapbox.navigation.ui.voice.model;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "", "announcement", "", "ssmlAnnouncement", "file", "Ljava/io/File;", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V", "getAnnouncement", "()Ljava/lang/String;", "getFile", "()Ljava/io/File;", "getSsmlAnnouncement", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement$Builder;", "toString", "Builder", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeechAnnouncement {

    @NotNull
    private final String announcement;

    @Nullable
    private final File file;

    @Nullable
    private final String ssmlAnnouncement;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement$Builder;", "", "announcement", "", "(Ljava/lang/String;)V", "file", "Ljava/io/File;", "ssmlAnnouncement", "build", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private final String announcement;

        @Nullable
        private File file;

        @Nullable
        private String ssmlAnnouncement;

        public Builder(@NotNull String announcement) {
            Intrinsics.j(announcement, "announcement");
            this.announcement = announcement;
        }

        @NotNull
        public final SpeechAnnouncement build() {
            return new SpeechAnnouncement(this.announcement, this.ssmlAnnouncement, this.file, null);
        }

        @NotNull
        public final Builder file(@Nullable File file) {
            this.file = file;
            return this;
        }

        @NotNull
        public final Builder ssmlAnnouncement(@Nullable String ssmlAnnouncement) {
            this.ssmlAnnouncement = ssmlAnnouncement;
            return this;
        }
    }

    public /* synthetic */ SpeechAnnouncement(String str, String str2, File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, file);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SpeechAnnouncement.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.voice.model.SpeechAnnouncement");
        }
        SpeechAnnouncement speechAnnouncement = (SpeechAnnouncement) other;
        return Intrinsics.e(this.announcement, speechAnnouncement.announcement) && Intrinsics.e(this.ssmlAnnouncement, speechAnnouncement.ssmlAnnouncement) && Intrinsics.e(this.file, speechAnnouncement.file);
    }

    @NotNull
    public final String getAnnouncement() {
        return this.announcement;
    }

    @Nullable
    public final File getFile() {
        return this.file;
    }

    @Nullable
    public final String getSsmlAnnouncement() {
        return this.ssmlAnnouncement;
    }

    public int hashCode() {
        int iHashCode = this.announcement.hashCode() * 31;
        String str = this.ssmlAnnouncement;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        File file = this.file;
        return iHashCode2 + (file != null ? file.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder(this.announcement);
        builder.ssmlAnnouncement(getSsmlAnnouncement());
        builder.file(getFile());
        return builder;
    }

    @NotNull
    public String toString() {
        return "SpeechAnnouncement(announcement='" + this.announcement + "', ssmlAnnouncement='" + ((Object) this.ssmlAnnouncement) + "', file=" + this.file + ')';
    }

    private SpeechAnnouncement(String str, String str2, File file) {
        this.announcement = str;
        this.ssmlAnnouncement = str2;
        this.file = file;
    }
}
