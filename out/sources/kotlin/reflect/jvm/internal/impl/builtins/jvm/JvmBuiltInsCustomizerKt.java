package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmBuiltInsCustomizerKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Name f49691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Name f49692b;

    static {
        Name nameM = Name.m("getFirst");
        Intrinsics.i(nameM, "identifier(...)");
        f49691a = nameM;
        Name nameM2 = Name.m("getLast");
        Intrinsics.i(nameM2, "identifier(...)");
        f49692b = nameM2;
    }
}
