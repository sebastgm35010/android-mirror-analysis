package com.google.maps.android.collections;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.collections.MapObjectManager.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MapObjectManager<O, C extends Collection> {
    protected final GoogleMap mMap;
    private final Map<String, C> mNamedCollections = new HashMap();
    protected final Map<O, C> mAllObjects = new HashMap();

    public class Collection {
        private final Set<O> mObjects = new LinkedHashSet();

        public Collection() {
        }

        protected void add(O o6) {
            this.mObjects.add(o6);
            MapObjectManager.this.mAllObjects.put(o6, this);
        }

        public void clear() {
            for (O o6 : this.mObjects) {
                MapObjectManager.this.removeObjectFromMap(o6);
                MapObjectManager.this.mAllObjects.remove(o6);
            }
            this.mObjects.clear();
        }

        protected java.util.Collection<O> getObjects() {
            return Collections.unmodifiableCollection(this.mObjects);
        }

        protected boolean remove(O o6) {
            if (!this.mObjects.remove(o6)) {
                return false;
            }
            MapObjectManager.this.mAllObjects.remove(o6);
            MapObjectManager.this.removeObjectFromMap(o6);
            return true;
        }
    }

    public MapObjectManager(@NonNull GoogleMap googleMap) {
        this.mMap = googleMap;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.maps.android.collections.MapObjectManager.1
            @Override // java.lang.Runnable
            public void run() {
                MapObjectManager.this.setListenersOnUiThread();
            }
        });
    }

    public C getCollection(String str) {
        return this.mNamedCollections.get(str);
    }

    public abstract C newCollection();

    public C newCollection(String str) {
        if (this.mNamedCollections.get(str) == null) {
            C c7 = (C) newCollection();
            this.mNamedCollections.put(str, c7);
            return c7;
        }
        throw new IllegalArgumentException("collection id is not unique: " + str);
    }

    public boolean remove(O o6) {
        C c7 = this.mAllObjects.get(o6);
        return c7 != null && c7.remove(o6);
    }

    protected abstract void removeObjectFromMap(O o6);

    abstract void setListenersOnUiThread();
}
