package h3;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import android.widget.EditText;
import java.lang.reflect.Method;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static void a(EditText editText) {
        Window window;
        Context context = editText.getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(3);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(editText, Boolean.FALSE);
        } catch (Exception e7) {
            L.e("KeyboardUtils", e7);
        }
    }
}
