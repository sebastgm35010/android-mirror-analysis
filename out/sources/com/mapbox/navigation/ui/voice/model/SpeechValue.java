package com.mapbox.navigation.ui.voice.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/SpeechValue;", "", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "(Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;)V", "getAnnouncement", "()Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeechValue {

    @NotNull
    private final SpeechAnnouncement announcement;

    public SpeechValue(@NotNull SpeechAnnouncement announcement) {
        Intrinsics.j(announcement, "announcement");
        this.announcement = announcement;
    }

    @NotNull
    public final SpeechAnnouncement getAnnouncement() {
        return this.announcement;
    }
}
