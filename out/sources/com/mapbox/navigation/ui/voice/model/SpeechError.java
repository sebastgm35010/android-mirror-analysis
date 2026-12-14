package com.mapbox.navigation.ui.voice.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/SpeechError;", "", "errorMessage", "", "throwable", "", "fallback", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;)V", "getErrorMessage", "()Ljava/lang/String;", "getFallback", "()Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "getThrowable", "()Ljava/lang/Throwable;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeechError {

    @NotNull
    private final String errorMessage;

    @NotNull
    private final SpeechAnnouncement fallback;

    @Nullable
    private final Throwable throwable;

    public SpeechError(@NotNull String errorMessage, @Nullable Throwable th, @NotNull SpeechAnnouncement fallback) {
        Intrinsics.j(errorMessage, "errorMessage");
        Intrinsics.j(fallback, "fallback");
        this.errorMessage = errorMessage;
        this.throwable = th;
        this.fallback = fallback;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final SpeechAnnouncement getFallback() {
        return this.fallback;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }
}
