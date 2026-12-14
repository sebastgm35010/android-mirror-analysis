package com.mapbox.navigation.ui.maps.util;

import android.util.LruCache;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0007 !\"#$%&B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JH\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u001c\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\u0004\u0012\u00020\u00040\nH\u0002JN\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e*\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\f2\u001e\u0010\u000f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\u0004\u0012\u0002H\u000e0\u0010J6\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e*\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e0\f2\u0006\u0010\u0012\u001a\u00020\u0013Jf\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0014\"\u0004\b\u0002\u0010\u000e*\u0014\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u000e0\n2$\u0010\u000f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u000e0\u0015\u0012\u0004\u0012\u0002H\u000e0\u0010JH\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0014\"\u0004\b\u0002\u0010\u000e*\u0014\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010\u0012\u001a\u00020\u0013J~\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u000e0\u0016\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u0014\"\u0004\b\u0002\u0010\u0017\"\u0004\b\u0003\u0010\u000e*\u001a\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u000e0\u00162*\u0010\u000f\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u000e0\u0018\u0012\u0004\u0012\u0002H\u000e0\u0010JB\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\u000e*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\u000e0\f2\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u001b\u0012\u0004\u0012\u0002H\u000e0\u0010Jv\u0010\u001c\u001a(\u0012\u0004\u0012\u00020\u001a\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001d\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00070\f\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*(\u0012\u0004\u0012\u00020\u001a\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001d\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00070\f\u0012\u0004\u0012\u0002H\u000e0\n2\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u001f\u0012\u0004\u0012\u0002H\u000e0\u0010¨\u0006'"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils;", "", "()V", "listElementsAreEqual", "", ExifInterface.GPS_DIRECTION_TRUE, DirectionsCriteria.SOURCE_FIRST, "", "second", "equalityFun", "Lkotlin/Function2;", "cacheResult", "Lkotlin/Function1;", "P1", "R", "cache", "Landroid/util/LruCache;", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey1;", "maxSize", "", "P2", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey2;", "Lkotlin/Function3;", "P3", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey3;", "cacheRouteResult", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKeyRoute;", "cacheRouteTrafficResult", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKeyRouteTraffic;", "CacheResultCall", "CacheResultHandler", "CacheResultKey1", "CacheResultKey2", "CacheResultKey3", "CacheResultKeyRoute", "CacheResultKeyRouteTraffic", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CacheResultUtils {

    @NotNull
    public static final CacheResultUtils INSTANCE = new CacheResultUtils();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bb\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003J\u0016\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H¦\u0002¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "F", "R", "", "invoke", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private interface CacheResultCall<F, R> {
        R invoke(F f7);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00040\u0003*\u0004\b\u0002\u0010\u00042\u00020\u0005B!\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0002\u0010\tJ\u0016\u0010\u000f\u001a\u00028\u00022\u0006\u0010\u0010\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0002\u0010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultHandler;", "F", "K", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "R", "", "f", "cache", "Landroid/util/LruCache;", "(Ljava/lang/Object;Landroid/util/LruCache;)V", "getCache", "()Landroid/util/LruCache;", "getF", "()Ljava/lang/Object;", "Ljava/lang/Object;", "invoke", "k", "(Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;)Ljava/lang/Object;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class CacheResultHandler<F, K extends CacheResultCall<? super F, ? extends R>, R> {

        @NotNull
        private final LruCache<K, R> cache;
        private final F f;

        public CacheResultHandler(F f7, @NotNull LruCache<K, R> cache) {
            Intrinsics.j(cache, "cache");
            this.f = f7;
            this.cache = cache;
        }

        @NotNull
        public final LruCache<K, R> getCache() {
            return this.cache;
        }

        public final F getF() {
            return this.f;
        }

        public final R invoke(@NotNull K k7) {
            R r6;
            Intrinsics.j(k7, "k");
            synchronized (this.cache) {
                r6 = getCache().get(k7);
                if (r6 == null) {
                    r6 = (R) k7.invoke(getF());
                    getCache().put(k7, r6);
                }
            }
            return r6;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0004\b\u0001\u0010\u00022\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0004\u0012\u0002H\u00020\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\"\u0010\u0013\u001a\u00028\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey1;", "P1", "R", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "Lkotlin/Function1;", "p1", "(Ljava/lang/Object;)V", "getP1", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey1;", "equals", "", "other", "", "hashCode", "", "invoke", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CacheResultKey1<P1, R> implements CacheResultCall<Function1<? super P1, ? extends R>, R> {
        private final P1 p1;

        public CacheResultKey1(P1 p6) {
            this.p1 = p6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheResultKey1 copy$default(CacheResultKey1 cacheResultKey1, Object obj, int i7, Object obj2) {
            if ((i7 & 1) != 0) {
                obj = cacheResultKey1.p1;
            }
            return cacheResultKey1.copy(obj);
        }

        public final P1 component1() {
            return this.p1;
        }

        @NotNull
        public final CacheResultKey1<P1, R> copy(P1 p6) {
            return new CacheResultKey1<>(p6);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CacheResultKey1) && Intrinsics.e(this.p1, ((CacheResultKey1) other).p1);
        }

        public final P1 getP1() {
            return this.p1;
        }

        public int hashCode() {
            P1 p6 = this.p1;
            if (p6 == null) {
                return 0;
            }
            return p6.hashCode();
        }

        @NotNull
        public String toString() {
            return "CacheResultKey1(p1=" + this.p1 + ')';
        }

        @Override // com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultCall
        public R invoke(@NotNull Function1<? super P1, ? extends R> f7) {
            Intrinsics.j(f7, "f");
            return (R) f7.invoke(this.p1);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032 \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\u0004\u0012\u0002H\u00030\u0004B\u0015\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0002\u0010\bJ\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u000e\u0010\u000e\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\nJ4\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J(\u0010\u0017\u001a\u00028\u00022\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0019J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0006\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey2;", "P1", "P2", "R", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "Lkotlin/Function2;", "p1", "p2", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getP1", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getP2", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey2;", "equals", "", "other", "", "hashCode", "", "invoke", "f", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CacheResultKey2<P1, P2, R> implements CacheResultCall<Function2<? super P1, ? super P2, ? extends R>, R> {
        private final P1 p1;
        private final P2 p2;

        public CacheResultKey2(P1 p6, P2 p7) {
            this.p1 = p6;
            this.p2 = p7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheResultKey2 copy$default(CacheResultKey2 cacheResultKey2, Object obj, Object obj2, int i7, Object obj3) {
            if ((i7 & 1) != 0) {
                obj = cacheResultKey2.p1;
            }
            if ((i7 & 2) != 0) {
                obj2 = cacheResultKey2.p2;
            }
            return cacheResultKey2.copy(obj, obj2);
        }

        public final P1 component1() {
            return this.p1;
        }

        public final P2 component2() {
            return this.p2;
        }

        @NotNull
        public final CacheResultKey2<P1, P2, R> copy(P1 p6, P2 p7) {
            return new CacheResultKey2<>(p6, p7);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheResultKey2)) {
                return false;
            }
            CacheResultKey2 cacheResultKey2 = (CacheResultKey2) other;
            return Intrinsics.e(this.p1, cacheResultKey2.p1) && Intrinsics.e(this.p2, cacheResultKey2.p2);
        }

        public final P1 getP1() {
            return this.p1;
        }

        public final P2 getP2() {
            return this.p2;
        }

        public int hashCode() {
            P1 p6 = this.p1;
            int iHashCode = (p6 == null ? 0 : p6.hashCode()) * 31;
            P2 p7 = this.p2;
            return iHashCode + (p7 != null ? p7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CacheResultKey2(p1=" + this.p1 + ", p2=" + this.p2 + ')';
        }

        @Override // com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultCall
        public R invoke(@NotNull Function2<? super P1, ? super P2, ? extends R> f7) {
            Intrinsics.j(f7, "f");
            return (R) f7.invoke(this.p1, this.p2);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u00042&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\u0006\u0012\u0004\u0012\u0002H\u00040\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0006\u0010\t\u001a\u00028\u0002¢\u0006\u0002\u0010\nJ\u000e\u0010\u0010\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\u000e\u0010\u0011\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\fJ\u000e\u0010\u0012\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\fJD\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\b\b\u0002\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00028\u00012\b\b\u0002\u0010\t\u001a\u00028\u0002HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J.\u0010\u001b\u001a\u00028\u00032\u001e\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006H\u0096\u0002¢\u0006\u0002\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\t\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\f¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey3;", "P1", "P2", "P3", "R", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "Lkotlin/Function3;", "p1", "p2", "p3", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "getP1", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getP2", "getP3", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey3;", "equals", "", "other", "", "hashCode", "", "invoke", "f", "(Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CacheResultKey3<P1, P2, P3, R> implements CacheResultCall<Function3<? super P1, ? super P2, ? super P3, ? extends R>, R> {
        private final P1 p1;
        private final P2 p2;
        private final P3 p3;

        public CacheResultKey3(P1 p6, P2 p7, P3 p8) {
            this.p1 = p6;
            this.p2 = p7;
            this.p3 = p8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheResultKey3 copy$default(CacheResultKey3 cacheResultKey3, Object obj, Object obj2, Object obj3, int i7, Object obj4) {
            if ((i7 & 1) != 0) {
                obj = cacheResultKey3.p1;
            }
            if ((i7 & 2) != 0) {
                obj2 = cacheResultKey3.p2;
            }
            if ((i7 & 4) != 0) {
                obj3 = cacheResultKey3.p3;
            }
            return cacheResultKey3.copy(obj, obj2, obj3);
        }

        public final P1 component1() {
            return this.p1;
        }

        public final P2 component2() {
            return this.p2;
        }

        public final P3 component3() {
            return this.p3;
        }

        @NotNull
        public final CacheResultKey3<P1, P2, P3, R> copy(P1 p6, P2 p7, P3 p8) {
            return new CacheResultKey3<>(p6, p7, p8);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheResultKey3)) {
                return false;
            }
            CacheResultKey3 cacheResultKey3 = (CacheResultKey3) other;
            return Intrinsics.e(this.p1, cacheResultKey3.p1) && Intrinsics.e(this.p2, cacheResultKey3.p2) && Intrinsics.e(this.p3, cacheResultKey3.p3);
        }

        public final P1 getP1() {
            return this.p1;
        }

        public final P2 getP2() {
            return this.p2;
        }

        public final P3 getP3() {
            return this.p3;
        }

        public int hashCode() {
            P1 p6 = this.p1;
            int iHashCode = (p6 == null ? 0 : p6.hashCode()) * 31;
            P2 p7 = this.p2;
            int iHashCode2 = (iHashCode + (p7 == null ? 0 : p7.hashCode())) * 31;
            P3 p8 = this.p3;
            return iHashCode2 + (p8 != null ? p8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CacheResultKey3(p1=" + this.p1 + ", p2=" + this.p2 + ", p3=" + this.p3 + ')';
        }

        @Override // com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultCall
        public R invoke(@NotNull Function3<? super P1, ? super P2, ? super P3, ? extends R> f7) {
            Intrinsics.j(f7, "f");
            return (R) f7.invoke(this.p1, this.p2, this.p3);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00028\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKeyRoute;", "R", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "Lkotlin/Function1;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", PlaceTypes.ROUTE, "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "invoke", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CacheResultKeyRoute<R> implements CacheResultCall<Function1<? super NavigationRoute, ? extends R>, R> {

        @NotNull
        private final NavigationRoute route;

        public CacheResultKeyRoute(@NotNull NavigationRoute route) {
            Intrinsics.j(route, "route");
            this.route = route;
        }

        public static /* synthetic */ CacheResultKeyRoute copy$default(CacheResultKeyRoute cacheResultKeyRoute, NavigationRoute navigationRoute, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                navigationRoute = cacheResultKeyRoute.route;
            }
            return cacheResultKeyRoute.copy(navigationRoute);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationRoute getRoute() {
            return this.route;
        }

        @NotNull
        public final CacheResultKeyRoute<R> copy(@NotNull NavigationRoute route) {
            Intrinsics.j(route, "route");
            return new CacheResultKeyRoute<>(route);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(CacheResultKeyRoute.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.route.getId(), ((CacheResultKeyRoute) other).route.getId());
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultKeyRoute<*>");
        }

        @NotNull
        public final NavigationRoute getRoute() {
            return this.route;
        }

        public int hashCode() {
            return this.route.getId().hashCode();
        }

        @NotNull
        public String toString() {
            return "CacheResultKeyRoute(route=" + this.route + ')';
        }

        @Override // com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultCall
        public R invoke(@NotNull Function1<? super NavigationRoute, ? extends R> f7) {
            Intrinsics.j(f7, "f");
            return (R) f7.invoke(this.route);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u000124\u0012*\u0012(\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0005\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0004\u0012\u0002H\u00010\u0002B)\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0005¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0005HÆ\u0003J7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\t\u001a\u00020\u00042\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J<\u0010\u001a\u001a\u00028\u00002,\u0010\u001b\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0005\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKeyRouteTraffic;", "R", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultCall;", "Lkotlin/Function2;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "Lkotlin/Function1;", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "", "", PlaceTypes.ROUTE, "trafficProvider", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lkotlin/jvm/functions/Function1;)V", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getTrafficProvider", "()Lkotlin/jvm/functions/Function1;", "closuresAreEqual", "", "other", "component1", "component2", "copy", "equals", "", "hashCode", "", "invoke", "f", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "roadClassesAreEqual", "toString", "trafficIsEqual", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CacheResultKeyRouteTraffic<R> implements CacheResultCall<Function2<? super NavigationRoute, ? super Function1<? super RouteLeg, ? extends List<? extends String>>, ? extends R>, R> {

        @NotNull
        private final NavigationRoute route;

        @NotNull
        private final Function1<RouteLeg, List<String>> trafficProvider;

        /* JADX WARN: Multi-variable type inference failed */
        public CacheResultKeyRouteTraffic(@NotNull NavigationRoute route, @NotNull Function1<? super RouteLeg, ? extends List<String>> trafficProvider) {
            Intrinsics.j(route, "route");
            Intrinsics.j(trafficProvider, "trafficProvider");
            this.route = route;
            this.trafficProvider = trafficProvider;
        }

        private final boolean closuresAreEqual(NavigationRoute route, NavigationRoute other) {
            RouteLeg routeLeg;
            List<RouteLeg> listLegs = route.getDirectionsRoute().legs();
            Integer numValueOf = listLegs == null ? null : Integer.valueOf(listLegs.size());
            List<RouteLeg> listLegs2 = other.getDirectionsRoute().legs();
            if (!Intrinsics.e(numValueOf, listLegs2 == null ? null : Integer.valueOf(listLegs2.size()))) {
                return false;
            }
            List<RouteLeg> listLegs3 = route.getDirectionsRoute().legs();
            if (listLegs3 == null) {
                return true;
            }
            int i7 = 0;
            for (Object obj : listLegs3) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                CacheResultUtils cacheResultUtils = CacheResultUtils.INSTANCE;
                List<Closure> listClosures = ((RouteLeg) obj).closures();
                if (listClosures == null) {
                    listClosures = f.k();
                }
                List<RouteLeg> listLegs4 = other.getDirectionsRoute().legs();
                List<Closure> listClosures2 = (listLegs4 == null || (routeLeg = listLegs4.get(i7)) == null) ? null : routeLeg.closures();
                if (listClosures2 == null) {
                    listClosures2 = f.k();
                }
                if (!cacheResultUtils.listElementsAreEqual(listClosures, listClosures2, new Function2<Closure, Closure, Boolean>() { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils$CacheResultKeyRouteTraffic$closuresAreEqual$1$1
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final Boolean invoke(@Nullable Closure closure, @Nullable Closure closure2) {
                        return Boolean.valueOf(Intrinsics.e(closure, closure2));
                    }
                })) {
                    return false;
                }
                i7 = i8;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheResultKeyRouteTraffic copy$default(CacheResultKeyRouteTraffic cacheResultKeyRouteTraffic, NavigationRoute navigationRoute, Function1 function1, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                navigationRoute = cacheResultKeyRouteTraffic.route;
            }
            if ((i7 & 2) != 0) {
                function1 = cacheResultKeyRouteTraffic.trafficProvider;
            }
            return cacheResultKeyRouteTraffic.copy(navigationRoute, function1);
        }

        private final boolean roadClassesAreEqual(NavigationRoute route, NavigationRoute other) {
            List listX;
            List<RouteLeg> listLegs = route.getDirectionsRoute().legs();
            List listK = null;
            if (listLegs == null) {
                listX = null;
            } else {
                List<RouteLeg> list = listLegs;
                ArrayList arrayList = new ArrayList(g.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(ArraysKt___ArraysKt.z0(MapboxRouteLineUtils.INSTANCE.getRoadClassArray$libnavui_maps_release(((RouteLeg) it.next()).steps())));
                }
                listX = g.x(arrayList);
            }
            if (listX == null) {
                listX = f.k();
            }
            List<RouteLeg> listLegs2 = other.getDirectionsRoute().legs();
            if (listLegs2 != null) {
                List<RouteLeg> list2 = listLegs2;
                ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(ArraysKt___ArraysKt.z0(MapboxRouteLineUtils.INSTANCE.getRoadClassArray$libnavui_maps_release(((RouteLeg) it2.next()).steps())));
                }
                listK = g.x(arrayList2);
            }
            if (listK == null) {
                listK = f.k();
            }
            return CacheResultUtils.INSTANCE.listElementsAreEqual(listX, listK, new Function2<String, String, Boolean>() { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils$CacheResultKeyRouteTraffic$roadClassesAreEqual$1
                @Override // kotlin.jvm.functions.Function2
                @NotNull
                public final Boolean invoke(@Nullable String str, @Nullable String str2) {
                    return Boolean.valueOf(Intrinsics.e(str, str2));
                }
            });
        }

        /* JADX WARN: Code duplicated, block: B:132:0x01ae A[LOOP:0: B:38:0x007f->B:132:0x01ae, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:136:0x01ad A[SYNTHETIC] */
        private final boolean trafficIsEqual(NavigationRoute route, NavigationRoute other) {
            List<String> listAnnotationsList;
            List<String> listAnnotationsList2;
            List<RouteLeg> listLegs;
            List<Integer> listCongestionNumeric;
            RouteLeg routeLeg;
            LegAnnotation legAnnotationAnnotation;
            List<Integer> listCongestionNumeric2;
            RouteLeg routeLeg2;
            LegAnnotation legAnnotationAnnotation2;
            boolean zListElementsAreEqual;
            List<String> listCongestion;
            RouteLeg routeLeg3;
            LegAnnotation legAnnotationAnnotation3;
            List<String> listCongestion2;
            RouteLeg routeLeg4;
            LegAnnotation legAnnotationAnnotation4;
            List<RouteLeg> listLegs2 = route.getDirectionsRoute().legs();
            Integer numValueOf = listLegs2 == null ? null : Integer.valueOf(listLegs2.size());
            List<RouteLeg> listLegs3 = other.getDirectionsRoute().legs();
            if (!Intrinsics.e(numValueOf, listLegs3 == null ? null : Integer.valueOf(listLegs3.size()))) {
                return false;
            }
            RouteOptions routeOptions = route.getDirectionsRoute().routeOptions();
            boolean zContains = (routeOptions == null || (listAnnotationsList = routeOptions.annotationsList()) == null) ? false : listAnnotationsList.contains(DirectionsCriteria.ANNOTATION_CONGESTION_NUMERIC);
            RouteOptions routeOptions2 = other.getDirectionsRoute().routeOptions();
            boolean z6 = zContains == ((routeOptions2 != null && (listAnnotationsList2 = routeOptions2.annotationsList()) != null) ? listAnnotationsList2.contains(DirectionsCriteria.ANNOTATION_CONGESTION_NUMERIC) : false);
            if (!z6) {
                return false;
            }
            if (z6 && (listLegs = route.getDirectionsRoute().legs()) != null) {
                int i7 = 0;
                for (Object obj : listLegs) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        f.u();
                    }
                    RouteLeg routeLeg5 = (RouteLeg) obj;
                    if (!zContains) {
                        LegAnnotation legAnnotationAnnotation5 = routeLeg5.annotation();
                        Integer numValueOf2 = (legAnnotationAnnotation5 == null || (listCongestion = legAnnotationAnnotation5.congestion()) == null) ? null : Integer.valueOf(listCongestion.size());
                        List<RouteLeg> listLegs4 = other.getDirectionsRoute().legs();
                        if (Intrinsics.e(numValueOf2, (listLegs4 == null || (routeLeg3 = listLegs4.get(i7)) == null || (legAnnotationAnnotation3 = routeLeg3.annotation()) == null || (listCongestion2 = legAnnotationAnnotation3.congestion()) == null) ? null : Integer.valueOf(listCongestion2.size()))) {
                            CacheResultUtils cacheResultUtils = CacheResultUtils.INSTANCE;
                            LegAnnotation legAnnotationAnnotation6 = routeLeg5.annotation();
                            List<String> listCongestion3 = legAnnotationAnnotation6 == null ? null : legAnnotationAnnotation6.congestion();
                            if (listCongestion3 == null) {
                                listCongestion3 = f.k();
                            }
                            List<RouteLeg> listLegs5 = other.getDirectionsRoute().legs();
                            List<String> listCongestion4 = (listLegs5 == null || (routeLeg4 = listLegs5.get(i7)) == null || (legAnnotationAnnotation4 = routeLeg4.annotation()) == null) ? null : legAnnotationAnnotation4.congestion();
                            if (listCongestion4 == null) {
                                listCongestion4 = f.k();
                            }
                            zListElementsAreEqual = cacheResultUtils.listElementsAreEqual(listCongestion3, listCongestion4, new Function2<String, String, Boolean>() { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils$CacheResultKeyRouteTraffic$trafficIsEqual$1$trafficCongestionIsEqual$1
                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final Boolean invoke(@Nullable String str, @Nullable String str2) {
                                    return Boolean.valueOf(Intrinsics.e(str, str2));
                                }
                            });
                            if (!zListElementsAreEqual) {
                                i7 = i8;
                            }
                        }
                    } else {
                        if (!zContains) {
                            throw new NoWhenBranchMatchedException();
                        }
                        LegAnnotation legAnnotationAnnotation7 = routeLeg5.annotation();
                        Integer numValueOf3 = (legAnnotationAnnotation7 == null || (listCongestionNumeric = legAnnotationAnnotation7.congestionNumeric()) == null) ? null : Integer.valueOf(listCongestionNumeric.size());
                        List<RouteLeg> listLegs6 = other.getDirectionsRoute().legs();
                        if (Intrinsics.e(numValueOf3, (listLegs6 == null || (routeLeg = listLegs6.get(i7)) == null || (legAnnotationAnnotation = routeLeg.annotation()) == null || (listCongestionNumeric2 = legAnnotationAnnotation.congestionNumeric()) == null) ? null : Integer.valueOf(listCongestionNumeric2.size()))) {
                            CacheResultUtils cacheResultUtils2 = CacheResultUtils.INSTANCE;
                            LegAnnotation legAnnotationAnnotation8 = routeLeg5.annotation();
                            List<Integer> listCongestionNumeric3 = legAnnotationAnnotation8 == null ? null : legAnnotationAnnotation8.congestionNumeric();
                            if (listCongestionNumeric3 == null) {
                                listCongestionNumeric3 = f.k();
                            }
                            List<RouteLeg> listLegs7 = other.getDirectionsRoute().legs();
                            List<Integer> listCongestionNumeric4 = (listLegs7 == null || (routeLeg2 = listLegs7.get(i7)) == null || (legAnnotationAnnotation2 = routeLeg2.annotation()) == null) ? null : legAnnotationAnnotation2.congestionNumeric();
                            if (listCongestionNumeric4 == null) {
                                listCongestionNumeric4 = f.k();
                            }
                            zListElementsAreEqual = cacheResultUtils2.listElementsAreEqual(listCongestionNumeric3, listCongestionNumeric4, new Function2<Integer, Integer, Boolean>() { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils$CacheResultKeyRouteTraffic$trafficIsEqual$1$trafficCongestionIsEqual$2
                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final Boolean invoke(@Nullable Integer num, @Nullable Integer num2) {
                                    return Boolean.valueOf(Intrinsics.e(num, num2));
                                }
                            });
                            if (!zListElementsAreEqual) {
                                i7 = i8;
                            }
                        }
                    }
                    return false;
                }
            }
            return true;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationRoute getRoute() {
            return this.route;
        }

        @NotNull
        public final Function1<RouteLeg, List<String>> component2() {
            return this.trafficProvider;
        }

        @NotNull
        public final CacheResultKeyRouteTraffic<R> copy(@NotNull NavigationRoute route, @NotNull Function1<? super RouteLeg, ? extends List<String>> trafficProvider) {
            Intrinsics.j(route, "route");
            Intrinsics.j(trafficProvider, "trafficProvider");
            return new CacheResultKeyRouteTraffic<>(route, trafficProvider);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(CacheResultKeyRouteTraffic.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultKeyRouteTraffic<*>");
            }
            CacheResultKeyRouteTraffic cacheResultKeyRouteTraffic = (CacheResultKeyRouteTraffic) other;
            if (!Intrinsics.e(this.route.getId(), cacheResultKeyRouteTraffic.route.getId()) || !Intrinsics.e(this.trafficProvider, cacheResultKeyRouteTraffic.trafficProvider)) {
                return false;
            }
            List<RouteLeg> listLegs = this.route.getDirectionsRoute().legs();
            Integer numValueOf = listLegs == null ? null : Integer.valueOf(listLegs.size());
            List<RouteLeg> listLegs2 = cacheResultKeyRouteTraffic.route.getDirectionsRoute().legs();
            return Intrinsics.e(numValueOf, listLegs2 != null ? Integer.valueOf(listLegs2.size()) : null) && trafficIsEqual(this.route, cacheResultKeyRouteTraffic.route) && closuresAreEqual(this.route, cacheResultKeyRouteTraffic.route) && roadClassesAreEqual(this.route, cacheResultKeyRouteTraffic.route);
        }

        @NotNull
        public final NavigationRoute getRoute() {
            return this.route;
        }

        @NotNull
        public final Function1<RouteLeg, List<String>> getTrafficProvider() {
            return this.trafficProvider;
        }

        public int hashCode() {
            int iHashCode = (this.route.getId().hashCode() * 31) + this.trafficProvider.hashCode();
            List<RouteLeg> listLegs = this.route.getDirectionsRoute().legs();
            if (listLegs != null) {
                for (RouteLeg routeLeg : listLegs) {
                    int i7 = iHashCode * 31;
                    LegAnnotation legAnnotationAnnotation = routeLeg.annotation();
                    List<String> listCongestion = legAnnotationAnnotation == null ? null : legAnnotationAnnotation.congestion();
                    int iHashCode2 = (i7 + (listCongestion != null ? listCongestion.hashCode() : 0)) * 31;
                    LegAnnotation legAnnotationAnnotation2 = routeLeg.annotation();
                    List<Integer> listCongestionNumeric = legAnnotationAnnotation2 != null ? legAnnotationAnnotation2.congestionNumeric() : null;
                    int iHashCode3 = (iHashCode2 + (listCongestionNumeric != null ? listCongestionNumeric.hashCode() : 0)) * 31;
                    List<Closure> listClosures = routeLeg.closures();
                    iHashCode = iHashCode3 + (listClosures != null ? listClosures.hashCode() : 0);
                    String[] roadClassArray$libnavui_maps_release = MapboxRouteLineUtils.INSTANCE.getRoadClassArray$libnavui_maps_release(routeLeg.steps());
                    int length = roadClassArray$libnavui_maps_release.length;
                    for (int i8 = 0; i8 < length; i8++) {
                        String str = roadClassArray$libnavui_maps_release[i8];
                        iHashCode = (iHashCode * 31) + (str != null ? str.hashCode() : 0);
                    }
                }
            }
            return iHashCode;
        }

        @NotNull
        public String toString() {
            return "CacheResultKeyRouteTraffic(route=" + this.route + ", trafficProvider=" + this.trafficProvider + ')';
        }

        @Override // com.mapbox.navigation.ui.maps.util.CacheResultUtils.CacheResultCall
        public R invoke(@NotNull Function2<? super NavigationRoute, ? super Function1<? super RouteLeg, ? extends List<String>>, ? extends R> f7) {
            Intrinsics.j(f7, "f");
            return (R) f7.invoke(this.route, this.trafficProvider);
        }
    }

    private CacheResultUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> boolean listElementsAreEqual(List<? extends T> first, List<? extends T> second, Function2<? super T, ? super T, Boolean> equalityFun) {
        if (first.size() != second.size()) {
            return false;
        }
        List<Pair> listZ0 = CollectionsKt___CollectionsKt.Z0(first, second);
        if (!(listZ0 instanceof Collection) || !listZ0.isEmpty()) {
            for (Pair pair : listZ0) {
                if (!((Boolean) equalityFun.invoke(pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), pair.getSecond())).booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    @NotNull
    public final <P1, R> Function1<P1, R> cacheResult(@NotNull Function1<? super P1, ? extends R> function1, int i7) {
        Intrinsics.j(function1, "<this>");
        return new Function1<P1, R>(i7, function1) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheResult.1
            final /* synthetic */ int $maxSize;
            final /* synthetic */ Function1<P1, R> $this_cacheResult;

            @NotNull
            private final LruCache<CacheResultKey1<P1, R>, R> cache;

            @NotNull
            private final CacheResultHandler<Function1<P1, R>, CacheResultKey1<P1, R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$maxSize = i7;
                this.$this_cacheResult = function1;
                LruCache<CacheResultKey1<P1, R>, R> lruCache = new LruCache<>(i7);
                this.cache = lruCache;
                this.handler = new CacheResultHandler<>(function1, lruCache);
            }

            @NotNull
            public final LruCache<CacheResultKey1<P1, R>, R> getCache() {
                return this.cache;
            }

            @Override // kotlin.jvm.functions.Function1
            public R invoke(P1 p6) {
                return this.handler.invoke(new CacheResultKey1(p6));
            }
        };
    }

    @NotNull
    public final <R> Function1<NavigationRoute, R> cacheRouteResult(@NotNull Function1<? super NavigationRoute, ? extends R> function1, @NotNull LruCache<CacheResultKeyRoute<R>, R> cache) {
        Intrinsics.j(function1, "<this>");
        Intrinsics.j(cache, "cache");
        return new Function1<NavigationRoute, R>(function1, cache) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheRouteResult.1
            final /* synthetic */ LruCache<CacheResultKeyRoute<R>, R> $cache;
            final /* synthetic */ Function1<NavigationRoute, R> $this_cacheRouteResult;

            @NotNull
            private final CacheResultHandler<Function1<NavigationRoute, R>, CacheResultKeyRoute<R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$this_cacheRouteResult = function1;
                this.$cache = cache;
                this.handler = new CacheResultHandler<>(function1, cache);
            }

            @Override // kotlin.jvm.functions.Function1
            public R invoke(@NotNull NavigationRoute route) {
                Intrinsics.j(route, "route");
                return this.handler.invoke(new CacheResultKeyRoute(route));
            }
        };
    }

    @NotNull
    public final <R> Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, R> cacheRouteTrafficResult(@NotNull Function2<? super NavigationRoute, ? super Function1<? super RouteLeg, ? extends List<String>>, ? extends R> function2, @NotNull LruCache<CacheResultKeyRouteTraffic<R>, R> cache) {
        Intrinsics.j(function2, "<this>");
        Intrinsics.j(cache, "cache");
        return new Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<? extends String>>, R>(function2, cache) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheRouteTrafficResult.1
            final /* synthetic */ LruCache<CacheResultKeyRouteTraffic<R>, R> $cache;
            final /* synthetic */ Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, R> $this_cacheRouteTrafficResult;

            @NotNull
            private final CacheResultHandler<Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, R>, CacheResultKeyRouteTraffic<R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$this_cacheRouteTrafficResult = function2;
                this.$cache = cache;
                this.handler = new CacheResultHandler<>(function2, cache);
            }

            @Override // kotlin.jvm.functions.Function2
            public R invoke(@NotNull NavigationRoute route, @NotNull Function1<? super RouteLeg, ? extends List<String>> trafficProvider) {
                Intrinsics.j(route, "route");
                Intrinsics.j(trafficProvider, "trafficProvider");
                return this.handler.invoke(new CacheResultKeyRouteTraffic(route, trafficProvider));
            }
        };
    }

    @NotNull
    public final <P1, P2, R> Function2<P1, P2, R> cacheResult(@NotNull Function2<? super P1, ? super P2, ? extends R> function2, int i7) {
        Intrinsics.j(function2, "<this>");
        return new Function2<P1, P2, R>(i7, function2) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheResult.2
            final /* synthetic */ int $maxSize;
            final /* synthetic */ Function2<P1, P2, R> $this_cacheResult;

            @NotNull
            private final LruCache<CacheResultKey2<P1, P2, R>, R> cache;

            @NotNull
            private final CacheResultHandler<Function2<P1, P2, R>, CacheResultKey2<P1, P2, R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$maxSize = i7;
                this.$this_cacheResult = function2;
                LruCache<CacheResultKey2<P1, P2, R>, R> lruCache = new LruCache<>(i7);
                this.cache = lruCache;
                this.handler = new CacheResultHandler<>(function2, lruCache);
            }

            @NotNull
            public final LruCache<CacheResultKey2<P1, P2, R>, R> getCache() {
                return this.cache;
            }

            @Override // kotlin.jvm.functions.Function2
            public R invoke(P1 p6, P2 p7) {
                return this.handler.invoke(new CacheResultKey2(p6, p7));
            }
        };
    }

    @NotNull
    public final <P1, R> Function1<P1, R> cacheResult(@NotNull Function1<? super P1, ? extends R> function1, @NotNull LruCache<CacheResultKey1<P1, R>, R> cache) {
        Intrinsics.j(function1, "<this>");
        Intrinsics.j(cache, "cache");
        return new Function1<P1, R>(function1, cache) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheResult.3
            final /* synthetic */ LruCache<CacheResultKey1<P1, R>, R> $cache;
            final /* synthetic */ Function1<P1, R> $this_cacheResult;

            @NotNull
            private final CacheResultHandler<Function1<P1, R>, CacheResultKey1<P1, R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$this_cacheResult = function1;
                this.$cache = cache;
                this.handler = new CacheResultHandler<>(function1, cache);
            }

            @Override // kotlin.jvm.functions.Function1
            public R invoke(P1 p6) {
                return this.handler.invoke(new CacheResultKey1(p6));
            }
        };
    }

    @NotNull
    public final <P1, P2, R> Function2<P1, P2, R> cacheResult(@NotNull Function2<? super P1, ? super P2, ? extends R> function2, @NotNull LruCache<CacheResultKey2<P1, P2, R>, R> cache) {
        Intrinsics.j(function2, "<this>");
        Intrinsics.j(cache, "cache");
        return new Function2<P1, P2, R>(function2, cache) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheResult.4
            final /* synthetic */ LruCache<CacheResultKey2<P1, P2, R>, R> $cache;
            final /* synthetic */ Function2<P1, P2, R> $this_cacheResult;

            @NotNull
            private final CacheResultHandler<Function2<P1, P2, R>, CacheResultKey2<P1, P2, R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$this_cacheResult = function2;
                this.$cache = cache;
                this.handler = new CacheResultHandler<>(function2, cache);
            }

            @Override // kotlin.jvm.functions.Function2
            public R invoke(P1 p6, P2 p7) {
                return this.handler.invoke(new CacheResultKey2(p6, p7));
            }
        };
    }

    @NotNull
    public final <P1, P2, P3, R> Function3<P1, P2, P3, R> cacheResult(@NotNull Function3<? super P1, ? super P2, ? super P3, ? extends R> function3, @NotNull LruCache<CacheResultKey3<P1, P2, P3, R>, R> cache) {
        Intrinsics.j(function3, "<this>");
        Intrinsics.j(cache, "cache");
        return new Function3<P1, P2, P3, R>(function3, cache) { // from class: com.mapbox.navigation.ui.maps.util.CacheResultUtils.cacheResult.5
            final /* synthetic */ LruCache<CacheResultKey3<P1, P2, P3, R>, R> $cache;
            final /* synthetic */ Function3<P1, P2, P3, R> $this_cacheResult;

            @NotNull
            private final CacheResultHandler<Function3<P1, P2, P3, R>, CacheResultKey3<P1, P2, P3, R>, R> handler;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$this_cacheResult = function3;
                this.$cache = cache;
                this.handler = new CacheResultHandler<>(function3, cache);
            }

            @Override // kotlin.jvm.functions.Function3
            public R invoke(P1 p6, P2 p7, P3 p8) {
                return this.handler.invoke(new CacheResultKey3(p6, p7, p8));
            }
        };
    }
}
