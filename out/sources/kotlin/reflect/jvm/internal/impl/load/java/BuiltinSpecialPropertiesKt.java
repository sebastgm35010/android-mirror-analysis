package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class BuiltinSpecialPropertiesKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final FqName c(FqName fqName, String str) {
        FqName fqNameC = fqName.c(Name.m(str));
        Intrinsics.i(fqNameC, "child(...)");
        return fqNameC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FqName d(FqNameUnsafe fqNameUnsafe, String str) {
        FqName fqNameL = fqNameUnsafe.c(Name.m(str)).l();
        Intrinsics.i(fqNameL, "toSafe(...)");
        return fqNameL;
    }
}
