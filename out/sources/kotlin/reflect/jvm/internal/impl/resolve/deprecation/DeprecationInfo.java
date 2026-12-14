package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(DeprecationInfo other) {
        Intrinsics.j(other, "other");
        int iCompareTo = f().compareTo(other.f());
        if (iCompareTo == 0 && !g() && other.g()) {
            return 1;
        }
        return iCompareTo;
    }

    public abstract DeprecationLevelValue f();

    public abstract boolean g();
}
