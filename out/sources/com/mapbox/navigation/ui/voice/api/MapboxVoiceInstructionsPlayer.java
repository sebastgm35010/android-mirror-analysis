package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import androidx.annotation.UiThread;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.utils.internal.Provider;
import com.mapbox.navigation.ui.voice.model.AudioFocusOwner;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.SpeechVolume;
import com.mapbox.navigation.ui.voice.options.VoiceInstructionsPlayerOptions;
import com.umeng.analytics.pro.bc;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u00014BC\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eB1\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u000f¢\u0006\u0002\u0010\u0011B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u0012J\u0012\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"H\u0002J\u0006\u0010#\u001a\u00020 J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0002J\u001c\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0)J\u0018\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002J\u0006\u0010/\u001a\u00020 J\u000e\u00100\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u00101\u001a\u00020 2\u0006\u00102\u001a\u000203J\f\u0010\u001f\u001a\u00020 *\u00020\nH\u0002R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "", "context", "Landroid/content/Context;", "accessToken", "", bc.N, "options", "Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;", "audioFocusDelegate", "Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;", "timerFactory", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Ljava/util/Timer;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "Lcom/mapbox/navigation/ui/voice/api/AudioFocusDelegate;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;Lcom/mapbox/navigation/ui/voice/api/AudioFocusDelegate;)V", "(Landroid/content/Context;Ljava/lang/String;Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;Lcom/mapbox/navigation/ui/voice/api/AudioFocusDelegate;)V", "(Landroid/content/Context;Ljava/lang/String;Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "abandonFocusTimer", "attributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "doneCallback", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerCallback;", "filePlayer", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsFilePlayer;", "playCallbackQueue", "Ljava/util/Queue;", "Lcom/mapbox/navigation/ui/voice/api/PlayCallback;", "textPlayer", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsTextPlayer;", "abandonFocus", "", "immediate", "", "clear", "finalize", "play", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "consumer", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "requestFocus", "owner", "Lcom/mapbox/navigation/ui/voice/model/AudioFocusOwner;", "callback", "Lcom/mapbox/navigation/ui/voice/api/AudioFocusRequestCallback;", "shutdown", "updateLanguage", MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, "state", "Lcom/mapbox/navigation/ui/voice/model/SpeechVolume;", "Companion", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxVoiceInstructionsPlayer {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Nullable
    private Timer abandonFocusTimer;

    @NotNull
    private final VoiceInstructionsPlayerAttributes attributes;

    @NotNull
    private final AsyncAudioFocusDelegate audioFocusDelegate;

    @NotNull
    private final Context context;

    @NotNull
    private final VoiceInstructionsPlayerCallback doneCallback;

    @NotNull
    private final VoiceInstructionsFilePlayer filePlayer;

    @NotNull
    private final VoiceInstructionsPlayerOptions options;

    @NotNull
    private final Queue<PlayCallback> playCallbackQueue;

    @NotNull
    private final VoiceInstructionsTextPlayer textPlayer;

    @NotNull
    private Provider<Timer> timerFactory;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer$Companion;", "", "()V", "defaultOptions", "Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;", "defaultTimerFactory", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Ljava/util/Timer;", "wrapDelegate", "Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;", "delegate", "Lcom/mapbox/navigation/ui/voice/api/AudioFocusDelegate;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VoiceInstructionsPlayerOptions defaultOptions() {
            return new VoiceInstructionsPlayerOptions.Builder().build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Provider<Timer> defaultTimerFactory() {
            return new Provider() { // from class: com.mapbox.navigation.ui.voice.api.i
                @Override // com.mapbox.navigation.ui.utils.internal.Provider
                public final Object get() {
                    return MapboxVoiceInstructionsPlayer.Companion.m2289defaultTimerFactory$lambda0();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: defaultTimerFactory$lambda-0, reason: not valid java name */
        public static final Timer m2289defaultTimerFactory$lambda0() {
            return new Timer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AsyncAudioFocusDelegate wrapDelegate(final AudioFocusDelegate delegate) {
            return new AsyncAudioFocusDelegate() { // from class: com.mapbox.navigation.ui.voice.api.MapboxVoiceInstructionsPlayer$Companion$wrapDelegate$1
                @Override // com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate
                public void abandonFocus(@NotNull AudioFocusRequestCallback callback) {
                    Intrinsics.j(callback, "callback");
                    callback.invoke(delegate.abandonFocus());
                }

                @Override // com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate
                public void requestFocus(@NotNull AudioFocusOwner owner, @NotNull AudioFocusRequestCallback callback) {
                    Intrinsics.j(owner, "owner");
                    Intrinsics.j(callback, "callback");
                    callback.invoke(delegate.requestFocus());
                }
            };
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioFocusOwner.values().length];
            iArr[AudioFocusOwner.MediaPlayer.ordinal()] = 1;
            iArr[AudioFocusOwner.TextToSpeech.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String language) {
        this(context, language, (VoiceInstructionsPlayerOptions) null, (AsyncAudioFocusDelegate) null, (Provider) null, 28, (DefaultConstructorMarker) null);
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
    }

    private final void abandonFocus(boolean immediate) {
        Timer timer = this.abandonFocusTimer;
        if (timer != null) {
            timer.cancel();
        }
        if (immediate) {
            abandonFocus(this.audioFocusDelegate);
            return;
        }
        Timer timer2 = this.timerFactory.get();
        timer2.schedule(new TimerTask() { // from class: com.mapbox.navigation.ui.voice.api.MapboxVoiceInstructionsPlayer$abandonFocus$lambda-4$$inlined$schedule$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer = this.this$0;
                mapboxVoiceInstructionsPlayer.abandonFocus(mapboxVoiceInstructionsPlayer.audioFocusDelegate);
            }
        }, this.options.getAbandonFocusDelay());
        Unit unit = Unit.f48771a;
        this.abandonFocusTimer = timer2;
    }

    static /* synthetic */ void abandonFocus$default(MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        mapboxVoiceInstructionsPlayer.abandonFocus(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: abandonFocus$lambda-5, reason: not valid java name */
    public static final void m2286abandonFocus$lambda5(boolean z6) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doneCallback$lambda-0, reason: not valid java name */
    public static final void m2287doneCallback$lambda0(MapboxVoiceInstructionsPlayer this$0, SpeechAnnouncement it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        PlayCallback playCallbackPoll = this$0.playCallbackQueue.poll();
        if (this$0.playCallbackQueue.isEmpty()) {
            abandonFocus$default(this$0, false, 1, null);
        }
        if (playCallbackPoll != null) {
            playCallbackPoll.getConsumer().accept(playCallbackPoll.getAnnouncement());
        }
        this$0.play();
    }

    private final void finalize() {
        this.playCallbackQueue.clear();
        abandonFocus(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: play$lambda-2, reason: not valid java name */
    public static final void m2288play$lambda2(AudioFocusOwner owner, MapboxVoiceInstructionsPlayer this$0, SpeechAnnouncement currentPlay, boolean z6) {
        Intrinsics.j(owner, "$owner");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(currentPlay, "$currentPlay");
        if (!z6) {
            this$0.doneCallback.onDone(currentPlay);
            return;
        }
        int i7 = WhenMappings.$EnumSwitchMapping$0[owner.ordinal()];
        if (i7 == 1) {
            this$0.filePlayer.play(currentPlay, this$0.doneCallback);
        } else {
            if (i7 != 2) {
                return;
            }
            this$0.textPlayer.play(currentPlay, this$0.doneCallback);
        }
    }

    private final void requestFocus(AudioFocusOwner owner, AudioFocusRequestCallback callback) {
        Timer timer = this.abandonFocusTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.audioFocusDelegate.requestFocus(owner, callback);
    }

    public final void clear() {
        finalize();
        this.filePlayer.clear();
        this.textPlayer.clear();
    }

    public final void play(@NotNull SpeechAnnouncement announcement, @NotNull MapboxNavigationConsumer<SpeechAnnouncement> consumer) {
        Intrinsics.j(announcement, "announcement");
        Intrinsics.j(consumer, "consumer");
        this.playCallbackQueue.add(new PlayCallback(announcement, consumer));
        if (this.playCallbackQueue.size() == 1) {
            play();
        }
    }

    public final void shutdown() {
        finalize();
        this.filePlayer.shutdown();
        this.textPlayer.shutdown();
    }

    public final void updateLanguage(@NotNull String language) {
        Intrinsics.j(language, "language");
        this.textPlayer.updateLanguage(language);
    }

    public final void volume(@NotNull SpeechVolume state) throws IllegalArgumentException {
        Intrinsics.j(state, "state");
        float level = state.getLevel();
        boolean z6 = false;
        if (0.0f <= level && level <= 1.0f) {
            z6 = true;
        }
        if (!z6) {
            throw new IllegalArgumentException("Volume must be in 0..1 range.".toString());
        }
        this.filePlayer.volume(state);
        this.textPlayer.volume(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options) {
        this(context, language, options, (AsyncAudioFocusDelegate) null, (Provider) null, 24, (DefaultConstructorMarker) null);
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options, @NotNull AsyncAudioFocusDelegate audioFocusDelegate) {
        this(context, language, options, audioFocusDelegate, (Provider) null, 16, (DefaultConstructorMarker) null);
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Intrinsics.j(audioFocusDelegate, "audioFocusDelegate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Access token is unused. Use the constructor that does not require it.")
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String accessToken, @NotNull String language) {
        this(context, accessToken, language, null, null, null, 56, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
    }

    private final void play() {
        final AudioFocusOwner audioFocusOwner;
        PlayCallback playCallbackPeek = this.playCallbackQueue.peek();
        if (playCallbackPeek == null) {
            return;
        }
        final SpeechAnnouncement announcement = playCallbackPeek.getAnnouncement();
        if (announcement.getFile() == null) {
            audioFocusOwner = AudioFocusOwner.TextToSpeech;
        } else {
            audioFocusOwner = AudioFocusOwner.MediaPlayer;
        }
        requestFocus(audioFocusOwner, new AudioFocusRequestCallback() { // from class: com.mapbox.navigation.ui.voice.api.g
            @Override // com.mapbox.navigation.ui.voice.api.AudioFocusRequestCallback
            public final void invoke(boolean z6) {
                MapboxVoiceInstructionsPlayer.m2288play$lambda2(audioFocusOwner, this, announcement, z6);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Access token is unused. Use the constructor that does not require it.")
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String accessToken, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options) {
        this(context, accessToken, language, options, null, null, 48, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Access token is unused. Use the constructor that does not require it.")
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String accessToken, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options, @NotNull AsyncAudioFocusDelegate audioFocusDelegate) {
        this(context, accessToken, language, options, audioFocusDelegate, null, 32, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Intrinsics.j(audioFocusDelegate, "audioFocusDelegate");
    }

    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options, @NotNull AsyncAudioFocusDelegate audioFocusDelegate, @NotNull Provider<Timer> timerFactory) {
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Intrinsics.j(audioFocusDelegate, "audioFocusDelegate");
        Intrinsics.j(timerFactory, "timerFactory");
        this.context = context;
        this.options = options;
        this.audioFocusDelegate = audioFocusDelegate;
        this.timerFactory = timerFactory;
        VoiceInstructionsPlayerAttributes voiceInstructionsPlayerAttributesRetrievePlayerAttributes = VoiceInstructionsPlayerAttributesProvider.INSTANCE.retrievePlayerAttributes(options);
        this.attributes = voiceInstructionsPlayerAttributesRetrievePlayerAttributes;
        this.playCallbackQueue = new ConcurrentLinkedQueue();
        this.filePlayer = VoiceInstructionsFilePlayerProvider.INSTANCE.retrieveVoiceInstructionsFilePlayer(context, voiceInstructionsPlayerAttributesRetrievePlayerAttributes);
        this.textPlayer = VoiceInstructionsTextPlayerProvider.INSTANCE.retrieveVoiceInstructionsTextPlayer(context, language, voiceInstructionsPlayerAttributesRetrievePlayerAttributes);
        this.doneCallback = new VoiceInstructionsPlayerCallback() { // from class: com.mapbox.navigation.ui.voice.api.f
            @Override // com.mapbox.navigation.ui.voice.api.VoiceInstructionsPlayerCallback
            public final void onDone(SpeechAnnouncement speechAnnouncement) {
                MapboxVoiceInstructionsPlayer.m2287doneCallback$lambda0(this.f45506a, speechAnnouncement);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void abandonFocus(AsyncAudioFocusDelegate asyncAudioFocusDelegate) {
        asyncAudioFocusDelegate.abandonFocus(new AudioFocusRequestCallback() { // from class: com.mapbox.navigation.ui.voice.api.h
            @Override // com.mapbox.navigation.ui.voice.api.AudioFocusRequestCallback
            public final void invoke(boolean z6) {
                MapboxVoiceInstructionsPlayer.m2286abandonFocus$lambda5(z6);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MapboxVoiceInstructionsPlayer(Context context, String str, VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptions, AsyncAudioFocusDelegate asyncAudioFocusDelegate, Provider provider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptionsDefaultOptions = (i7 & 4) != 0 ? Companion.defaultOptions() : voiceInstructionsPlayerOptions;
        this(context, str, voiceInstructionsPlayerOptionsDefaultOptions, (i7 & 8) != 0 ? AudioFocusDelegateProvider.INSTANCE.defaultAudioFocusDelegate(context, voiceInstructionsPlayerOptionsDefaultOptions) : asyncAudioFocusDelegate, (Provider<Timer>) ((i7 & 16) != 0 ? Companion.defaultTimerFactory() : provider));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MapboxVoiceInstructionsPlayer(Context context, String str, String str2, VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptions, AsyncAudioFocusDelegate asyncAudioFocusDelegate, Provider provider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptionsDefaultOptions = (i7 & 8) != 0 ? Companion.defaultOptions() : voiceInstructionsPlayerOptions;
        this(context, str, str2, voiceInstructionsPlayerOptionsDefaultOptions, (i7 & 16) != 0 ? AudioFocusDelegateProvider.INSTANCE.defaultAudioFocusDelegate(context, voiceInstructionsPlayerOptionsDefaultOptions) : asyncAudioFocusDelegate, (Provider<Timer>) ((i7 & 32) != 0 ? Companion.defaultTimerFactory() : provider));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Access token is unused. Use the constructor that does not require it.")
    @JvmOverloads
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String accessToken, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options, @NotNull AsyncAudioFocusDelegate audioFocusDelegate, @NotNull Provider<Timer> timerFactory) {
        this(context, language, options, audioFocusDelegate, timerFactory);
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Intrinsics.j(audioFocusDelegate, "audioFocusDelegate");
        Intrinsics.j(timerFactory, "timerFactory");
    }

    public /* synthetic */ MapboxVoiceInstructionsPlayer(Context context, String str, String str2, VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptions, AudioFocusDelegate audioFocusDelegate, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, (i7 & 8) != 0 ? Companion.defaultOptions() : voiceInstructionsPlayerOptions, audioFocusDelegate);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Access token is unused. Use the constructor that does not require it.")
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String accessToken, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options, @NotNull AudioFocusDelegate audioFocusDelegate) {
        this(context, language, options, audioFocusDelegate);
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Intrinsics.j(audioFocusDelegate, "audioFocusDelegate");
    }

    public /* synthetic */ MapboxVoiceInstructionsPlayer(Context context, String str, VoiceInstructionsPlayerOptions voiceInstructionsPlayerOptions, AudioFocusDelegate audioFocusDelegate, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i7 & 4) != 0 ? Companion.defaultOptions() : voiceInstructionsPlayerOptions, audioFocusDelegate);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxVoiceInstructionsPlayer(@NotNull Context context, @NotNull String language, @NotNull VoiceInstructionsPlayerOptions options, @NotNull AudioFocusDelegate audioFocusDelegate) {
        this(context, language, options, Companion.wrapDelegate(audioFocusDelegate), (Provider) null, 16, (DefaultConstructorMarker) null);
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Intrinsics.j(audioFocusDelegate, "audioFocusDelegate");
    }
}
