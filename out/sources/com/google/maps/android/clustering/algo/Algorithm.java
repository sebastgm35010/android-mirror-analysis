package com.google.maps.android.clustering.algo;

import com.google.maps.android.clustering.Cluster;
import com.google.maps.android.clustering.ClusterItem;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface Algorithm<T extends ClusterItem> {
    boolean addItem(T t6);

    boolean addItems(Collection<T> collection);

    void clearItems();

    Set<? extends Cluster<T>> getClusters(float f7);

    Collection<T> getItems();

    int getMaxDistanceBetweenClusteredItems();

    void lock();

    boolean removeItem(T t6);

    boolean removeItems(Collection<T> collection);

    void setMaxDistanceBetweenClusteredItems(int i7);

    void unlock();

    boolean updateItem(T t6);
}
