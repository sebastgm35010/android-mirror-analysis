package com.mapbox.navigation.ui.voice.internal.ui;

import kotlin.Metadata;
import kotlinx.coroutines.flow.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/ui/AudioComponentContract;", "", "", "mute", "()V", "unMute", "Lkotlinx/coroutines/flow/i0;", "", "isMuted", "()Lkotlinx/coroutines/flow/i0;", "isVisible", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1})
public interface AudioComponentContract {
    @NotNull
    i0 isMuted();

    @NotNull
    i0 isVisible();

    void mute();

    void unMute();
}
