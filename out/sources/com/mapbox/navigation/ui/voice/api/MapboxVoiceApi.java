package com.mapbox.navigation.ui.voice.api;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.VoiceState;
import java.io.ByteArrayInputStream;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J-\u0010\u0013\u001a\u0002H\u0014\"\b\b\u0000\u0010\u0015*\u00020\u0016\"\u0004\b\u0001\u0010\u0014*\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002H\u00140\u0017H\u0002¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceApi;", "Lcom/mapbox/navigation/ui/voice/api/VoiceApi;", "speechLoader", "Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechProvider;", "speechFileProvider", "Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechFileProvider;", "(Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechProvider;Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechFileProvider;)V", "cancel", "", "clean", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "genericError", "", "voiceInstruction", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "retrieveVoiceFile", "Lcom/mapbox/navigation/ui/voice/model/VoiceState;", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrThrow", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_EAST, "", "Lcom/mapbox/bindgen/Expected;", "(Lcom/mapbox/bindgen/Expected;)Ljava/lang/Object;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxVoiceApi implements VoiceApi {

    @NotNull
    private final MapboxSpeechFileProvider speechFileProvider;

    @NotNull
    private final MapboxSpeechProvider speechLoader;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxVoiceApi$retrieveVoiceFile$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxVoiceApi", f = "MapboxVoiceApi.kt", i = {0, 0, 0, 1, 1}, l = {25, 26}, m = "retrieveVoiceFile", n = {"this", "voiceInstruction", "$this$retrieveVoiceFile_u24lambda_u2d0", "this", "voiceInstruction"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxVoiceApi.this.retrieveVoiceFile(null, this);
        }
    }

    public MapboxVoiceApi(@NotNull MapboxSpeechProvider speechLoader, @NotNull MapboxSpeechFileProvider speechFileProvider) {
        Intrinsics.j(speechLoader, "speechLoader");
        Intrinsics.j(speechFileProvider, "speechFileProvider");
        this.speechLoader = speechLoader;
        this.speechFileProvider = speechFileProvider;
    }

    private final String genericError(VoiceInstructions voiceInstruction) {
        return Intrinsics.s("Cannot load voice instructions ", voiceInstruction);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    private final <E extends Throwable, V> V getOrThrow(Expected<E, V> expected) throws E {
        if (!expected.isError()) {
            V value = expected.getValue();
            Intrinsics.g(value);
            return value;
        }
        E error = expected.getError();
        Intrinsics.g(error);
        Intrinsics.i(error, "error!!");
        throw error;
    }

    public final void cancel() {
        this.speechFileProvider.cancel();
    }

    @Override // com.mapbox.navigation.ui.voice.api.VoiceApi
    public void clean(@NotNull SpeechAnnouncement announcement) {
        Intrinsics.j(announcement, "announcement");
        File file = announcement.getFile();
        if (file == null) {
            return;
        }
        this.speechFileProvider.delete(file);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.navigation.ui.voice.api.VoiceApi
    @Nullable
    public Object retrieveVoiceFile(@NotNull VoiceInstructions voiceInstructions, @NotNull Continuation<? super VoiceState> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MapboxVoiceApi mapboxVoiceApi;
        MapboxVoiceApi mapboxVoiceApi2;
        MapboxVoiceApi mapboxVoiceApi3;
        VoiceInstructions voiceInstructions2;
        MapboxVoiceApi mapboxVoiceApi4;
        Object objB;
        Throwable thD;
        String localizedMessage;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLoad = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objLoad);
            try {
                Result.Companion companion = Result.INSTANCE;
                MapboxSpeechProvider mapboxSpeechProvider = this.speechLoader;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = voiceInstructions;
                anonymousClass1.L$2 = this;
                anonymousClass1.L$3 = this;
                anonymousClass1.label = 1;
                objLoad = mapboxSpeechProvider.load(voiceInstructions, anonymousClass1);
                if (objLoad == objC) {
                    return objC;
                }
                mapboxVoiceApi2 = this;
                mapboxVoiceApi3 = mapboxVoiceApi2;
                voiceInstructions2 = voiceInstructions;
                mapboxVoiceApi4 = mapboxVoiceApi3;
            } catch (Throwable th) {
                th = th;
                mapboxVoiceApi = this;
                Result.Companion companion2 = Result.INSTANCE;
                objB = Result.b(ResultKt.a(th));
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                voiceInstructions = (VoiceInstructions) anonymousClass1.L$1;
                mapboxVoiceApi = (MapboxVoiceApi) anonymousClass1.L$0;
                try {
                    ResultKt.b(objLoad);
                    objB = Result.b(new VoiceState.VoiceFile((File) objLoad));
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objB = Result.b(ResultKt.a(th));
                }
                thD = Result.d(objB);
                if (thD != null) {
                    localizedMessage = thD.getLocalizedMessage();
                    if (localizedMessage == null) {
                        localizedMessage = mapboxVoiceApi.genericError(voiceInstructions);
                    }
                    objB = new VoiceState.VoiceError(localizedMessage);
                }
                return objB;
            }
            mapboxVoiceApi4 = (MapboxVoiceApi) anonymousClass1.L$3;
            mapboxVoiceApi2 = (MapboxVoiceApi) anonymousClass1.L$2;
            voiceInstructions2 = (VoiceInstructions) anonymousClass1.L$1;
            mapboxVoiceApi3 = (MapboxVoiceApi) anonymousClass1.L$0;
            try {
                ResultKt.b(objLoad);
            } catch (Throwable th3) {
                th = th3;
                voiceInstructions = voiceInstructions2;
                mapboxVoiceApi = mapboxVoiceApi3;
                Result.Companion companion4 = Result.INSTANCE;
                objB = Result.b(ResultKt.a(th));
            }
        }
        byte[] bArr = (byte[]) mapboxVoiceApi4.getOrThrow((Expected) objLoad);
        MapboxSpeechFileProvider mapboxSpeechFileProvider = mapboxVoiceApi2.speechFileProvider;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        anonymousClass1.L$0 = mapboxVoiceApi3;
        anonymousClass1.L$1 = voiceInstructions2;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        objLoad = mapboxSpeechFileProvider.generateVoiceFileFrom(byteArrayInputStream, anonymousClass1);
        if (objLoad == objC) {
            return objC;
        }
        voiceInstructions = voiceInstructions2;
        mapboxVoiceApi = mapboxVoiceApi3;
        objB = Result.b(new VoiceState.VoiceFile((File) objLoad));
        thD = Result.d(objB);
        if (thD != null) {
            localizedMessage = thD.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = mapboxVoiceApi.genericError(voiceInstructions);
            }
            objB = new VoiceState.VoiceError(localizedMessage);
        }
        return objB;
    }
}
