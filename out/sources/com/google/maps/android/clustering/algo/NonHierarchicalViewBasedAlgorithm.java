package com.google.maps.android.clustering.algo;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.clustering.ClusterItem;
import com.google.maps.android.geometry.Bounds;
import com.google.maps.android.projection.Point;
import com.google.maps.android.projection.SphericalMercatorProjection;
import com.google.maps.android.quadtree.PointQuadTree;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class NonHierarchicalViewBasedAlgorithm<T extends ClusterItem> extends NonHierarchicalDistanceBasedAlgorithm<T> implements ScreenBasedAlgorithm<T> {
    private static final SphericalMercatorProjection PROJECTION = new SphericalMercatorProjection(1.0d);
    private LatLng mMapCenter;
    private int mViewHeight;
    private int mViewWidth;

    public NonHierarchicalViewBasedAlgorithm(int i7, int i8) {
        this.mViewWidth = i7;
        this.mViewHeight = i8;
    }

    private Bounds getVisibleBounds(float f7) {
        LatLng latLng = this.mMapCenter;
        if (latLng == null) {
            return new Bounds(0.0d, 0.0d, 0.0d, 0.0d);
        }
        Point point = PROJECTION.toPoint(latLng);
        double d7 = f7;
        double dPow = ((((double) this.mViewWidth) / Math.pow(2.0d, d7)) / 256.0d) / 2.0d;
        double dPow2 = ((((double) this.mViewHeight) / Math.pow(2.0d, d7)) / 256.0d) / 2.0d;
        double d8 = point.f42934x;
        double d9 = point.f42935y;
        return new Bounds(d8 - dPow, d8 + dPow, d9 - dPow2, d9 + dPow2);
    }

    @Override // com.google.maps.android.clustering.algo.NonHierarchicalDistanceBasedAlgorithm
    protected Collection<NonHierarchicalDistanceBasedAlgorithm.QuadItem<T>> getClusteringItems(PointQuadTree<NonHierarchicalDistanceBasedAlgorithm.QuadItem<T>> pointQuadTree, float f7) {
        Bounds visibleBounds = getVisibleBounds(f7);
        ArrayList arrayList = new ArrayList();
        double d7 = visibleBounds.minX;
        if (d7 < 0.0d) {
            arrayList.addAll(pointQuadTree.search(new Bounds(d7 + 1.0d, 1.0d, visibleBounds.minY, visibleBounds.maxY)));
            visibleBounds = new Bounds(0.0d, visibleBounds.maxX, visibleBounds.minY, visibleBounds.maxY);
        }
        double d8 = visibleBounds.maxX;
        if (d8 > 1.0d) {
            arrayList.addAll(pointQuadTree.search(new Bounds(0.0d, d8 - 1.0d, visibleBounds.minY, visibleBounds.maxY)));
            visibleBounds = new Bounds(visibleBounds.minX, 1.0d, visibleBounds.minY, visibleBounds.maxY);
        }
        arrayList.addAll(pointQuadTree.search(visibleBounds));
        return arrayList;
    }

    @Override // com.google.maps.android.clustering.algo.ScreenBasedAlgorithm
    public void onCameraChange(CameraPosition cameraPosition) {
        this.mMapCenter = cameraPosition.target;
    }

    @Override // com.google.maps.android.clustering.algo.ScreenBasedAlgorithm
    public boolean shouldReclusterOnMapMovement() {
        return true;
    }

    public void updateViewSize(int i7, int i8) {
        this.mViewWidth = i7;
        this.mViewHeight = i8;
    }
}
