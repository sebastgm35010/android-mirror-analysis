package com.mapbox.navigation.ui.voice.api;

import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.VoiceState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceApi;", "", "clean", "", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "retrieveVoiceFile", "Lcom/mapbox/navigation/ui/voice/model/VoiceState;", "voiceInstruction", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface VoiceApi {
    void clean(@NotNull SpeechAnnouncement announcement);

    @Nullable
    Object retrieveVoiceFile(@NotNull VoiceInstructions voiceInstructions, @NotNull Continuation<? super VoiceState> continuation);
}
