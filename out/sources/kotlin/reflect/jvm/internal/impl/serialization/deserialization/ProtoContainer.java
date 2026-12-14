package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ProtoContainer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NameResolver f51956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeTable f51957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SourceElement f51958c;

    public static final class Class extends ProtoContainer {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ProtoBuf.Class f51959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Class f51960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ClassId f51961f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ProtoBuf.Class.Kind f51962g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f51963h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f51964i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(ProtoBuf.Class classProto, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, Class r6) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.j(classProto, "classProto");
            Intrinsics.j(nameResolver, "nameResolver");
            Intrinsics.j(typeTable, "typeTable");
            this.f51959d = classProto;
            this.f51960e = r6;
            this.f51961f = NameResolverUtilKt.a(nameResolver, classProto.C0());
            ProtoBuf.Class.Kind kind = (ProtoBuf.Class.Kind) Flags.f51241f.d(classProto.B0());
            this.f51962g = kind == null ? ProtoBuf.Class.Kind.CLASS : kind;
            Boolean boolD = Flags.f51242g.d(classProto.B0());
            Intrinsics.i(boolD, "get(...)");
            this.f51963h = boolD.booleanValue();
            Boolean boolD2 = Flags.f51243h.d(classProto.B0());
            Intrinsics.i(boolD2, "get(...)");
            this.f51964i = boolD2.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        public FqName a() {
            return this.f51961f.a();
        }

        public final ClassId e() {
            return this.f51961f;
        }

        public final ProtoBuf.Class f() {
            return this.f51959d;
        }

        public final ProtoBuf.Class.Kind g() {
            return this.f51962g;
        }

        public final Class h() {
            return this.f51960e;
        }

        public final boolean i() {
            return this.f51963h;
        }
    }

    public static final class Package extends ProtoContainer {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FqName f51965d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Package(FqName fqName, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.j(fqName, "fqName");
            Intrinsics.j(nameResolver, "nameResolver");
            Intrinsics.j(typeTable, "typeTable");
            this.f51965d = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        public FqName a() {
            return this.f51965d;
        }
    }

    public /* synthetic */ ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(nameResolver, typeTable, sourceElement);
    }

    public abstract FqName a();

    public final NameResolver b() {
        return this.f51956a;
    }

    public final SourceElement c() {
        return this.f51958c;
    }

    public final TypeTable d() {
        return this.f51957b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }

    private ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
        this.f51956a = nameResolver;
        this.f51957b = typeTable;
        this.f51958c = sourceElement;
    }
}
