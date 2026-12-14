package net.easyconn.carman;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BackgroundStartActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f53625b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static String f53626f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static Uri f53627g0;

    public static void a(Activity activity, String str) {
        try {
            L.d("BackgroundStartActivity", "launch app: " + str);
            f53625b = str;
            activity.startActivity(new Intent(activity, (Class<?>) BackgroundStartActivity.class));
            activity.overridePendingTransition(0, 0);
        } catch (Exception e7) {
            L.e("BackgroundStartActivity", e7);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View view = new View(this);
        view.setBackgroundColor(0);
        setContentView(view);
        try {
            if (TextUtils.isEmpty(f53625b)) {
                L.w("BackgroundStartActivity", "mPackageName is null");
            } else {
                Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(f53625b);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(270532608);
                    launchIntentForPackage.setAction(f53626f0);
                    launchIntentForPackage.setData(f53627g0);
                    startActivity(launchIntentForPackage);
                } else {
                    L.w("BackgroundStartActivity", "launchIntentForPackage is null");
                }
            }
        } catch (Exception e7) {
            L.e("BackgroundStartActivity", e7);
        }
        finish();
        f53625b = null;
        f53626f0 = null;
        f53627g0 = null;
    }
}
