package net.easyconn.carman.utils;

import android.content.Context;
import android.os.Build;
import android.view.Display;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import me.weishu.reflection.ReflectionU;

/* JADX INFO: loaded from: classes8.dex */
public class SystemReflectUtil {
    static {
        try {
            L.e("SystemReflectUtil", "ReflectionU.unseal() ret:" + ReflectionU.a(net.easyconn.carman.common.base.x.a()));
        } catch (Exception e7) {
            L.e("SystemReflectUtil", e7);
        }
    }

    public static void invokeMaximumDrawingCacheSize(@NonNull Context context, @NonNull Display display) {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                for (Field field : ViewConfiguration.class.getDeclaredFields()) {
                    if ("mMaximumDrawingCacheSize".equals(field.getName())) {
                        L.d("SystemReflectUtil", "declaredField " + field.toGenericString());
                        field.setAccessible(true);
                        field.set(ViewConfiguration.get(context), Integer.valueOf(display.getWidth() * display.getHeight() * 4));
                        break;
                    }
                }
                L.d("SystemReflectUtil", "reflect ViewConfiguration mMaximumDrawingCacheSize:" + ViewConfiguration.get(context).getScaledMaximumDrawingCacheSize());
            } catch (Exception e7) {
                L.e("SystemReflectUtil", e7);
            }
        }
    }
}
