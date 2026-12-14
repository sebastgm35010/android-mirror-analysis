package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nClassLiteralValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassLiteralValue.kt\norg/jetbrains/kotlin/resolve/constants/ClassLiteralValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,17:1\n1#2:18\n*E\n"})
public final class ClassLiteralValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassId f51730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51731b;

    public ClassLiteralValue(ClassId classId, int i7) {
        Intrinsics.j(classId, "classId");
        this.f51730a = classId;
        this.f51731b = i7;
    }

    public final ClassId a() {
        return this.f51730a;
    }

    public final int b() {
        return this.f51731b;
    }

    public final int c() {
        return this.f51731b;
    }

    public final ClassId d() {
        return this.f51730a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassLiteralValue)) {
            return false;
        }
        ClassLiteralValue classLiteralValue = (ClassLiteralValue) obj;
        return Intrinsics.e(this.f51730a, classLiteralValue.f51730a) && this.f51731b == classLiteralValue.f51731b;
    }

    public int hashCode() {
        return (this.f51730a.hashCode() * 31) + Integer.hashCode(this.f51731b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i7 = this.f51731b;
        for (int i8 = 0; i8 < i7; i8++) {
            sb.append("kotlin/Array<");
        }
        sb.append(this.f51730a);
        int i9 = this.f51731b;
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append(">");
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }
}
