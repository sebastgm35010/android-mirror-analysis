package net.easyconn.carman.speech;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.util.regex.Pattern;
import net.easyconn.carman.common.utils.BlueToothPhoneTools;
import net.easyconn.carman.mirror.MirrorMapBoxCard;
import net.easyconn.carman.mirror.MirrorPalaceGridView;
import net.easyconn.carman.mirror.PalaceGridItemSpotify;
import net.easyconn.carman.mirror.l0;
import net.easyconn.carman.mirror.n3;
import net.easyconn.carman.music.layer.LocalMusicLayer;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes8.dex */
public class b implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f57212b = Pattern.compile("^(关闭语音|Close voice)$", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f57213c = Pattern.compile("^(打开电话|Open phone)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f57214d = Pattern.compile("^(打开本地音乐|Open local music)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f57215e = Pattern.compile("^(打开spotify|Open spotify)$", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f57216f = Pattern.compile("^(打开navigation|Open navigation)$", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f57217g = Pattern.compile("^(打开youtube|Open youtube)$", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f57218h = Pattern.compile("^(返回首页|Back to homepage)$", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f57219a;

    class a implements net.easyconn.carman.speech.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f57220a;

        a(Context context) {
            this.f57220a = context;
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final Context context = this.f57220a;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.a
                @Override // java.lang.Runnable
                public final void run() {
                    PalaceGridItemSpotify.onCardClick(context);
                }
            });
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.speech.b$b, reason: collision with other inner class name */
    class C0298b implements net.easyconn.carman.speech.d.a {
        C0298b() {
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            net.easyconn.carman.common.base.mirror.h.f().q();
        }
    }

    class c implements net.easyconn.carman.speech.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f57223a;

        c(Context context) {
            this.f57223a = context;
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final Context context = this.f57223a;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.c
                @Override // java.lang.Runnable
                public final void run() {
                    MirrorMapBoxCard.performCardClick(context);
                }
            });
        }
    }

    class d implements net.easyconn.carman.speech.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f57225a;

        d(Class cls) {
            this.f57225a = cls;
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            try {
                Constructor declaredConstructor = this.f57225a.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                net.easyconn.carman.common.base.mirror.h.f().A((net.easyconn.carman.common.base.mirror.b) declaredConstructor.newInstance(new Object[0]));
            } catch (Exception e7) {
                L.e("CommonSpeechMatcher", e7);
            }
        }
    }

    public b(Context context) {
        this.f57219a = context;
    }

    private void b(net.easyconn.carman.speech.d dVar, Class cls) {
        dVar.f57228a = true;
        dVar.f57229b = true;
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        if (fVarK != null && fVarK.getClass() == cls) {
            dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_in_page);
        } else {
            dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            dVar.f57232e = new d(cls);
        }
    }

    @Override // net.easyconn.carman.speech.u
    public net.easyconn.carman.speech.d a(Context context, String str) {
        net.easyconn.carman.speech.d dVar = new net.easyconn.carman.speech.d();
        if (f57212b.matcher(str).matches()) {
            dVar.f57228a = true;
            dVar.f57229b = true;
            dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_close);
        } else if (f57213c.matcher(str).matches()) {
            if (!BlueToothPhoneTools.c() || BluetoothUtil.isBlueToothA2DPConnectedOrHeadsetConnected()) {
                b(dVar, net.easyconn.carman.phone.layer.g.class);
            } else {
                dVar.f57228a = true;
                dVar.f57229b = true;
                dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.open_bluetooth_title);
            }
        } else if (f57214d.matcher(str).matches()) {
            b(dVar, LocalMusicLayer.class);
        } else if (f57215e.matcher(str).matches()) {
            if (MirrorPalaceGridView.f0(context)) {
                dVar.f57228a = true;
                dVar.f57229b = true;
                if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof SpotifyMusicListLayer) {
                    dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_in_page);
                } else {
                    dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
                    dVar.f57232e = new a(context);
                }
            }
        } else if (f57218h.matcher(str).matches()) {
            dVar.f57228a = true;
            dVar.f57229b = true;
            if (net.easyconn.carman.common.base.mirror.h.f().k() == null) {
                dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_in_page);
            } else {
                dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
                dVar.f57232e = new C0298b();
            }
        } else if (f57216f.matcher(str).matches()) {
            if (MirrorPalaceGridView.d0()) {
                dVar.f57228a = true;
                dVar.f57229b = true;
                if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof l0) {
                    dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_in_page);
                } else {
                    dVar.f57231d = this.f57219a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
                    dVar.f57232e = new c(context);
                }
            }
        } else if (f57217g.matcher(str).matches() && OverSeaHelper.isShowYoutube(this.f57219a)) {
            b(dVar, n3.class);
        }
        return dVar;
    }
}
