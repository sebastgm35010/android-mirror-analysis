package com.mapbox.navigation.ui.voice.model;

import androidx.annotation.FloatRange;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/SpeechVolume;", "", HttpConstants.LEVEL, "", "(F)V", "getLevel", "()F", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SpeechVolume {
    private final float level;

    public SpeechVolume(@FloatRange(from = 0.0d, to = 1.0d) float f7) {
        this.level = f7;
        double d7 = f7;
        boolean z6 = false;
        if (0.0d <= d7 && d7 <= 1.0d) {
            z6 = true;
        }
        if (!z6) {
            throw new IllegalArgumentException("Volume level must be between [0.0..1.0]".toString());
        }
    }

    public static /* synthetic */ SpeechVolume copy$default(SpeechVolume speechVolume, float f7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = speechVolume.level;
        }
        return speechVolume.copy(f7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getLevel() {
        return this.level;
    }

    @NotNull
    public final SpeechVolume copy(@FloatRange(from = 0.0d, to = 1.0d) float level) {
        return new SpeechVolume(level);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SpeechVolume) && Intrinsics.e(Float.valueOf(this.level), Float.valueOf(((SpeechVolume) other).level));
    }

    public final float getLevel() {
        return this.level;
    }

    public int hashCode() {
        return Float.hashCode(this.level);
    }

    @NotNull
    public String toString() {
        return "SpeechVolume(level=" + this.level + ')';
    }
}
