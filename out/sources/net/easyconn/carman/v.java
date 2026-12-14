package net.easyconn.carman;

import android.accessibilityservice.AccessibilityService;
import android.app.Application;
import net.easyconn.carman.accessibility.AccessibilityResultService;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.music.CustomAudioManager;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public class v implements x1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BaseActivity f57803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.f0 f57804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.b0 f57805c;

    public v(BaseActivity baseActivity) {
        this.f57803a = baseActivity;
        this.f57805c = net.easyconn.carman.sdk_communication.h0.k(baseActivity).m();
        this.f57804b = net.easyconn.carman.sdk_communication.h0.k(baseActivity).o();
    }

    @Override // x1.e
    public void a() {
    }

    @Override // x1.e
    public void b() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (l2.v.m(applicationA).o() || l2.v.m(applicationA).p()) {
            L.d("EcpEventImpl", " drop event when phong is calling");
            return;
        }
        L.cd("EcpEventImpl", "onMusicPlayPauseEvent");
        if (CustomAudioManager.get().executePlaying()) {
            MusicPlayingManager.get().getMusicPlaying().playPauseOrResume(MusicPlayerStatusManager.STATUS_CHANGE_ECP_EVENT);
        }
    }

    @Override // x1.e
    public void c() {
    }

    @Override // x1.e
    public void d() {
    }

    @Override // x1.e
    public void e() {
    }

    @Override // x1.e
    public void f() {
        L.d("EcpEventImpl", "mBaseActivity = " + this.f57803a);
        if (this.f57803a != null) {
            int iR = net.easyconn.carman.common.base.o0.z().r();
            L.d("EcpEventImpl", "controlType:" + iR);
            if (iR == 0) {
                if (net.easyconn.carman.common.base.o0.z().Q()) {
                    net.easyconn.carman.common.base.mirror.h.f().v();
                    return;
                } else {
                    this.f57803a.onBackPressed();
                    return;
                }
            }
            if (iR == 3) {
                AccessibilityService accessibilityServiceA = AccessibilityResultService.a();
                if (accessibilityServiceA == null) {
                    L.i("EcpEventImpl", "AccessibilityService is null");
                    return;
                } else {
                    accessibilityServiceA.performGlobalAction(1);
                    return;
                }
            }
            net.easyconn.carman.sdk_communication.b0 b0Var = this.f57805c;
            if (b0Var == null || this.f57804b == null || b0Var.M() == null || this.f57805c.M().H() != 0 || !this.f57804b.n()) {
                return;
            }
            g4.a aVar = new g4.a(this.f57803a, this.f57804b);
            BaseActivity baseActivity = this.f57803a;
            if (baseActivity != null) {
                baseActivity.getWindowManager().getDefaultDisplay();
            }
            aVar.a((short) 0, (short) 0, (short) 4, (short) 0, Protocol.KEYCODE_BACK, null);
            net.easyconn.carman.sdk_communication.h0.k(this.f57803a).o().e(aVar);
        }
    }

    @Override // x1.e
    public void g() {
        if (MusicPlayingManager.get().getMusicPlaying().isPlaying()) {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (l2.v.m(applicationA).o() || l2.v.m(applicationA).p()) {
                L.d("EcpEventImpl", " drop event when phong is calling");
            } else {
                L.cd("EcpEventImpl", "onMusicPauseEvent");
                MusicPlayingManager.get().getMusicPlaying().pause(MusicPlayerStatusManager.STATUS_CHANGE_ECP_EVENT);
            }
        }
    }

    @Override // x1.e
    public void h() {
    }

    @Override // x1.e
    public void i() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (l2.v.m(applicationA).o() || l2.v.m(applicationA).p()) {
            L.d("EcpEventImpl", " drop event when phong is calling");
            return;
        }
        L.cd("EcpEventImpl", "onMusicNextEvent");
        if (CustomAudioManager.get().executePlaying()) {
            MusicPlayingManager.get().getMusicPlaying().playNext(MusicPlayerStatusManager.STATUS_CHANGE_ECP_EVENT);
        }
    }

    @Override // x1.e
    public void j() {
        if (MusicPlayingManager.get().getMusicPlaying().isPlaying()) {
            return;
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (l2.v.m(applicationA).o() || l2.v.m(applicationA).p()) {
            L.d("EcpEventImpl", " drop event when phong is calling");
            return;
        }
        L.cd("EcpEventImpl", "onPlayingEvent");
        if (CustomAudioManager.get().executePlaying()) {
            MusicPlayingManager.get().getMusicPlaying().resume(MusicPlayerStatusManager.STATUS_CHANGE_ECP_EVENT);
        }
    }

    @Override // x1.e
    public void k() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (l2.v.m(applicationA).o() || l2.v.m(applicationA).p()) {
            L.d("EcpEventImpl", " drop event when phong is calling");
            return;
        }
        L.cd("EcpEventImpl", "onMusicPrevEvent");
        if (CustomAudioManager.get().executePlaying()) {
            MusicPlayingManager.get().getMusicPlaying().playPrev(MusicPlayerStatusManager.STATUS_CHANGE_ECP_EVENT);
        }
    }

    @Override // x1.e
    public void l() {
        this.f57803a.K0(false);
    }
}
