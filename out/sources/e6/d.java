package e6;

import android.content.Context;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f47422b = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f47423a;

    protected d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.f47423a = context;
    }

    private static boolean a(Context context, Set set) {
        int identifier = context.getResources().getIdentifier("CronetProviderClassName", TypedValues.Custom.S_STRING, context.getPackageName());
        boolean z6 = false;
        if (identifier == 0) {
            return false;
        }
        String string = context.getResources().getString(identifier);
        if (string != null && !string.equals("com.google.android.gms.net.PlayServicesCronetProvider") && !string.equals("com.google.android.gms.net.GmsCoreCronetProvider") && !string.equals("org.chromium.net.impl.JavaCronetProvider") && !string.equals("org.chromium.net.impl.NativeCronetProvider")) {
            z6 = true;
            if (!b(context, string, set, true)) {
                Log.e(f47422b, "Unable to instantiate Cronet implementation class " + string + " that is listed as in the app string resource file under CronetProviderClassName key");
            }
        }
        return z6;
    }

    private static boolean b(Context context, String str, Set set, boolean z6) {
        try {
            set.add((d) context.getClassLoader().loadClass(str).asSubclass(d.class).getConstructor(Context.class).newInstance(context));
            return true;
        } catch (ClassNotFoundException e7) {
            h(str, z6, e7);
            return false;
        } catch (IllegalAccessException e8) {
            h(str, z6, e8);
            return false;
        } catch (InstantiationException e9) {
            h(str, z6, e9);
            return false;
        } catch (NoSuchMethodException e10) {
            h(str, z6, e10);
            return false;
        } catch (InvocationTargetException e11) {
            h(str, z6, e11);
            return false;
        }
    }

    public static List d(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        a(context, linkedHashSet);
        b(context, "com.google.android.gms.net.PlayServicesCronetProvider", linkedHashSet, false);
        b(context, "com.google.android.gms.net.GmsCoreCronetProvider", linkedHashSet, false);
        b(context, "org.chromium.net.impl.NativeCronetProvider", linkedHashSet, false);
        b(context, "org.chromium.net.impl.JavaCronetProvider", linkedHashSet, false);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    private static void h(String str, boolean z6, Exception exc) {
        if (z6) {
            Log.e(f47422b, "Unable to load provider class: " + str, exc);
            return;
        }
        String str2 = f47422b;
        if (Log.isLoggable(str2, 3)) {
            Log.d(str2, "Tried to load " + str + " provider class but it wasn't included in the app classpath");
        }
    }

    public abstract b.a c();

    public abstract String e();

    public abstract String f();

    public abstract boolean g();

    public String toString() {
        return "[class=" + getClass().getName() + ", name=" + e() + ", version=" + f() + ", enabled=" + g() + "]";
    }
}
