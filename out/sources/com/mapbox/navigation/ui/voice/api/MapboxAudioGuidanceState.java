package com.mapbox.navigation.ui.voice.api;

import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B=\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidanceState;", "", "isPlayable", "", "isMuted", "isFirst", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "speechAnnouncement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "(ZZZLcom/mapbox/api/directions/v5/models/VoiceInstructions;Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;)V", "()Z", "getSpeechAnnouncement", "()Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "getVoiceInstructions", "()Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "equals", "other", "hashCode", "", "toString", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxAudioGuidanceState {
    private final boolean isFirst;
    private final boolean isMuted;
    private final boolean isPlayable;

    @Nullable
    private final SpeechAnnouncement speechAnnouncement;

    @Nullable
    private final VoiceInstructions voiceInstructions;

    public MapboxAudioGuidanceState() {
        this(false, false, false, null, null, 31, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MapboxAudioGuidanceState.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.voice.api.MapboxAudioGuidanceState");
        }
        MapboxAudioGuidanceState mapboxAudioGuidanceState = (MapboxAudioGuidanceState) other;
        return this.isPlayable == mapboxAudioGuidanceState.isPlayable && this.isMuted == mapboxAudioGuidanceState.isMuted && this.isFirst == mapboxAudioGuidanceState.isFirst && Intrinsics.e(this.voiceInstructions, mapboxAudioGuidanceState.voiceInstructions) && Intrinsics.e(this.speechAnnouncement, mapboxAudioGuidanceState.speechAnnouncement);
    }

    @Nullable
    public final SpeechAnnouncement getSpeechAnnouncement() {
        return this.speechAnnouncement;
    }

    @Nullable
    public final VoiceInstructions getVoiceInstructions() {
        return this.voiceInstructions;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isPlayable) * 31) + Boolean.hashCode(this.isMuted)) * 31) + Boolean.hashCode(this.isFirst)) * 31;
        VoiceInstructions voiceInstructions = this.voiceInstructions;
        int iHashCode2 = (iHashCode + (voiceInstructions == null ? 0 : voiceInstructions.hashCode())) * 31;
        SpeechAnnouncement speechAnnouncement = this.speechAnnouncement;
        return iHashCode2 + (speechAnnouncement != null ? speechAnnouncement.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isFirst, reason: from getter */
    public final boolean getIsFirst() {
        return this.isFirst;
    }

    /* JADX INFO: renamed from: isMuted, reason: from getter */
    public final boolean getIsMuted() {
        return this.isMuted;
    }

    /* JADX INFO: renamed from: isPlayable, reason: from getter */
    public final boolean getIsPlayable() {
        return this.isPlayable;
    }

    @NotNull
    public String toString() {
        return "MapboxAudioGuidanceState(isPlayable=" + this.isPlayable + ", isMuted=" + this.isMuted + ", isFirst=" + this.isFirst + ", voiceInstructions=" + this.voiceInstructions + ", speechAnnouncement=" + this.speechAnnouncement + ')';
    }

    public MapboxAudioGuidanceState(boolean z6, boolean z7, boolean z8, @Nullable VoiceInstructions voiceInstructions, @Nullable SpeechAnnouncement speechAnnouncement) {
        this.isPlayable = z6;
        this.isMuted = z7;
        this.isFirst = z8;
        this.voiceInstructions = voiceInstructions;
        this.speechAnnouncement = speechAnnouncement;
    }

    public /* synthetic */ MapboxAudioGuidanceState(boolean z6, boolean z7, boolean z8, VoiceInstructions voiceInstructions, SpeechAnnouncement speechAnnouncement, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z6, (i7 & 2) != 0 ? false : z7, (i7 & 4) == 0 ? z8 : false, (i7 & 8) != 0 ? null : voiceInstructions, (i7 & 16) != 0 ? null : speechAnnouncement);
    }
}
