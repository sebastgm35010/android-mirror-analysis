package com.mapbox.navigation.ui.voice.model;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/VoiceState;", "", "()V", "VoiceError", "VoiceFile", "Lcom/mapbox/navigation/ui/voice/model/VoiceState$VoiceFile;", "Lcom/mapbox/navigation/ui/voice/model/VoiceState$VoiceError;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class VoiceState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/VoiceState$VoiceError;", "Lcom/mapbox/navigation/ui/voice/model/VoiceState;", "exception", "", "(Ljava/lang/String;)V", "getException", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class VoiceError extends VoiceState {

        @NotNull
        private final String exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VoiceError(@NotNull String exception) {
            super(null);
            Intrinsics.j(exception, "exception");
            this.exception = exception;
        }

        public static /* synthetic */ VoiceError copy$default(VoiceError voiceError, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = voiceError.exception;
            }
            return voiceError.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getException() {
            return this.exception;
        }

        @NotNull
        public final VoiceError copy(@NotNull String exception) {
            Intrinsics.j(exception, "exception");
            return new VoiceError(exception);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VoiceError) && Intrinsics.e(this.exception, ((VoiceError) other).exception);
        }

        @NotNull
        public final String getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "VoiceError(exception=" + this.exception + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/VoiceState$VoiceFile;", "Lcom/mapbox/navigation/ui/voice/model/VoiceState;", "instructionFile", "Ljava/io/File;", "(Ljava/io/File;)V", "getInstructionFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class VoiceFile extends VoiceState {

        @NotNull
        private final File instructionFile;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VoiceFile(@NotNull File instructionFile) {
            super(null);
            Intrinsics.j(instructionFile, "instructionFile");
            this.instructionFile = instructionFile;
        }

        public static /* synthetic */ VoiceFile copy$default(VoiceFile voiceFile, File file, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                file = voiceFile.instructionFile;
            }
            return voiceFile.copy(file);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getInstructionFile() {
            return this.instructionFile;
        }

        @NotNull
        public final VoiceFile copy(@NotNull File instructionFile) {
            Intrinsics.j(instructionFile, "instructionFile");
            return new VoiceFile(instructionFile);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VoiceFile) && Intrinsics.e(this.instructionFile, ((VoiceFile) other).instructionFile);
        }

        @NotNull
        public final File getInstructionFile() {
            return this.instructionFile;
        }

        public int hashCode() {
            return this.instructionFile.hashCode();
        }

        @NotNull
        public String toString() {
            return "VoiceFile(instructionFile=" + this.instructionFile + ')';
        }
    }

    public /* synthetic */ VoiceState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private VoiceState() {
    }
}
