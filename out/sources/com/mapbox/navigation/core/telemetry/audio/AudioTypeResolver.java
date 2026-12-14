package com.mapbox.navigation.core.telemetry.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.google.android.exoplayer2.util.MimeTypes;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u000f2\u00020\u0001:\u0005\u000e\u000f\u0010\u0011\u0012B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&R\u001a\u0010\u0003\u001a\u00020\u0000X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "", "()V", "chain", "getChain$libnavigation_core_release", "()Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "setChain$libnavigation_core_release", "(Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;)V", "nextChain", "", "obtainAudioType", "", "context", "Landroid/content/Context;", "Bluetooth", "Companion", "Headphones", "Speaker", "Unknown", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Bluetooth;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Headphones;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Speaker;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Unknown;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AudioTypeResolver {

    @Deprecated
    @NotNull
    private static final String BLUETOOTH = "bluetooth";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String HEADPHONES = "headphones";

    @Deprecated
    @NotNull
    private static final String SPEAKER = "speaker";

    @Deprecated
    @NotNull
    private static final String UNKNOWN = "unknown";
    public AudioTypeResolver chain;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Bluetooth;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "()V", "obtainAudioType", "", "context", "Landroid/content/Context;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Bluetooth extends AudioTypeResolver {
        public Bluetooth() {
            super(null);
        }

        @Override // com.mapbox.navigation.core.telemetry.audio.AudioTypeResolver
        @NotNull
        public String obtainAudioType(@NotNull Context context) {
            Intrinsics.j(context, "context");
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager == null) {
                return "unknown";
            }
            return audioManager.isBluetoothScoOn() ? "bluetooth" : getChain$libnavigation_core_release().obtainAudioType(context);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Companion;", "", "()V", "BLUETOOTH", "", "HEADPHONES", "SPEAKER", GrsBaseInfo.CountryCodeSource.UNKNOWN, "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Headphones;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "()V", "obtainAudioType", "", "context", "Landroid/content/Context;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Headphones extends AudioTypeResolver {
        public Headphones() {
            super(null);
        }

        @Override // com.mapbox.navigation.core.telemetry.audio.AudioTypeResolver
        @NotNull
        public String obtainAudioType(@NotNull Context context) {
            Intrinsics.j(context, "context");
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager == null) {
                return "unknown";
            }
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            Intrinsics.i(devices, "devices");
            return devices.length == 0 ? getChain$libnavigation_core_release().obtainAudioType(context) : AudioTypeResolver.HEADPHONES;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Speaker;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "()V", "obtainAudioType", "", "context", "Landroid/content/Context;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Speaker extends AudioTypeResolver {
        public Speaker() {
            super(null);
        }

        @Override // com.mapbox.navigation.core.telemetry.audio.AudioTypeResolver
        @NotNull
        public String obtainAudioType(@NotNull Context context) {
            Intrinsics.j(context, "context");
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager == null) {
                return "unknown";
            }
            return audioManager.isSpeakerphoneOn() ? AudioTypeResolver.SPEAKER : getChain$libnavigation_core_release().obtainAudioType(context);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver$Unknown;", "Lcom/mapbox/navigation/core/telemetry/audio/AudioTypeResolver;", "()V", "nextChain", "", "chain", "obtainAudioType", "", "context", "Landroid/content/Context;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Unknown extends AudioTypeResolver {
        public Unknown() {
            super(null);
        }

        @Override // com.mapbox.navigation.core.telemetry.audio.AudioTypeResolver
        public void nextChain(@NotNull AudioTypeResolver chain) {
            Intrinsics.j(chain, "chain");
        }

        @Override // com.mapbox.navigation.core.telemetry.audio.AudioTypeResolver
        @NotNull
        public String obtainAudioType(@NotNull Context context) {
            Intrinsics.j(context, "context");
            return "unknown";
        }
    }

    public /* synthetic */ AudioTypeResolver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final AudioTypeResolver getChain$libnavigation_core_release() {
        AudioTypeResolver audioTypeResolver = this.chain;
        if (audioTypeResolver != null) {
            return audioTypeResolver;
        }
        Intrinsics.B("chain");
        return null;
    }

    public void nextChain(@NotNull AudioTypeResolver chain) {
        Intrinsics.j(chain, "chain");
        setChain$libnavigation_core_release(chain);
    }

    @NotNull
    public abstract String obtainAudioType(@NotNull Context context);

    public final void setChain$libnavigation_core_release(@NotNull AudioTypeResolver audioTypeResolver) {
        Intrinsics.j(audioTypeResolver, "<set-?>");
        this.chain = audioTypeResolver;
    }

    private AudioTypeResolver() {
    }
}
