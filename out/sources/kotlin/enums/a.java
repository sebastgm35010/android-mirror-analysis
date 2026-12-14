package kotlin.enums;

import java.io.Serializable;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class a extends AbstractList implements EnumEntries, Serializable {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Enum[] f48991f0;

    public a(Enum[] entries) {
        Intrinsics.j(entries, "entries");
        this.f48991f0 = entries;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.f48991f0);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return h((Enum) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: g */
    public int get_size() {
        return this.f48991f0.length;
    }

    public boolean h(Enum element) {
        Intrinsics.j(element, "element");
        return ((Enum) ArraysKt___ArraysKt.P(this.f48991f0, element.ordinal())) == element;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return s((Enum) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return t((Enum) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Enum get(int i7) {
        AbstractList.INSTANCE.b(i7, this.f48991f0.length);
        return this.f48991f0[i7];
    }

    public int s(Enum element) {
        Intrinsics.j(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) ArraysKt___ArraysKt.P(this.f48991f0, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    public int t(Enum element) {
        Intrinsics.j(element, "element");
        return indexOf(element);
    }
}
