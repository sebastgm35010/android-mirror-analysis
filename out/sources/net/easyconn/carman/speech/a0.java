package net.easyconn.carman.speech;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.audio.AacUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class a0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f57201i = {AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f57203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f57204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioRecord f57205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f57206e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57208g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f57202a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f57207f = Long.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f57209h = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("VoiceRecorder", "timeoutRunnable run");
            a0.this.o(true);
        }
    }

    public static abstract class b {
        public abstract void a();

        public abstract void b(byte[] bArr, int i7);

        public abstract void c();

        public abstract void d();

        public abstract void e(int i7);
    }

    private class c implements Runnable {
        private c() {
        }

        private void a() {
            a0.this.f57207f = Long.MAX_VALUE;
            a0.this.f57204c.c();
            net.easyconn.carman.j.i().n(a0.this.f57209h);
        }

        private boolean b(byte[] bArr, int i7) {
            for (int i8 = 0; i8 < i7 - 1; i8 += 2) {
                int i9 = bArr[i8 + 1];
                if (i9 < 0) {
                    i9 *= -1;
                }
                if ((i9 << 8) + Math.abs(bArr[i8]) > 1500) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!a0.this.f57202a.get() && !Thread.currentThread().isInterrupted() && a0.this.f57206e != null) {
                try {
                    int i7 = a0.this.f57205d.read(a0.this.f57206e, 0, a0.this.f57206e.length);
                    if (i7 > 0) {
                        if (a0.this.f57206e == null) {
                            return;
                        }
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(a0.this.f57206e, 0, i7);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        ShortBuffer shortBufferAsShortBuffer = byteBufferWrap.asShortBuffer();
                        long jAbs = 0;
                        for (int i8 = 0; i8 < i7 / 2; i8++) {
                            jAbs += (long) Math.abs((int) shortBufferAsShortBuffer.get());
                        }
                        a0.this.f57204c.e((int) (jAbs / ((long) i7)));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (a0.this.f57202a.get()) {
                        L.d("VoiceRecorder", "quit ProcessVoice when mQuit.get() = true");
                        return;
                    }
                    if (b(a0.this.f57206e, i7)) {
                        if (a0.this.f57207f == Long.MAX_VALUE) {
                            a0.this.f57208g = jCurrentTimeMillis;
                            a0.this.f57204c.d();
                        }
                        a0.this.f57204c.b(a0.this.f57206e, i7);
                        a0.this.f57207f = jCurrentTimeMillis;
                        if (jCurrentTimeMillis - a0.this.f57208g > 30000) {
                            a();
                        }
                    } else if (a0.this.f57207f != Long.MAX_VALUE) {
                        a0.this.f57204c.b(a0.this.f57206e, i7);
                        if (jCurrentTimeMillis - a0.this.f57207f > 2000) {
                            a();
                        }
                    }
                } catch (Exception e7) {
                    L.e("VoiceRecorder", "ProcessVoice e = " + e7);
                    return;
                }
            }
        }

        /* synthetic */ c(a0 a0Var, a aVar) {
            this();
        }
    }

    public a0(b bVar) {
        this.f57204c = bVar;
        HandlerThread handlerThread = new HandlerThread("VoiceRecorderThread");
        handlerThread.start();
        this.f57203b = new Handler(handlerThread.getLooper());
    }

    private AudioRecord j() {
        for (int i7 : f57201i) {
            int minBufferSize = AudioRecord.getMinBufferSize(i7, 16, 2);
            if (minBufferSize != -2) {
                AudioRecord audioRecord = new AudioRecord(1, i7, 16, 2, minBufferSize);
                if (audioRecord.getState() == 1) {
                    this.f57206e = new byte[minBufferSize];
                    return audioRecord;
                }
                audioRecord.release();
            }
        }
        return null;
    }

    public void k(boolean z6) {
        L.d("VoiceRecorder", "dismiss-> " + z6);
        net.easyconn.carman.j.i().n(this.f57209h);
        if (z6 || this.f57207f != Long.MAX_VALUE) {
            this.f57204c.c();
        }
        this.f57207f = Long.MAX_VALUE;
    }

    public int l() {
        AudioRecord audioRecord = this.f57205d;
        if (audioRecord != null) {
            return audioRecord.getSampleRate();
        }
        return 0;
    }

    public void m() {
        AudioRecord audioRecord = this.f57205d;
        if (audioRecord != null) {
            audioRecord.release();
            this.f57205d = null;
        }
    }

    public void n() {
        L.d("VoiceRecorder", "start begin");
        o(false);
        if (this.f57205d == null) {
            this.f57205d = j();
        }
        AudioRecord audioRecord = this.f57205d;
        if (audioRecord == null) {
            L.e("VoiceRecorder", "createAudioRecord error");
            this.f57204c.a();
            return;
        }
        audioRecord.startRecording();
        this.f57202a.set(false);
        this.f57203b.post(new c(this, null));
        net.easyconn.carman.j.i().n(this.f57209h);
        net.easyconn.carman.j.i().g(this.f57209h, 15000);
    }

    public void o(boolean z6) {
        L.d("VoiceRecorder", "stop");
        this.f57202a.set(true);
        this.f57203b.removeCallbacksAndMessages(null);
        k(z6);
        AudioRecord audioRecord = this.f57205d;
        if (audioRecord != null) {
            audioRecord.stop();
        }
        this.f57206e = null;
        L.d("VoiceRecorder", "stop end");
    }
}
