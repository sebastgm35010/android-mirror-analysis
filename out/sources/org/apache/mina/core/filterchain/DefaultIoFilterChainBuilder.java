package org.apache.mina.core.filterchain;

import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultIoFilterChainBuilder implements IoFilterChainBuilder {
    private static final a LOGGER = b.i(DefaultIoFilterChainBuilder.class);
    private final List<IoFilterChain.Entry> entries;

    private final class EntryImpl implements IoFilterChain.Entry {
        private volatile IoFilter filter;
        private final String name;

        /* JADX INFO: Access modifiers changed from: private */
        public void setFilter(IoFilter ioFilter) {
            this.filter = ioFilter;
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void addAfter(String str, IoFilter ioFilter) {
            DefaultIoFilterChainBuilder.this.addAfter(getName(), str, ioFilter);
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void addBefore(String str, IoFilter ioFilter) {
            DefaultIoFilterChainBuilder.this.addBefore(getName(), str, ioFilter);
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public IoFilter getFilter() {
            return this.filter;
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public String getName() {
            return this.name;
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public IoFilter.NextFilter getNextFilter() {
            throw new IllegalStateException();
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void remove() {
            DefaultIoFilterChainBuilder.this.remove(getName());
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void replace(IoFilter ioFilter) {
            DefaultIoFilterChainBuilder.this.replace(getName(), ioFilter);
        }

        public String toString() {
            return "(" + getName() + ':' + this.filter + ')';
        }

        private EntryImpl(String str, IoFilter ioFilter) {
            if (str == null) {
                throw new IllegalArgumentException("name");
            }
            if (ioFilter == null) {
                throw new IllegalArgumentException("filter");
            }
            this.name = str;
            this.filter = ioFilter;
        }
    }

    public DefaultIoFilterChainBuilder() {
        this.entries = new CopyOnWriteArrayList();
    }

    private void checkBaseName(String str) {
        if (str == null) {
            throw new IllegalArgumentException("baseName");
        }
        if (contains(str)) {
            return;
        }
        throw new IllegalArgumentException("Unknown filter name: " + str);
    }

    private boolean isOrderedMap(Map<String, ? extends IoFilter> map) {
        String strValueOf;
        Class<?> cls = map.getClass();
        if (LinkedHashMap.class.isAssignableFrom(cls)) {
            a aVar = LOGGER;
            if (aVar.q()) {
                aVar.l("{} is an ordered map.", cls.getSimpleName());
            }
            return true;
        }
        a aVar2 = LOGGER;
        if (aVar2.q()) {
            aVar2.a("{} is not a {}", cls.getName(), LinkedHashMap.class.getSimpleName());
        }
        Class<?> superclass = cls;
        while (true) {
            if (superclass == null) {
                a aVar3 = LOGGER;
                if (aVar3.q()) {
                    aVar3.l("{} doesn't implement OrderedMap interface.", cls.getName());
                }
                aVar3.debug("Last resort; trying to create a new map instance with a default constructor and test if insertion order is maintained.");
                try {
                    Map map2 = (Map) cls.newInstance();
                    Random random = new Random();
                    ArrayList arrayList = new ArrayList();
                    IoFilterAdapter ioFilterAdapter = new IoFilterAdapter();
                    for (int i7 = 0; i7 < 65536; i7++) {
                        do {
                            strValueOf = String.valueOf(random.nextInt());
                        } while (map2.containsKey(strValueOf));
                        map2.put(strValueOf, ioFilterAdapter);
                        arrayList.add(strValueOf);
                        Iterator it = arrayList.iterator();
                        Iterator it2 = map2.keySet().iterator();
                        while (it2.hasNext()) {
                            if (!((String) it.next()).equals(it2.next())) {
                                a aVar4 = LOGGER;
                                if (aVar4.q()) {
                                    aVar4.l("The specified map didn't pass the insertion order test after {} tries.", Integer.valueOf(i7 + 1));
                                }
                                return false;
                            }
                        }
                    }
                    LOGGER.debug("The specified map passed the insertion order test.");
                    return true;
                } catch (Exception e7) {
                    a aVar5 = LOGGER;
                    if (aVar5.q()) {
                        aVar5.a("Failed to create a new map instance of '{}'.", cls.getName(), e7);
                    }
                    return false;
                }
            }
            for (Class<?> cls2 : superclass.getInterfaces()) {
                if (cls2.getName().endsWith("OrderedMap")) {
                    a aVar6 = LOGGER;
                    if (aVar6.q()) {
                        aVar6.l("{} is an ordered map (guessed from that it implements OrderedMap interface.)", cls.getSimpleName());
                    }
                    return true;
                }
            }
            superclass = superclass.getSuperclass();
        }
    }

    private void register(int i7, IoFilterChain.Entry entry) {
        if (!contains(entry.getName())) {
            this.entries.add(i7, entry);
            return;
        }
        throw new IllegalArgumentException("Other filter is using the same name: " + entry.getName());
    }

    public synchronized void addAfter(String str, String str2, IoFilter ioFilter) {
        checkBaseName(str);
        ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().getName().equals(str)) {
                register(listIterator.nextIndex(), new EntryImpl(str2, ioFilter));
                break;
            }
        }
    }

    public synchronized void addBefore(String str, String str2, IoFilter ioFilter) {
        checkBaseName(str);
        ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().getName().equals(str)) {
                register(listIterator.previousIndex(), new EntryImpl(str2, ioFilter));
                break;
            }
        }
    }

    public synchronized void addFirst(String str, IoFilter ioFilter) {
        register(0, new EntryImpl(str, ioFilter));
    }

    public synchronized void addLast(String str, IoFilter ioFilter) {
        register(this.entries.size(), new EntryImpl(str, ioFilter));
    }

    @Override // org.apache.mina.core.filterchain.IoFilterChainBuilder
    public void buildFilterChain(IoFilterChain ioFilterChain) throws Exception {
        for (IoFilterChain.Entry entry : this.entries) {
            ioFilterChain.addLast(entry.getName(), entry.getFilter());
        }
    }

    public synchronized void clear() {
        this.entries.clear();
    }

    public boolean contains(String str) {
        return getEntry(str) != null;
    }

    public IoFilter get(String str) {
        IoFilterChain.Entry entry = getEntry(str);
        if (entry == null) {
            return null;
        }
        return entry.getFilter();
    }

    public List<IoFilterChain.Entry> getAll() {
        return new ArrayList(this.entries);
    }

    public List<IoFilterChain.Entry> getAllReversed() {
        List<IoFilterChain.Entry> all = getAll();
        Collections.reverse(all);
        return all;
    }

    public IoFilterChain.Entry getEntry(String str) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (entry.getName().equals(str)) {
                return entry;
            }
        }
        return null;
    }

    public synchronized IoFilter remove(String str) {
        IoFilterChain.Entry next;
        try {
            if (str == null) {
                throw new IllegalArgumentException("name");
            }
            ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
            while (listIterator.hasNext()) {
                next = listIterator.next();
                if (next.getName().equals(str)) {
                    this.entries.remove(listIterator.previousIndex());
                }
            }
            throw new IllegalArgumentException("Unknown filter name: " + str);
        } catch (Throwable th) {
            throw th;
        }
        return next.getFilter();
    }

    public synchronized IoFilter replace(String str, IoFilter ioFilter) {
        IoFilter filter;
        checkBaseName(str);
        EntryImpl entryImpl = (EntryImpl) getEntry(str);
        filter = entryImpl.getFilter();
        entryImpl.setFilter(ioFilter);
        return filter;
    }

    public void setFilters(Map<String, ? extends IoFilter> map) {
        if (map == null) {
            throw new IllegalArgumentException("filters");
        }
        if (!isOrderedMap(map)) {
            throw new IllegalArgumentException("filters is not an ordered map. Please try " + LinkedHashMap.class.getName() + FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getKey() == null) {
                throw new IllegalArgumentException("filters contains a null key.");
            }
            if (entry.getValue() == null) {
                throw new IllegalArgumentException("filters contains a null value.");
            }
        }
        synchronized (this) {
            try {
                clear();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    addLast((String) entry2.getKey(), (IoFilter) entry2.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        boolean z6 = true;
        for (IoFilterChain.Entry entry : this.entries) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append('(');
            sb.append(entry.getName());
            sb.append(':');
            sb.append(entry.getFilter());
            sb.append(')');
        }
        if (z6) {
            sb.append("empty");
        }
        sb.append(" }");
        return sb.toString();
    }

    public boolean contains(IoFilter ioFilter) {
        return getEntry(ioFilter) != null;
    }

    public DefaultIoFilterChainBuilder(DefaultIoFilterChainBuilder defaultIoFilterChainBuilder) {
        if (defaultIoFilterChainBuilder != null) {
            this.entries = new CopyOnWriteArrayList(defaultIoFilterChainBuilder.entries);
            return;
        }
        throw new IllegalArgumentException("filterChain");
    }

    public boolean contains(Class<? extends IoFilter> cls) {
        return getEntry(cls) != null;
    }

    public IoFilter get(Class<? extends IoFilter> cls) {
        IoFilterChain.Entry entry = getEntry(cls);
        if (entry == null) {
            return null;
        }
        return entry.getFilter();
    }

    public IoFilterChain.Entry getEntry(IoFilter ioFilter) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (entry.getFilter() == ioFilter) {
                return entry;
            }
        }
        return null;
    }

    public IoFilterChain.Entry getEntry(Class<? extends IoFilter> cls) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getFilter().getClass())) {
                return entry;
            }
        }
        return null;
    }

    public synchronized void replace(IoFilter ioFilter, IoFilter ioFilter2) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (entry.getFilter() == ioFilter) {
                ((EntryImpl) entry).setFilter(ioFilter2);
            }
        }
        throw new IllegalArgumentException("Filter not found: " + ioFilter.getClass().getName());
    }

    public synchronized IoFilter remove(IoFilter ioFilter) {
        IoFilterChain.Entry next;
        try {
            if (ioFilter != null) {
                ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
                while (listIterator.hasNext()) {
                    next = listIterator.next();
                    if (next.getFilter() == ioFilter) {
                        this.entries.remove(listIterator.previousIndex());
                    }
                }
                throw new IllegalArgumentException("Filter not found: " + ioFilter.getClass().getName());
            }
            throw new IllegalArgumentException("filter");
        } catch (Throwable th) {
            throw th;
        }
        return next.getFilter();
    }

    public synchronized void replace(Class<? extends IoFilter> cls, IoFilter ioFilter) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getFilter().getClass())) {
                ((EntryImpl) entry).setFilter(ioFilter);
            }
        }
        throw new IllegalArgumentException("Filter not found: " + cls.getName());
    }

    public synchronized IoFilter remove(Class<? extends IoFilter> cls) {
        IoFilterChain.Entry next;
        try {
            if (cls != null) {
                ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
                while (listIterator.hasNext()) {
                    next = listIterator.next();
                    if (cls.isAssignableFrom(next.getFilter().getClass())) {
                        this.entries.remove(listIterator.previousIndex());
                    }
                }
                throw new IllegalArgumentException("Filter not found: " + cls.getName());
            }
            throw new IllegalArgumentException("filterType");
        } catch (Throwable th) {
            throw th;
        }
        return next.getFilter();
    }
}
