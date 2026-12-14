package com.mapbox.navigation.ui.voice.api;

import androidx.core.os.TraceCompat;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.VoiceInstructionsTextPlayer$initializeWithLanguage$1", f = "VoiceInstructionsTextPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VoiceInstructionsTextPlayer$initializeWithLanguage$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Locale $language;
    int label;
    final /* synthetic */ VoiceInstructionsTextPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceInstructionsTextPlayer$initializeWithLanguage$1(VoiceInstructionsTextPlayer voiceInstructionsTextPlayer, Locale locale, Continuation<? super VoiceInstructionsTextPlayer$initializeWithLanguage$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceInstructionsTextPlayer;
        this.$language = locale;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VoiceInstructionsTextPlayer$initializeWithLanguage$1(this.this$0, this.$language, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        VoiceInstructionsTextPlayer voiceInstructionsTextPlayer = this.this$0;
        Locale locale = this.$language;
        TraceCompat.beginSection("VoiceInstructionsTextPlayer.initializeWithLanguage");
        try {
            boolean z6 = true;
            if (voiceInstructionsTextPlayer.playerAttributes.getOptions().getCheckIsLanguageAvailable() && voiceInstructionsTextPlayer.getTextToSpeech().isLanguageAvailable(locale) != 0) {
                z6 = false;
            }
            voiceInstructionsTextPlayer.setLanguageSupported$libnavui_voice_release(z6);
            if (voiceInstructionsTextPlayer.getIsLanguageSupported()) {
                voiceInstructionsTextPlayer.getTextToSpeech().setLanguage(locale);
            } else {
                VoiceInstructionsTextPlayer.Companion unused = VoiceInstructionsTextPlayer.Companion;
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE("Language is not supported", "VoiceInstructionsTextPlayer");
                }
            }
            Unit unit = Unit.f48771a;
            return Unit.f48771a;
        } finally {
            TraceCompat.endSection();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((VoiceInstructionsTextPlayer$initializeWithLanguage$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
