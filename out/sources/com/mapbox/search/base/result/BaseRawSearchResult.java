package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.internal.bindgen.ResultAccuracy;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b6\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u0090\u00012\u00020\u0001:\u0002\u0090\u0001BË\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u0012\u0012\u0010\u0016\u001a\u000e\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0018\u00010\u0006\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001e\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` \u0012\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010%\u001a\u00020&\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\b\u0010)\u001a\u0004\u0018\u00010&\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010+J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\u0010\u0010j\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010AJ\u000b\u0010k\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0011\u0010l\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015HÆ\u0003J\u0015\u0010m\u001a\u000e\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0018\u00010\u0006HÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010s\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010u\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\"HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010x\u001a\u00020&HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010(HÆ\u0003J\u0010\u0010z\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0002\u0010_J\u0010\u0010{\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010AJ\u000f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0011\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008a\u0003\u0010\u0083\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0018\u00010\u00062\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001e\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010%\u001a\u00020&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0003\u0010\u0084\u0001J\n\u0010\u0085\u0001\u001a\u00020&HÖ\u0001J\u0016\u0010\u0086\u0001\u001a\u00020Q2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001HÖ\u0003J\n\u0010\u0089\u0001\u001a\u00020&HÖ\u0001J\n\u0010\u008a\u0001\u001a\u00020\u0003HÖ\u0001J\u001e\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u008f\u0001\u001a\u00020&HÖ\u0001R\u0019\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R#\u00106\u001a\u0004\u0018\u00010\u00038FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b7\u00108\u001a\u0004\b9\u00104R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u00101R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u0015\u0010*\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010B\u001a\u0004\bC\u0010AR\u001f\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER#\u0010F\u001a\u0004\u0018\u00010\u00038FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\bI\u0010;\u0012\u0004\bG\u00108\u001a\u0004\bH\u00104R\u0019\u0010J\u001a\u0004\u0018\u00010\u00038F¢\u0006\f\u0012\u0004\bK\u00108\u001a\u0004\bL\u00104R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00104R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00104R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00104R\u0017\u0010P\u001a\u00020Q8F¢\u0006\f\u0012\u0004\bR\u00108\u001a\u0004\bP\u0010SR\u0017\u0010T\u001a\u00020Q8F¢\u0006\f\u0012\u0004\bU\u00108\u001a\u0004\bT\u0010SR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\bV\u00101R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00104R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00104R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u00104R\u0019\u0010\u001e\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` ¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\\\u00101R\u001d\u0010\u0016\u001a\u000e\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b]\u00101R\u0015\u0010)\u001a\u0004\u0018\u00010&¢\u0006\n\n\u0002\u0010`\u001a\u0004\b^\u0010_R\u0017\u0010a\u001a\u00020\u0007¢\u0006\u000e\n\u0000\u0012\u0004\bb\u00108\u001a\u0004\bc\u0010dR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\be\u00101R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u00104R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\bg\u0010h¨\u0006\u0091\u0001"}, d2 = {"Lcom/mapbox/search/base/result/BaseRawSearchResult;", "Landroid/os/Parcelable;", "id", "", "mapboxId", "types", "", "Lcom/mapbox/search/base/result/BaseRawResultType;", "names", "languages", "addresses", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "descriptionAddress", "matchingName", "fullAddress", "distanceMeters", "", TtmlNode.CENTER, "Lcom/mapbox/geojson/Point;", LiveTrackingClientSettings.ACCURACY, "Lcom/mapbox/search/internal/bindgen/ResultAccuracy;", "Lcom/mapbox/search/base/core/CoreResultAccuracy;", "routablePoints", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "categories", "categoryIds", "brand", "brandId", BannerComponents.ICON, TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "externalIDs", "", "layerId", "userRecordId", "userRecordPriority", "", "action", "Lcom/mapbox/search/base/result/BaseSuggestAction;", "serverIndex", "etaMinutes", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/internal/bindgen/ResultAccuracy;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/internal/bindgen/ResultMetadata;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ILcom/mapbox/search/base/result/BaseSuggestAction;Ljava/lang/Integer;Ljava/lang/Double;)V", "getAccuracy", "()Lcom/mapbox/search/internal/bindgen/ResultAccuracy;", "getAction", "()Lcom/mapbox/search/base/result/BaseSuggestAction;", "getAddresses", "()Ljava/util/List;", "getBrand", "getBrandId", "()Ljava/lang/String;", "getCategories", "categoryCanonicalName", "getCategoryCanonicalName$annotations", "()V", "getCategoryCanonicalName", "categoryCanonicalName$delegate", "Lkotlin/Lazy;", "getCategoryIds", "getCenter", "()Lcom/mapbox/geojson/Point;", "getDescriptionAddress", "getDistanceMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getEtaMinutes", "getExternalIDs", "()Ljava/util/Map;", "extractedBrandId", "getExtractedBrandId$annotations", "getExtractedBrandId", "extractedBrandId$delegate", "extractedBrandName", "getExtractedBrandName$annotations", "getExtractedBrandName", "getFullAddress", "getIcon", "getId", "isValidBrandType", "", "isValidBrandType$annotations", "()Z", "isValidCategoryType", "isValidCategoryType$annotations", "getLanguages", "getLayerId", "getMapboxId", "getMatchingName", "getMetadata", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "getNames", "getRoutablePoints", "getServerIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "type", "getType$annotations", "getType", "()Lcom/mapbox/search/base/result/BaseRawResultType;", "getTypes", "getUserRecordId", "getUserRecordPriority", "()I", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/internal/bindgen/ResultAccuracy;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/internal/bindgen/ResultMetadata;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ILcom/mapbox/search/base/result/BaseSuggestAction;Ljava/lang/Integer;Ljava/lang/Double;)Lcom/mapbox/search/base/result/BaseRawSearchResult;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseRawSearchResult implements Parcelable {

    @Deprecated
    @NotNull
    public static final String BRAND_CANONICAL_NAME_PREFIX = "brand.";

    @Deprecated
    @NotNull
    public static final String CATEGORY_CANONICAL_NAME_PREFIX = "category.";

    @Nullable
    private final ResultAccuracy accuracy;

    @Nullable
    private final BaseSuggestAction action;

    @Nullable
    private final List<BaseSearchAddress> addresses;

    @Nullable
    private final List<String> brand;

    @Nullable
    private final String brandId;

    @Nullable
    private final List<String> categories;

    /* JADX INFO: renamed from: categoryCanonicalName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy categoryCanonicalName;

    @Nullable
    private final List<String> categoryIds;

    @Nullable
    private final Point center;

    @Nullable
    private final String descriptionAddress;

    @Nullable
    private final Double distanceMeters;

    @Nullable
    private final Double etaMinutes;

    @Nullable
    private final Map<String, String> externalIDs;

    /* JADX INFO: renamed from: extractedBrandId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extractedBrandId;

    @Nullable
    private final String fullAddress;

    @Nullable
    private final String icon;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> languages;

    @Nullable
    private final String layerId;

    @Nullable
    private final String mapboxId;

    @Nullable
    private final String matchingName;

    @Nullable
    private final ResultMetadata metadata;

    @NotNull
    private final List<String> names;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @Nullable
    private final Integer serverIndex;

    @NotNull
    private final BaseRawResultType type;

    @NotNull
    private final List<BaseRawResultType> types;

    @Nullable
    private final String userRecordId;
    private final int userRecordPriority;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<BaseRawSearchResult> CREATOR = new Creator();

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/search/base/result/BaseRawSearchResult$Companion;", "", "()V", "BRAND_CANONICAL_NAME_PREFIX", "", "CATEGORY_CANONICAL_NAME_PREFIX", "extractFederatedValue", "externalIDs", "", "prefix", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String extractFederatedValue(@Nullable Map<String, String> externalIDs, @NotNull String prefix) {
            String str;
            Intrinsics.j(prefix, "prefix");
            if (externalIDs != null && (str = externalIDs.get("federated")) != null && m.I(str, prefix, false, 2, null) && str.length() > prefix.length()) {
                return StringsKt__StringsKt.u0(str, prefix);
            }
            return null;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseRawSearchResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseRawSearchResult createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ResultAccuracy resultAccuracy;
            LinkedHashMap linkedHashMap;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i7 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList3.add(BaseRawResultType.valueOf(parcel.readString()));
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i9 = parcel.readInt();
                arrayList = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList.add(BaseSearchAddress.CREATOR.createFromParcel(parcel));
                }
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Point point = (Point) parcel.readSerializable();
            ResultAccuracy resultAccuracyValueOf = parcel.readInt() == 0 ? null : ResultAccuracy.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i11);
                int i12 = 0;
                while (i12 != i11) {
                    arrayList4.add(parcel.readSerializable());
                    i12++;
                    i11 = i11;
                }
                arrayList2 = arrayList4;
            }
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            ResultMetadata resultMetadata = (ResultMetadata) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                resultAccuracy = resultAccuracyValueOf;
                linkedHashMap = null;
            } else {
                int i13 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i13);
                int i14 = 0;
                while (i14 != i13) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                    i14++;
                    i13 = i13;
                    resultAccuracyValueOf = resultAccuracyValueOf;
                }
                resultAccuracy = resultAccuracyValueOf;
                linkedHashMap = linkedHashMap2;
            }
            return new BaseRawSearchResult(string, string2, arrayList3, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayList, string3, string4, string5, dValueOf, point, resultAccuracy, arrayList2, arrayListCreateStringArrayList3, arrayListCreateStringArrayList4, arrayListCreateStringArrayList5, string6, string7, resultMetadata, linkedHashMap, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : BaseSuggestAction.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseRawSearchResult[] newArray(int i7) {
            return new BaseRawSearchResult[i7];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseRawSearchResult(@NotNull String id, @Nullable String str, @NotNull List<? extends BaseRawResultType> types, @NotNull List<String> names, @NotNull List<String> languages, @Nullable List<BaseSearchAddress> list, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Double d7, @Nullable Point point, @Nullable ResultAccuracy resultAccuracy, @Nullable List<? extends RoutablePoint> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable List<String> list5, @Nullable String str5, @Nullable String str6, @Nullable ResultMetadata resultMetadata, @Nullable Map<String, String> map, @Nullable String str7, @Nullable String str8, int i7, @Nullable BaseSuggestAction baseSuggestAction, @Nullable Integer num, @Nullable Double d8) {
        Intrinsics.j(id, "id");
        Intrinsics.j(types, "types");
        Intrinsics.j(names, "names");
        Intrinsics.j(languages, "languages");
        this.id = id;
        this.mapboxId = str;
        this.types = types;
        this.names = names;
        this.languages = languages;
        this.addresses = list;
        this.descriptionAddress = str2;
        this.matchingName = str3;
        this.fullAddress = str4;
        this.distanceMeters = d7;
        this.center = point;
        this.accuracy = resultAccuracy;
        this.routablePoints = list2;
        this.categories = list3;
        this.categoryIds = list4;
        this.brand = list5;
        this.brandId = str5;
        this.icon = str6;
        this.metadata = resultMetadata;
        this.externalIDs = map;
        this.layerId = str7;
        this.userRecordId = str8;
        this.userRecordPriority = i7;
        this.action = baseSuggestAction;
        this.serverIndex = num;
        this.etaMinutes = d8;
        if (!BaseRawResultTypeKt.isValidMultiType(types)) {
            LogKt.logw$default(Intrinsics.s("Provided types should be valid, but was: ", getTypes()).toString(), null, 2, null);
        }
        BaseRawResultType baseRawResultType = (BaseRawResultType) CollectionsKt___CollectionsKt.i0(types);
        this.type = baseRawResultType == null ? BaseRawResultType.UNKNOWN : baseRawResultType;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.categoryCanonicalName = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new Function0<String>() { // from class: com.mapbox.search.base.result.BaseRawSearchResult$categoryCanonicalName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                List<String> categoryIds = this.this$0.getCategoryIds();
                String str9 = null;
                Object obj = null;
                if (categoryIds != null) {
                    for (Object obj2 : categoryIds) {
                        if (((String) obj2).length() > 0) {
                            obj = obj2;
                            break;
                        }
                    }
                    str9 = (String) obj;
                }
                return str9 == null ? BaseRawSearchResult.Companion.extractFederatedValue(this.this$0.getExternalIDs(), BaseRawSearchResult.CATEGORY_CANONICAL_NAME_PREFIX) : str9;
            }
        });
        this.extractedBrandId = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new Function0<String>() { // from class: com.mapbox.search.base.result.BaseRawSearchResult$extractedBrandId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                String brandId = this.this$0.getBrandId();
                if (brandId == null || brandId.length() <= 0) {
                    brandId = null;
                }
                return brandId == null ? BaseRawSearchResult.Companion.extractFederatedValue(this.this$0.getExternalIDs(), BaseRawSearchResult.BRAND_CANONICAL_NAME_PREFIX) : brandId;
            }
        });
    }

    public static /* synthetic */ void getCategoryCanonicalName$annotations() {
    }

    public static /* synthetic */ void getExtractedBrandId$annotations() {
    }

    public static /* synthetic */ void getExtractedBrandName$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void isValidBrandType$annotations() {
    }

    public static /* synthetic */ void isValidCategoryType$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getDistanceMeters() {
        return this.distanceMeters;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Point getCenter() {
        return this.center;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ResultAccuracy getAccuracy() {
        return this.accuracy;
    }

    @Nullable
    public final List<RoutablePoint> component13() {
        return this.routablePoints;
    }

    @Nullable
    public final List<String> component14() {
        return this.categories;
    }

    @Nullable
    public final List<String> component15() {
        return this.categoryIds;
    }

    @Nullable
    public final List<String> component16() {
        return this.brand;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBrandId() {
        return this.brandId;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final ResultMetadata getMetadata() {
        return this.metadata;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMapboxId() {
        return this.mapboxId;
    }

    @Nullable
    public final Map<String, String> component20() {
        return this.externalIDs;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getLayerId() {
        return this.layerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getUserRecordId() {
        return this.userRecordId;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getUserRecordPriority() {
        return this.userRecordPriority;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final BaseSuggestAction getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getServerIndex() {
        return this.serverIndex;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Double getEtaMinutes() {
        return this.etaMinutes;
    }

    @NotNull
    public final List<BaseRawResultType> component3() {
        return this.types;
    }

    @NotNull
    public final List<String> component4() {
        return this.names;
    }

    @NotNull
    public final List<String> component5() {
        return this.languages;
    }

    @Nullable
    public final List<BaseSearchAddress> component6() {
        return this.addresses;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescriptionAddress() {
        return this.descriptionAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMatchingName() {
        return this.matchingName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFullAddress() {
        return this.fullAddress;
    }

    @NotNull
    public final BaseRawSearchResult copy(@NotNull String id, @Nullable String mapboxId, @NotNull List<? extends BaseRawResultType> types, @NotNull List<String> names, @NotNull List<String> languages, @Nullable List<BaseSearchAddress> addresses, @Nullable String descriptionAddress, @Nullable String matchingName, @Nullable String fullAddress, @Nullable Double distanceMeters, @Nullable Point center, @Nullable ResultAccuracy accuracy, @Nullable List<? extends RoutablePoint> routablePoints, @Nullable List<String> categories, @Nullable List<String> categoryIds, @Nullable List<String> brand, @Nullable String brandId, @Nullable String icon, @Nullable ResultMetadata metadata, @Nullable Map<String, String> externalIDs, @Nullable String layerId, @Nullable String userRecordId, int userRecordPriority, @Nullable BaseSuggestAction action, @Nullable Integer serverIndex, @Nullable Double etaMinutes) {
        Intrinsics.j(id, "id");
        Intrinsics.j(types, "types");
        Intrinsics.j(names, "names");
        Intrinsics.j(languages, "languages");
        return new BaseRawSearchResult(id, mapboxId, types, names, languages, addresses, descriptionAddress, matchingName, fullAddress, distanceMeters, center, accuracy, routablePoints, categories, categoryIds, brand, brandId, icon, metadata, externalIDs, layerId, userRecordId, userRecordPriority, action, serverIndex, etaMinutes);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseRawSearchResult)) {
            return false;
        }
        BaseRawSearchResult baseRawSearchResult = (BaseRawSearchResult) other;
        return Intrinsics.e(this.id, baseRawSearchResult.id) && Intrinsics.e(this.mapboxId, baseRawSearchResult.mapboxId) && Intrinsics.e(this.types, baseRawSearchResult.types) && Intrinsics.e(this.names, baseRawSearchResult.names) && Intrinsics.e(this.languages, baseRawSearchResult.languages) && Intrinsics.e(this.addresses, baseRawSearchResult.addresses) && Intrinsics.e(this.descriptionAddress, baseRawSearchResult.descriptionAddress) && Intrinsics.e(this.matchingName, baseRawSearchResult.matchingName) && Intrinsics.e(this.fullAddress, baseRawSearchResult.fullAddress) && Intrinsics.e(this.distanceMeters, baseRawSearchResult.distanceMeters) && Intrinsics.e(this.center, baseRawSearchResult.center) && this.accuracy == baseRawSearchResult.accuracy && Intrinsics.e(this.routablePoints, baseRawSearchResult.routablePoints) && Intrinsics.e(this.categories, baseRawSearchResult.categories) && Intrinsics.e(this.categoryIds, baseRawSearchResult.categoryIds) && Intrinsics.e(this.brand, baseRawSearchResult.brand) && Intrinsics.e(this.brandId, baseRawSearchResult.brandId) && Intrinsics.e(this.icon, baseRawSearchResult.icon) && Intrinsics.e(this.metadata, baseRawSearchResult.metadata) && Intrinsics.e(this.externalIDs, baseRawSearchResult.externalIDs) && Intrinsics.e(this.layerId, baseRawSearchResult.layerId) && Intrinsics.e(this.userRecordId, baseRawSearchResult.userRecordId) && this.userRecordPriority == baseRawSearchResult.userRecordPriority && Intrinsics.e(this.action, baseRawSearchResult.action) && Intrinsics.e(this.serverIndex, baseRawSearchResult.serverIndex) && Intrinsics.e(this.etaMinutes, baseRawSearchResult.etaMinutes);
    }

    @Nullable
    public final ResultAccuracy getAccuracy() {
        return this.accuracy;
    }

    @Nullable
    public final BaseSuggestAction getAction() {
        return this.action;
    }

    @Nullable
    public final List<BaseSearchAddress> getAddresses() {
        return this.addresses;
    }

    @Nullable
    public final List<String> getBrand() {
        return this.brand;
    }

    @Nullable
    public final String getBrandId() {
        return this.brandId;
    }

    @Nullable
    public final List<String> getCategories() {
        return this.categories;
    }

    @Nullable
    public final String getCategoryCanonicalName() {
        return (String) this.categoryCanonicalName.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Nullable
    public final List<String> getCategoryIds() {
        return this.categoryIds;
    }

    @Nullable
    public final Point getCenter() {
        return this.center;
    }

    @Nullable
    public final String getDescriptionAddress() {
        return this.descriptionAddress;
    }

    @Nullable
    public final Double getDistanceMeters() {
        return this.distanceMeters;
    }

    @Nullable
    public final Double getEtaMinutes() {
        return this.etaMinutes;
    }

    @Nullable
    public final Map<String, String> getExternalIDs() {
        return this.externalIDs;
    }

    @Nullable
    public final String getExtractedBrandId() {
        return (String) this.extractedBrandId.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Nullable
    public final String getExtractedBrandName() {
        Object next;
        String str;
        List<String> list = this.brand;
        Object obj = null;
        if (list == null) {
            str = null;
        } else {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((String) next).length() <= 0);
            str = (String) next;
        }
        if (str != null) {
            return str;
        }
        for (Object obj2 : this.names) {
            if (((String) obj2).length() > 0) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    @Nullable
    public final String getFullAddress() {
        return this.fullAddress;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getLanguages() {
        return this.languages;
    }

    @Nullable
    public final String getLayerId() {
        return this.layerId;
    }

    @Nullable
    public final String getMapboxId() {
        return this.mapboxId;
    }

    @Nullable
    public final String getMatchingName() {
        return this.matchingName;
    }

    @Nullable
    public final ResultMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final List<String> getNames() {
        return this.names;
    }

    @Nullable
    public final List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @Nullable
    public final Integer getServerIndex() {
        return this.serverIndex;
    }

    @NotNull
    public final BaseRawResultType getType() {
        return this.type;
    }

    @NotNull
    public final List<BaseRawResultType> getTypes() {
        return this.types;
    }

    @Nullable
    public final String getUserRecordId() {
        return this.userRecordId;
    }

    public final int getUserRecordPriority() {
        return this.userRecordPriority;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.mapboxId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.types.hashCode()) * 31) + this.names.hashCode()) * 31) + this.languages.hashCode()) * 31;
        List<BaseSearchAddress> list = this.addresses;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.descriptionAddress;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.matchingName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fullAddress;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d7 = this.distanceMeters;
        int iHashCode7 = (iHashCode6 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Point point = this.center;
        int iHashCode8 = (iHashCode7 + (point == null ? 0 : point.hashCode())) * 31;
        ResultAccuracy resultAccuracy = this.accuracy;
        int iHashCode9 = (iHashCode8 + (resultAccuracy == null ? 0 : resultAccuracy.hashCode())) * 31;
        List<RoutablePoint> list2 = this.routablePoints;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.categories;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.categoryIds;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.brand;
        int iHashCode13 = (iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str5 = this.brandId;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.icon;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ResultMetadata resultMetadata = this.metadata;
        int iHashCode16 = (iHashCode15 + (resultMetadata == null ? 0 : resultMetadata.hashCode())) * 31;
        Map<String, String> map = this.externalIDs;
        int iHashCode17 = (iHashCode16 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.layerId;
        int iHashCode18 = (iHashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.userRecordId;
        int iHashCode19 = (((iHashCode18 + (str8 == null ? 0 : str8.hashCode())) * 31) + Integer.hashCode(this.userRecordPriority)) * 31;
        BaseSuggestAction baseSuggestAction = this.action;
        int iHashCode20 = (iHashCode19 + (baseSuggestAction == null ? 0 : baseSuggestAction.hashCode())) * 31;
        Integer num = this.serverIndex;
        int iHashCode21 = (iHashCode20 + (num == null ? 0 : num.hashCode())) * 31;
        Double d8 = this.etaMinutes;
        return iHashCode21 + (d8 != null ? d8.hashCode() : 0);
    }

    public final boolean isValidBrandType() {
        String extractedBrandId;
        return (this.type != BaseRawResultType.BRAND || getExtractedBrandName() == null || (extractedBrandId = getExtractedBrandId()) == null || extractedBrandId.length() == 0) ? false : true;
    }

    public final boolean isValidCategoryType() {
        return this.type == BaseRawResultType.CATEGORY && getCategoryCanonicalName() != null;
    }

    @NotNull
    public String toString() {
        return "BaseRawSearchResult(id=" + this.id + ", mapboxId=" + ((Object) this.mapboxId) + ", types=" + this.types + ", names=" + this.names + ", languages=" + this.languages + ", addresses=" + this.addresses + ", descriptionAddress=" + ((Object) this.descriptionAddress) + ", matchingName=" + ((Object) this.matchingName) + ", fullAddress=" + ((Object) this.fullAddress) + ", distanceMeters=" + this.distanceMeters + ", center=" + this.center + ", accuracy=" + this.accuracy + ", routablePoints=" + this.routablePoints + ", categories=" + this.categories + ", categoryIds=" + this.categoryIds + ", brand=" + this.brand + ", brandId=" + ((Object) this.brandId) + ", icon=" + ((Object) this.icon) + ", metadata=" + this.metadata + ", externalIDs=" + this.externalIDs + ", layerId=" + ((Object) this.layerId) + ", userRecordId=" + ((Object) this.userRecordId) + ", userRecordPriority=" + this.userRecordPriority + ", action=" + this.action + ", serverIndex=" + this.serverIndex + ", etaMinutes=" + this.etaMinutes + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.mapboxId);
        List<BaseRawResultType> list = this.types;
        parcel.writeInt(list.size());
        Iterator<BaseRawResultType> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next().name());
        }
        parcel.writeStringList(this.names);
        parcel.writeStringList(this.languages);
        List<BaseSearchAddress> list2 = this.addresses;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<BaseSearchAddress> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(parcel, flags);
            }
        }
        parcel.writeString(this.descriptionAddress);
        parcel.writeString(this.matchingName);
        parcel.writeString(this.fullAddress);
        Double d7 = this.distanceMeters;
        if (d7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d7.doubleValue());
        }
        parcel.writeSerializable(this.center);
        ResultAccuracy resultAccuracy = this.accuracy;
        if (resultAccuracy == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(resultAccuracy.name());
        }
        List<RoutablePoint> list3 = this.routablePoints;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            Iterator<RoutablePoint> it3 = list3.iterator();
            while (it3.hasNext()) {
                parcel.writeSerializable(it3.next());
            }
        }
        parcel.writeStringList(this.categories);
        parcel.writeStringList(this.categoryIds);
        parcel.writeStringList(this.brand);
        parcel.writeString(this.brandId);
        parcel.writeString(this.icon);
        parcel.writeSerializable(this.metadata);
        Map<String, String> map = this.externalIDs;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }
        parcel.writeString(this.layerId);
        parcel.writeString(this.userRecordId);
        parcel.writeInt(this.userRecordPriority);
        BaseSuggestAction baseSuggestAction = this.action;
        if (baseSuggestAction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            baseSuggestAction.writeToParcel(parcel, flags);
        }
        Integer num = this.serverIndex;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Double d8 = this.etaMinutes;
        if (d8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d8.doubleValue());
        }
    }
}
