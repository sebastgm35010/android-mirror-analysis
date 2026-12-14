package net.easyconn.carman.speech;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.mirror.MirrorGoogleCard;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;

/* JADX INFO: loaded from: classes8.dex */
public class f implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f57235b = Pattern.compile("^导航去(.+)$", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f57236c = Pattern.compile("^take me to(.+)$", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f57237a;

    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f57238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f57239b;

        a(String str, Context context) {
            this.f57238a = str;
            this.f57239b = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(Context context, Uri uri) {
            OpenMirrorAppBridge.getImpl().openMirrorApp(context, MirrorGoogleCard.PACKAGE_NAME, "android.intent.action.VIEW", uri);
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            final Uri uri = Uri.parse("google.navigation:q=" + this.f57238a);
            final Context context = this.f57239b;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.a.c(context, uri);
                }
            });
        }
    }

    public f(Context context) {
        this.f57237a = context;
    }

    private void b(Context context, d dVar, String str) {
        L.d("MapSpeechMatcher", str);
        if (MapHelper.isGoogleMap()) {
            L.d("MapSpeechMatcher", "Google Map is already active, no need to open again.");
            dVar.f57229b = false;
            dVar.f57230c = true;
            dVar.f57231d = this.f57237a.getString(net.easyconn.carman.common.R.string.speech_google_nai_cannot);
            dVar.f57228a = true;
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage(MirrorGoogleCard.PACKAGE_NAME);
        if (intent.resolveActivity(this.f57237a.getPackageManager()) != null) {
            dVar.f57229b = true;
            dVar.f57231d = this.f57237a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            dVar.f57232e = new a(str, context);
        } else {
            dVar.f57229b = false;
            dVar.f57230c = true;
            if (o0.I()) {
                dVar.f57231d = this.f57237a.getString(net.easyconn.carman.common.R.string.please_install_google_map_phone);
            } else {
                dVar.f57231d = this.f57237a.getString(net.easyconn.carman.common.R.string.please_install_google_map_first);
            }
        }
        dVar.f57228a = true;
    }

    @Override // net.easyconn.carman.speech.u
    public d a(Context context, String str) {
        d dVar = new d();
        Pattern pattern = f57236c;
        if (pattern.matcher(str).matches()) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                b(context, dVar, matcher.group(1));
            }
        }
        return dVar;
    }
}
