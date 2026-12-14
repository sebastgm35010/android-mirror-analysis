package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmNameResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolver.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class JvmNameResolver extends JvmNameResolverBase {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JvmProtoBuf.StringTableTypes f51374h;

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmNameResolver(JvmProtoBuf.StringTableTypes types, String[] strings) {
        Set setW0;
        Intrinsics.j(types, "types");
        Intrinsics.j(strings, "strings");
        List listV = types.v();
        if (listV.isEmpty()) {
            setW0 = x.e();
        } else {
            Intrinsics.g(listV);
            setW0 = CollectionsKt___CollectionsKt.W0(listV);
        }
        List listW = types.w();
        Intrinsics.i(listW, "getRecordList(...)");
        super(strings, setW0, JvmNameResolverKt.a(listW));
        this.f51374h = types;
    }
}
