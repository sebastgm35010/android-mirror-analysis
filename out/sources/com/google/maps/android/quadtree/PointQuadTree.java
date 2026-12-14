package com.google.maps.android.quadtree;

import com.google.maps.android.geometry.Bounds;
import com.google.maps.android.geometry.Point;
import com.google.maps.android.quadtree.PointQuadTree.Item;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class PointQuadTree<T extends Item> {
    private static final int MAX_DEPTH = 40;
    private static final int MAX_ELEMENTS = 50;
    private final Bounds mBounds;
    private List<PointQuadTree<T>> mChildren;
    private final int mDepth;
    private Set<T> mItems;

    public interface Item {
        Point getPoint();
    }

    public PointQuadTree(double d7, double d8, double d9, double d10) {
        this(new Bounds(d7, d8, d9, d10));
    }

    private void insert(double d7, double d8, T t6) {
        List<PointQuadTree<T>> list = this.mChildren;
        if (list == null) {
            if (this.mItems == null) {
                this.mItems = new LinkedHashSet();
            }
            this.mItems.add(t6);
            if (this.mItems.size() <= 50 || this.mDepth >= 40) {
                return;
            }
            split();
            return;
        }
        Bounds bounds = this.mBounds;
        if (d8 < bounds.midY) {
            if (d7 < bounds.midX) {
                list.get(0).insert(d7, d8, t6);
                return;
            } else {
                list.get(1).insert(d7, d8, t6);
                return;
            }
        }
        if (d7 < bounds.midX) {
            list.get(2).insert(d7, d8, t6);
        } else {
            list.get(3).insert(d7, d8, t6);
        }
    }

    private void split() {
        ArrayList arrayList = new ArrayList(4);
        this.mChildren = arrayList;
        Bounds bounds = this.mBounds;
        arrayList.add(new PointQuadTree(bounds.minX, bounds.midX, bounds.minY, bounds.midY, this.mDepth + 1));
        List<PointQuadTree<T>> list = this.mChildren;
        Bounds bounds2 = this.mBounds;
        list.add(new PointQuadTree<>(bounds2.midX, bounds2.maxX, bounds2.minY, bounds2.midY, this.mDepth + 1));
        List<PointQuadTree<T>> list2 = this.mChildren;
        Bounds bounds3 = this.mBounds;
        list2.add(new PointQuadTree<>(bounds3.minX, bounds3.midX, bounds3.midY, bounds3.maxY, this.mDepth + 1));
        List<PointQuadTree<T>> list3 = this.mChildren;
        Bounds bounds4 = this.mBounds;
        list3.add(new PointQuadTree<>(bounds4.midX, bounds4.maxX, bounds4.midY, bounds4.maxY, this.mDepth + 1));
        Set<T> set = this.mItems;
        this.mItems = null;
        for (T t6 : set) {
            insert(t6.getPoint().f42934x, t6.getPoint().f42935y, t6);
        }
    }

    public void add(T t6) {
        Point point = t6.getPoint();
        if (this.mBounds.contains(point.f42934x, point.f42935y)) {
            insert(point.f42934x, point.f42935y, t6);
        }
    }

    public void clear() {
        this.mChildren = null;
        Set<T> set = this.mItems;
        if (set != null) {
            set.clear();
        }
    }

    public boolean remove(T t6) {
        Point point = t6.getPoint();
        if (this.mBounds.contains(point.f42934x, point.f42935y)) {
            return remove(point.f42934x, point.f42935y, t6);
        }
        return false;
    }

    public Collection<T> search(Bounds bounds) {
        ArrayList arrayList = new ArrayList();
        search(bounds, arrayList);
        return arrayList;
    }

    public PointQuadTree(Bounds bounds) {
        this(bounds, 0);
    }

    private PointQuadTree(double d7, double d8, double d9, double d10, int i7) {
        this(new Bounds(d7, d8, d9, d10), i7);
    }

    private void search(Bounds bounds, Collection<T> collection) {
        if (this.mBounds.intersects(bounds)) {
            List<PointQuadTree<T>> list = this.mChildren;
            if (list != null) {
                Iterator<PointQuadTree<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().search(bounds, collection);
                }
            } else if (this.mItems != null) {
                if (bounds.contains(this.mBounds)) {
                    collection.addAll(this.mItems);
                    return;
                }
                for (T t6 : this.mItems) {
                    if (bounds.contains(t6.getPoint())) {
                        collection.add(t6);
                    }
                }
            }
        }
    }

    private PointQuadTree(Bounds bounds, int i7) {
        this.mChildren = null;
        this.mBounds = bounds;
        this.mDepth = i7;
    }

    private boolean remove(double d7, double d8, T t6) {
        List<PointQuadTree<T>> list = this.mChildren;
        if (list != null) {
            Bounds bounds = this.mBounds;
            if (d8 < bounds.midY) {
                if (d7 < bounds.midX) {
                    return list.get(0).remove(d7, d8, t6);
                }
                return list.get(1).remove(d7, d8, t6);
            }
            if (d7 < bounds.midX) {
                return list.get(2).remove(d7, d8, t6);
            }
            return list.get(3).remove(d7, d8, t6);
        }
        Set<T> set = this.mItems;
        if (set == null) {
            return false;
        }
        return set.remove(t6);
    }
}
