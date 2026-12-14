package com.mapbox.maps.extension.style.expressions.dsl.generated;

import androidx.annotation.ColorInt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0013\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u0006\u0010\t\u001a\u00020\u0001\u001a\u001f\u0010\n\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010\u000b\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\f\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\r\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u000e\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010\u000f\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0016\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0001\u001a\u001f\u0010\u0011\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010\u0012\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0013\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010\u0014\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0015\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0010\u0010\u0017\u001a\u00020\u00012\b\b\u0001\u0010\u0018\u001a\u00020\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u001a\u001a\u00020\u00012\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001d¢\u0006\u0002\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"\u001a\u0006\u0010#\u001a\u00020\u0001\u001a\u001f\u0010$\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0016\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b\u001a\u001f\u0010'\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010'\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u001d\u001a\u0006\u0010(\u001a\u00020\u0001\u001a\u001f\u0010)\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010*\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010+\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010+\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010,\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0006\u0010.\u001a\u00020\u0001\u001a\u001f\u0010/\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u001d\u001a\u0016\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0001\u001a\u001f\u00102\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u00103\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u00104\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u001d\u001a\u0016\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0001\u001a\u0006\u00106\u001a\u00020\u0001\u001a\u0006\u00107\u001a\u00020\u0001\u001a\u001f\u00108\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u00109\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0016\u00109\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0001\u001a\u0016\u00109\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\u0001\u001a\u001f\u0010<\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010=\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010?\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u001d\u001a\u001f\u0010A\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010A\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u001d\u001a\u001f\u0010B\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0006\u0010C\u001a\u00020\u0001\u001a\u000e\u0010D\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020E\u001a\u000e\u0010D\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010D\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020F\u001a\u000e\u0010D\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u001d\u001a*\u0010D\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020H`I\u001a\u0014\u0010D\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020H0J\u001a\u001f\u0010K\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010K\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u0006\u0010L\u001a\u00020\u0001\u001a\u001f\u0010M\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010M\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010N\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010N\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010O\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010P\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010Q\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010R\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0012\u0010R\u001a\u00020\u00012\n\u0010\u001b\u001a\u00020S\"\u00020\b\u001a\u001f\u0010T\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0012\u0010T\u001a\u00020\u00012\n\u0010\u001b\u001a\u00020S\"\u00020\b\u001a\u001f\u0010U\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0016\u0010U\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b\u001a\u001f\u0010V\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010W\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010W\u001a\u00020\u00012\u0006\u0010X\u001a\u00020E\u001a\u001f\u0010Y\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a'\u0010Z\u001a\u00020\u00012\u0006\u0010[\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010]\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0006\u0010^\u001a\u00020\u0001\u001a\u0006\u0010_\u001a\u00020\u0001\u001a\u001f\u0010`\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0016\u0010`\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b\u001a\u001f\u0010a\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0012\u0010a\u001a\u00020\u00012\n\u0010b\u001a\u00020S\"\u00020\b\u001a\u0006\u0010c\u001a\u00020\u0001\u001a\u001f\u0010d\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010e\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001e\u0010e\u001a\u00020\u00012\u0006\u0010f\u001a\u00020\b2\u0006\u0010g\u001a\u00020\b2\u0006\u0010h\u001a\u00020\b\u001a\u001f\u0010i\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a&\u0010i\u001a\u00020\u00012\u0006\u0010f\u001a\u00020\b2\u0006\u0010g\u001a\u00020\b2\u0006\u0010h\u001a\u00020\b2\u0006\u0010j\u001a\u00020\b\u001a\u001f\u0010k\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010k\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010l\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010l\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u0006\u0010m\u001a\u00020\u0001\u001a\u001f\u0010n\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010o\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010o\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010p\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u00105\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010q\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010q\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u0016\u0010q\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b\u001a\u001f\u0010r\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u0012\u0010r\u001a\u00020\u00012\n\u0010b\u001a\u00020S\"\u00020\b\u001a\u001f\u0010s\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010t\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u001f\u0010u\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010v\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010w\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010x\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010y\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010z\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010{\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010{\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u001d\u001a\u001f\u0010|\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u000e\u0010|\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u001d\u001a\u000e\u0010}\u001a\u00020\u00012\u0006\u0010~\u001a\u00020\u007f\u001a\u0007\u0010\u0080\u0001\u001a\u00020\u0001¨\u0006\u0081\u0001"}, d2 = {"abs", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression$ExpressionBuilder;", "", "Lkotlin/ExtensionFunctionType;", EasyDriveProp.VALUE, "", "accumulated", "acos", "all", "any", "array", "asin", "at", "index", "atan", TypedValues.Custom.S_BOOLEAN, "ceil", "coalesce", "collator", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression$CollatorBuilder;", "color", "intColor", "", "concat", "values", "", "", "([Ljava/lang/String;)Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "cos", "distance", "geojson", "Lcom/mapbox/geojson/GeoJson;", "distanceFromCenter", "division", DirectionsCriteria.SOURCE_FIRST, "second", "downcase", "e", "eq", "featureState", PlaceTypes.FLOOR, "format", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression$FormatBuilder;", "geometryType", "get", "key", "expression", "gt", "gte", "has", TypedValues.Custom.S_STRING, "heatmapDensity", "id", "image", "inExpression", "needle", "haystack", "indexOf", "interpolate", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression$InterpolatorBuilder;", "isSupportedScript", "script", "length", "letExpression", "lineProgress", "literal", "", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "", "ln", "ln2", "log10", "log2", "lt", "lte", "match", "max", "", "min", "mod", "neq", "not", "bool", "number", "numberFormat", "input", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression$NumberFormatBuilder;", "objectExpression", "pi", "pitch", "pow", "product", "double", "properties", "resolvedLocale", "rgb", "red", "green", "blue", "rgba", "alpha", "round", "sin", "skyRadialProgress", "slice", "sqrt", "step", "subtract", "sum", "switchCase", "tan", "toBoolean", "toColor", "toNumber", "toRgba", "toString", "typeofExpression", "upcase", "varExpression", "within", "geometry", "Lcom/mapbox/geojson/Geometry;", "zoom", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ExpressionDslKt {
    @NotNull
    public static final Expression abs(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.abs(block);
    }

    @NotNull
    public static final Expression accumulated() {
        return Expression.INSTANCE.accumulated();
    }

    @NotNull
    public static final Expression acos(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.acos(block);
    }

    @NotNull
    public static final Expression all(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.all(block);
    }

    @NotNull
    public static final Expression any(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.any(block);
    }

    @NotNull
    public static final Expression array(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.array(block);
    }

    @NotNull
    public static final Expression asin(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.asin(block);
    }

    @NotNull
    public static final Expression at(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.at(block);
    }

    @NotNull
    public static final Expression atan(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.atan(block);
    }

    @NotNull
    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    public static final Expression m1841boolean(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.m1843boolean(block);
    }

    @NotNull
    public static final Expression ceil(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.ceil(block);
    }

    @NotNull
    public static final Expression coalesce(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.coalesce(block);
    }

    @NotNull
    public static final Expression collator(@NotNull Function1<? super Expression.CollatorBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.collator(block);
    }

    @NotNull
    public static final Expression color(@ColorInt int i7) {
        return Expression.INSTANCE.color(i7);
    }

    @NotNull
    public static final Expression concat(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.concat(block);
    }

    @NotNull
    public static final Expression cos(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.cos(block);
    }

    @NotNull
    public static final Expression distance(@NotNull GeoJson geojson) {
        Intrinsics.j(geojson, "geojson");
        return Expression.INSTANCE.distance(geojson);
    }

    @NotNull
    public static final Expression distanceFromCenter() {
        return Expression.INSTANCE.distanceFromCenter();
    }

    @NotNull
    public static final Expression division(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.division(block);
    }

    @NotNull
    public static final Expression downcase(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.downcase(block);
    }

    @NotNull
    public static final Expression e() {
        return Expression.INSTANCE.e();
    }

    @NotNull
    public static final Expression eq(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.eq(block);
    }

    @NotNull
    public static final Expression featureState(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.featureState(block);
    }

    @NotNull
    public static final Expression floor(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.floor(block);
    }

    @NotNull
    public static final Expression format(@NotNull Function1<? super Expression.FormatBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.format(block);
    }

    @NotNull
    public static final Expression geometryType() {
        return Expression.INSTANCE.geometryType();
    }

    @NotNull
    public static final Expression get(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.get(block);
    }

    @NotNull
    public static final Expression gt(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.gt(block);
    }

    @NotNull
    public static final Expression gte(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.gte(block);
    }

    @NotNull
    public static final Expression has(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.has(block);
    }

    @NotNull
    public static final Expression heatmapDensity() {
        return Expression.INSTANCE.heatmapDensity();
    }

    @NotNull
    public static final Expression id() {
        return Expression.INSTANCE.id();
    }

    @NotNull
    public static final Expression image(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.image(block);
    }

    @NotNull
    public static final Expression inExpression(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.inExpression(block);
    }

    @NotNull
    public static final Expression indexOf(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.indexOf(block);
    }

    @NotNull
    public static final Expression interpolate(@NotNull Function1<? super Expression.InterpolatorBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.interpolate(block);
    }

    @NotNull
    public static final Expression isSupportedScript(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.isSupportedScript(block);
    }

    @NotNull
    public static final Expression length(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.length(block);
    }

    @NotNull
    public static final Expression letExpression(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.letExpression(block);
    }

    @NotNull
    public static final Expression lineProgress() {
        return Expression.INSTANCE.lineProgress();
    }

    @NotNull
    public static final Expression literal(double d7) {
        return Expression.INSTANCE.literal(d7);
    }

    @NotNull
    public static final Expression ln(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.ln(block);
    }

    @NotNull
    public static final Expression ln2() {
        return Expression.INSTANCE.ln2();
    }

    @NotNull
    public static final Expression log10(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.log10(block);
    }

    @NotNull
    public static final Expression log2(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.log2(block);
    }

    @NotNull
    public static final Expression lt(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.lt(block);
    }

    @NotNull
    public static final Expression lte(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.lte(block);
    }

    @NotNull
    public static final Expression match(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.match(block);
    }

    @NotNull
    public static final Expression max(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.max(block);
    }

    @NotNull
    public static final Expression min(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.min(block);
    }

    @NotNull
    public static final Expression mod(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.mod(block);
    }

    @NotNull
    public static final Expression neq(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.neq(block);
    }

    @NotNull
    public static final Expression not(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.not(block);
    }

    @NotNull
    public static final Expression number(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.number(block);
    }

    @NotNull
    public static final Expression numberFormat(@NotNull Expression input, @NotNull Function1<? super Expression.NumberFormatBuilder, Unit> block) {
        Intrinsics.j(input, "input");
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.numberFormat(input, block);
    }

    @NotNull
    public static final Expression objectExpression(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.objectExpression(block);
    }

    @NotNull
    public static final Expression pi() {
        return Expression.INSTANCE.pi();
    }

    @NotNull
    public static final Expression pitch() {
        return Expression.INSTANCE.pitch();
    }

    @NotNull
    public static final Expression pow(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.pow(block);
    }

    @NotNull
    public static final Expression product(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.product(block);
    }

    @NotNull
    public static final Expression properties() {
        return Expression.INSTANCE.properties();
    }

    @NotNull
    public static final Expression resolvedLocale(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.resolvedLocale(block);
    }

    @NotNull
    public static final Expression rgb(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.rgb(block);
    }

    @NotNull
    public static final Expression rgba(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.rgba(block);
    }

    @NotNull
    public static final Expression round(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.round(block);
    }

    @NotNull
    public static final Expression sin(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.sin(block);
    }

    @NotNull
    public static final Expression skyRadialProgress() {
        return Expression.INSTANCE.skyRadialProgress();
    }

    @NotNull
    public static final Expression slice(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.slice(block);
    }

    @NotNull
    public static final Expression sqrt(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.sqrt(block);
    }

    @NotNull
    public static final Expression step(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.step(block);
    }

    @NotNull
    public static final Expression string(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.string(block);
    }

    @NotNull
    public static final Expression subtract(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.subtract(block);
    }

    @NotNull
    public static final Expression sum(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.sum(block);
    }

    @NotNull
    public static final Expression switchCase(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.switchCase(block);
    }

    @NotNull
    public static final Expression tan(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.tan(block);
    }

    @NotNull
    public static final Expression toBoolean(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.toBoolean(block);
    }

    @NotNull
    public static final Expression toColor(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.toColor(block);
    }

    @NotNull
    public static final Expression toNumber(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.toNumber(block);
    }

    @NotNull
    public static final Expression toRgba(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.toRgba(block);
    }

    @NotNull
    public static final Expression toString(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.toString(block);
    }

    @NotNull
    public static final Expression typeofExpression(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.typeofExpression(block);
    }

    @NotNull
    public static final Expression upcase(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.upcase(block);
    }

    @NotNull
    public static final Expression varExpression(@NotNull Function1<? super Expression.ExpressionBuilder, Unit> block) {
        Intrinsics.j(block, "block");
        return Expression.INSTANCE.varExpression(block);
    }

    @NotNull
    public static final Expression within(@NotNull Geometry geometry) {
        Intrinsics.j(geometry, "geometry");
        return Expression.INSTANCE.within(geometry);
    }

    @NotNull
    public static final Expression zoom() {
        return Expression.INSTANCE.zoom();
    }

    @NotNull
    public static final Expression abs(double d7) {
        return Expression.INSTANCE.abs(d7);
    }

    @NotNull
    public static final Expression acos(double d7) {
        return Expression.INSTANCE.acos(d7);
    }

    @NotNull
    public static final Expression asin(double d7) {
        return Expression.INSTANCE.asin(d7);
    }

    @NotNull
    public static final Expression at(double d7, @NotNull Expression array) {
        Intrinsics.j(array, "array");
        return Expression.INSTANCE.at(d7, array);
    }

    @NotNull
    public static final Expression atan(double d7) {
        return Expression.INSTANCE.atan(d7);
    }

    @NotNull
    public static final Expression ceil(double d7) {
        return Expression.INSTANCE.ceil(d7);
    }

    @NotNull
    public static final Expression concat(@NotNull String... values) {
        Intrinsics.j(values, "values");
        return Expression.INSTANCE.concat((String[]) Arrays.copyOf(values, values.length));
    }

    @NotNull
    public static final Expression cos(double d7) {
        return Expression.INSTANCE.cos(d7);
    }

    @NotNull
    public static final Expression division(double d7, double d8) {
        return Expression.INSTANCE.division(d7, d8);
    }

    @NotNull
    public static final Expression downcase(@NotNull String value) {
        Intrinsics.j(value, "value");
        return Expression.INSTANCE.downcase(value);
    }

    @NotNull
    public static final Expression floor(double d7) {
        return Expression.INSTANCE.floor(d7);
    }

    @NotNull
    public static final Expression get(@NotNull String key) {
        Intrinsics.j(key, "key");
        return Expression.INSTANCE.get(key);
    }

    @NotNull
    public static final Expression has(@NotNull String string, @NotNull Expression expression) {
        Intrinsics.j(string, "string");
        Intrinsics.j(expression, "expression");
        return Expression.INSTANCE.has(string, expression);
    }

    @NotNull
    public static final Expression inExpression(@NotNull String needle, @NotNull Expression haystack) {
        Intrinsics.j(needle, "needle");
        Intrinsics.j(haystack, "haystack");
        return Expression.INSTANCE.inExpression(needle, haystack);
    }

    @NotNull
    public static final Expression isSupportedScript(@NotNull String script) {
        Intrinsics.j(script, "script");
        return Expression.INSTANCE.isSupportedScript(script);
    }

    @NotNull
    public static final Expression length(@NotNull String string) {
        Intrinsics.j(string, "string");
        return Expression.INSTANCE.length(string);
    }

    @NotNull
    public static final Expression literal(long j7) {
        return Expression.INSTANCE.literal(j7);
    }

    @NotNull
    public static final Expression ln(double d7) {
        return Expression.INSTANCE.ln(d7);
    }

    @NotNull
    public static final Expression log10(double d7) {
        return Expression.INSTANCE.log10(d7);
    }

    @NotNull
    public static final Expression log2(double d7) {
        return Expression.INSTANCE.log2(d7);
    }

    @NotNull
    public static final Expression max(@NotNull double... values) {
        Intrinsics.j(values, "values");
        return Expression.INSTANCE.max(Arrays.copyOf(values, values.length));
    }

    @NotNull
    public static final Expression min(@NotNull double... values) {
        Intrinsics.j(values, "values");
        return Expression.INSTANCE.min(Arrays.copyOf(values, values.length));
    }

    @NotNull
    public static final Expression mod(double d7, double d8) {
        return Expression.INSTANCE.mod(d7, d8);
    }

    @NotNull
    public static final Expression not(boolean z6) {
        return Expression.INSTANCE.not(z6);
    }

    @NotNull
    public static final Expression pow(double d7, double d8) {
        return Expression.INSTANCE.pow(d7, d8);
    }

    @NotNull
    public static final Expression product(@NotNull double... dArr) {
        Intrinsics.j(dArr, "double");
        return Expression.INSTANCE.product(Arrays.copyOf(dArr, dArr.length));
    }

    @NotNull
    public static final Expression rgb(double d7, double d8, double d9) {
        return Expression.INSTANCE.rgb(d7, d8, d9);
    }

    @NotNull
    public static final Expression rgba(double d7, double d8, double d9, double d10) {
        return Expression.INSTANCE.rgba(d7, d8, d9, d10);
    }

    @NotNull
    public static final Expression round(double d7) {
        return Expression.INSTANCE.round(d7);
    }

    @NotNull
    public static final Expression sin(double d7) {
        return Expression.INSTANCE.sin(d7);
    }

    @NotNull
    public static final Expression sqrt(double d7) {
        return Expression.INSTANCE.sqrt(d7);
    }

    @NotNull
    public static final Expression subtract(double d7, double d8) {
        return Expression.INSTANCE.subtract(d7, d8);
    }

    @NotNull
    public static final Expression sum(@NotNull double... dArr) {
        Intrinsics.j(dArr, "double");
        return Expression.INSTANCE.sum(Arrays.copyOf(dArr, dArr.length));
    }

    @NotNull
    public static final Expression tan(double d7) {
        return Expression.INSTANCE.tan(d7);
    }

    @NotNull
    public static final Expression upcase(@NotNull String value) {
        Intrinsics.j(value, "value");
        return Expression.INSTANCE.upcase(value);
    }

    @NotNull
    public static final Expression varExpression(@NotNull String value) {
        Intrinsics.j(value, "value");
        return Expression.INSTANCE.varExpression(value);
    }

    @NotNull
    public static final Expression get(@NotNull String key, @NotNull Expression expression) {
        Intrinsics.j(key, "key");
        Intrinsics.j(expression, "expression");
        return Expression.INSTANCE.get(key, expression);
    }

    @NotNull
    public static final Expression has(@NotNull String string) {
        Intrinsics.j(string, "string");
        return Expression.INSTANCE.has(string);
    }

    @NotNull
    public static final Expression inExpression(double d7, @NotNull Expression haystack) {
        Intrinsics.j(haystack, "haystack");
        return Expression.INSTANCE.inExpression(d7, haystack);
    }

    @NotNull
    public static final Expression literal(boolean z6) {
        return Expression.INSTANCE.literal(z6);
    }

    @NotNull
    public static final Expression subtract(double d7) {
        return Expression.INSTANCE.subtract(d7);
    }

    @NotNull
    public static final Expression literal(@NotNull String value) {
        Intrinsics.j(value, "value");
        return Expression.INSTANCE.literal(value);
    }

    @NotNull
    public static final Expression literal(@NotNull List<? extends Object> value) {
        Intrinsics.j(value, "value");
        return Expression.INSTANCE.literal$extension_style_publicRelease(value);
    }

    @NotNull
    public static final Expression literal(@NotNull HashMap<String, Object> value) {
        Intrinsics.j(value, "value");
        return Expression.INSTANCE.literal$extension_style_publicRelease(value);
    }
}
