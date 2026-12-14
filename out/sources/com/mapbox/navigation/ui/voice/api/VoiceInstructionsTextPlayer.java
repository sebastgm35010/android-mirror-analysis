package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.core.os.TraceCompat;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.SpeechVolume;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.umeng.analytics.pro.bc;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001:B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0002J\u0015\u0010.\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020/H\u0001¢\u0006\u0002\b0J\u0018\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\nH\u0016J\u0010\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u0005H\u0002J\b\u00104\u001a\u00020,H\u0002J\b\u00105\u001a\u00020,H\u0016J\u000e\u00106\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u00107\u001a\u00020,2\u0006\u00108\u001a\u000209H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u00020\u001d8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R$\u0010$\u001a\u00020%8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b&\u0010\u000e\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006;"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsTextPlayer;", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayer;", "context", "Landroid/content/Context;", bc.N, "", "playerAttributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "(Landroid/content/Context;Ljava/lang/String;Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;)V", "clientCallback", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerCallback;", "currentPlay", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "getCurrentPlay$libnavui_voice_release$annotations", "()V", "getCurrentPlay$libnavui_voice_release", "()Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "setCurrentPlay$libnavui_voice_release", "(Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;)V", "isLanguageSupported", "", "isLanguageSupported$libnavui_voice_release$annotations", "isLanguageSupported$libnavui_voice_release", "()Z", "setLanguageSupported$libnavui_voice_release", "(Z)V", "jobControl", "Lcom/mapbox/navigation/utils/internal/JobControl;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "getTextToSpeech$libnavui_voice_release$annotations", "getTextToSpeech$libnavui_voice_release", "()Landroid/speech/tts/TextToSpeech;", "textToSpeechInitStatus", "", "Ljava/lang/Integer;", "volumeLevel", "", "getVolumeLevel$libnavui_voice_release$annotations", "getVolumeLevel$libnavui_voice_release", "()F", "setVolumeLevel$libnavui_voice_release", "(F)V", "clear", "", "donePlaying", "initializeWithLanguage", "Ljava/util/Locale;", "initializeWithLanguage$libnavui_voice_release", "play", "announcement", "callback", "setUpUtteranceProgressListener", "shutdown", "updateLanguage", MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, "state", "Lcom/mapbox/navigation/ui/voice/model/SpeechVolume;", "Companion", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VoiceInstructionsTextPlayer implements VoiceInstructionsPlayer {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String DEFAULT_UTTERANCE_ID = "default_id";

    @Deprecated
    private static final float DEFAULT_VOLUME_LEVEL = 1.0f;

    @Deprecated
    @NotNull
    private static final String LANGUAGE_NOT_SUPPORTED = "Language is not supported";

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "VoiceInstructionsTextPlayer";

    @Deprecated
    private static final float MUTE_VOLUME_LEVEL = 0.0f;

    @Deprecated
    @NotNull
    private static final String TRACE_GET_TTS = "VoiceInstructionsTextPlayer.getTextToSpeech";

    @Deprecated
    @NotNull
    private static final String TRACE_INIT_LANG = "VoiceInstructionsTextPlayer.initializeWithLanguage";

    @Deprecated
    @NotNull
    private static final String TRACE_PLAY = "VoiceInstructionsTextPlayer.play";

    @Nullable
    private VoiceInstructionsPlayerCallback clientCallback;

    @NotNull
    private final Context context;

    @Nullable
    private SpeechAnnouncement currentPlay;
    private boolean isLanguageSupported;

    @NotNull
    private final JobControl jobControl;

    @NotNull
    private String language;

    @NotNull
    private final VoiceInstructionsPlayerAttributes playerAttributes;

    @NotNull
    private final TextToSpeech textToSpeech;

    @Nullable
    private Integer textToSpeechInitStatus;
    private float volumeLevel;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0082\bJ\u0017\u0010\u0011\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0082\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsTextPlayer$Companion;", "", "()V", "DEFAULT_UTTERANCE_ID", "", "DEFAULT_VOLUME_LEVEL", "", "LANGUAGE_NOT_SUPPORTED", "LOG_CATEGORY", "MUTE_VOLUME_LEVEL", "TRACE_GET_TTS", "TRACE_INIT_LANG", "TRACE_PLAY", "logD", "", NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Function0;", "logE", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void logD(Function0<String> msg) {
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                LoggerProviderKt.logD((String) msg.invoke(), VoiceInstructionsTextPlayer.LOG_CATEGORY);
            }
        }

        private final void logE(Function0<String> msg) {
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                LoggerProviderKt.logE((String) msg.invoke(), VoiceInstructionsTextPlayer.LOG_CATEGORY);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.VoiceInstructionsTextPlayer$play$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.VoiceInstructionsTextPlayer$play$4", f = "VoiceInstructionsTextPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $announcement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$announcement = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoiceInstructionsTextPlayer.this.new AnonymousClass4(this.$announcement, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            VoiceInstructionsTextPlayer voiceInstructionsTextPlayer = VoiceInstructionsTextPlayer.this;
            String str = this.$announcement;
            TraceCompat.beginSection(VoiceInstructionsTextPlayer.TRACE_PLAY);
            try {
                Bundle bundleRetrieveBundle = BundleProvider.INSTANCE.retrieveBundle();
                bundleRetrieveBundle.putFloat(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, voiceInstructionsTextPlayer.getVolumeLevel());
                voiceInstructionsTextPlayer.playerAttributes.applyOn$libnavui_voice_release(voiceInstructionsTextPlayer.getTextToSpeech(), bundleRetrieveBundle);
                voiceInstructionsTextPlayer.getTextToSpeech().speak(str, 0, bundleRetrieveBundle, VoiceInstructionsTextPlayer.DEFAULT_UTTERANCE_ID);
                Unit unit = Unit.f48771a;
                return Unit.f48771a;
            } finally {
                TraceCompat.endSection();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public VoiceInstructionsTextPlayer(@NotNull Context context, @NotNull String language, @NotNull VoiceInstructionsPlayerAttributes playerAttributes) {
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
        Intrinsics.j(playerAttributes, "playerAttributes");
        this.context = context;
        this.language = language;
        this.playerAttributes = playerAttributes;
        this.jobControl = InternalJobControlFactory.INSTANCE.createDefaultScopeJobControl();
        TraceCompat.beginSection(TRACE_GET_TTS);
        try {
            TextToSpeechProvider textToSpeechProvider = TextToSpeechProvider.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "context.applicationContext");
            TextToSpeech textToSpeech = textToSpeechProvider.getTextToSpeech(applicationContext, new TextToSpeech.OnInitListener() { // from class: com.mapbox.navigation.ui.voice.api.p
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i7) {
                    VoiceInstructionsTextPlayer.m2295textToSpeech$lambda1$lambda0(this.f45513a, i7);
                }
            });
            TraceCompat.endSection();
            this.textToSpeech = textToSpeech;
            this.volumeLevel = 1.0f;
        } catch (Throwable th) {
            TraceCompat.endSection();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void donePlaying() {
        SpeechAnnouncement speechAnnouncement = this.currentPlay;
        if (speechAnnouncement == null) {
            return;
        }
        setCurrentPlay$libnavui_voice_release(null);
        VoiceInstructionsPlayerCallback voiceInstructionsPlayerCallback = this.clientCallback;
        if (voiceInstructionsPlayerCallback == null) {
            return;
        }
        voiceInstructionsPlayerCallback.onDone(speechAnnouncement);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentPlay$libnavui_voice_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getTextToSpeech$libnavui_voice_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getVolumeLevel$libnavui_voice_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void isLanguageSupported$libnavui_voice_release$annotations() {
    }

    private final void setUpUtteranceProgressListener() {
        this.textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.mapbox.navigation.ui.voice.api.VoiceInstructionsTextPlayer.setUpUtteranceProgressListener.1
            @Override // android.speech.tts.UtteranceProgressListener
            public void onDone(@Nullable String utteranceId) {
                VoiceInstructionsTextPlayer.this.donePlaying();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onError(@Nullable String utteranceId) {
                Companion unused = VoiceInstructionsTextPlayer.Companion;
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE("Unexpected TextToSpeech error", VoiceInstructionsTextPlayer.LOG_CATEGORY);
                }
                VoiceInstructionsTextPlayer.this.donePlaying();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onStart(@Nullable String utteranceId) {
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onStop(@Nullable String utteranceId, boolean interrupted) {
                VoiceInstructionsTextPlayer.this.donePlaying();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onError(@Nullable String utteranceId, int errorCode) {
                Companion unused = VoiceInstructionsTextPlayer.Companion;
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE(Intrinsics.s("TextToSpeech error: ", Integer.valueOf(errorCode)), VoiceInstructionsTextPlayer.LOG_CATEGORY);
                }
                VoiceInstructionsTextPlayer.this.donePlaying();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: textToSpeech$lambda-1$lambda-0, reason: not valid java name */
    public static final void m2295textToSpeech$lambda1$lambda0(VoiceInstructionsTextPlayer this$0, int i7) {
        Intrinsics.j(this$0, "this$0");
        this$0.textToSpeechInitStatus = Integer.valueOf(i7);
        if (i7 == 0) {
            this$0.initializeWithLanguage$libnavui_voice_release(new Locale(this$0.language));
            this$0.setUpUtteranceProgressListener();
        }
    }

    @Override // com.mapbox.navigation.ui.voice.api.VoiceInstructionsPlayer
    public void clear() {
        this.textToSpeech.stop();
        this.currentPlay = null;
    }

    @Nullable
    /* JADX INFO: renamed from: getCurrentPlay$libnavui_voice_release, reason: from getter */
    public final SpeechAnnouncement getCurrentPlay() {
        return this.currentPlay;
    }

    @NotNull
    /* JADX INFO: renamed from: getTextToSpeech$libnavui_voice_release, reason: from getter */
    public final TextToSpeech getTextToSpeech() {
        return this.textToSpeech;
    }

    /* JADX INFO: renamed from: getVolumeLevel$libnavui_voice_release, reason: from getter */
    public final float getVolumeLevel() {
        return this.volumeLevel;
    }

    @VisibleForTesting
    public final void initializeWithLanguage$libnavui_voice_release(@NotNull Locale language) {
        Intrinsics.j(language, "language");
        kotlinx.coroutines.l.d(this.jobControl.getScope(), null, null, new VoiceInstructionsTextPlayer$initializeWithLanguage$1(this, language, null), 3, null);
    }

    /* JADX INFO: renamed from: isLanguageSupported$libnavui_voice_release, reason: from getter */
    public final boolean getIsLanguageSupported() {
        return this.isLanguageSupported;
    }

    @Override // com.mapbox.navigation.ui.voice.api.VoiceInstructionsPlayer
    public void play(@NotNull SpeechAnnouncement announcement, @NotNull VoiceInstructionsPlayerCallback callback) {
        Intrinsics.j(announcement, "announcement");
        Intrinsics.j(callback, "callback");
        this.clientCallback = callback;
        if (!(this.currentPlay == null)) {
            throw new IllegalStateException("Only one announcement can be played at a time.".toString());
        }
        this.currentPlay = announcement;
        String announcement2 = announcement.getAnnouncement();
        if (this.isLanguageSupported && (!StringsKt__StringsKt.c0(announcement2))) {
            play(announcement2);
            return;
        }
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
            LoggerProviderKt.logE("Language is not supported or announcement from state is blank", LOG_CATEGORY);
        }
        donePlaying();
    }

    public final void setCurrentPlay$libnavui_voice_release(@Nullable SpeechAnnouncement speechAnnouncement) {
        this.currentPlay = speechAnnouncement;
    }

    public final void setLanguageSupported$libnavui_voice_release(boolean z6) {
        this.isLanguageSupported = z6;
    }

    public final void setVolumeLevel$libnavui_voice_release(float f7) {
        this.volumeLevel = f7;
    }

    @Override // com.mapbox.navigation.ui.voice.api.VoiceInstructionsPlayer
    public void shutdown() {
        f2.f(this.jobControl.getJob(), null, 1, null);
        this.textToSpeech.setOnUtteranceProgressListener(null);
        this.textToSpeech.shutdown();
        this.currentPlay = null;
        this.volumeLevel = 1.0f;
    }

    public final void updateLanguage(@NotNull String language) {
        Intrinsics.j(language, "language");
        this.language = language;
        Integer num = this.textToSpeechInitStatus;
        if (num != null && num.intValue() == 0) {
            initializeWithLanguage$libnavui_voice_release(new Locale(language));
        }
    }

    @Override // com.mapbox.navigation.ui.voice.api.VoiceInstructionsPlayer
    public void volume(@NotNull SpeechVolume state) {
        Intrinsics.j(state, "state");
        this.volumeLevel = state.getLevel();
        if (this.textToSpeech.isSpeaking() && state.getLevel() == 0.0f) {
            this.textToSpeech.stop();
        }
    }

    private final void play(String announcement) {
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD(Intrinsics.s("play: ", announcement), LOG_CATEGORY);
        }
        kotlinx.coroutines.l.d(this.jobControl.getScope(), null, null, new AnonymousClass4(announcement, null), 3, null);
    }
}
