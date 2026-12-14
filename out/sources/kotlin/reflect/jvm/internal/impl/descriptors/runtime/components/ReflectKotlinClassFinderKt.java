package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(ClassId classId) {
        String strB = classId.g().b();
        Intrinsics.i(strB, "asString(...)");
        String strD = m.D(strB, '.', '$', false, 4, null);
        if (classId.f().d()) {
            return strD;
        }
        return classId.f() + '.' + strD;
    }
}
