package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.umeng.analytics.pro.bc;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.4")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0007\u0018\u0000 R*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001SB\t\b\u0016¢\u0006\u0004\bP\u0010\u001dB\u0017\b\u0016\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\bP\u0010QJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\fJ%\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0001\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00028\u0000¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00028\u0000¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00028\u0000¢\u0006\u0004\b'\u0010\"J\u000f\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b(\u0010\"J\r\u0010)\u001a\u00028\u0000¢\u0006\u0004\b)\u0010\"J\u0017\u0010*\u001a\u00020\u001e2\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b*\u0010,J\u001d\u0010-\u001a\u00020\u001e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b-\u0010.J%\u0010-\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b-\u0010/J\u0018\u00100\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b0\u00101J \u00102\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020\u001e2\u0006\u0010#\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b4\u0010+J\u0017\u00105\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b7\u00106J\u0017\u00108\u001a\u00020\u001e2\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u0010+J\u0017\u00109\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b9\u00101J\u001d\u0010:\u001a\u00020\u001e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b:\u0010.J\u001d\u0010;\u001a\u00020\u001e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b;\u0010.J\u000f\u0010<\u001a\u00020\u0005H\u0016¢\u0006\u0004\b<\u0010\u001dJ)\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00010>\"\u0004\b\u0001\u0010=2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0>H\u0016¢\u0006\u0004\b@\u0010CJ\u001f\u0010D\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0014¢\u0006\u0004\bD\u0010\u0018R\u0016\u0010G\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010O\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010N¨\u0006T"}, d2 = {"Lkotlin/collections/ArrayDeque;", ExifInterface.LONGITUDE_EAST, "Lkotlin/collections/AbstractMutableList;", "", "minCapacity", "", bc.aK, "(I)V", "newCapacity", bc.aO, "index", "F", "(I)I", "D", "w", bc.aN, "internalIndex", "", "elements", bc.aH, "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "M", "(II)V", "N", "internalFromIndex", "internalToIndex", "G", "()V", "", "isEmpty", "()Z", DirectionsCriteria.DESTINATION_LAST, "()Ljava/lang/Object;", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "L", "removeLast", EasyDriveProp.APP_ADD, "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "r", "removeAll", "retainAll", "clear", ExifInterface.GPS_DIRECTION_TRUE, "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "b", "I", TtmlNode.TAG_HEAD, "f0", "[Ljava/lang/Object;", "elementData", "<set-?>", "g0", "g", "()I", "size", "<init>", "(Ljava/util/Collection;)V", "h0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,660:1\n476#1,53:663\n476#1,53:716\n37#2,2:661\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n471#1:663,53\n473#1:716,53\n46#1:661,2\n*E\n"})
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Object[] f48796i0 = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int head;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private Object[] elementData;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private int size;

    public ArrayDeque() {
        this.elementData = f48796i0;
    }

    private final int D(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    private final void E(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            ArraysKt___ArraysJvmKt.o(this.elementData, null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        ArraysKt___ArraysJvmKt.o(objArr, null, internalFromIndex, objArr.length);
        ArraysKt___ArraysJvmKt.o(this.elementData, null, 0, internalToIndex);
    }

    private final int F(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    private final void G() {
        ((java.util.AbstractList) this).modCount++;
    }

    private final void M(int fromIndex, int toIndex) {
        int iF = F(this.head + (fromIndex - 1));
        int iF2 = F(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i7 = iF + 1;
            int iMin = Math.min(fromIndex, Math.min(i7, iF2 + 1));
            Object[] objArr = this.elementData;
            int i8 = iF2 - iMin;
            int i9 = iF - iMin;
            ArraysKt___ArraysJvmKt.i(objArr, objArr, i8 + 1, i9 + 1, i7);
            iF = D(i9);
            iF2 = D(i8);
            fromIndex -= iMin;
        }
    }

    private final void N(int fromIndex, int toIndex) {
        int iF = F(this.head + toIndex);
        int iF2 = F(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - iF, objArr.length - iF2));
            Object[] objArr2 = this.elementData;
            int i7 = iF + toIndex;
            ArraysKt___ArraysJvmKt.i(objArr2, objArr2, iF2, iF, i7);
            iF = F(i7);
            iF2 = F(iF2 + toIndex);
        }
    }

    private final void s(int internalIndex, Collection elements) {
        Iterator<E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i7 = this.head;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.elementData[i8] = it.next();
        }
        this.size = size() + elements.size();
    }

    private final void t(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        ArraysKt___ArraysJvmKt.i(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i7 = this.head;
        ArraysKt___ArraysJvmKt.i(objArr3, objArr, length - i7, 0, i7);
        this.head = 0;
        this.elementData = objArr;
    }

    private final int u(int index) {
        return index == 0 ? ArraysKt___ArraysKt.N(this.elementData) : index - 1;
    }

    private final void v(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f48796i0) {
            this.elementData = new Object[kotlin.ranges.d.f(minCapacity, 10)];
        } else {
            t(AbstractList.INSTANCE.e(objArr.length, minCapacity));
        }
    }

    private final int w(int index) {
        if (index == ArraysKt___ArraysKt.N(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    public final Object L() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        Intrinsics.j(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        G();
        v(size() + elements.size());
        s(F(this.head + size()), elements);
        return true;
    }

    public final void addFirst(Object element) {
        G();
        v(size() + 1);
        int iU = u(this.head);
        this.head = iU;
        this.elementData[iU] = element;
        this.size = size() + 1;
    }

    public final void addLast(Object element) {
        G();
        v(size() + 1);
        this.elementData[F(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            G();
            E(this.head, F(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        AbstractList.INSTANCE.b(index, size());
        return this.elementData[F(this.head + index)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i7;
        int iF = F(this.head + size());
        int length = this.head;
        if (length < iF) {
            while (length < iF) {
                if (Intrinsics.e(element, this.elementData[length])) {
                    i7 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iF) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (Intrinsics.e(element, this.elementData[length])) {
                i7 = this.head;
            } else {
                length++;
            }
        }
        for (int i8 = 0; i8 < iF; i8++) {
            if (Intrinsics.e(element, this.elementData[i8])) {
                length = i8 + this.elementData.length;
                i7 = this.head;
            }
        }
        return -1;
        return length - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.elementData[F(this.head + f.m(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iN;
        int i7;
        int iF = F(this.head + size());
        int i8 = this.head;
        if (i8 < iF) {
            iN = iF - 1;
            if (i8 <= iN) {
                while (!Intrinsics.e(element, this.elementData[iN])) {
                    if (iN != i8) {
                        iN--;
                    }
                }
                i7 = this.head;
                return iN - i7;
            }
            return -1;
        }
        if (i8 > iF) {
            for (int i9 = iF - 1; -1 < i9; i9--) {
                if (Intrinsics.e(element, this.elementData[i9])) {
                    iN = i9 + this.elementData.length;
                    i7 = this.head;
                    return iN - i7;
                }
            }
            iN = ArraysKt___ArraysKt.N(this.elementData);
            int i10 = this.head;
            if (i10 <= iN) {
                while (!Intrinsics.e(element, this.elementData[iN])) {
                    if (iN != i10) {
                        iN--;
                    }
                }
                i7 = this.head;
                return iN - i7;
            }
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractMutableList
    public Object r(int index) {
        AbstractList.INSTANCE.b(index, size());
        if (index == f.m(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        G();
        int iF = F(this.head + index);
        Object obj = this.elementData[iF];
        if (index < (size() >> 1)) {
            int i7 = this.head;
            if (iF >= i7) {
                Object[] objArr = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr, objArr, i7 + 1, i7, iF);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr2, objArr2, 1, 0, iF);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i8 = this.head;
                ArraysKt___ArraysJvmKt.i(objArr3, objArr3, i8 + 1, i8, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i9 = this.head;
            objArr4[i9] = null;
            this.head = w(i9);
        } else {
            int iF2 = F(this.head + f.m(this));
            if (iF <= iF2) {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr5, objArr5, iF, iF + 1, iF2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr6, objArr6, iF, iF + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                ArraysKt___ArraysJvmKt.i(objArr7, objArr7, 0, 1, iF2 + 1);
            }
            this.elementData[iF2] = null;
        }
        this.size = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iF;
        Intrinsics.j(elements, "elements");
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iF2 = F(this.head + size());
            int i7 = this.head;
            if (i7 < iF2) {
                iF = i7;
                while (i7 < iF2) {
                    Object obj = this.elementData[i7];
                    if (!elements.contains(obj)) {
                        this.elementData[iF] = obj;
                        iF++;
                    } else {
                        z6 = true;
                    }
                    i7++;
                }
                ArraysKt___ArraysJvmKt.o(this.elementData, null, iF, iF2);
            } else {
                int length = this.elementData.length;
                boolean z7 = false;
                int i8 = i7;
                while (i7 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (!elements.contains(obj2)) {
                        this.elementData[i8] = obj2;
                        i8++;
                    } else {
                        z7 = true;
                    }
                    i7++;
                }
                iF = F(i8);
                for (int i9 = 0; i9 < iF2; i9++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i9];
                    objArr2[i9] = null;
                    if (!elements.contains(obj3)) {
                        this.elementData[iF] = obj3;
                        iF = w(iF);
                    } else {
                        z7 = true;
                    }
                }
                z6 = z7;
            }
            if (z6) {
                G();
                this.size = D(iF - this.head);
            }
        }
        return z6;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        G();
        Object[] objArr = this.elementData;
        int i7 = this.head;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.head = w(i7);
        this.size = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        G();
        int iF = F(this.head + f.m(this));
        Object[] objArr = this.elementData;
        Object obj = objArr[iF];
        objArr[iF] = null;
        this.size = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        AbstractList.INSTANCE.d(fromIndex, toIndex, size());
        int i7 = toIndex - fromIndex;
        if (i7 == 0) {
            return;
        }
        if (i7 == size()) {
            clear();
            return;
        }
        if (i7 == 1) {
            remove(fromIndex);
            return;
        }
        G();
        if (fromIndex < size() - toIndex) {
            M(fromIndex, toIndex);
            int iF = F(this.head + i7);
            E(this.head, iF);
            this.head = iF;
        } else {
            N(fromIndex, toIndex);
            int iF2 = F(this.head + size());
            E(D(iF2 - i7), iF2);
        }
        this.size = size() - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iF;
        Intrinsics.j(elements, "elements");
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iF2 = F(this.head + size());
            int i7 = this.head;
            if (i7 < iF2) {
                iF = i7;
                while (i7 < iF2) {
                    Object obj = this.elementData[i7];
                    if (elements.contains(obj)) {
                        this.elementData[iF] = obj;
                        iF++;
                    } else {
                        z6 = true;
                    }
                    i7++;
                }
                ArraysKt___ArraysJvmKt.o(this.elementData, null, iF, iF2);
            } else {
                int length = this.elementData.length;
                boolean z7 = false;
                int i8 = i7;
                while (i7 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i8] = obj2;
                        i8++;
                    } else {
                        z7 = true;
                    }
                    i7++;
                }
                iF = F(i8);
                for (int i9 = 0; i9 < iF2; i9++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i9];
                    objArr2[i9] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iF] = obj3;
                        iF = w(iF);
                    } else {
                        z7 = true;
                    }
                }
                z6 = z7;
            }
            if (z6) {
                G();
                this.size = D(iF - this.head);
            }
        }
        return z6;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        AbstractList.INSTANCE.b(index, size());
        int iF = F(this.head + index);
        Object[] objArr = this.elementData;
        Object obj = objArr[iF];
        objArr[iF] = element;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Intrinsics.j(array, "array");
        if (array.length < size()) {
            array = b.a(array, size());
        }
        int iF = F(this.head + size());
        int i7 = this.head;
        if (i7 < iF) {
            ArraysKt___ArraysJvmKt.k(this.elementData, array, 0, i7, iF, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            ArraysKt___ArraysJvmKt.i(objArr, array, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            ArraysKt___ArraysJvmKt.i(objArr2, array, objArr2.length - this.head, 0, iF);
        }
        return e.f(size(), array);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        AbstractList.INSTANCE.c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        G();
        v(size() + 1);
        int iF = F(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iU = u(iF);
            int iU2 = u(this.head);
            int i7 = this.head;
            if (iU >= i7) {
                Object[] objArr = this.elementData;
                objArr[iU2] = objArr[i7];
                ArraysKt___ArraysJvmKt.i(objArr, objArr, i7, i7 + 1, iU + 1);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr2, objArr2, i7 - 1, i7, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                ArraysKt___ArraysJvmKt.i(objArr3, objArr3, 0, 1, iU + 1);
            }
            this.elementData[iU] = element;
            this.head = iU2;
        } else {
            int iF2 = F(this.head + size());
            if (iF < iF2) {
                Object[] objArr4 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr4, objArr4, iF + 1, iF, iF2);
            } else {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr5, objArr5, 1, 0, iF2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt___ArraysJvmKt.i(objArr6, objArr6, iF + 1, iF, objArr6.length - 1);
            }
            this.elementData[iF] = element;
        }
        this.size = size() + 1;
    }

    public ArrayDeque(Collection elements) {
        Intrinsics.j(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.elementData = array;
        this.size = array.length;
        if (array.length == 0) {
            this.elementData = f48796i0;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection elements) {
        Intrinsics.j(elements, "elements");
        AbstractList.INSTANCE.c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        G();
        v(size() + elements.size());
        int iF = F(this.head + size());
        int iF2 = F(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i7 = this.head;
            int length = i7 - size;
            if (iF2 < i7) {
                Object[] objArr = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr, objArr, length, i7, objArr.length);
                if (size >= iF2) {
                    Object[] objArr2 = this.elementData;
                    ArraysKt___ArraysJvmKt.i(objArr2, objArr2, objArr2.length - size, 0, iF2);
                } else {
                    Object[] objArr3 = this.elementData;
                    ArraysKt___ArraysJvmKt.i(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    ArraysKt___ArraysJvmKt.i(objArr4, objArr4, 0, size, iF2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr5, objArr5, length, i7, iF2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i8 = iF2 - i7;
                int length2 = objArr6.length - length;
                if (length2 >= i8) {
                    ArraysKt___ArraysJvmKt.i(objArr6, objArr6, length, i7, iF2);
                } else {
                    ArraysKt___ArraysJvmKt.i(objArr6, objArr6, length, i7, i7 + length2);
                    Object[] objArr7 = this.elementData;
                    ArraysKt___ArraysJvmKt.i(objArr7, objArr7, 0, this.head + length2, iF2);
                }
            }
            this.head = length;
            s(D(iF2 - size), elements);
        } else {
            int i9 = iF2 + size;
            if (iF2 < iF) {
                int i10 = size + iF;
                Object[] objArr8 = this.elementData;
                if (i10 <= objArr8.length) {
                    ArraysKt___ArraysJvmKt.i(objArr8, objArr8, i9, iF2, iF);
                } else if (i9 >= objArr8.length) {
                    ArraysKt___ArraysJvmKt.i(objArr8, objArr8, i9 - objArr8.length, iF2, iF);
                } else {
                    int length3 = iF - (i10 - objArr8.length);
                    ArraysKt___ArraysJvmKt.i(objArr8, objArr8, 0, length3, iF);
                    Object[] objArr9 = this.elementData;
                    ArraysKt___ArraysJvmKt.i(objArr9, objArr9, i9, iF2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                ArraysKt___ArraysJvmKt.i(objArr10, objArr10, size, 0, iF);
                Object[] objArr11 = this.elementData;
                if (i9 >= objArr11.length) {
                    ArraysKt___ArraysJvmKt.i(objArr11, objArr11, i9 - objArr11.length, iF2, objArr11.length);
                } else {
                    ArraysKt___ArraysJvmKt.i(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    ArraysKt___ArraysJvmKt.i(objArr12, objArr12, i9, iF2, objArr12.length - size);
                }
            }
            s(iF2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
