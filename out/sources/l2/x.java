package l2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x {
    public static boolean a(Context context, View view) {
        if (view == null) {
            return false;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i7 = applicationInfo.flags & 4194304;
        applicationInfo.flags = i7;
        return i7 != 0 && ViewCompat.getLayoutDirection(view) == 1;
    }

    public static boolean b(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }
}
