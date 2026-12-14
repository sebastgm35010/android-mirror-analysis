package com.google.maps.android.clustering.algo;

import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.clustering.Cluster;
import com.google.maps.android.clustering.ClusterItem;
import com.google.maps.android.geometry.Bounds;
import com.google.maps.android.geometry.Point;
import com.google.maps.android.projection.SphericalMercatorProjection;
import com.google.maps.android.quadtree.PointQuadTree;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class NonHierarchicalDistanceBasedAlgorithm<T extends ClusterItem> extends AbstractAlgorithm<T> {
    private static final int DEFAULT_MAX_DISTANCE_AT_ZOOM = 100;
    private static final SphericalMercatorProjection PROJECTION = new SphericalMercatorProjection(1.0d);
    private int mMaxDistance = 100;
    private final Collection<QuadItem<T>> mItems = new LinkedHashSet();
    private final PointQuadTree<QuadItem<T>> mQuadTree = new PointQuadTree<>(0.0d, 1.0d, 0.0d, 1.0d);

    protected static class QuadItem<T extends ClusterItem> implements PointQuadTree.Item, Cluster<T> {
        private final T mClusterItem;
        private final Point mPoint;
        private final LatLng mPosition;
        private Set<T> singletonSet;

        public boolean equals(Object obj) {
            if (obj instanceof QuadItem) {
                return ((QuadItem) obj).mClusterItem.equals(this.mClusterItem);
            }
            return false;
        }

        @Override // com.google.maps.android.quadtree.PointQuadTree.Item
        public Point getPoint() {
            return this.mPoint;
        }

        @Override // com.google.maps.android.clustering.Cluster
        public LatLng getPosition() {
            return this.mPosition;
        }

        @Override // com.google.maps.android.clustering.Cluster
        public int getSize() {
            return 1;
        }

        public int hashCode() {
            return this.mClusterItem.hashCode();
        }

        private QuadItem(T t6) {
            this.mClusterItem = t6;
            LatLng position = t6.getPosition();
            this.mPosition = position;
            this.mPoint = NonHierarchicalDistanceBasedAlgorithm.PROJECTION.toPoint(position);
            this.singletonSet = Collections.singleton(t6);
        }

        @Override // com.google.maps.android.clustering.Cluster
        public Set<T> getItems() {
            return this.singletonSet;
        }
    }

    private Bounds createBoundsFromSpan(Point point, double d7) {
        double d8 = d7 / 2.0d;
        double d9 = point.f42934x;
        double d10 = d9 - d8;
        double d11 = d9 + d8;
        double d12 = point.f42935y;
        return new Bounds(d10, d11, d12 - d8, d12 + d8);
    }

    private double distanceSquared(Point point, Point point2) {
        double d7 = point.f42934x;
        double d8 = point2.f42934x;
        double d9 = (d7 - d8) * (d7 - d8);
        double d10 = point.f42935y;
        double d11 = point2.f42935y;
        return d9 + ((d10 - d11) * (d10 - d11));
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public boolean addItem(T t6) {
        boolean zAdd;
        QuadItem<T> quadItem = new QuadItem<>(t6);
        synchronized (this.mQuadTree) {
            try {
                zAdd = this.mItems.add(quadItem);
                if (zAdd) {
                    this.mQuadTree.add(quadItem);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public boolean addItems(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (addItem(it.next())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public void clearItems() {
        synchronized (this.mQuadTree) {
            this.mItems.clear();
            this.mQuadTree.clear();
        }
    }

    protected Collection<QuadItem<T>> getClusteringItems(PointQuadTree<QuadItem<T>> pointQuadTree, float f7) {
        return this.mItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.maps.android.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(float f7) {
        double dPow = (((double) this.mMaxDistance) / Math.pow(2.0d, (int) f7)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.mQuadTree) {
            try {
                Iterator<QuadItem<T>> it = getClusteringItems(this.mQuadTree, f7).iterator();
                while (it.hasNext()) {
                    QuadItem<T> next = it.next();
                    if (!hashSet.contains(next)) {
                        Collection<T> collectionSearch = this.mQuadTree.search(createBoundsFromSpan(next.getPoint(), dPow));
                        if (collectionSearch.size() == 1) {
                            hashSet2.add(next);
                            hashSet.add(next);
                            map.put(next, Double.valueOf(0.0d));
                        } else {
                            StaticCluster staticCluster = new StaticCluster(((QuadItem) next).mClusterItem.getPosition());
                            hashSet2.add(staticCluster);
                            for (T t6 : collectionSearch) {
                                Double d7 = (Double) map.get(t6);
                                Iterator<QuadItem<T>> it2 = it;
                                double dDistanceSquared = distanceSquared(t6.getPoint(), next.getPoint());
                                if (d7 == null) {
                                    map.put(t6, Double.valueOf(dDistanceSquared));
                                    staticCluster.add(t6.mClusterItem);
                                    map2.put(t6, staticCluster);
                                } else if (d7.doubleValue() >= dDistanceSquared) {
                                    ((StaticCluster) map2.get(t6)).remove(t6.mClusterItem);
                                    map.put(t6, Double.valueOf(dDistanceSquared));
                                    staticCluster.add(t6.mClusterItem);
                                    map2.put(t6, staticCluster);
                                }
                                it = it2;
                            }
                            hashSet.addAll(collectionSearch);
                            it = it;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet2;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public Collection<T> getItems() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.mQuadTree) {
            try {
                Iterator<QuadItem<T>> it = this.mItems.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((QuadItem) it.next()).mClusterItem);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashSet;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public int getMaxDistanceBetweenClusteredItems() {
        return this.mMaxDistance;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public boolean removeItem(T t6) {
        boolean zRemove;
        QuadItem quadItem = new QuadItem(t6);
        synchronized (this.mQuadTree) {
            try {
                zRemove = this.mItems.remove(quadItem);
                if (zRemove) {
                    this.mQuadTree.remove(quadItem);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public boolean removeItems(Collection<T> collection) {
        boolean z6;
        synchronized (this.mQuadTree) {
            try {
                Iterator<T> it = collection.iterator();
                z6 = false;
                while (it.hasNext()) {
                    QuadItem quadItem = new QuadItem(it.next());
                    if (this.mItems.remove(quadItem)) {
                        this.mQuadTree.remove(quadItem);
                        z6 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public void setMaxDistanceBetweenClusteredItems(int i7) {
        this.mMaxDistance = i7;
    }

    @Override // com.google.maps.android.clustering.algo.Algorithm
    public boolean updateItem(T t6) {
        boolean zRemoveItem;
        synchronized (this.mQuadTree) {
            try {
                zRemoveItem = removeItem(t6);
                if (zRemoveItem) {
                    zRemoveItem = addItem(t6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemoveItem;
    }
}
