package androidx.databinding.adapters;

import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ListenerUtil {
    private static final SparseArray<WeakHashMap<View, WeakReference<?>>> sListeners = new SparseArray<>();

    public static <T> T getListener(View view, int i7) {
        return (T) view.getTag(i7);
    }

    public static <T> T trackListener(View view, T t6, int i7) {
        T t7 = (T) view.getTag(i7);
        view.setTag(i7, t6);
        return t7;
    }
}
