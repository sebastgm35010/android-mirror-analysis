package l2;

import android.app.Application;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.AppInfoUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f0 {
    public static String a() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        return applicationA.getString(R.string.please_keep_app_open).replace(applicationA.getString(R.string.placeholder_app), AppInfoUtil.getSelfAppName(applicationA));
    }

    public static boolean b(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean c(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
