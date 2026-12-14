package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSignatureBuildingComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponents\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,39:1\n11102#2:40\n11437#2,3:41\n11437#2,3:46\n37#3,2:44\n*S KotlinDebug\n*F\n+ 1 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponents\n*L\n20#1:40\n20#1:41,3\n25#1:46,3\n20#1:44,2\n*E\n"})
public final class SignatureBuildingComponents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SignatureBuildingComponents f50721a = new SignatureBuildingComponents();

    private SignatureBuildingComponents() {
    }

    private final String c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence k(String it) {
        Intrinsics.j(it, "it");
        return f50721a.c(it);
    }

    public final String[] b(String... signatures) {
        Intrinsics.j(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final Set d(String internalName, String... signatures) {
        Intrinsics.j(internalName, "internalName");
        Intrinsics.j(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    public final Set e(String name, String... signatures) {
        Intrinsics.j(name, "name");
        Intrinsics.j(signatures, "signatures");
        return d(h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final Set f(String name, String... signatures) {
        Intrinsics.j(name, "name");
        Intrinsics.j(signatures, "signatures");
        return d(i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final String g(String name) {
        Intrinsics.j(name, "name");
        return "java/util/function/" + name;
    }

    public final String h(String name) {
        Intrinsics.j(name, "name");
        return "java/lang/" + name;
    }

    public final String i(String name) {
        Intrinsics.j(name, "name");
        return "java/util/" + name;
    }

    public final String j(String name, List parameters, String ret) {
        Intrinsics.j(name, "name");
        Intrinsics.j(parameters, "parameters");
        Intrinsics.j(ret, "ret");
        return name + '(' + CollectionsKt___CollectionsKt.p0(parameters, "", null, null, 0, null, e.f50748b, 30, null) + ')' + c(ret);
    }

    public final String l(String internalName, String jvmDescriptor) {
        Intrinsics.j(internalName, "internalName");
        Intrinsics.j(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }
}
