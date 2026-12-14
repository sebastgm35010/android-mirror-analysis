package j$.sun.security.action;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f48137a;

    public static String a() {
        if (System.getSecurityManager() == null) {
            return System.getProperty("file.encoding");
        }
        a aVar = new a();
        aVar.f48137a = "file.encoding";
        return (String) AccessController.doPrivileged(aVar);
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String property = System.getProperty(this.f48137a);
        if (property == null) {
            return null;
        }
        return property;
    }
}
