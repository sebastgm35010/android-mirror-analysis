package com.mapbox.navigation.base.internal.route;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.MaxSpeed;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nJQ\u0010\u000b\u001a\n\u0012\u0004\u0012\u0002H\r\u0018\u00010\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u001f\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\r\u0018\u00010\f0\u000f¢\u0006\u0002\b\u0010H\u0002J@\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u00130\u0012\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0013*\b\u0012\u0004\u0012\u0002H\r0\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u0002H\r\u0012\u0006\u0012\u0004\u0018\u0001H\u00130\u000fH\u0002J\u0012\u0010\u0016\u001a\u00020\u0017*\b\u0012\u0004\u0012\u00020\u00180\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/AnnotationsRefresher;", "", "()V", "LOG_CATEGORY", "", "getRefreshedAnnotations", "Lcom/mapbox/api/directions/v5/models/LegAnnotation;", "oldAnnotation", "newAnnotation", "startingLegGeometryIndex", "", "mergeAnnotationProperty", "", ExifInterface.GPS_DIRECTION_TRUE, "propertyExtractor", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "associateNonNullValuesWith", "", "R", "", V6FeatureType.BLOCK, "toJsonArray", "Lcom/google/gson/JsonArray;", "Lcom/google/gson/JsonElement;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AnnotationsRefresher {

    @NotNull
    public static final AnnotationsRefresher INSTANCE = new AnnotationsRefresher();

    @NotNull
    private static final String LOG_CATEGORY = "AnnotationsRefresher";

    private AnnotationsRefresher() {
    }

    private final <T, R> Map<T, R> associateNonNullValuesWith(Iterable<? extends T> iterable, Function1<? super T, ? extends R> function1) {
        HashMap map = new HashMap();
        for (T t6 : iterable) {
            Object objInvoke = function1.invoke(t6);
            if (objInvoke != null) {
                map.put(t6, objInvoke);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> List<T> mergeAnnotationProperty(LegAnnotation oldAnnotation, LegAnnotation newAnnotation, int startingLegGeometryIndex, Function1<? super LegAnnotation, ? extends List<? extends T>> propertyExtractor) {
        List list = (List) propertyExtractor.invoke(oldAnnotation);
        if (list == null) {
            return null;
        }
        List listK = newAnnotation == null ? null : (List) propertyExtractor.invoke(newAnnotation);
        if (listK == null) {
            listK = f.k();
        }
        int size = list.size();
        if (size < startingLegGeometryIndex) {
            LoggerProviderKt.logE("Annotations sizes mismatch: index=" + startingLegGeometryIndex + ", expected_size=" + size, LOG_CATEGORY);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < startingLegGeometryIndex; i7++) {
            arrayList.add(list.get(i7));
        }
        int iMin = Math.min(size - startingLegGeometryIndex, listK.size());
        for (int i8 = 0; i8 < iMin; i8++) {
            arrayList.add(listK.get(i8));
        }
        int size2 = arrayList.size();
        int i9 = size - size2;
        for (int i10 = 0; i10 < i9; i10++) {
            arrayList.add(list.get(i10 + size2));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonArray toJsonArray(List<? extends JsonElement> list) {
        JsonArray jsonArray = new JsonArray(list.size());
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jsonArray.add((JsonElement) it.next());
        }
        return jsonArray;
    }

    @Nullable
    public final LegAnnotation getRefreshedAnnotations(@Nullable final LegAnnotation oldAnnotation, @Nullable final LegAnnotation newAnnotation, final int startingLegGeometryIndex) {
        if (oldAnnotation == null) {
            return null;
        }
        List<Integer> listMergeAnnotationProperty = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends Integer>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$congestionNumeric$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<Integer> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.congestionNumeric();
            }
        });
        List<String> listMergeAnnotationProperty2 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends String>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$congestion$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<String> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.congestion();
            }
        });
        List<Double> listMergeAnnotationProperty3 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends Double>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$distance$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<Double> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.distance();
            }
        });
        List<Double> listMergeAnnotationProperty4 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends Double>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$duration$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<Double> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.duration();
            }
        });
        List<Double> listMergeAnnotationProperty5 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends Double>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$speed$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<Double> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.speed();
            }
        });
        List<MaxSpeed> listMergeAnnotationProperty6 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends MaxSpeed>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$maxSpeed$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<MaxSpeed> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.maxspeed();
            }
        });
        List<Integer> listMergeAnnotationProperty7 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends Integer>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$freeFlowSpeed$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<Integer> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.freeflowSpeed();
            }
        });
        List<Integer> listMergeAnnotationProperty8 = mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, new Function1<LegAnnotation, List<? extends Integer>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$currentSpeed$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<Integer> invoke(@NotNull LegAnnotation mergeAnnotationProperty) {
                Intrinsics.j(mergeAnnotationProperty, "$this$mergeAnnotationProperty");
                return mergeAnnotationProperty.currentSpeed();
            }
        });
        Set<String> unrecognizedPropertiesNames = oldAnnotation.getUnrecognizedPropertiesNames();
        Intrinsics.i(unrecognizedPropertiesNames, "oldAnnotation.unrecognizedPropertiesNames");
        Set<String> unrecognizedPropertiesNames2 = newAnnotation == null ? null : newAnnotation.getUnrecognizedPropertiesNames();
        if (unrecognizedPropertiesNames2 == null) {
            unrecognizedPropertiesNames2 = x.e();
        }
        Map mapAssociateNonNullValuesWith = associateNonNullValuesWith(CollectionsKt___CollectionsKt.X0(unrecognizedPropertiesNames, unrecognizedPropertiesNames2), new Function1<String, JsonArray>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$unrecognizedProperties$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final JsonArray invoke(final String str) {
                JsonElement unrecognizedProperty;
                JsonElement unrecognizedProperty2 = oldAnnotation.getUnrecognizedProperty(str);
                if (unrecognizedProperty2 != null && !unrecognizedProperty2.isJsonArray()) {
                    return null;
                }
                LegAnnotation legAnnotation = newAnnotation;
                if (legAnnotation != null && (unrecognizedProperty = legAnnotation.getUnrecognizedProperty(str)) != null && !unrecognizedProperty.isJsonArray()) {
                    return null;
                }
                Function1<LegAnnotation, List<? extends JsonElement>> function1 = new Function1<LegAnnotation, List<? extends JsonElement>>() { // from class: com.mapbox.navigation.base.internal.route.AnnotationsRefresher$getRefreshedAnnotations$unrecognizedProperties$1$extractor$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @Nullable
                    public final List<JsonElement> invoke(@NotNull LegAnnotation annotation) {
                        JsonArray asJsonArray;
                        Intrinsics.j(annotation, "annotation");
                        JsonElement unrecognizedProperty3 = annotation.getUnrecognizedProperty(str);
                        if (unrecognizedProperty3 == null || (asJsonArray = unrecognizedProperty3.getAsJsonArray()) == null) {
                            return null;
                        }
                        return CollectionsKt___CollectionsKt.S0(asJsonArray);
                    }
                };
                AnnotationsRefresher annotationsRefresher = AnnotationsRefresher.INSTANCE;
                List listMergeAnnotationProperty9 = annotationsRefresher.mergeAnnotationProperty(oldAnnotation, newAnnotation, startingLegGeometryIndex, function1);
                if (listMergeAnnotationProperty9 == null) {
                    return null;
                }
                return annotationsRefresher.toJsonArray(listMergeAnnotationProperty9);
            }
        });
        return ((LegAnnotation.Builder) LegAnnotation.builder().unrecognizedJsonProperties(mapAssociateNonNullValuesWith.isEmpty() ? null : mapAssociateNonNullValuesWith)).congestion(listMergeAnnotationProperty2).congestionNumeric(listMergeAnnotationProperty).maxspeed(listMergeAnnotationProperty6).distance(listMergeAnnotationProperty3).duration(listMergeAnnotationProperty4).speed(listMergeAnnotationProperty5).freeflowSpeed(listMergeAnnotationProperty7).currentSpeed(listMergeAnnotationProperty8).build();
    }
}
