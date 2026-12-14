package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FunctionTypeKind {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqName f49625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f49626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f49627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClassId f49628d;

    public static final class Function extends FunctionTypeKind {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Function f49629e = new Function();

        private Function() {
            super(StandardNames.A, "Function", false, null);
        }
    }

    public static final class KFunction extends FunctionTypeKind {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final KFunction f49630e = new KFunction();

        private KFunction() {
            super(StandardNames.f49543x, "KFunction", true, null);
        }
    }

    public static final class KSuspendFunction extends FunctionTypeKind {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final KSuspendFunction f49631e = new KSuspendFunction();

        private KSuspendFunction() {
            super(StandardNames.f49543x, "KSuspendFunction", true, null);
        }
    }

    public static final class SuspendFunction extends FunctionTypeKind {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final SuspendFunction f49632e = new SuspendFunction();

        private SuspendFunction() {
            super(StandardNames.f49538s, "SuspendFunction", false, null);
        }
    }

    public FunctionTypeKind(FqName packageFqName, String classNamePrefix, boolean z6, ClassId classId) {
        Intrinsics.j(packageFqName, "packageFqName");
        Intrinsics.j(classNamePrefix, "classNamePrefix");
        this.f49625a = packageFqName;
        this.f49626b = classNamePrefix;
        this.f49627c = z6;
        this.f49628d = classId;
    }

    public final String a() {
        return this.f49626b;
    }

    public final FqName b() {
        return this.f49625a;
    }

    public final Name c(int i7) {
        Name nameM = Name.m(this.f49626b + i7);
        Intrinsics.i(nameM, "identifier(...)");
        return nameM;
    }

    public String toString() {
        return this.f49625a + '.' + this.f49626b + 'N';
    }
}
