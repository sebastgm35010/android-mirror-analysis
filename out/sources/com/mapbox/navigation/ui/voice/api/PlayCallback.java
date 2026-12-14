package com.mapbox.navigation.ui.voice.api;

import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/PlayCallback;", "", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "consumer", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "(Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "getAnnouncement", "()Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "getConsumer", "()Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class PlayCallback {

    @NotNull
    private final SpeechAnnouncement announcement;

    @NotNull
    private final MapboxNavigationConsumer<SpeechAnnouncement> consumer;

    public PlayCallback(@NotNull SpeechAnnouncement announcement, @NotNull MapboxNavigationConsumer<SpeechAnnouncement> consumer) {
        Intrinsics.j(announcement, "announcement");
        Intrinsics.j(consumer, "consumer");
        this.announcement = announcement;
        this.consumer = consumer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayCallback copy$default(PlayCallback playCallback, SpeechAnnouncement speechAnnouncement, MapboxNavigationConsumer mapboxNavigationConsumer, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            speechAnnouncement = playCallback.announcement;
        }
        if ((i7 & 2) != 0) {
            mapboxNavigationConsumer = playCallback.consumer;
        }
        return playCallback.copy(speechAnnouncement, mapboxNavigationConsumer);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpeechAnnouncement getAnnouncement() {
        return this.announcement;
    }

    @NotNull
    public final MapboxNavigationConsumer<SpeechAnnouncement> component2() {
        return this.consumer;
    }

    @NotNull
    public final PlayCallback copy(@NotNull SpeechAnnouncement announcement, @NotNull MapboxNavigationConsumer<SpeechAnnouncement> consumer) {
        Intrinsics.j(announcement, "announcement");
        Intrinsics.j(consumer, "consumer");
        return new PlayCallback(announcement, consumer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayCallback)) {
            return false;
        }
        PlayCallback playCallback = (PlayCallback) other;
        return Intrinsics.e(this.announcement, playCallback.announcement) && Intrinsics.e(this.consumer, playCallback.consumer);
    }

    @NotNull
    public final SpeechAnnouncement getAnnouncement() {
        return this.announcement;
    }

    @NotNull
    public final MapboxNavigationConsumer<SpeechAnnouncement> getConsumer() {
        return this.consumer;
    }

    public int hashCode() {
        return (this.announcement.hashCode() * 31) + this.consumer.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlayCallback(announcement=" + this.announcement + ", consumer=" + this.consumer + ')';
    }
}
