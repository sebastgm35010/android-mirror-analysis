package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.m;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nCallableId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallableId.kt\norg/jetbrains/kotlin/name/CallableId\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class CallableId {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f51385f = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Name f51386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final FqName f51387h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqName f51388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f51389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Name f51390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClassId f51391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FqName f51392e;

    @SourceDebugExtension({"SMAP\nCallableId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallableId.kt\norg/jetbrains/kotlin/name/CallableId$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Name name = SpecialNames.f51425m;
        f51386g = name;
        FqName fqNameK = FqName.k(name);
        Intrinsics.i(fqNameK, "topLevel(...)");
        f51387h = fqNameK;
    }

    private CallableId(FqName fqName, FqName fqName2, Name name, ClassId classId, FqName fqName3) {
        this.f51388a = fqName;
        this.f51389b = fqName2;
        this.f51390c = name;
        this.f51391d = classId;
        this.f51392e = fqName3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CallableId) {
            CallableId callableId = (CallableId) obj;
            if (Intrinsics.e(this.f51388a, callableId.f51388a) && Intrinsics.e(this.f51389b, callableId.f51389b) && Intrinsics.e(this.f51390c, callableId.f51390c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f51388a.hashCode()) * 31;
        FqName fqName = this.f51389b;
        return ((iHashCode + (fqName != null ? fqName.hashCode() : 0)) * 31) + this.f51390c.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String strB = this.f51388a.b();
        Intrinsics.i(strB, "asString(...)");
        sb.append(m.D(strB, '.', '/', false, 4, null));
        sb.append("/");
        FqName fqName = this.f51389b;
        if (fqName != null) {
            sb.append(fqName);
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        sb.append(this.f51390c);
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallableId(FqName packageName, Name callableName) {
        this(packageName, null, callableName, null, null);
        Intrinsics.j(packageName, "packageName");
        Intrinsics.j(callableName, "callableName");
    }
}
