package net.easyconn.carman.speech;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.httpapi.SystemProp;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static t f57276b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SpeechDialog f57277a;

    class a implements PermissionCheck.RequestResultListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f57278b;

        a(Context context) {
            this.f57278b = context;
        }

        @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
        public void onResult(boolean z6) {
            L.d("SpeechManager", "onResult: " + z6);
            if (z6) {
                t.this.j();
                t.this.i(this.f57278b);
            }
        }
    }

    private t() {
    }

    public static t e() {
        if (f57276b == null) {
            synchronized (t.class) {
                try {
                    if (f57276b == null) {
                        f57276b = new t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f57276b;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0044  */
    private boolean f() {
        int i7;
        Application applicationA = net.easyconn.carman.common.base.x.a();
        String string = SpUtil.getString(applicationA, "google_voice_use_count", null);
        L.d("SpeechManager", "saved text is: " + string);
        try {
            String str = new SimpleDateFormat("yyyyMMdd").format(new Date());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("date", str);
            if (TextUtils.isEmpty(string)) {
                i7 = 1;
            } else {
                JSONObject jSONObject = new JSONObject(string);
                String string2 = jSONObject.getString("date");
                int i8 = jSONObject.getInt("count");
                if (!TextUtils.equals(str, string2)) {
                    i7 = 1;
                } else {
                    if (i8 >= 100) {
                        L.w("SpeechManager", "today use count invalid: " + str);
                        return false;
                    }
                    i7 = i8 + 1;
                }
            }
            jsonObject.addProperty("count", Integer.valueOf(i7));
            L.d("SpeechManager", "new saved text is: " + jsonObject.toString());
            SpUtil.put(applicationA, "google_voice_use_count", jsonObject.toString());
        } catch (Exception e7) {
            L.e("SpeechManager", e7);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i7) {
        this.f57277a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Context context) {
        if (!z.n()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.speech_text_net_error);
            return;
        }
        if (!f()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.voice_limit_count_max);
            return;
        }
        try {
            L.d("SpeechManager", "showSpeechDialog, context: " + context);
            if (context instanceof Activity) {
                this.f57277a = (SpeechDialog) net.easyconn.carman.common.base.mirror.d.f(SpeechDialog.class);
            } else {
                this.f57277a = (SpeechDialog) net.easyconn.carman.common.base.mirror.d.a(SpeechDialog.class);
            }
            SpeechDialog speechDialog = this.f57277a;
            if (speechDialog != null) {
                speechDialog.setOutContext(context);
                this.f57277a.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.speech.s
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        this.f57275a.g(i7);
                    }
                });
                this.f57277a.show();
            }
        } catch (Exception e7) {
            L.e("SpeechManager", e7);
        }
        y3.b.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        i1.onAction(NewMotion.SPEECH_CLICK.value, "");
    }

    public void d() {
        SpeechDialog speechDialog = this.f57277a;
        if (speechDialog == null || !speechDialog.isShowing()) {
            return;
        }
        this.f57277a.dismiss();
    }

    public void h(Context context) {
        if (y3.b.i()) {
            if (SystemProp.isPhoneCalling(net.easyconn.carman.common.base.x.a())) {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.speech_text_phone_use);
                return;
            } else {
                PermissionCheck.startCheckPermission(2, new a(context));
                return;
            }
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            ((BaseActivity) activityO).N0(0, null);
        }
    }
}
