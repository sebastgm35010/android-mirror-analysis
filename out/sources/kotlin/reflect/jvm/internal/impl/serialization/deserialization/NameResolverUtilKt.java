package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class NameResolverUtilKt {
    public static final ClassId a(NameResolver nameResolver, int i7) {
        Intrinsics.j(nameResolver, "<this>");
        return ClassId.f51393d.a(nameResolver.a(i7), nameResolver.b(i7));
    }

    public static final Name b(NameResolver nameResolver, int i7) {
        Intrinsics.j(nameResolver, "<this>");
        Name nameL = Name.l(nameResolver.getString(i7));
        Intrinsics.i(nameL, "guessByFirstCharacter(...)");
        return nameL;
    }
}
