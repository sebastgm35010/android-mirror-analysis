package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class UnmodifiableLazyStringList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyStringList f51557b;

    class a implements ListIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ListIterator f51558b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ int f51559f0;

        a(int i7) {
            this.f51559f0 = i7;
            this.f51558b = UnmodifiableLazyStringList.this.f51557b.listIterator(i7);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f51558b.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f51558b.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f51558b.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f51558b.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f51558b.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f51558b.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Iterator f51561b;

        b() {
            this.f51561b = UnmodifiableLazyStringList.this.f51557b.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f51561b.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51561b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public UnmodifiableLazyStringList(LazyStringList lazyStringList) {
        this.f51557b = lazyStringList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public void f(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public ByteString getByteString(int i7) {
        return this.f51557b.getByteString(i7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return this.f51557b.getUnderlyingElements();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i7) {
        return this.f51557b.get(i7);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i7) {
        return new a(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f51557b.size();
    }
}
