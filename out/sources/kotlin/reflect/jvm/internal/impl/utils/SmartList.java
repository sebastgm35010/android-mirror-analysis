package kotlin.reflect.jvm.internal.impl.utils;

import com.umeng.analytics.pro.bc;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52508b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Object f52509f0;

    private static class b implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final b f52510b = new b();

        private b() {
        }

        public static b f() {
            return f52510b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    private class c extends d {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f52511f0;

        public c() {
            super();
            this.f52511f0 = ((AbstractList) SmartList.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.d
        protected void f() {
            if (((AbstractList) SmartList.this).modCount == this.f52511f0) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) SmartList.this).modCount + "; expected: " + this.f52511f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.d
        protected Object g() {
            return SmartList.this.f52509f0;
        }

        @Override // java.util.Iterator
        public void remove() {
            f();
            SmartList.this.clear();
        }
    }

    private static abstract class d implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f52513b;

        private d() {
        }

        protected abstract void f();

        protected abstract Object g();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f52513b;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f52513b) {
                throw new NoSuchElementException();
            }
            this.f52513b = true;
            f();
            return g();
        }
    }

    private static /* synthetic */ void b(int i7) {
        String str = (i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : 3];
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = bc.aB;
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i7 == 2 || i7 == 3) {
            objArr[1] = "iterator";
        } else if (i7 == 5 || i7 == 6 || i7 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3 && i7 != 5 && i7 != 6 && i7 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int i7 = this.f52508b;
        if (i7 == 0) {
            this.f52509f0 = obj;
        } else if (i7 == 1) {
            this.f52509f0 = new Object[]{this.f52509f0, obj};
        } else {
            Object[] objArr = (Object[]) this.f52509f0;
            int length = objArr.length;
            if (i7 >= length) {
                int i8 = ((length * 3) / 2) + 1;
                int i9 = i7 + 1;
                if (i8 < i9) {
                    i8 = i9;
                }
                Object[] objArr2 = new Object[i8];
                this.f52509f0 = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f52508b] = obj;
        }
        this.f52508b++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f52509f0 = null;
        this.f52508b = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i7) {
        int i8;
        if (i7 >= 0 && i7 < (i8 = this.f52508b)) {
            return i8 == 1 ? this.f52509f0 : ((Object[]) this.f52509f0)[i7];
        }
        throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f52508b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        int i7 = this.f52508b;
        if (i7 == 0) {
            b bVarF = b.f();
            if (bVarF == null) {
                b(2);
            }
            return bVarF;
        }
        if (i7 == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            b(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i7) {
        int i8;
        Object obj;
        if (i7 < 0 || i7 >= (i8 = this.f52508b)) {
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f52508b);
        }
        if (i8 == 1) {
            obj = this.f52509f0;
            this.f52509f0 = null;
        } else {
            Object[] objArr = (Object[]) this.f52509f0;
            Object obj2 = objArr[i7];
            if (i8 == 2) {
                this.f52509f0 = objArr[1 - i7];
            } else {
                int i9 = (i8 - i7) - 1;
                if (i9 > 0) {
                    System.arraycopy(objArr, i7 + 1, objArr, i7, i9);
                }
                objArr[this.f52508b - 1] = null;
            }
            obj = obj2;
        }
        this.f52508b--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i7, Object obj) {
        int i8;
        if (i7 < 0 || i7 >= (i8 = this.f52508b)) {
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f52508b);
        }
        if (i8 == 1) {
            Object obj2 = this.f52509f0;
            this.f52509f0 = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f52509f0;
        Object obj3 = objArr[i7];
        objArr[i7] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f52508b;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        int i7 = this.f52508b;
        if (i7 >= 2) {
            Arrays.sort((Object[]) this.f52509f0, 0, i7, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            b(4);
        }
        int length = objArr.length;
        int i7 = this.f52508b;
        if (i7 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f52509f0;
                return objArr2;
            }
            objArr[0] = this.f52509f0;
        } else {
            if (length < i7) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f52509f0, i7, objArr.getClass());
                if (objArrCopyOf == null) {
                    b(6);
                }
                return objArrCopyOf;
            }
            if (i7 != 0) {
                System.arraycopy(this.f52509f0, 0, objArr, 0, i7);
            }
        }
        int i8 = this.f52508b;
        if (length > i8) {
            objArr[i8] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i7, Object obj) {
        int i8;
        if (i7 >= 0 && i7 <= (i8 = this.f52508b)) {
            if (i8 == 0) {
                this.f52509f0 = obj;
            } else if (i8 == 1 && i7 == 0) {
                this.f52509f0 = new Object[]{obj, this.f52509f0};
            } else {
                Object[] objArr = new Object[i8 + 1];
                if (i8 == 1) {
                    objArr[0] = this.f52509f0;
                } else {
                    Object[] objArr2 = (Object[]) this.f52509f0;
                    System.arraycopy(objArr2, 0, objArr, 0, i7);
                    System.arraycopy(objArr2, i7, objArr, i7 + 1, this.f52508b - i7);
                }
                objArr[i7] = obj;
                this.f52509f0 = objArr;
            }
            this.f52508b++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f52508b);
    }
}
