package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class NameResolverImpl implements NameResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoBuf.StringTable f51265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ProtoBuf.QualifiedNameTable f51266b;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51267a;

        static {
            int[] iArr = new int[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.values().length];
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f51267a = iArr;
        }
    }

    public NameResolverImpl(ProtoBuf.StringTable strings, ProtoBuf.QualifiedNameTable qualifiedNames) {
        Intrinsics.j(strings, "strings");
        Intrinsics.j(qualifiedNames, "qualifiedNames");
        this.f51265a = strings;
        this.f51266b = qualifiedNames;
    }

    private final Triple c(int i7) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z6 = false;
        while (i7 != -1) {
            ProtoBuf.QualifiedNameTable.QualifiedName qualifiedNameT = this.f51266b.t(i7);
            String strT = this.f51265a.t(qualifiedNameT.x());
            ProtoBuf.QualifiedNameTable.QualifiedName.Kind kindV = qualifiedNameT.v();
            Intrinsics.g(kindV);
            int i8 = WhenMappings.f51267a[kindV.ordinal()];
            if (i8 == 1) {
                linkedList2.addFirst(strT);
            } else if (i8 == 2) {
                linkedList.addFirst(strT);
            } else {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedList2.addFirst(strT);
                z6 = true;
            }
            i7 = qualifiedNameT.w();
        }
        return new Triple(linkedList, linkedList2, Boolean.valueOf(z6));
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String a(int i7) {
        Triple tripleC = c(i7);
        List list = (List) tripleC.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        String strP0 = CollectionsKt___CollectionsKt.p0((List) tripleC.getSecond(), FileUtils.FILE_EXTENSION_SEPARATOR, null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return strP0;
        }
        return CollectionsKt___CollectionsKt.p0(list, "/", null, null, 0, null, null, 62, null) + '/' + strP0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public boolean b(int i7) {
        return ((Boolean) c(i7).k()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i7) {
        String strT = this.f51265a.t(i7);
        Intrinsics.i(strT, "getString(...)");
        return strT;
    }
}
