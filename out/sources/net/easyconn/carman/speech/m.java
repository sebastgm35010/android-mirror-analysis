package net.easyconn.carman.speech;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes8.dex */
public class m implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f57257b = Pattern.compile("^打电话给(.+)$", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f57258c = Pattern.compile("^Call(.+)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f57259d = Pattern.compile("^\\d+$", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f57260a;

    class a implements net.easyconn.carman.speech.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f57261a;

        a(String str) {
            this.f57261a = str;
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            m.this.e(this.f57261a);
        }
    }

    class b implements net.easyconn.carman.speech.d.a {
        b() {
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            PermissionCheck.startCheckPermission(4);
        }
    }

    class c implements i2.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.speech.d f57264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f57265b;

        c(net.easyconn.carman.speech.d dVar, CountDownLatch countDownLatch) {
            this.f57264a = dVar;
            this.f57265b = countDownLatch;
        }

        @Override // i2.b
        public void a(String str, List list, List list2) {
            m.this.g(this.f57264a, this.f57265b, (String) list2.get(0));
        }

        @Override // i2.b
        public void b(String str) {
            m.this.g(this.f57264a, this.f57265b, null);
        }

        @Override // i2.b
        public void c(String str) {
            m.this.g(this.f57264a, this.f57265b, str);
        }
    }

    class d implements net.easyconn.carman.speech.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f57267a;

        d(String str) {
            this.f57267a = str;
        }

        @Override // net.easyconn.carman.speech.d.a
        public void a() {
            m.this.e(this.f57267a);
        }
    }

    public m(Context context) {
        this.f57260a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final String str) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.speech.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f57255b.h(str);
            }
        });
    }

    private void f(net.easyconn.carman.speech.d dVar, String str) {
        L.d("PhoneSpeechMatcher", "handleMatcher:" + str);
        if (str != null) {
            String strTrim = str.trim();
            if (f57259d.matcher(strTrim).matches()) {
                dVar.f57228a = true;
                dVar.f57229b = true;
                dVar.f57231d = this.f57260a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
                dVar.f57232e = new a(strTrim);
                return;
            }
            if (PermissionCheck.checkPermissionGrant(this.f57260a, "android.permission.READ_CONTACTS")) {
                i(dVar, strTrim);
                return;
            }
            dVar.f57228a = true;
            dVar.f57229b = true;
            dVar.f57231d = this.f57260a.getString(net.easyconn.carman.common.R.string.speech_text_contacts_permission);
            dVar.f57232e = new b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(net.easyconn.carman.speech.d dVar, CountDownLatch countDownLatch, String str) {
        countDownLatch.countDown();
        dVar.f57228a = true;
        if (TextUtils.isEmpty(str)) {
            dVar.f57229b = false;
            dVar.f57230c = true;
            dVar.f57231d = this.f57260a.getString(net.easyconn.carman.common.R.string.speech_text_no_contact);
        } else {
            dVar.f57229b = true;
            dVar.f57231d = this.f57260a.getString(net.easyconn.carman.common.R.string.speech_text_ok);
            dVar.f57232e = new d(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        e4.g.i(this.f57260a, null, str);
    }

    private void i(net.easyconn.carman.speech.d dVar, String str) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        e4.g.k(this.f57260a, str, str, new c(dVar, countDownLatch), 0);
        try {
            countDownLatch.await(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e7) {
            L.e("PhoneSpeechMatcher", e7);
        }
    }

    @Override // net.easyconn.carman.speech.u
    public net.easyconn.carman.speech.d a(Context context, String str) {
        net.easyconn.carman.speech.d dVar = new net.easyconn.carman.speech.d();
        Pattern pattern = f57257b;
        if (pattern.matcher(str).matches()) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                f(dVar, matcher.group(1));
            }
        } else {
            Pattern pattern2 = f57258c;
            if (pattern2.matcher(str).matches()) {
                Matcher matcher2 = pattern2.matcher(str);
                if (matcher2.find()) {
                    f(dVar, matcher2.group(1));
                }
            }
        }
        return dVar;
    }
}
