package org.apache.ftpserver.util;

/* JADX INFO: loaded from: classes8.dex */
public class ClassUtils {
    public static boolean extendsClass(Class<?> cls, String str) {
        for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (superclass.getName().equals(str)) {
                return true;
            }
        }
        return false;
    }
}
