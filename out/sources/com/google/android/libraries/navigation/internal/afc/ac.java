package com.google.android.libraries.navigation.internal.afc;

import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ac extends ab implements Serializable, ju {
    private static final long serialVersionUID = -4940583368468432370L;

    protected ac() {
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ju
    public final /* synthetic */ hd a() {
        return jt.a(this);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kx values() {
        throw null;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public lb keySet() {
        throw null;
    }

    @Override // java.util.Map
    public /* synthetic */ void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return jt.b(this, obj, biFunction);
    }

    @Override // java.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return jt.c(this, obj, biFunction);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ab, com.google.android.libraries.navigation.internal.aew.d
    public boolean containsKey(Object obj) {
        gi it = d().listIterator();
        while (it.hasNext()) {
            if (((ke) it.next()).getKey() == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        gi it = d().listIterator();
        while (it.hasNext()) {
            if (((ke) it.next()).getValue() == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return a();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != size()) {
            return false;
        }
        return d().containsAll(map.entrySet());
    }

    @Override // java.util.Map
    public final /* synthetic */ void forEach(final BiConsumer biConsumer) {
        hd hdVarD = d();
        Consumer consumer = new Consumer() { // from class: com.google.android.libraries.navigation.internal.afc.js
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ke keVar = (ke) obj;
                biConsumer.accept(keVar.getKey(), keVar.getValue());
            }
        };
        if (hdVarD instanceof kf) {
            ((kf) hdVarD).d(consumer);
        } else {
            hdVarD.forEach(consumer);
        }
    }

    @Override // java.util.Map
    public /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return (obj3 != null || containsKey(obj)) ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        gi giVarA = jw.a(this);
        int iHashCode = 0;
        for (int size = size(); size != 0; size--) {
            iHashCode += ((ke) giVarA.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return jt.d(this, obj, obj2, biFunction);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ju, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return jo.a();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        if (map instanceof ju) {
            gi giVarA = jw.a((ju) map);
            while (giVarA.hasNext()) {
                ke keVar = (ke) giVarA.next();
                put(keVar.getKey(), keVar.getValue());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return jt.e(this, obj, obj2);
    }

    @Override // java.util.Map
    public /* synthetic */ boolean remove(Object obj, Object obj2) {
        return jt.h(this, obj, obj2);
    }

    @Override // java.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return jt.f(this, obj, obj2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        gi giVarA = jw.a(this);
        int size = size();
        sb.append("{");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            ke keVar = (ke) giVarA.next();
            if (this == keVar.getKey()) {
                sb.append("(this map)");
            } else {
                sb.append(String.valueOf(keVar.getKey()));
            }
            size--;
            sb.append("=>");
            if (this == keVar.getValue()) {
                sb.append("(this map)");
            } else {
                sb.append(String.valueOf(keVar.getValue()));
            }
            z6 = false;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ju, java.util.Map
    public /* synthetic */ Object remove(Object obj) {
        return jo.b();
    }

    @Override // java.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return jt.i(this, obj, obj2, obj3);
    }
}
