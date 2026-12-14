package kotlin.reflect.jvm.internal.impl.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes7.dex */
abstract class d extends AbstractMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51598b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private List f51599f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Map f51600g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f51601h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private volatile e f51602i0;

    static class a extends d {
        a(int i7) {
            super(i7, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
        public void E() {
            if (!z()) {
                for (int i7 = 0; i7 < v(); i7++) {
                    Map.Entry entryN = n(i7);
                    if (((FieldSet.FieldDescriptorLite) entryN.getKey()).isRepeated()) {
                        entryN.setValue(Collections.unmodifiableList((List) entryN.getValue()));
                    }
                }
                for (Map.Entry entry : w()) {
                    if (((FieldSet.FieldDescriptorLite) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.E();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.G((FieldSet.FieldDescriptorLite) obj, obj2);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f51603a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f51604b = new C0238b();

        static class a implements Iterator {
            a() {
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
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$b$b, reason: collision with other inner class name */
        static class C0238b implements Iterable {
            C0238b() {
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return b.f51603a;
            }
        }

        static Iterable b() {
            return f51604b;
        }
    }

    private class c implements Comparable, Map.Entry {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Comparable f51605b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private Object f51606f0;

        c(d dVar, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f51605b, entry.getKey()) && b(this.f51606f0, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f51605b;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f51606f0;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f51605b;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f51606f0;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            d.this.j();
            Object obj2 = this.f51606f0;
            this.f51606f0 = obj;
            return obj2;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f51605b);
            String strValueOf2 = String.valueOf(this.f51606f0);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(strValueOf2);
            return sb.toString();
        }

        c(Comparable comparable, Object obj) {
            this.f51605b = comparable;
            this.f51606f0 = obj;
        }
    }

    private class e extends AbstractSet {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            d.this.G((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            d.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = d.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C0239d(d.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            d.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return d.this.size();
        }

        /* synthetic */ e(d dVar, a aVar) {
            this();
        }
    }

    /* synthetic */ d(int i7, a aVar) {
        this(i7);
    }

    static d F(int i7) {
        return new a(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object H(int i7) {
        j();
        Object value = ((c) this.f51599f0.remove(i7)).getValue();
        if (!this.f51600g0.isEmpty()) {
            Iterator it = y().entrySet().iterator();
            this.f51599f0.add(new c(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int e(Comparable comparable) {
        int i7;
        int i8;
        int i9;
        int iCompareTo;
        int size = this.f51599f0.size();
        int i10 = size - 1;
        if (i10 < 0) {
            i7 = 0;
            while (i7 <= i10) {
                i9 = (i7 + i10) / 2;
                iCompareTo = comparable.compareTo(((c) this.f51599f0.get(i9)).getKey());
                if (iCompareTo < 0) {
                    i10 = i9 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i9;
                    }
                    i7 = i9 + 1;
                }
            }
            i8 = i7 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((c) this.f51599f0.get(i10)).getKey());
            if (iCompareTo2 > 0) {
                i8 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i10;
                }
                i7 = 0;
                while (i7 <= i10) {
                    i9 = (i7 + i10) / 2;
                    iCompareTo = comparable.compareTo(((c) this.f51599f0.get(i9)).getKey());
                    if (iCompareTo < 0) {
                        i10 = i9 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i9;
                        }
                        i7 = i9 + 1;
                    }
                }
                i8 = i7 + 1;
            }
        }
        return -i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f51601h0) {
            throw new UnsupportedOperationException();
        }
    }

    private void k() {
        j();
        if (!this.f51599f0.isEmpty() || (this.f51599f0 instanceof ArrayList)) {
            return;
        }
        this.f51599f0 = new ArrayList(this.f51598b);
    }

    private SortedMap y() {
        j();
        if (this.f51600g0.isEmpty() && !(this.f51600g0 instanceof TreeMap)) {
            this.f51600g0 = new TreeMap();
        }
        return (SortedMap) this.f51600g0;
    }

    public void E() {
        if (this.f51601h0) {
            return;
        }
        this.f51600g0 = this.f51600g0.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f51600g0);
        this.f51601h0 = true;
    }

    public Object G(Comparable comparable, Object obj) {
        j();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((c) this.f51599f0.get(iE)).setValue(obj);
        }
        k();
        int i7 = -(iE + 1);
        if (i7 >= this.f51598b) {
            return y().put(comparable, obj);
        }
        int size = this.f51599f0.size();
        int i8 = this.f51598b;
        if (size == i8) {
            c cVar = (c) this.f51599f0.remove(i8 - 1);
            y().put(cVar.getKey(), cVar.getValue());
        }
        this.f51599f0.add(i7, new c(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j();
        if (!this.f51599f0.isEmpty()) {
            this.f51599f0.clear();
        }
        if (this.f51600g0.isEmpty()) {
            return;
        }
        this.f51600g0.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f51600g0.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f51602i0 == null) {
            this.f51602i0 = new e(this, null);
        }
        return this.f51602i0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((c) this.f51599f0.get(iE)).getValue() : this.f51600g0.get(comparable);
    }

    public Map.Entry n(int i7) {
        return (Map.Entry) this.f51599f0.get(i7);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return H(iE);
        }
        if (this.f51600g0.isEmpty()) {
            return null;
        }
        return this.f51600g0.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f51599f0.size() + this.f51600g0.size();
    }

    public int v() {
        return this.f51599f0.size();
    }

    public Iterable w() {
        return this.f51600g0.isEmpty() ? b.b() : this.f51600g0.entrySet();
    }

    public boolean z() {
        return this.f51601h0;
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$d, reason: collision with other inner class name */
    private class C0239d implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f51608b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private boolean f51609f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private Iterator f51610g0;

        private C0239d() {
            this.f51608b = -1;
        }

        private Iterator f() {
            if (this.f51610g0 == null) {
                this.f51610g0 = d.this.f51600g0.entrySet().iterator();
            }
            return this.f51610g0;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f51609f0 = true;
            int i7 = this.f51608b + 1;
            this.f51608b = i7;
            return i7 < d.this.f51599f0.size() ? (Map.Entry) d.this.f51599f0.get(this.f51608b) : (Map.Entry) f().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51608b + 1 < d.this.f51599f0.size() || f().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f51609f0) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f51609f0 = false;
            d.this.j();
            if (this.f51608b >= d.this.f51599f0.size()) {
                f().remove();
                return;
            }
            d dVar = d.this;
            int i7 = this.f51608b;
            this.f51608b = i7 - 1;
            dVar.H(i7);
        }

        /* synthetic */ C0239d(d dVar, a aVar) {
            this();
        }
    }

    private d(int i7) {
        this.f51598b = i7;
        this.f51599f0 = Collections.emptyList();
        this.f51600g0 = Collections.emptyMap();
    }
}
