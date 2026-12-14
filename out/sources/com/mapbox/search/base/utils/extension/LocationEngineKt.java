package com.mapbox.search.base.utils.extension;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a-\u0010\u0000\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a8\u0010\u0000\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\"\u0010\n\u001a\u001e\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u0001\u0012\u0004\u0012\u00020\f0\u000bH\u0007\u001a(\u0010\r\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f0\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"lastKnownLocation", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/mapbox/geojson/Point;", "Lcom/mapbox/android/core/location/LocationEngine;", "context", "Landroid/content/Context;", "(Lcom/mapbox/android/core/location/LocationEngine;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/common/AsyncOperationTask;", "callback", "Lkotlin/Function1;", "", "lastKnownLocationOrNull", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineKt {

    /* JADX INFO: renamed from: com.mapbox.search.base.utils.extension.LocationEngineKt$lastKnownLocationOrNull$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n"}, d2 = {"<anonymous>", "", "result", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/mapbox/geojson/Point;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<Expected<Exception, Point>, Unit> {
        final /* synthetic */ Function1<Point, Unit> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super Point, Unit> function1) {
            super(1);
            this.$callback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2376invoke$lambda0(Function1 tmp0, Point point) {
            Intrinsics.j(tmp0, "$tmp0");
            tmp0.invoke(point);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-1, reason: not valid java name */
        public static final void m2377invoke$lambda1(Function1 callback, Exception it) {
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(it, "it");
            callback.invoke(null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Expected<Exception, Point>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull Expected<Exception, Point> result) {
            Intrinsics.j(result, "result");
            final Function1<Point, Unit> function1 = this.$callback;
            Expected<Exception, Point> expectedOnValue = result.onValue(new Expected.Action() { // from class: com.mapbox.search.base.utils.extension.b
                @Override // com.mapbox.bindgen.Expected.Action
                public final void run(Object obj) {
                    LocationEngineKt.AnonymousClass1.m2376invoke$lambda0(function1, (Point) obj);
                }
            });
            final Function1<Point, Unit> function2 = this.$callback;
            expectedOnValue.onError(new Expected.Action() { // from class: com.mapbox.search.base.utils.extension.c
                @Override // com.mapbox.bindgen.Expected.Action
                public final void run(Object obj) {
                    LocationEngineKt.AnonymousClass1.m2377invoke$lambda1(function2, (Exception) obj);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.mapbox.android.core.location.LocationEngineCallback, com.mapbox.search.base.utils.extension.LocationEngineKt$lastKnownLocation$locationCallback$1] */
    @SuppressLint({"MissingPermission"})
    @NotNull
    public static final AsyncOperationTask lastKnownLocation(@NotNull final LocationEngine locationEngine, @NotNull Context context, @NotNull final Function1<? super Expected<Exception, Point>, Unit> callback) {
        Intrinsics.j(locationEngine, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(callback, "callback");
        if (!PermissionsManager.areLocationPermissionsGranted(context)) {
            Expected expectedCreateError = ExpectedFactory.createError(new Exception("Location permissions are not granted"));
            Intrinsics.i(expectedCreateError, "createError(Exception(\"L…ssions are not granted\"))");
            callback.invoke(expectedCreateError);
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        final ?? r6 = new LocationEngineCallback<LocationEngineResult>() { // from class: com.mapbox.search.base.utils.extension.LocationEngineKt$lastKnownLocation$locationCallback$1
            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onFailure(@NotNull Exception exception) {
                Intrinsics.j(exception, "exception");
                if (asyncOperationTaskImpl.isCancelled()) {
                    return;
                }
                Function1<Expected<Exception, Point>, Unit> function1 = callback;
                Expected expectedCreateError2 = ExpectedFactory.createError(exception);
                Intrinsics.i(expectedCreateError2, "createError(exception)");
                function1.invoke(expectedCreateError2);
                asyncOperationTaskImpl.onComplete();
            }

            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onSuccess(@Nullable LocationEngineResult result) {
                List<Location> locations;
                Expected expectedCreateValue;
                Location lastLocation = (result == null || (locations = result.getLocations()) == null) ? null : (Location) CollectionsKt___CollectionsKt.t0(locations);
                if (lastLocation == null) {
                    lastLocation = result == null ? null : result.getLastLocation();
                }
                Point pointFromLngLat = lastLocation != null ? Point.fromLngLat(lastLocation.getLongitude(), lastLocation.getLatitude()) : null;
                if (asyncOperationTaskImpl.isCancelled()) {
                    return;
                }
                if (pointFromLngLat == null) {
                    expectedCreateValue = ExpectedFactory.createError(new Exception("Unknown location"));
                    Intrinsics.i(expectedCreateValue, "{\n                    Ex…tion\"))\n                }");
                } else {
                    expectedCreateValue = ExpectedFactory.createValue(pointFromLngLat);
                    Intrinsics.i(expectedCreateValue, "{\n                    Ex…cation)\n                }");
                }
                callback.invoke(expectedCreateValue);
                asyncOperationTaskImpl.onComplete();
            }
        };
        asyncOperationTaskImpl.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.base.utils.extension.a
            @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
            public final void onCancelled() {
                LocationEngineKt.m2375lastKnownLocation$lambda0(locationEngine, r6);
            }
        });
        locationEngine.getLastLocation(r6);
        return asyncOperationTaskImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lastKnownLocation$lambda-0, reason: not valid java name */
    public static final void m2375lastKnownLocation$lambda0(LocationEngine this_lastKnownLocation, LocationEngineKt$lastKnownLocation$locationCallback$1 locationCallback) {
        Intrinsics.j(this_lastKnownLocation, "$this_lastKnownLocation");
        Intrinsics.j(locationCallback, "$locationCallback");
        this_lastKnownLocation.removeLocationUpdates(locationCallback);
    }

    @NotNull
    public static final AsyncOperationTask lastKnownLocationOrNull(@NotNull LocationEngine locationEngine, @NotNull Context context, @NotNull Function1<? super Point, Unit> callback) {
        Intrinsics.j(locationEngine, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(callback, "callback");
        return lastKnownLocation(locationEngine, context, new AnonymousClass1(callback));
    }

    @Nullable
    public static final Object lastKnownLocation(@NotNull LocationEngine locationEngine, @NotNull Context context, @NotNull Continuation<? super Expected<Exception, Point>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final AsyncOperationTask asyncOperationTaskLastKnownLocation = lastKnownLocation(locationEngine, context, new Function1<Expected<Exception, Point>, Unit>() { // from class: com.mapbox.search.base.utils.extension.LocationEngineKt$lastKnownLocation$3$task$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expected<Exception, Point>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expected<Exception, Point> it) {
                Intrinsics.j(it, "it");
                qVar.resumeWith(Result.b(it));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.search.base.utils.extension.LocationEngineKt$lastKnownLocation$3$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                asyncOperationTaskLastKnownLocation.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
