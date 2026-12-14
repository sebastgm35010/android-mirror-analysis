package net.easyconn.carman.speech;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.speech.view.VoiceBroadcastingView;
import net.easyconn.carman.speech.view.VoiceListeningView;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class SpeechDialog extends MirrorDialog {
    private static final String TAG = "SpeechDialog";
    private final z.b mExecuteHandler;
    private final SpeechService.d mSpeechServiceListener;
    private final long mUniqueId;

    @Nullable
    private Context outContext;

    @Nullable
    private VoiceBroadcastingView vBroadcastingView;

    @Nullable
    private VoiceListeningView vListeningView;

    class a implements SpeechService.d {
        a() {
        }

        @Override // net.easyconn.carman.speech.SpeechService.d
        public void a(String str, boolean z6, long j7) {
            if (SpeechDialog.this.mUniqueId != j7) {
                L.w(SpeechDialog.TAG, "speech recognized from other session, ignore it");
                return;
            }
            L.d(SpeechDialog.TAG, "onSpeechRecognized: " + str + ", isFinal: " + z6);
            if (TextUtils.isEmpty(str)) {
                if (z6) {
                    SpeechDialog.this.onNothingHeard();
                }
            } else if (z6) {
                Iterator it = z.l().iterator();
                while (it.hasNext()) {
                    net.easyconn.carman.speech.d dVarA = ((u) it.next()).a(SpeechDialog.this.outContext, str);
                    if (dVarA != null && dVarA.f57228a) {
                        if (dVarA.f57229b) {
                            SpeechDialog.this.onExecuteSuccess(dVarA);
                            return;
                        } else {
                            SpeechDialog.this.onExecuteFailed(dVarA);
                            return;
                        }
                    }
                }
                SpeechDialog.this.onNotMatches();
            }
        }

        @Override // net.easyconn.carman.speech.SpeechService.d
        public void b(long j7) {
            if (SpeechDialog.this.mUniqueId == j7) {
                net.easyconn.carman.speech.d dVar = new net.easyconn.carman.speech.d();
                dVar.f57230c = true;
                dVar.f57231d = SpeechDialog.this.getContext().getString(net.easyconn.carman.common.R.string.speech_text_net_error);
                SpeechDialog.this.onExecuteFailed(dVar);
            }
        }
    }

    class b implements z.b {
        b() {
        }

        @Override // net.easyconn.carman.speech.z.b
        public void a() {
            SpeechDialog.this.stopVoiceRecorder(false);
        }

        @Override // net.easyconn.carman.speech.z.b
        public void b() {
            SpeechDialog.this.dismiss();
        }

        @Override // net.easyconn.carman.speech.z.b
        public void c() {
            SpeechDialog speechDialog = SpeechDialog.this;
            speechDialog.speakAndStartVoice(speechDialog.getContext().getString(net.easyconn.carman.common.R.string.speech_text_welcome));
        }

        @Override // net.easyconn.carman.speech.z.b
        public void d() {
            SpeechDialog.this.showListeningState(true);
        }

        @Override // net.easyconn.carman.speech.z.b
        public void e(int i7) {
            SpeechDialog.this.onListeningViewAnimator(i7);
        }
    }

    class c implements x.b {
        c() {
        }

        @Override // net.easyconn.carman.speech.x.b
        public void a() {
            SpeechDialog.this.startVoiceRecorder();
        }
    }

    class d implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.speech.d f57173a;

        d(net.easyconn.carman.speech.d dVar) {
            this.f57173a = dVar;
        }

        @Override // net.easyconn.carman.speech.x.b
        public void a() {
            SpeechDialog.this.dismiss();
            net.easyconn.carman.speech.d.a aVar = this.f57173a.f57232e;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    class e implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.speech.d f57175a;

        e(net.easyconn.carman.speech.d dVar) {
            this.f57175a = dVar;
        }

        @Override // net.easyconn.carman.speech.x.b
        public void a() {
            if (this.f57175a.f57230c) {
                SpeechDialog.this.dismiss();
            } else {
                SpeechDialog.this.startVoiceRecorder();
            }
        }
    }

    public SpeechDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        this.mUniqueId = System.currentTimeMillis();
        this.mSpeechServiceListener = new a();
        this.mExecuteHandler = new b();
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) this, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getDialogWidth(), getDialogHeight());
        layoutParams.gravity = 80;
        addView(viewInflate, layoutParams);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onListeningViewAnimator$3(int i7) {
        VoiceListeningView voiceListeningView = this.vListeningView;
        if (voiceListeningView != null) {
            voiceListeningView.setVolume(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showListeningState$2(boolean z6) {
        VoiceListeningView voiceListeningView = this.vListeningView;
        if (voiceListeningView != null) {
            voiceListeningView.setVisibility(z6 ? 0 : 8);
        }
        VoiceBroadcastingView voiceBroadcastingView = this.vBroadcastingView;
        if (voiceBroadcastingView != null) {
            voiceBroadcastingView.setVisibility(z6 ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVoiceRecorder$0() {
        if (isShowing()) {
            z.u(this.mUniqueId);
        } else {
            L.w(TAG, "dialog is dismiss, ignore the execute");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopVoiceRecorder$1(boolean z6) {
        z.v();
        if (z6) {
            z.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExecuteFailed(@NotNull net.easyconn.carman.speech.d dVar) {
        L.d(TAG, "onExecuteFailed");
        showListeningState(false);
        x.f().k(dVar.f57231d, new e(dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExecuteSuccess(@NotNull net.easyconn.carman.speech.d dVar) {
        L.d(TAG, "onExecuteSuccess");
        String str = dVar.f57231d;
        showListeningState(false);
        x.f().k(str, new d(dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onListeningViewAnimator(final int i7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f57269b.lambda$onListeningViewAnimator$3(i7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNotMatches() {
        net.easyconn.carman.speech.d dVar = new net.easyconn.carman.speech.d();
        dVar.f57230c = true;
        dVar.f57231d = getContext().getString(net.easyconn.carman.common.R.string.speech_text_cannot);
        onExecuteFailed(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNothingHeard() {
        net.easyconn.carman.speech.d dVar = new net.easyconn.carman.speech.d();
        dVar.f57230c = true;
        dVar.f57231d = getContext().getString(net.easyconn.carman.common.R.string.speech_text_not_heard);
        onExecuteFailed(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showListeningState(final boolean z6) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f57271b.lambda$showListeningState$2(z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void speakAndStartVoice(String str) {
        if (isShowing()) {
            L.d(TAG, "speakAndStartVoice: " + str);
            showListeningState(false);
            x.f().k(str, new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startVoiceRecorder() {
        Handler handlerK = z.k();
        if (handlerK == null) {
            L.w(TAG, "handler is null");
        } else {
            handlerK.postDelayed(new Runnable() { // from class: net.easyconn.carman.speech.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57273b.lambda$startVoiceRecorder$0();
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopVoiceRecorder(final boolean z6) {
        Handler handlerK = z.k();
        if (handlerK == null) {
            L.w(TAG, "handler is null");
        } else {
            handlerK.post(new Runnable() { // from class: net.easyconn.carman.speech.q
                @Override // java.lang.Runnable
                public final void run() {
                    SpeechDialog.lambda$stopVoiceRecorder$1(z6);
                }
            });
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void dismiss() {
        super.dismiss();
        stopVoiceRecorder(true);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_speech;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    @Nullable
    public String getLabel() {
        return TAG;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getShadeColor() {
        return Color.parseColor("#B3000000");
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean initBySelf() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.vBroadcastingView = (VoiceBroadcastingView) findViewById(R.id.view_broadcast);
        this.vListeningView = (VoiceListeningView) findViewById(R.id.view_listening);
        showListeningState(true);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void onDismiss() {
        L.d(TAG, "onDismiss");
        super.onDismiss();
        MusicPlayerStatusManager.getInstance(getContext()).abandonAudioFocusBySelf(2, "ASR");
        MusicPlayerStatusManager.getInstance(getContext()).resumePlayByASR();
        z.t(this.mSpeechServiceListener);
        z.r(this.mExecuteHandler);
        z.f57320f = false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void onShow() {
        L.d(TAG, "onShow");
        super.onShow();
        MusicPlayerStatusManager.getInstance(getContext()).requestAudioFocusBySelf(3, 2, "ASR");
        MusicPlayerStatusManager.getInstance(getContext()).pausePlayByASR();
        z.h(this.mSpeechServiceListener);
        z.f(this.mExecuteHandler);
        z.f57320f = true;
        if (z.i(getContext())) {
            speakAndStartVoice(getContext().getString(net.easyconn.carman.common.R.string.speech_text_welcome));
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void runShowAnimator() {
        this.vShade.setBackgroundColor(getShadeColor());
    }

    public void setOutContext(Context context) {
        this.outContext = context;
    }
}
