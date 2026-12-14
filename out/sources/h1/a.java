package h1;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.accessibility.AccessibilityManager;
import l2.g;
import net.easyconn.carman.accessibility.AccessibilityResultService;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.dialog.CommonDialog;
import net.easyconn.carman.common.dialog.c;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47767a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f47768b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CommonDialog f47769c;

    /* JADX INFO: renamed from: h1.a$a, reason: collision with other inner class name */
    class C0213a implements CommonDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f47770a;

        C0213a(Context context) {
            this.f47770a = context;
        }

        @Override // net.easyconn.carman.common.dialog.CommonDialog.d
        public void onConfirm() {
            this.f47770a.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        }
    }

    class b implements AccessibilityManager.AccessibilityStateChangeListener {
        b() {
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z6) {
            L.d(a.f47767a, "onAccessibilityStateChanged:" + z6);
            if (g.k()) {
                L.i(a.f47767a, "app is on the top");
            }
        }
    }

    public static void b(Context context) {
        ((AccessibilityManager) context.getSystemService("accessibility")).addAccessibilityStateChangeListener(new b());
    }

    public static boolean c(Context context) {
        if (Build.VERSION.SDK_INT <= 28) {
            return false;
        }
        if (OverSeaHelper.getInstance().noWhiteAndBlack(context)) {
            L.i(f47767a, "no white and black list");
            return false;
        }
        if (d(context)) {
            L.i(f47767a, "accessibility state is enable");
            return false;
        }
        if (f47768b) {
            L.i(f47767a, "accessibility dialog is already show");
            return false;
        }
        f47768b = true;
        e(context);
        return true;
    }

    public static boolean d(Context context) {
        int i7;
        String str = context.getPackageName() + "/" + AccessibilityResultService.class.getCanonicalName();
        try {
            i7 = Settings.Secure.getInt(context.getApplicationContext().getContentResolver(), "accessibility_enabled");
        } catch (Settings.SettingNotFoundException unused) {
            i7 = 0;
        }
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        if (i7 == 1) {
            String string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
            if (string != null) {
                simpleStringSplitter.setString(string);
                while (simpleStringSplitter.hasNext()) {
                    if (simpleStringSplitter.next().equalsIgnoreCase(str)) {
                        return AccessibilityResultService.a() != null;
                    }
                }
            }
        } else {
            L.v(f47767a, "accessibility is disabled.");
        }
        return false;
    }

    public static void e(Context context) {
        CommonDialog commonDialog = f47769c;
        if (commonDialog != null && commonDialog.isShowing()) {
            L.d(f47767a, "accessibility dialog is already show");
            return;
        }
        CommonDialog commonDialog2 = (CommonDialog) c.a(CommonDialog.class);
        f47769c = commonDialog2;
        if (commonDialog2 != null) {
            commonDialog2.setButton(context.getString(R.string.auto_dialog_cancel), context.getString(R.string.auto_dialog_ok));
            String string = context.getString(R.string.accessibility_desc);
            int iIndexOf = string.indexOf("%s");
            String string2 = context.getString(R.string.app_name_icon);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(string, string2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getColor(net.easyconn.carman.theme.dark.R.color.c_navy)), iIndexOf, string2.length() + iIndexOf, 17);
            f47769c.setContent(spannableStringBuilder, null);
            f47769c.setCanceledOnTouchOutside(false);
            f47769c.setDismissOnPxcDisconnect(true);
            f47769c.setOnActionListener(new C0213a(context));
            f47769c.show();
        }
    }
}
