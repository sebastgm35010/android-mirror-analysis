package com.mapbox.navigation.ui.voice.api;

import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.TypeAndAnnouncement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0002J\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsParser;", "", "()V", "SSML_TYPE", "", "TEXT_TYPE", "invalidInstructionsError", "Ljava/lang/Error;", "Lkotlin/Error;", "parse", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/navigation/ui/voice/model/TypeAndAnnouncement;", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "speechAnnouncement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "announcement", "ssmlAnnouncement", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VoiceInstructionsParser {

    @NotNull
    public static final VoiceInstructionsParser INSTANCE = new VoiceInstructionsParser();

    @NotNull
    private static final String SSML_TYPE = "ssml";

    @NotNull
    private static final String TEXT_TYPE = "text";

    private VoiceInstructionsParser() {
    }

    private final Error invalidInstructionsError() {
        return new Error("VoiceInstructions ssmlAnnouncement / announcement can't be null or blank");
    }

    @NotNull
    public final Expected<Throwable, TypeAndAnnouncement> parse(@NotNull SpeechAnnouncement speechAnnouncement) {
        Intrinsics.j(speechAnnouncement, "speechAnnouncement");
        return parse(speechAnnouncement.getAnnouncement(), speechAnnouncement.getSsmlAnnouncement());
    }

    @NotNull
    public final Expected<Throwable, TypeAndAnnouncement> parse(@NotNull VoiceInstructions voiceInstructions) {
        Intrinsics.j(voiceInstructions, "voiceInstructions");
        return parse(voiceInstructions.announcement(), voiceInstructions.ssmlAnnouncement());
    }

    private final Expected<Throwable, TypeAndAnnouncement> parse(String announcement, String ssmlAnnouncement) {
        Pair pair;
        if (ssmlAnnouncement == null || StringsKt__StringsKt.c0(ssmlAnnouncement)) {
            if (announcement != null && !StringsKt__StringsKt.c0(announcement)) {
                pair = new Pair("text", announcement);
            } else {
                Expected<Throwable, TypeAndAnnouncement> expectedCreateError = ExpectedFactory.createError(invalidInstructionsError());
                Intrinsics.i(expectedCreateError, "createError(invalidInstructionsError())");
                return expectedCreateError;
            }
        } else {
            pair = new Pair(SSML_TYPE, ssmlAnnouncement);
        }
        Expected<Throwable, TypeAndAnnouncement> expectedCreateValue = ExpectedFactory.createValue(new TypeAndAnnouncement((String) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), (String) pair.getSecond()));
        Intrinsics.i(expectedCreateValue, "createValue(TypeAndAnnou…ement(type, instruction))");
        return expectedCreateValue;
    }
}
