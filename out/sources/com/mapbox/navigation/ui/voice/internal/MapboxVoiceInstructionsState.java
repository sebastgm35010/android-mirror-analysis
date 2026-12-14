package com.mapbox.navigation.ui.voice.internal;

import androidx.annotation.VisibleForTesting;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructionsState;", "Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions$State;", "isPlayable", "", "isFirst", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "(ZZLcom/mapbox/api/directions/v5/models/VoiceInstructions;)V", "()Z", "getVoiceInstructions", "()Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@VisibleForTesting
public final /* data */ class MapboxVoiceInstructionsState implements MapboxVoiceInstructions.State {
    private final boolean isFirst;
    private final boolean isPlayable;

    @Nullable
    private final VoiceInstructions voiceInstructions;

    public MapboxVoiceInstructionsState() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ MapboxVoiceInstructionsState copy$default(MapboxVoiceInstructionsState mapboxVoiceInstructionsState, boolean z6, boolean z7, VoiceInstructions voiceInstructions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = mapboxVoiceInstructionsState.getIsPlayable();
        }
        if ((i7 & 2) != 0) {
            z7 = mapboxVoiceInstructionsState.getIsFirst();
        }
        if ((i7 & 4) != 0) {
            voiceInstructions = mapboxVoiceInstructionsState.getVoiceInstructions();
        }
        return mapboxVoiceInstructionsState.copy(z6, z7, voiceInstructions);
    }

    public final boolean component1() {
        return getIsPlayable();
    }

    public final boolean component2() {
        return getIsFirst();
    }

    @Nullable
    public final VoiceInstructions component3() {
        return getVoiceInstructions();
    }

    @NotNull
    public final MapboxVoiceInstructionsState copy(boolean isPlayable, boolean isFirst, @Nullable VoiceInstructions voiceInstructions) {
        return new MapboxVoiceInstructionsState(isPlayable, isFirst, voiceInstructions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapboxVoiceInstructionsState)) {
            return false;
        }
        MapboxVoiceInstructionsState mapboxVoiceInstructionsState = (MapboxVoiceInstructionsState) other;
        return getIsPlayable() == mapboxVoiceInstructionsState.getIsPlayable() && getIsFirst() == mapboxVoiceInstructionsState.getIsFirst() && Intrinsics.e(getVoiceInstructions(), mapboxVoiceInstructionsState.getVoiceInstructions());
    }

    @Override // com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions.State
    @Nullable
    public VoiceInstructions getVoiceInstructions() {
        return this.voiceInstructions;
    }

    public int hashCode() {
        boolean isPlayable = getIsPlayable();
        int i7 = isPlayable;
        if (isPlayable) {
            i7 = 1;
        }
        int i8 = i7 * 31;
        boolean isFirst = getIsFirst();
        return ((i8 + (isFirst ? 1 : isFirst)) * 31) + (getVoiceInstructions() == null ? 0 : getVoiceInstructions().hashCode());
    }

    @Override // com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions.State
    /* JADX INFO: renamed from: isFirst, reason: from getter */
    public boolean getIsFirst() {
        return this.isFirst;
    }

    @Override // com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions.State
    /* JADX INFO: renamed from: isPlayable, reason: from getter */
    public boolean getIsPlayable() {
        return this.isPlayable;
    }

    @NotNull
    public String toString() {
        return "MapboxVoiceInstructionsState(isPlayable=" + getIsPlayable() + ", isFirst=" + getIsFirst() + ", voiceInstructions=" + getVoiceInstructions() + ')';
    }

    public MapboxVoiceInstructionsState(boolean z6, boolean z7, @Nullable VoiceInstructions voiceInstructions) {
        this.isPlayable = z6;
        this.isFirst = z7;
        this.voiceInstructions = voiceInstructions;
    }

    public /* synthetic */ MapboxVoiceInstructionsState(boolean z6, boolean z7, VoiceInstructions voiceInstructions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z6, (i7 & 2) != 0 ? false : z7, (i7 & 4) != 0 ? null : voiceInstructions);
    }
}
