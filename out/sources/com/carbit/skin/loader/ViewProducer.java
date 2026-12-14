package com.carbit.skin.loader;

import android.content.Context;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View;
import androidx.collection.ArrayMap;
import java.lang.reflect.Constructor;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class ViewProducer {
    private static final Object[] mConstructorArgs = new Object[2];
    private static final Map<String, Constructor<? extends View>> sConstructorMap = new ArrayMap();
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};

    ViewProducer() {
    }

    private static View createView(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        Map<String, Constructor<? extends View>> map = sConstructorMap;
        Constructor<? extends View> constructor = map.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(sConstructorSignature);
                map.put(str, constructor);
            } catch (Exception unused) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return constructor.newInstance(mConstructorArgs);
    }

    static View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = mConstructorArgs;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                View viewCreateView = createView(context, str, null);
                objArr[0] = null;
                objArr[1] = null;
                return viewCreateView;
            }
            int i7 = 0;
            while (true) {
                String[] strArr = sClassPrefixList;
                if (i7 >= strArr.length) {
                    Object[] objArr2 = mConstructorArgs;
                    objArr2[0] = null;
                    objArr2[1] = null;
                    return null;
                }
                View viewCreateView2 = createView(context, str, strArr[i7]);
                if (viewCreateView2 != null) {
                    Object[] objArr3 = mConstructorArgs;
                    objArr3[0] = null;
                    objArr3[1] = null;
                    return viewCreateView2;
                }
                i7++;
            }
        } catch (Exception unused) {
            Object[] objArr4 = mConstructorArgs;
            objArr4[0] = null;
            objArr4[1] = null;
            return null;
        } catch (Throwable th) {
            Object[] objArr5 = mConstructorArgs;
            objArr5[0] = null;
            objArr5[1] = null;
            throw th;
        }
    }
}
