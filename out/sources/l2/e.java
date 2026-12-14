package l2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import net.easyconn.carman.bridge.DialogBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SettingsCompat;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static void b(Context context, int i7) {
        d(context, context.getResources().getString(i7), 0, 0, 0);
    }

    public static void c(Context context, String str) {
        d(context, str, 0, 0, 0);
    }

    public static void d(Context context, String str, int i7, int i8, int i9) {
        Toast toastMakeText = Toast.makeText(context, str, i9);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(String str) {
        DialogBridge.getImpl().showFloatToast(str);
    }

    public static void g(Context context, String str) {
        Toast toast = new Toast(context);
        toast.setGravity(17, 0, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.toast_view, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.text);
        textView.setText(str);
        OutlineProvider.clipRoundRect((View) textView, net.easyconn.carman.theme.dark.R.dimen.r_3);
        toast.setView(viewInflate);
        toast.setDuration(1);
        toast.show();
    }

    public static void h(final String str) {
        if (SettingsCompat.hasSystemAlertWindowPermission(net.easyconn.carman.common.base.x.a())) {
            net.easyconn.carman.j.p(new Runnable() { // from class: l2.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.f(str);
                }
            });
        } else {
            L.e("CToast", "no system alert window permission");
        }
    }

    public static void e() {
    }
}
