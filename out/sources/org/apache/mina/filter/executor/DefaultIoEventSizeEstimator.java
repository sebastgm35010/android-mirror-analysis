package org.apache.mina.filter.executor;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.write.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultIoEventSizeEstimator implements IoEventSizeEstimator {
    private final ConcurrentMap<Class<?>, Integer> class2size;

    public DefaultIoEventSizeEstimator() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.class2size = concurrentHashMap;
        concurrentHashMap.put(Boolean.TYPE, 4);
        concurrentHashMap.put(Byte.TYPE, 1);
        concurrentHashMap.put(Character.TYPE, 2);
        concurrentHashMap.put(Integer.TYPE, 4);
        concurrentHashMap.put(Short.TYPE, 2);
        concurrentHashMap.put(Long.TYPE, 8);
        concurrentHashMap.put(Float.TYPE, 4);
        concurrentHashMap.put(Double.TYPE, 8);
        concurrentHashMap.put(Void.TYPE, 0);
    }

    private static int align(int i7) {
        return i7 % 8 != 0 ? ((i7 / 8) + 1) * 8 : i7;
    }

    @Override // org.apache.mina.filter.executor.IoEventSizeEstimator
    public int estimateSize(IoEvent ioEvent) {
        return estimateSize((Object) ioEvent) + estimateSize(ioEvent.getParameter());
    }

    public int estimateSize(Object obj) {
        int length;
        if (obj == null) {
            return 8;
        }
        int iEstimateSize = estimateSize(obj.getClass(), null) + 8;
        if (obj instanceof IoBuffer) {
            length = ((IoBuffer) obj).remaining();
        } else {
            if (!(obj instanceof WriteRequest)) {
                if (obj instanceof CharSequence) {
                    length = ((CharSequence) obj).length() << 1;
                } else if (obj instanceof Iterable) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        iEstimateSize += estimateSize(it.next());
                    }
                }
                return align(iEstimateSize);
            }
            length = estimateSize(((WriteRequest) obj).getMessage());
        }
        iEstimateSize += length;
        return align(iEstimateSize);
    }

    private int estimateSize(Class<?> cls, Set<Class<?>> set) {
        Integer num = this.class2size.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (set != null) {
            if (set.contains(cls)) {
                return 0;
            }
        } else {
            set = new HashSet<>();
        }
        set.add(cls);
        int iEstimateSize = 8;
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if ((field.getModifiers() & 8) == 0) {
                    iEstimateSize += estimateSize(field.getType(), set);
                }
            }
        }
        set.remove(cls);
        int iAlign = align(iEstimateSize);
        Integer numPutIfAbsent = this.class2size.putIfAbsent(cls, Integer.valueOf(iAlign));
        return numPutIfAbsent != null ? numPutIfAbsent.intValue() : iAlign;
    }
}
