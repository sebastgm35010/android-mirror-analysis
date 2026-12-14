package com.mapbox.navigation.core.telemetry.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeChain;", "", "()V", "setup", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "unknownAudioType", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Unknown;", "speakerAudioType", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Speaker;", "headphonesAudioType", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Headphones;", "bluetoothAudioType", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Bluetooth;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AudioTypeChain {
    public static /* synthetic */ AudioTypeResolver setup$default(AudioTypeChain audioTypeChain, AudioTypeResolver.Unknown unknown, AudioTypeResolver.Speaker speaker, AudioTypeResolver.Headphones headphones, AudioTypeResolver.Bluetooth bluetooth, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            unknown = new AudioTypeResolver.Unknown();
        }
        if ((i7 & 2) != 0) {
            speaker = new AudioTypeResolver.Speaker();
        }
        if ((i7 & 4) != 0) {
            headphones = new AudioTypeResolver.Headphones();
        }
        if ((i7 & 8) != 0) {
            bluetooth = new AudioTypeResolver.Bluetooth();
        }
        return audioTypeChain.setup(unknown, speaker, headphones, bluetooth);
    }

    @NotNull
    public final AudioTypeResolver setup(@NotNull AudioTypeResolver.Unknown unknownAudioType, @NotNull AudioTypeResolver.Speaker speakerAudioType, @NotNull AudioTypeResolver.Headphones headphonesAudioType, @NotNull AudioTypeResolver.Bluetooth bluetoothAudioType) {
        Intrinsics.j(unknownAudioType, "unknownAudioType");
        Intrinsics.j(speakerAudioType, "speakerAudioType");
        Intrinsics.j(headphonesAudioType, "headphonesAudioType");
        Intrinsics.j(bluetoothAudioType, "bluetoothAudioType");
        speakerAudioType.nextChain(unknownAudioType);
        headphonesAudioType.nextChain(speakerAudioType);
        bluetoothAudioType.nextChain(headphonesAudioType);
        return bluetoothAudioType;
    }
}
