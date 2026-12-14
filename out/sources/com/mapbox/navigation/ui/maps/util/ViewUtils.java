package com.mapbox.navigation.ui.maps.util;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import com.mapbox.maps.MapView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J?\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042&\b\u0004\u0010\u000b\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r0\u0004\u0012\u0004\u0012\u00020\t0\fH\u0082\bJ\u0014\u0010\u000f\u001a\u00020\t*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/ViewUtils;", "", "()V", "collectMaps", "", "Lcom/mapbox/maps/MapView;", "root", "Landroid/view/View;", "collectSnapshots", "", "maps", "onDone", "Lkotlin/Function1;", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "capture", "callback", "Lcom/mapbox/navigation/ui/maps/util/OnViewScreenshotReady;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ViewUtils {

    @NotNull
    public static final ViewUtils INSTANCE = new ViewUtils();

    private ViewUtils() {
    }

    @JvmStatic
    @UiThread
    public static final void capture(@NotNull View view, @NotNull final OnViewScreenshotReady callback) {
        Intrinsics.j(view, "<this>");
        Intrinsics.j(callback, "callback");
        final View root = view.getRootView();
        ViewUtils viewUtils = INSTANCE;
        Intrinsics.i(root, "root");
        List<MapView> listCollectMaps = viewUtils.collectMaps(root);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f49117b = listCollectMaps.size();
        final ArrayList arrayList = new ArrayList();
        final Handler handler = new Handler(Looper.getMainLooper());
        for (final MapView mapView : listCollectMaps) {
            mapView.snapshot(new MapView.OnSnapshotReady() { // from class: com.mapbox.navigation.ui.maps.util.ViewUtils$capture$$inlined$collectSnapshots$1
                @Override // com.mapbox.maps.MapView.OnSnapshotReady
                public final void onSnapshotReady(@Nullable final Bitmap bitmap) {
                    Handler handler2 = handler;
                    final ArrayList arrayList2 = arrayList;
                    final MapView mapView2 = mapView;
                    final Ref.IntRef intRef2 = intRef;
                    final View view2 = root;
                    final OnViewScreenshotReady onViewScreenshotReady = callback;
                    handler2.post(new Runnable() { // from class: com.mapbox.navigation.ui.maps.util.ViewUtils$capture$$inlined$collectSnapshots$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bitmap bitmap2 = bitmap;
                            if (bitmap2 != null) {
                                arrayList2.add(TuplesKt.a(mapView2, bitmap2));
                            }
                            Ref.IntRef intRef3 = intRef2;
                            int i7 = intRef3.f49117b - 1;
                            intRef3.f49117b = i7;
                            if (i7 == 0) {
                                ArrayList<Pair> arrayList3 = arrayList2;
                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                for (Pair pair : arrayList3) {
                                    MapView mapView3 = (MapView) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                                    Bitmap bitmap3 = (Bitmap) pair.getSecond();
                                    arrayList4.add(mapView3.getForeground());
                                    mapView3.setForeground(new BitmapDrawable(mapView3.getResources(), bitmap3));
                                }
                                view2.setDrawingCacheEnabled(true);
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getDrawingCache());
                                Intrinsics.i(bitmapCreateBitmap, "createBitmap(root.drawingCache)");
                                int i8 = 0;
                                view2.setDrawingCacheEnabled(false);
                                for (Object obj : arrayList3) {
                                    int i9 = i8 + 1;
                                    if (i8 < 0) {
                                        f.u();
                                    }
                                    ((MapView) ((Pair) obj).getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).setForeground((Drawable) arrayList4.get(i8));
                                    i8 = i9;
                                }
                                onViewScreenshotReady.onViewCaptureReady(bitmapCreateBitmap);
                            }
                        }
                    });
                }
            });
        }
    }

    private final List<MapView> collectMaps(View root) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        arrayDeque.add(root);
        while (!arrayDeque.isEmpty()) {
            View view = (View) arrayDeque.removeFirst();
            if (view instanceof MapView) {
                arrayList.add(view);
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    Intrinsics.i(childAt, "head.getChildAt(index)");
                    arrayDeque.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private final void collectSnapshots(List<? extends MapView> maps, final Function1<? super List<? extends Pair<? extends MapView, Bitmap>>, Unit> onDone) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f49117b = maps.size();
        final ArrayList arrayList = new ArrayList();
        final Handler handler = new Handler(Looper.getMainLooper());
        for (final MapView mapView : maps) {
            mapView.snapshot(new MapView.OnSnapshotReady() { // from class: com.mapbox.navigation.ui.maps.util.ViewUtils.collectSnapshots.1
                @Override // com.mapbox.maps.MapView.OnSnapshotReady
                public final void onSnapshotReady(@Nullable final Bitmap bitmap) {
                    Handler handler2 = handler;
                    final ArrayList<Pair<MapView, Bitmap>> arrayList2 = arrayList;
                    final MapView mapView2 = mapView;
                    final Ref.IntRef intRef2 = intRef;
                    final Function1<List<? extends Pair<? extends MapView, Bitmap>>, Unit> function1 = onDone;
                    handler2.post(new Runnable() { // from class: com.mapbox.navigation.ui.maps.util.ViewUtils.collectSnapshots.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bitmap bitmap2 = bitmap;
                            if (bitmap2 != null) {
                                arrayList2.add(TuplesKt.a(mapView2, bitmap2));
                            }
                            Ref.IntRef intRef3 = intRef2;
                            int i7 = intRef3.f49117b - 1;
                            intRef3.f49117b = i7;
                            if (i7 == 0) {
                                function1.invoke(arrayList2);
                            }
                        }
                    });
                }
            });
        }
    }
}
