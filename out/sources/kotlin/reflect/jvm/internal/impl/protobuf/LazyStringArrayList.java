package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class LazyStringArrayList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final LazyStringList f51554f0 = new LazyStringArrayList().getUnmodifiableView();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f51555b;

    public LazyStringArrayList() {
        this.f51555b = new ArrayList();
    }

    private static ByteString c(Object obj) {
        if (obj instanceof ByteString) {
            return (ByteString) obj;
        }
        return obj instanceof String ? ByteString.h((String) obj) : ByteString.e((byte[]) obj);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString ? ((ByteString) obj).N() : Internal.b((byte[]) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i7, String str) {
        this.f51555b.add(i7, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f51555b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public void f(ByteString byteString) {
        this.f51555b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public ByteString getByteString(int i7) {
        Object obj = this.f51555b.get(i7);
        ByteString byteStringC = c(obj);
        if (byteStringC != obj) {
            this.f51555b.set(i7, byteStringC);
        }
        return byteStringC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f51555b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return new UnmodifiableLazyStringList(this);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i7) {
        Object obj = this.f51555b.get(i7);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strN = byteString.N();
            if (byteString.p()) {
                this.f51555b.set(i7, strN);
            }
            return strN;
        }
        byte[] bArr = (byte[]) obj;
        String strB = Internal.b(bArr);
        if (Internal.a(bArr)) {
            this.f51555b.set(i7, strB);
        }
        return strB;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String remove(int i7) {
        Object objRemove = this.f51555b.remove(i7);
        ((AbstractList) this).modCount++;
        return d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public String set(int i7, String str) {
        return d(this.f51555b.set(i7, str));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f51555b.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i7, Collection collection) {
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f51555b.addAll(i7, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public LazyStringArrayList(LazyStringList lazyStringList) {
        this.f51555b = new ArrayList(lazyStringList.size());
        addAll(lazyStringList);
    }
}
