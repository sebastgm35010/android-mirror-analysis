package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MessageLite f51547e;

    static class b implements Map.Entry {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map.Entry f51548b;

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f51548b.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField lazyField = (LazyField) this.f51548b.getValue();
            if (lazyField == null) {
                return null;
            }
            return lazyField.e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return ((LazyField) this.f51548b.getValue()).d((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry entry) {
            this.f51548b = entry;
        }
    }

    static class c implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f51549b;

        public c(Iterator it) {
            this.f51549b = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Map.Entry entry = (Map.Entry) this.f51549b.next();
            return entry.getValue() instanceof LazyField ? new b(entry) : entry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51549b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f51549b.remove();
        }
    }

    public MessageLite e() {
        return c(this.f51547e);
    }

    public boolean equals(Object obj) {
        return e().equals(obj);
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return e().toString();
    }
}
