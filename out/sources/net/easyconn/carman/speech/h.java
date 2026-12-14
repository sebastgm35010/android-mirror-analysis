package net.easyconn.carman.speech;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import java.util.regex.Pattern;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.SpotifyMusicManager;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.playing.IMusicPlaying;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class h implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f57242b = Pattern.compile("^(播放音乐|Play music)$", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f57243c = Pattern.compile("^(暂停播放|stop music)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f57244d = Pattern.compile("^(上一首|上1首|play previous)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f57245e = Pattern.compile("^(下一首|下1首|play next)$", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f57246a;

    class a implements net.easyconn.carman.speech.d.a {
        a() {
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final IMusicPlaying musicPlaying = MusicPlayingManager.get().getMusicPlaying();
            if (musicPlaying != null) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        musicPlaying.resume("ASR");
                    }
                });
            }
        }
    }

    class b implements net.easyconn.carman.speech.d.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(IMusicPlaying iMusicPlaying) {
            iMusicPlaying.pause("ASR");
            L.d("MusicSpeechMatcher", "doAction->pause music");
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final IMusicPlaying musicPlaying = MusicPlayingManager.get().getMusicPlaying();
            if (musicPlaying != null) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.b.c(musicPlaying);
                    }
                });
            }
        }
    }

    class c implements net.easyconn.carman.speech.d.a {
        c() {
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final IMusicPlaying musicPlaying = MusicPlayingManager.get().getMusicPlaying();
            if (musicPlaying != null) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        musicPlaying.playPrev("ASR");
                    }
                });
            }
        }
    }

    class d implements net.easyconn.carman.speech.d.a {
        d() {
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final IMusicPlaying musicPlaying = MusicPlayingManager.get().getMusicPlaying();
            if (musicPlaying != null) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        musicPlaying.playNext("ASR");
                    }
                });
            }
        }
    }

    class e implements net.easyconn.carman.speech.d.a {
        e() {
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof SpotifyMusicListLayer) {
                return;
            }
            net.easyconn.carman.common.base.mirror.h.f().A(new SpotifyMusicListLayer());
        }
    }

    public h(Context context) {
        this.f57246a = context;
    }

    private boolean b(net.easyconn.carman.speech.d dVar) {
        String audioSource = MusicPlayingManager.get().getAudioSource();
        L.d("MusicSpeechMatcher", "audioSource: " + audioSource);
        if (!TextUtils.equals(audioSource, "com.spotify.music")) {
            List<AudioInfo> playingList = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
            if (playingList != null && !playingList.isEmpty()) {
                return true;
            }
            dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_no_music);
            return false;
        }
        if (!SpotifyMusicManager.isInstallSpotify()) {
            dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_spotify_install);
            return false;
        }
        if (SpotifyMusicManager.isSyncSpotify()) {
            return true;
        }
        dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_spotify_sync);
        dVar.f57232e = new e();
        return false;
    }

    @Override // net.easyconn.carman.speech.u
    public net.easyconn.carman.speech.d a(Context context, String str) {
        net.easyconn.carman.speech.d dVar = new net.easyconn.carman.speech.d();
        if (f57242b.matcher(str).matches()) {
            dVar.f57228a = true;
            dVar.f57229b = true;
            if (!b(dVar)) {
                return dVar;
            }
            dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            dVar.f57232e = new a();
        } else if (f57243c.matcher(str).matches()) {
            dVar.f57228a = true;
            dVar.f57229b = true;
            dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            if (MusicPlayerStatusManager.isOriginalPlaying()) {
                MusicPlayerStatusManager.setOriginalPlaying(false, "ASR");
            }
            dVar.f57232e = new b();
        } else if (f57244d.matcher(str).matches()) {
            dVar.f57228a = true;
            dVar.f57229b = true;
            if (!b(dVar)) {
                return dVar;
            }
            dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            dVar.f57232e = new c();
        } else if (f57245e.matcher(str).matches()) {
            dVar.f57228a = true;
            dVar.f57229b = true;
            if (!b(dVar)) {
                return dVar;
            }
            dVar.f57231d = this.f57246a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            dVar.f57232e = new d();
        }
        return dVar;
    }
}
