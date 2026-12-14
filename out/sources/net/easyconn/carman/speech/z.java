package net.easyconn.carman.speech;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.stats.StatsUtils;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SpeechService f57315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a0 f57316b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Handler f57319e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f57317c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f57318d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f57320f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ServiceConnection f57321g = new a();

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            L.d("VoicePresenter", "onServiceConnected");
            SpeechService unused = z.f57315a = SpeechService.h(iBinder);
            Iterator it = z.f57318d.iterator();
            while (it.hasNext()) {
                ((b) it.next()).c();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SpeechService unused = z.f57315a = null;
            L.w("VoicePresenter", "onServiceDisconnected");
        }
    }

    public interface b {
        void a();

        void b();

        void c();

        void d();

        void e(int i7);
    }

    private static class c extends a0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f57322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f57323b;

        c(long j7) {
            this.f57322a = j7;
        }

        private void f() {
            HashMap map = new HashMap();
            String channelName = StatsUtils.getChannelName(net.easyconn.carman.common.base.x.a());
            Application applicationA = net.easyconn.carman.common.base.x.a();
            String str = h0.k(applicationA).m().n() ? "connect" : "not-connect";
            map.put("connect-flavor", String.format("%s-%s-%s-%s-%s", channelName, (o0.I() && "not-connect".equals(str)) ? "connect" : str, z.j(applicationA), OverSeaHelper.isOverseaSpeechOpen(applicationA) ? "switchOpen" : "switchClose", ChannelUtil.getCachedLinkChannel()));
            i1.onAction(NewMotion.VOICE_TIME_USE.value, map, (int) Math.ceil((System.currentTimeMillis() - this.f57323b) / 15000.0f));
        }

        @Override // net.easyconn.carman.speech.a0.b
        public void a() {
            Iterator it = z.f57318d.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b();
            }
        }

        @Override // net.easyconn.carman.speech.a0.b
        public void b(byte[] bArr, int i7) {
            if (z.f57315a != null) {
                z.f57315a.k(bArr, i7);
            }
        }

        @Override // net.easyconn.carman.speech.a0.b
        public void c() {
            L.d("VoicePresenter", "onVoiceEnd");
            Iterator it = z.f57318d.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a();
            }
            if (z.f57315a != null) {
                z.f57315a.g();
            }
            f();
        }

        @Override // net.easyconn.carman.speech.a0.b
        public void d() {
            L.d("VoicePresenter", "onVoiceStart");
            if (z.f57315a != null && z.f57316b != null) {
                z.f57315a.m(z.f57316b.l(), this.f57322a);
            }
            Iterator it = z.f57318d.iterator();
            while (it.hasNext()) {
                ((b) it.next()).d();
            }
            this.f57323b = System.currentTimeMillis();
        }

        @Override // net.easyconn.carman.speech.a0.b
        public void e(int i7) {
            for (b bVar : z.f57318d) {
                if (bVar != null) {
                    bVar.e(i7);
                } else {
                    L.e("VoicePresenter", "onVolumeChange, ExecuteHandler is null");
                }
            }
        }
    }

    public static void f(b bVar) {
        f57318d.add(bVar);
    }

    public static void g(u uVar) {
        List list = f57317c;
        if (list.contains(uVar)) {
            return;
        }
        list.add(uVar);
    }

    public static void h(SpeechService.d dVar) {
        SpeechService speechService = f57315a;
        if (speechService != null) {
            speechService.e(dVar);
        }
    }

    public static boolean i(Context context) {
        if (f57315a != null) {
            return true;
        }
        m(context);
        return false;
    }

    public static String j(Context context) {
        PackageManager.NameNotFoundException e7;
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            try {
                return (TextUtils.isEmpty(str) || str.length() <= 0) ? "" : str;
            } catch (PackageManager.NameNotFoundException e8) {
                e7 = e8;
                e7.printStackTrace();
            }
        } catch (PackageManager.NameNotFoundException e9) {
            e7 = e9;
            str = "";
        }
    }

    public static Handler k() {
        return f57319e;
    }

    public static List l() {
        return f57317c;
    }

    public static void m(Context context) {
        L.d("VoicePresenter", "init -> " + context.bindService(new Intent(context, (Class<?>) SpeechService.class), f57321g, 1));
        if (f57319e == null) {
            HandlerThread handlerThread = new HandlerThread("SpeechDialogThread");
            handlerThread.start();
            f57319e = new Handler(handlerThread.getLooper());
        }
    }

    public static boolean n() {
        SpeechService speechService = f57315a;
        if (speechService == null) {
            return false;
        }
        if (speechService.j() != null) {
            return true;
        }
        f57315a.f();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o() {
        v();
        SpeechService speechService = f57315a;
        if (speechService != null) {
            speechService.g();
            f57315a = null;
        }
    }

    public static void p(Context context) {
        L.d("VoicePresenter", "release");
        f57318d.clear();
        Handler handler = f57319e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            f57319e.getLooper().quit();
            f57319e = null;
        }
        context.unbindService(f57321g);
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.speech.y
            @Override // java.lang.Runnable
            public final void run() {
                z.o();
            }
        });
    }

    public static void q() {
        a0 a0Var = f57316b;
        if (a0Var != null) {
            a0Var.m();
        }
    }

    public static void r(b bVar) {
        f57318d.remove(bVar);
    }

    public static void s(u uVar) {
        f57317c.remove(uVar);
    }

    public static void t(SpeechService.d dVar) {
        SpeechService speechService = f57315a;
        if (speechService != null) {
            speechService.l(dVar);
        }
    }

    public static void u(long j7) {
        a0 a0Var = new a0(new c(j7));
        f57316b = a0Var;
        a0Var.n();
        L.d("VoicePresenter", "startVoiceRecorder");
    }

    public static void v() {
        if (f57316b != null) {
            L.d("VoicePresenter", "stopVoiceRecorder");
            f57316b.o(false);
            f57316b = null;
        }
    }
}
