package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.CallableId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class SuspendFunctionTypeUtilKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FqName f51978a = new FqName("kotlin.suspend");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CallableId f51979b;

    static {
        FqName fqName = StandardNames.A;
        Name nameM = Name.m("suspend");
        Intrinsics.i(nameM, "identifier(...)");
        f51979b = new CallableId(fqName, nameM);
    }
}
