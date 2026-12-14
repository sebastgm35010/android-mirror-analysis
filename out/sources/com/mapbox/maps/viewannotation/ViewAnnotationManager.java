package com.mapbox.maps.viewannotation;

import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ViewAnnotationOptions;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000 ,2\u00020\u0001:\u0001,J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0005H&J\u001a\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005H&J6\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0014H&JA\u0010\u0015\u001a\u0004\u0018\u00010\u00162\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0002\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020 H&J\u0012\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 H&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0004H&J\b\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020\tH&J\u0010\u0010&\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010'\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u0004H&J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020$H&J\u0018\u0010+\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0005H&R\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006-"}, d2 = {"Lcom/mapbox/maps/viewannotation/ViewAnnotationManager;", "", "annotations", "", "Landroid/view/View;", "Lcom/mapbox/maps/ViewAnnotationOptions;", "getAnnotations", "()Ljava/util/Map;", "addOnViewAnnotationUpdatedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/viewannotation/OnViewAnnotationUpdatedListener;", "addViewAnnotation", "view", "options", "resId", "", "asyncInflater", "Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "asyncInflateCallback", "Lkotlin/Function1;", "cameraForAnnotations", "Lcom/mapbox/maps/CameraOptions;", "", "edgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "", "pitch", "(Ljava/util/List;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "getViewAnnotationByFeatureId", "featureId", "", "getViewAnnotationOptionsByFeatureId", "getViewAnnotationOptionsByView", "getViewAnnotationUpdateMode", "Lcom/mapbox/maps/viewannotation/ViewAnnotationUpdateMode;", "removeAllViewAnnotations", "removeOnViewAnnotationUpdatedListener", "removeViewAnnotation", "", "setViewAnnotationUpdateMode", "mode", "updateViewAnnotation", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ViewAnnotationManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @JvmField
    @NotNull
    public static final ViewAnnotationUpdateMode DEFAULT_UPDATE_MODE = ViewAnnotationUpdateMode.MAP_SYNCHRONIZED;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, d2 = {"Lcom/mapbox/maps/viewannotation/ViewAnnotationManager$Companion;", "", "()V", "DEFAULT_UPDATE_MODE", "Lcom/mapbox/maps/viewannotation/ViewAnnotationUpdateMode;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CameraOptions cameraForAnnotations$default(ViewAnnotationManager viewAnnotationManager, List list, EdgeInsets edgeInsets, Double d7, Double d8, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cameraForAnnotations");
            }
            if ((i7 & 2) != 0) {
                edgeInsets = null;
            }
            if ((i7 & 4) != 0) {
                d7 = null;
            }
            if ((i7 & 8) != 0) {
                d8 = null;
            }
            return viewAnnotationManager.cameraForAnnotations(list, edgeInsets, d7, d8);
        }
    }

    void addOnViewAnnotationUpdatedListener(@NotNull OnViewAnnotationUpdatedListener listener);

    @NotNull
    View addViewAnnotation(@LayoutRes int resId, @NotNull ViewAnnotationOptions options);

    void addViewAnnotation(@LayoutRes int resId, @NotNull ViewAnnotationOptions options, @NotNull AsyncLayoutInflater asyncInflater, @NotNull Function1<? super View, Unit> asyncInflateCallback);

    void addViewAnnotation(@NotNull View view, @NotNull ViewAnnotationOptions options);

    @Nullable
    CameraOptions cameraForAnnotations(@NotNull List<? extends View> annotations, @Nullable EdgeInsets edgeInsets, @Nullable Double bearing, @Nullable Double pitch);

    @NotNull
    Map<View, ViewAnnotationOptions> getAnnotations();

    @Nullable
    View getViewAnnotationByFeatureId(@NotNull String featureId);

    @Nullable
    ViewAnnotationOptions getViewAnnotationOptionsByFeatureId(@NotNull String featureId);

    @Nullable
    ViewAnnotationOptions getViewAnnotationOptionsByView(@NotNull View view);

    @NotNull
    ViewAnnotationUpdateMode getViewAnnotationUpdateMode();

    void removeAllViewAnnotations();

    void removeOnViewAnnotationUpdatedListener(@NotNull OnViewAnnotationUpdatedListener listener);

    boolean removeViewAnnotation(@NotNull View view);

    void setViewAnnotationUpdateMode(@NotNull ViewAnnotationUpdateMode mode);

    boolean updateViewAnnotation(@NotNull View view, @NotNull ViewAnnotationOptions options);
}
