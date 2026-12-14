package net.easyconn.carman.speech;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.VoiceBridgeUtils;

/* JADX INFO: loaded from: classes8.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static x f57310b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextToSpeech f57311a;

    class a extends UtteranceProgressListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f57312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f57313b;

        a(boolean z6, b bVar) {
            this.f57312a = z6;
            this.f57313b = bVar;
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onDone(String str) {
            L.d("TTSPlayer", "onDone");
            b bVar = this.f57313b;
            if (bVar != null) {
                bVar.a();
            }
            if (this.f57312a) {
                x.this.b();
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(String str) {
            L.w("TTSPlayer", "onError");
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onStart(String str) {
            if (this.f57312a) {
                MusicPlayerStatusManager.getInstance(x.this.e()).requestAudioFocusBySelf(3, 3, MusicPlayerStatusManager.AUDIO_FOCUS_TTS_PLAY);
                MusicPlayerStatusManager.getInstance(x.this.e()).pausePlayByTTS();
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onStop(String str, boolean z6) {
            super.onStop(str, z6);
            L.d("TTSPlayer", "onStop: " + z6);
            if (this.f57312a) {
                x.this.b();
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(String str, int i7) {
            super.onError(str, i7);
            L.w("TTSPlayer", "onError: " + i7);
            if (this.f57312a) {
                x.this.b();
            }
        }
    }

    public interface b {
        void a();
    }

    private x() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        MusicPlayerStatusManager.getInstance(e()).abandonAudioFocusBySelf(3, MusicPlayerStatusManager.AUDIO_FOCUS_TTS_PLAY);
        MusicPlayerStatusManager.getInstance(e()).resumePlayByTTS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context e() {
        return net.easyconn.carman.common.base.x.a();
    }

    public static x f() {
        if (f57310b == null) {
            f57310b = new x();
        }
        return f57310b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(int i7) {
        L.d("TTSPlayer", "onInit status: " + i7);
    }

    public void g() {
        if (this.f57311a == null) {
            this.f57311a = new TextToSpeech(net.easyconn.carman.common.base.x.a(), new TextToSpeech.OnInitListener() { // from class: net.easyconn.carman.speech.w
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i7) {
                    x.h(i7);
                }
            });
        }
        L.d("TTSPlayer", "init");
    }

    public void i() {
        TextToSpeech textToSpeech = this.f57311a;
        if (textToSpeech != null) {
            textToSpeech.stop();
            this.f57311a.shutdown();
            this.f57311a = null;
        }
    }

    public void j() {
        TextToSpeech textToSpeech = this.f57311a;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
    }

    public void k(String str, b bVar) {
        l(str, bVar, false);
    }

    public void l(String str, b bVar, boolean z6) {
        l2.v vVarM = l2.v.m(e());
        if (vVarM.o() || vVarM.p() || VoiceBridgeUtils.getImpl().isCalling()) {
            L.d("TTSPlayer", "skip play tts when phone call");
            return;
        }
        if (this.f57311a == null) {
            L.w("TTSPlayer", "mTextToSpeech is null");
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.f57311a.setOnUtteranceProgressListener(new a(z6, bVar));
        L.d("TTSPlayer", "speak result is: " + this.f57311a.speak(str, 1, null, strValueOf));
    }
}
