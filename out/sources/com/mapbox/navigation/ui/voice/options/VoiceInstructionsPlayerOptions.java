package com.mapbox.navigation.ui.voice.options;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001 BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;", "", "focusGain", "", "streamType", "ttsStreamType", "usage", "contentType", "useLegacyApi", "", "checkIsLanguageAvailable", "abandonFocusDelay", "", "(IIIIIZZJ)V", "getAbandonFocusDelay", "()J", "getCheckIsLanguageAvailable", "()Z", "getContentType", "()I", "getFocusGain", "getStreamType", "getTtsStreamType", "getUsage", "getUseLegacyApi", "equals", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions$Builder;", "toString", "", "Builder", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VoiceInstructionsPlayerOptions {
    private final long abandonFocusDelay;
    private final boolean checkIsLanguageAvailable;
    private final int contentType;
    private final int focusGain;
    private final int streamType;
    private final int ttsStreamType;
    private final int usage;
    private final boolean useLegacyApi;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions$Builder;", "", "()V", "abandonFocusDelay", "", "checkIsLanguageAvailable", "", "contentType", "", "focusGain", "streamType", "ttsStreamType", "usage", "useLegacyApi", "milliseconds", "build", "Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;", "Companion", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private static final Companion Companion = new Companion(null);

        @Deprecated
        @NotNull
        private static final List<Integer> validFocusGainValues = f.n(1, 2, 3, 4);
        private long abandonFocusDelay;
        private boolean useLegacyApi;
        private int focusGain = 3;
        private int streamType = 3;
        private int ttsStreamType = 3;
        private int usage = 12;
        private int contentType = 2;
        private boolean checkIsLanguageAvailable = true;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions$Builder$Companion;", "", "()V", "validFocusGainValues", "", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        @NotNull
        public final Builder abandonFocusDelay(long milliseconds) {
            this.abandonFocusDelay = milliseconds;
            return this;
        }

        @NotNull
        public final VoiceInstructionsPlayerOptions build() {
            return new VoiceInstructionsPlayerOptions(this.focusGain, this.streamType, this.ttsStreamType, this.usage, this.contentType, this.useLegacyApi, this.checkIsLanguageAvailable, this.abandonFocusDelay, null);
        }

        @NotNull
        public final Builder checkIsLanguageAvailable(boolean checkIsLanguageAvailable) {
            this.checkIsLanguageAvailable = checkIsLanguageAvailable;
            return this;
        }

        @NotNull
        public final Builder contentType(int contentType) {
            this.contentType = contentType;
            return this;
        }

        @NotNull
        public final Builder focusGain(int focusGain) {
            if (!validFocusGainValues.contains(Integer.valueOf(focusGain))) {
                throw new IllegalArgumentException("Valid values for focus requests are AudioManager.AUDIOFOCUS_GAIN, AudioManager.AUDIOFOCUS_GAIN_TRANSIENT, AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK and AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE.");
            }
            this.focusGain = focusGain;
            return this;
        }

        @NotNull
        public final Builder streamType(int streamType) {
            this.streamType = streamType;
            return this;
        }

        @NotNull
        public final Builder ttsStreamType(int streamType) {
            this.ttsStreamType = streamType;
            return this;
        }

        @NotNull
        public final Builder usage(int usage) {
            this.usage = usage;
            return this;
        }

        @NotNull
        public final Builder useLegacyApi(boolean useLegacyApi) {
            this.useLegacyApi = useLegacyApi;
            return this;
        }
    }

    public /* synthetic */ VoiceInstructionsPlayerOptions(int i7, int i8, int i9, int i10, int i11, boolean z6, boolean z7, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9, i10, i11, z6, z7, j7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(VoiceInstructionsPlayerOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.voice.options.VoiceInstructionsPlayerOptions");
        }
        VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptions = (VoiceInstructionsPlayerOptions) other;
        return this.focusGain == voiceInstructionsPlayerOptions.focusGain && this.streamType == voiceInstructionsPlayerOptions.streamType && this.ttsStreamType == voiceInstructionsPlayerOptions.ttsStreamType && this.usage == voiceInstructionsPlayerOptions.usage && this.contentType == voiceInstructionsPlayerOptions.contentType && this.useLegacyApi == voiceInstructionsPlayerOptions.useLegacyApi && this.checkIsLanguageAvailable == voiceInstructionsPlayerOptions.checkIsLanguageAvailable && this.abandonFocusDelay == voiceInstructionsPlayerOptions.abandonFocusDelay;
    }

    public final long getAbandonFocusDelay() {
        return this.abandonFocusDelay;
    }

    public final boolean getCheckIsLanguageAvailable() {
        return this.checkIsLanguageAvailable;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final int getFocusGain() {
        return this.focusGain;
    }

    public final int getStreamType() {
        return this.streamType;
    }

    public final int getTtsStreamType() {
        return this.ttsStreamType;
    }

    public final int getUsage() {
        return this.usage;
    }

    public final boolean getUseLegacyApi() {
        return this.useLegacyApi;
    }

    public int hashCode() {
        return (((((((((((((this.focusGain * 31) + this.streamType) * 31) + this.ttsStreamType) * 31) + this.usage) * 31) + this.contentType) * 31) + Boolean.hashCode(this.useLegacyApi)) * 31) + Boolean.hashCode(this.checkIsLanguageAvailable)) * 31) + Long.hashCode(this.abandonFocusDelay);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.focusGain(getFocusGain());
        builder.streamType(getStreamType());
        builder.ttsStreamType(getTtsStreamType());
        builder.usage(getUsage());
        builder.contentType(getContentType());
        builder.useLegacyApi(getUseLegacyApi());
        builder.checkIsLanguageAvailable(getCheckIsLanguageAvailable());
        builder.abandonFocusDelay(getAbandonFocusDelay());
        return builder;
    }

    @NotNull
    public String toString() {
        return "VoiceInstructionsPlayerOptions(focusGain=" + this.focusGain + ", streamType=" + this.streamType + ", ttsStreamType=" + this.ttsStreamType + ", usage=" + this.usage + ", contentType=" + this.contentType + ", useLegacyApi=" + this.useLegacyApi + ", checkIsLanguageAvailable=" + this.checkIsLanguageAvailable + ", abandonFocusDelay=" + this.abandonFocusDelay + ')';
    }

    private VoiceInstructionsPlayerOptions(int i7, int i8, int i9, int i10, int i11, boolean z6, boolean z7, long j7) {
        this.focusGain = i7;
        this.streamType = i8;
        this.ttsStreamType = i9;
        this.usage = i10;
        this.contentType = i11;
        this.useLegacyApi = z6;
        this.checkIsLanguageAvailable = z7;
        this.abandonFocusDelay = j7;
    }
}
