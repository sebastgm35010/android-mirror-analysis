package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nreadPackageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 readPackageFragment.kt\norg/jetbrains/kotlin/metadata/builtins/ReadPackageFragmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
public final class ReadPackageFragmentKt {
    public static final Pair a(InputStream inputStream) {
        ProtoBuf.PackageFragment packageFragmentU;
        Intrinsics.j(inputStream, "<this>");
        try {
            BuiltInsBinaryVersion builtInsBinaryVersionA = BuiltInsBinaryVersion.f51215g.a(inputStream);
            if (builtInsBinaryVersionA.h()) {
                ExtensionRegistryLite extensionRegistryLiteD = ExtensionRegistryLite.d();
                BuiltInsProtoBuf.a(extensionRegistryLiteD);
                packageFragmentU = ProtoBuf.PackageFragment.U(inputStream, extensionRegistryLiteD);
            } else {
                packageFragmentU = null;
            }
            Pair pairA = TuplesKt.a(packageFragmentU, builtInsBinaryVersionA);
            CloseableKt.a(inputStream, null);
            return pairA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(inputStream, th);
                throw th2;
            }
        }
    }
}
