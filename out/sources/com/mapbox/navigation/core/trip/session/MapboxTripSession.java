package com.mapbox.navigation.core.trip.session;

import android.location.Location;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.factory.RoadFactory;
import com.mapbox.navigation.base.internal.factory.RoadObjectFactory;
import com.mapbox.navigation.base.internal.factory.TripNotificationStateFactory;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import com.mapbox.navigation.core.SetRoutes;
import com.mapbox.navigation.core.internal.utils.SetRoutesExKt;
import com.mapbox.navigation.core.navigator.LocationEx;
import com.mapbox.navigation.core.navigator.NavigatorMapper;
import com.mapbox.navigation.core.trip.service.TripService;
import com.mapbox.navigation.core.trip.session.eh.EHorizonObserver;
import com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManager;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver;
import com.mapbox.navigation.navigator.internal.TripStatus;
import com.mapbox.navigation.navigator.internal.utils.TripStatusEx;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.BannerInstruction;
import com.mapbox.navigator.FallbackVersionsObserver;
import com.mapbox.navigator.FixLocation;
import com.mapbox.navigator.NavigationStatus;
import com.mapbox.navigator.NavigationStatusOrigin;
import com.mapbox.navigator.NavigatorObserver;
import com.mapbox.navigator.RouteState;
import com.mapbox.navigator.SetRoutesReason;
import com.mapbox.navigator.SetRoutesResult;
import com.mapbox.navigator.UpcomingRouteAlertUpdate;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\b\b*\u0004Ì\u0001Ñ\u0001\b\u0001\u0018\u0000 ×\u00012\u00020\u0001:\u0002×\u0001B:\u0012\u0007\u0010\u0080\u0001\u001a\u00020\u007f\u0012\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001\u0012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001\u0012\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001\u0012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J1\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\"\u001a\u00020\f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J#\u0010*\u001a\u00020\f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u001fH\u0002¢\u0006\u0004\b*\u0010#J-\u0010,\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010&2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\f0\u001fH\u0002¢\u0006\u0004\b,\u0010-J$\u00101\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0082\b¢\u0006\u0004\b1\u00102J)\u00104\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00104\u001a\u000203H\u0096@ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\f2\u0006\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0019H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010\u000eJ\u0017\u0010G\u001a\u00020\f2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\f2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u00020\fH\u0016¢\u0006\u0004\bJ\u0010\u000eJ\u0017\u0010M\u001a\u00020\f2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bO\u0010NJ\u000f\u0010P\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010\u000eJ\u0017\u0010S\u001a\u00020\f2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\f2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bU\u0010TJ\u000f\u0010V\u001a\u00020\fH\u0016¢\u0006\u0004\bV\u0010\u000eJ\u0017\u0010Y\u001a\u00020\f2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\f2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\b[\u0010ZJ\u000f\u0010\\\u001a\u00020\fH\u0016¢\u0006\u0004\b\\\u0010\u000eJ\u0017\u0010_\u001a\u00020\f2\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\f2\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\ba\u0010`J\u000f\u0010b\u001a\u00020\fH\u0016¢\u0006\u0004\bb\u0010\u000eJ\u0017\u0010e\u001a\u00020\f2\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\f2\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\bg\u0010fJ\u000f\u0010h\u001a\u00020\fH\u0016¢\u0006\u0004\bh\u0010\u000eJ\u001f\u0010k\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u00020\f2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\f2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bq\u0010pJ\u000f\u0010r\u001a\u00020\fH\u0016¢\u0006\u0004\br\u0010\u000eJ\u0017\u0010u\u001a\u00020\f2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020\f2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bw\u0010vJ\u000f\u0010x\u001a\u00020\fH\u0016¢\u0006\u0004\bx\u0010\u000eJ\u0017\u0010{\u001a\u00020\f2\u0006\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\f2\u0006\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\b}\u0010|J\u000f\u0010~\u001a\u00020\fH\u0016¢\u0006\u0004\b~\u0010\u000eR\u001f\u0010\u0080\u0001\u001a\u00020\u007f8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R2\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u0012\u0005\b\u009b\u0001\u0010\u000e\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020E0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020K0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010¡\u0001R\u001e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020Q0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001R\u001e\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020W0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¡\u0001R\u001e\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u00020]0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¡\u0001R\u001e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020c0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010¡\u0001R\u001e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020m0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¡\u0001R\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020y0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010¡\u0001R\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R2\u0010¬\u0001\u001a\u0004\u0018\u00010&8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b¬\u0001\u0010\u00ad\u0001\u0012\u0005\b²\u0001\u0010\u000e\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010´\u0001\u001a\u00020;2\u0007\u0010³\u0001\u001a\u00020;8\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R*\u0010¸\u0001\u001a\u00020\u00192\u0007\u0010³\u0001\u001a\u00020\u00198\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\b¸\u0001\u0010\u0091\u0001\"\u0006\b¹\u0001\u0010º\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R.\u0010¾\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010½\u0001\u001a\u0004\u0018\u00010\u00058\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R8\u0010Å\u0001\u001a\t\u0012\u0005\u0012\u00030Ä\u00010\u00022\u000e\u0010³\u0001\u001a\t\u0012\u0005\u0012\u00030Ä\u00010\u00028\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R,\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\t\u0010½\u0001\u001a\u0004\u0018\u00010\u000f8\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\b\u0010\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R\u0018\u0010Í\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R#\u0010Ï\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001f\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bÒ\u0001\u0010Ó\u0001\u0012\u0005\bÔ\u0001\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Ø\u0001"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/MapboxTripSession;", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", MapExtensionsKt.ROUTES_SOURCE, "", "legIndex", "Lcom/mapbox/navigator/SetRoutesReason;", "reason", "Lcom/mapbox/navigation/core/trip/session/NativeSetRouteResult;", "setRouteToNativeNavigator", "(Ljava/util/List;ILcom/mapbox/navigator/SetRoutesReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "reset", "()V", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "locationMatcherResult", "updateLocationMatcherResult", "(Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;)V", "Lcom/mapbox/navigator/NavigationStatus;", "status", "processNativeStatus", "(Lcom/mapbox/navigator/NavigationStatus;)V", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "progress", "", "shouldTriggerBannerInstructionsObserver", "updateRouteProgress", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;Z)V", "triggerVoiceInstructionEvent", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;Lcom/mapbox/navigator/NavigationStatus;)V", "Lkotlin/Function1;", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "action", "checkLatestValidBannerInstructionEvent", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;", "latestInstructionWrapper", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "voiceInstruction", "invalidateLatestInstructions", "(Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;Lcom/mapbox/api/directions/v5/models/VoiceInstructions;)V", "checkBannerInstructionEvent", "currentVoiceInstructions", "checkVoiceInstructionEvent", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/jvm/functions/Function1;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function0;", "func", "updateRouteTransaction", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/mapbox/navigation/core/SetRoutes;", "setRoutes", "(Ljava/util/List;Lcom/mapbox/navigation/core/SetRoutes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/location/Location;", "getRawLocation", "()Landroid/location/Location;", "getRouteProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "getState", "()Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "withTripService", "withReplayEnabled", TtmlNode.START, "(ZZ)V", "isRunningWithForegroundService", "()Z", "stop", "Lcom/mapbox/navigation/core/trip/session/LocationObserver;", "locationObserver", "registerLocationObserver", "(Lcom/mapbox/navigation/core/trip/session/LocationObserver;)V", "unregisterLocationObserver", "unregisterAllLocationObservers", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "routeProgressObserver", "registerRouteProgressObserver", "(Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;)V", "unregisterRouteProgressObserver", "unregisterAllRouteProgressObservers", "Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;", "offRouteObserver", "registerOffRouteObserver", "(Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;)V", "unregisterOffRouteObserver", "unregisterAllOffRouteObservers", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "stateObserver", "registerStateObserver", "(Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;)V", "unregisterStateObserver", "unregisterAllStateObservers", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionsObserver;", "bannerInstructionsObserver", "registerBannerInstructionsObserver", "(Lcom/mapbox/navigation/core/trip/session/BannerInstructionsObserver;)V", "unregisterBannerInstructionsObserver", "unregisterAllBannerInstructionsObservers", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "voiceInstructionsObserver", "registerVoiceInstructionsObserver", "(Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;)V", "unregisterVoiceInstructionsObserver", "unregisterAllVoiceInstructionsObservers", "Lcom/mapbox/navigation/core/trip/session/LegIndexUpdatedCallback;", "callback", "updateLegIndex", "(ILcom/mapbox/navigation/core/trip/session/LegIndexUpdatedCallback;)V", "Lcom/mapbox/navigation/core/trip/session/RoadObjectsOnRouteObserver;", "roadObjectsOnRouteObserver", "registerRoadObjectsOnRouteObserver", "(Lcom/mapbox/navigation/core/trip/session/RoadObjectsOnRouteObserver;)V", "unregisterRoadObjectsOnRouteObserver", "unregisterAllRoadObjectsOnRouteObservers", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;", "eHorizonObserver", "registerEHorizonObserver", "(Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;)V", "unregisterEHorizonObserver", "unregisterAllEHorizonObservers", "Lcom/mapbox/navigator/FallbackVersionsObserver;", "fallbackVersionsObserver", "registerFallbackVersionsObserver", "(Lcom/mapbox/navigator/FallbackVersionsObserver;)V", "unregisterFallbackVersionsObserver", "unregisterAllFallbackVersionsObservers", "Lcom/mapbox/navigation/core/trip/service/TripService;", "tripService", "Lcom/mapbox/navigation/core/trip/service/TripService;", "getTripService", "()Lcom/mapbox/navigation/core/trip/service/TripService;", "Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "tripSessionLocationEngine", "Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManager;", "eHorizonSubscriptionManager", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManager;", "isUpdatingRoute", "Z", "Lkotlinx/coroutines/z1;", "updateLegIndexJob", "Lkotlinx/coroutines/z1;", "primaryRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "getPrimaryRoute$libnavigation_core_release", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "setPrimaryRoute$libnavigation_core_release", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "getPrimaryRoute$libnavigation_core_release$annotations", "Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "locationObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "routeProgressObservers", "offRouteObservers", "stateObservers", "bannerInstructionsObservers", "voiceInstructionsObservers", "roadObjectsOnRouteObservers", "fallbackVersionsObservers", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent;", "bannerInstructionEvent", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent;", "lastVoiceInstruction", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "getLastVoiceInstruction$libnavigation_core_release", "()Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "setLastVoiceInstruction$libnavigation_core_release", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;)V", "getLastVoiceInstruction$libnavigation_core_release$annotations", EasyDriveProp.VALUE, "state", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "setState", "(Lcom/mapbox/navigation/core/trip/session/TripSessionState;)V", "isOffRoute", "setOffRoute", "(Z)V", "rawLocation", "Landroid/location/Location;", "<set-?>", "zLevel", "Ljava/lang/Integer;", "getZLevel", "()Ljava/lang/Integer;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "roadObjects", "Ljava/util/List;", "setRoadObjects", "(Ljava/util/List;)V", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "getLocationMatcherResult", "()Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "com/mapbox/navigation/core/trip/session/MapboxTripSession$nativeFallbackVersionsObserver$1", "nativeFallbackVersionsObserver", "Lcom/mapbox/navigation/core/trip/session/MapboxTripSession$nativeFallbackVersionsObserver$1;", "onRawLocationUpdate", "Lkotlin/jvm/functions/Function1;", "com/mapbox/navigation/core/trip/session/MapboxTripSession$navigatorObserver$1", "navigatorObserver", "Lcom/mapbox/navigation/core/trip/session/MapboxTripSession$navigatorObserver$1;", "getNavigatorObserver$annotations", "<init>", "(Lcom/mapbox/navigation/core/trip/service/TripService;Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManager;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@MainThread
public final class MapboxTripSession implements TripSession {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxTripSession";

    @NotNull
    private final BannerInstructionEvent bannerInstructionEvent;

    @NotNull
    private final CopyOnWriteArraySet<BannerInstructionsObserver> bannerInstructionsObservers;

    @NotNull
    private final EHorizonSubscriptionManager eHorizonSubscriptionManager;

    @NotNull
    private final CopyOnWriteArraySet<FallbackVersionsObserver> fallbackVersionsObservers;
    private boolean isOffRoute;
    private boolean isUpdatingRoute;

    @Nullable
    private VoiceInstructions lastVoiceInstruction;

    @Nullable
    private LocationMatcherResult locationMatcherResult;

    @NotNull
    private final CopyOnWriteArraySet<LocationObserver> locationObservers;

    @NotNull
    private final JobControl mainJobController;

    @NotNull
    private final MapboxTripSession$nativeFallbackVersionsObserver$1 nativeFallbackVersionsObserver;

    @NotNull
    private final MapboxNativeNavigator navigator;

    @NotNull
    private final MapboxTripSession$navigatorObserver$1 navigatorObserver;

    @NotNull
    private final CopyOnWriteArraySet<OffRouteObserver> offRouteObservers;

    @NotNull
    private final Function1<Location, Unit> onRawLocationUpdate;

    @Nullable
    private NavigationRoute primaryRoute;

    @Nullable
    private Location rawLocation;

    @NotNull
    private List<UpcomingRoadObject> roadObjects;

    @NotNull
    private final CopyOnWriteArraySet<RoadObjectsOnRouteObserver> roadObjectsOnRouteObservers;

    @Nullable
    private RouteProgress routeProgress;

    @NotNull
    private final CopyOnWriteArraySet<RouteProgressObserver> routeProgressObservers;

    @NotNull
    private TripSessionState state;

    @NotNull
    private final CopyOnWriteArraySet<TripSessionStateObserver> stateObservers;

    @NotNull
    private final ThreadController threadController;

    @NotNull
    private final TripService tripService;

    @NotNull
    private final TripSessionLocationEngine tripSessionLocationEngine;

    @Nullable
    private z1 updateLegIndexJob;

    @NotNull
    private final CopyOnWriteArraySet<VoiceInstructionsObserver> voiceInstructionsObservers;

    @Nullable
    private Integer zLevel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/MapboxTripSession$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.session.MapboxTripSession$setRouteToNativeNavigator$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.trip.session.MapboxTripSession", f = "MapboxTripSession.kt", i = {0, 0, 0, 0}, l = {186}, m = "setRouteToNativeNavigator", n = {"this", MapExtensionsKt.ROUTES_SOURCE, "this_$iv", "newPrimaryRoute"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C07861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C07861(Continuation<? super C07861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxTripSession.this.setRouteToNativeNavigator(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.session.MapboxTripSession$setRoutes$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.trip.session.MapboxTripSession", f = "MapboxTripSession.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 5, 5, 5}, l = {93, 100, 107, 116, 120, 135}, m = "setRoutes", n = {MapExtensionsKt.ROUTES_SOURCE, "setRoutes", MapExtensionsKt.ROUTES_SOURCE, "setRoutes", MapExtensionsKt.ROUTES_SOURCE, "setRoutes", MapExtensionsKt.ROUTES_SOURCE, "setRoutes", MapExtensionsKt.ROUTES_SOURCE, "setRoutes", "this", MapExtensionsKt.ROUTES_SOURCE, "setRoutes", "primaryRoute", "lastSavedResultValue"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C07871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C07871(Continuation<? super C07871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxTripSession.this.setRoutes(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.session.MapboxTripSession$updateLegIndex$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.trip.session.MapboxTripSession$updateLegIndex$1", f = "MapboxTripSession.kt", i = {0, 0}, l = {573}, m = "invokeSuspend", n = {"latestInstructionWrapper", "lastVoiceInstruction"}, s = {"L$0", "L$1"})
    static final class C07881 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LegIndexUpdatedCallback $callback;
        final /* synthetic */ int $legIndex;
        final /* synthetic */ Ref.BooleanRef $legIndexUpdated;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07881(Ref.BooleanRef booleanRef, int i7, LegIndexUpdatedCallback legIndexUpdatedCallback, Continuation<? super C07881> continuation) {
            super(2, continuation);
            this.$legIndexUpdated = booleanRef;
            this.$legIndex = i7;
            this.$callback = legIndexUpdatedCallback;
        }

        private static final Function0<String> invokeSuspend$msg(final int i7, final MapboxTripSession mapboxTripSession, final String str, final String str2) {
            return new Function0<String>() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession$updateLegIndex$1$msg$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    StringBuilder sb = new StringBuilder();
                    sb.append("update to new leg ");
                    sb.append(str);
                    sb.append(". Leg index: ");
                    sb.append(i7);
                    sb.append(", route id: ");
                    NavigationRoute primaryRoute = mapboxTripSession.getPrimaryRoute();
                    sb.append((Object) (primaryRoute == null ? null : primaryRoute.getId()));
                    sb.append(" + ");
                    sb.append(str2);
                    return sb.toString();
                }
            };
        }

        static /* synthetic */ Function0 invokeSuspend$msg$default(int i7, MapboxTripSession mapboxTripSession, String str, String str2, int i8, Object obj) {
            if ((i8 & 8) != 0) {
                str2 = "";
            }
            return invokeSuspend$msg(i7, mapboxTripSession, str, str2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxTripSession.this.new C07881(this.$legIndexUpdated, this.$legIndex, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            VoiceInstructions lastVoiceInstruction;
            Ref.BooleanRef booleanRef;
            BannerInstructionEvent.LatestInstructionWrapper latestInstructionWrapper;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    Function0 function0InvokeSuspend$msg$default = invokeSuspend$msg$default(this.$legIndex, MapboxTripSession.this, "started", null, 8, null);
                    if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                        LoggerProviderKt.logD((String) function0InvokeSuspend$msg$default.invoke(), MapboxTripSession.LOG_CATEGORY);
                    }
                    BannerInstructionEvent.LatestInstructionWrapper latestInstructionWrapper2 = MapboxTripSession.this.bannerInstructionEvent.getLatestInstructionWrapper();
                    lastVoiceInstruction = MapboxTripSession.this.getLastVoiceInstruction();
                    Ref.BooleanRef booleanRef2 = this.$legIndexUpdated;
                    MapboxNativeNavigator mapboxNativeNavigator = MapboxTripSession.this.navigator;
                    int i8 = this.$legIndex;
                    this.L$0 = latestInstructionWrapper2;
                    this.L$1 = lastVoiceInstruction;
                    this.L$2 = booleanRef2;
                    this.label = 1;
                    Object objUpdateLegIndex = mapboxNativeNavigator.updateLegIndex(i8, this);
                    if (objUpdateLegIndex == objC) {
                        return objC;
                    }
                    booleanRef = booleanRef2;
                    latestInstructionWrapper = latestInstructionWrapper2;
                    obj = objUpdateLegIndex;
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) this.L$2;
                    lastVoiceInstruction = (VoiceInstructions) this.L$1;
                    latestInstructionWrapper = (BannerInstructionEvent.LatestInstructionWrapper) this.L$0;
                    ResultKt.b(obj);
                }
                booleanRef.f49112b = ((Boolean) obj).booleanValue();
                if (this.$legIndexUpdated.f49112b) {
                    MapboxTripSession.this.invalidateLatestInstructions(latestInstructionWrapper, lastVoiceInstruction);
                }
                Function0<String> function0InvokeSuspend$msg = invokeSuspend$msg(this.$legIndex, MapboxTripSession.this, "finished", "(is leg updated: " + this.$legIndexUpdated.f49112b + "; latestInstructionWrapper: [" + latestInstructionWrapper + "]; lastVoiceInstruction: [" + lastVoiceInstruction + "])");
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                    LoggerProviderKt.logD((String) function0InvokeSuspend$msg.invoke(), MapboxTripSession.LOG_CATEGORY);
                }
                this.$callback.onLegIndexUpdatedCallback(this.$legIndexUpdated.f49112b);
                return Unit.f48771a;
            } catch (Throwable th) {
                this.$callback.onLegIndexUpdatedCallback(this.$legIndexUpdated.f49112b);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07881) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.mapbox.navigation.core.trip.session.MapboxTripSession$nativeFallbackVersionsObserver$1] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.mapbox.navigation.core.trip.session.MapboxTripSession$navigatorObserver$1] */
    public MapboxTripSession(@NotNull TripService tripService, @NotNull TripSessionLocationEngine tripSessionLocationEngine, @NotNull MapboxNativeNavigator navigator, @NotNull ThreadController threadController, @NotNull EHorizonSubscriptionManager eHorizonSubscriptionManager) {
        Intrinsics.j(tripService, "tripService");
        Intrinsics.j(tripSessionLocationEngine, "tripSessionLocationEngine");
        Intrinsics.j(navigator, "navigator");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(eHorizonSubscriptionManager, "eHorizonSubscriptionManager");
        this.tripService = tripService;
        this.tripSessionLocationEngine = tripSessionLocationEngine;
        this.navigator = navigator;
        this.threadController = threadController;
        this.eHorizonSubscriptionManager = eHorizonSubscriptionManager;
        this.mainJobController = threadController.getMainScopeAndRootJob();
        this.locationObservers = new CopyOnWriteArraySet<>();
        this.routeProgressObservers = new CopyOnWriteArraySet<>();
        this.offRouteObservers = new CopyOnWriteArraySet<>();
        this.stateObservers = new CopyOnWriteArraySet<>();
        this.bannerInstructionsObservers = new CopyOnWriteArraySet<>();
        this.voiceInstructionsObservers = new CopyOnWriteArraySet<>();
        this.roadObjectsOnRouteObservers = new CopyOnWriteArraySet<>();
        this.fallbackVersionsObservers = new CopyOnWriteArraySet<>();
        this.bannerInstructionEvent = BannerInstructionEvent.INSTANCE.invoke();
        this.state = TripSessionState.STOPPED;
        this.roadObjects = kotlin.collections.f.k();
        this.nativeFallbackVersionsObserver = new FallbackVersionsObserver() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession$nativeFallbackVersionsObserver$1
            @Override // com.mapbox.navigator.FallbackVersionsObserver
            public void onCanReturnToLatest(@NotNull String version) {
                Intrinsics.j(version, "version");
                l.d(this.this$0.mainJobController.getScope(), null, null, new MapboxTripSession$nativeFallbackVersionsObserver$1$onCanReturnToLatest$1(this.this$0, version, null), 3, null);
            }

            @Override // com.mapbox.navigator.FallbackVersionsObserver
            public void onFallbackVersionsFound(@NotNull List<String> versions) {
                Intrinsics.j(versions, "versions");
                l.d(this.this$0.mainJobController.getScope(), null, null, new MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1(this.this$0, versions, null), 3, null);
            }
        };
        this.onRawLocationUpdate = new Function1<Location, Unit>() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession$onRawLocationUpdate$1

            /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.session.MapboxTripSession$onRawLocationUpdate$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
            @DebugMetadata(c = "com.mapbox.navigation.core.trip.session.MapboxTripSession$onRawLocationUpdate$1$2", f = "MapboxTripSession.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                final /* synthetic */ int $locationHash;
                final /* synthetic */ Location $rawLocation;
                int label;
                final /* synthetic */ MapboxTripSession this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(int i7, MapboxTripSession mapboxTripSession, Location location, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$locationHash = i7;
                    this.this$0 = mapboxTripSession;
                    this.$rawLocation = location;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass2(this.$locationHash, this.this$0, this.$rawLocation, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i7 = this.label;
                    if (i7 == 0) {
                        ResultKt.b(obj);
                        LoggerProviderKt.logD("updateRawLocation; notify navigator for (" + this.$locationHash + ") - start", "MapboxTripSession");
                        MapboxNativeNavigator mapboxNativeNavigator = this.this$0.navigator;
                        FixLocation fixLocation = LocationEx.toFixLocation(this.$rawLocation);
                        this.label = 1;
                        if (mapboxNativeNavigator.updateLocation(fixLocation, this) == objC) {
                            return objC;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    LoggerProviderKt.logD("updateRawLocation; notify navigator for (" + this.$locationHash + ") - end", "MapboxTripSession");
                    return Unit.f48771a;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Location) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Location rawLocation) {
                Intrinsics.j(rawLocation, "rawLocation");
                int iHashCode = rawLocation.hashCode();
                LoggerProviderKt.logD("updateRawLocation; system elapsed time: " + System.nanoTime() + "; location (" + iHashCode + ") elapsed time: " + rawLocation.getElapsedRealtimeNanos(), "MapboxTripSession");
                this.this$0.rawLocation = rawLocation;
                Iterator it = this.this$0.locationObservers.iterator();
                while (it.hasNext()) {
                    ((LocationObserver) it.next()).onNewRawLocation(rawLocation);
                }
                l.d(this.this$0.mainJobController.getScope(), null, p0.UNDISPATCHED, new AnonymousClass2(iHashCode, this.this$0, rawLocation, null), 1, null);
            }
        };
        navigator.setNativeNavigatorRecreationObserver(new NativeNavigatorRecreationObserver() { // from class: com.mapbox.navigation.core.trip.session.a
            @Override // com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver
            public final void onNativeNavigatorRecreated() {
                MapboxTripSession.m2049_init_$lambda17(this.f45242a);
            }
        });
        this.navigatorObserver = new NavigatorObserver() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession$navigatorObserver$1
            @Override // com.mapbox.navigator.NavigatorObserver
            public void onStatus(@NotNull NavigationStatusOrigin origin, @NotNull NavigationStatus status) throws NativeStatusProcessingError {
                Intrinsics.j(origin, "origin");
                Intrinsics.j(status, "status");
                try {
                    this.this$0.processNativeStatus(status);
                } catch (Throwable th) {
                    MapboxTripSession mapboxTripSession = this.this$0;
                    if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Error processing native status update: origin=");
                        sb.append(origin);
                        sb.append(", status=");
                        sb.append(status);
                        sb.append(".\nError: ");
                        sb.append(th);
                        sb.append("\nMapboxTripSession state: isUpdatingRoute=");
                        sb.append(mapboxTripSession.isUpdatingRoute);
                        sb.append(", primaryRoute=");
                        NavigationRoute primaryRoute = mapboxTripSession.getPrimaryRoute();
                        sb.append((Object) (primaryRoute == null ? null : primaryRoute.getId()));
                        LoggerProviderKt.logE(sb.toString(), "MapboxTripSession");
                    }
                    throw new NativeStatusProcessingError(th);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-17, reason: not valid java name */
    public static final void m2049_init_$lambda17(MapboxTripSession this$0) {
        Intrinsics.j(this$0, "this$0");
        if (!this$0.fallbackVersionsObservers.isEmpty()) {
            this$0.navigator.setFallbackVersionsObserver(this$0.nativeFallbackVersionsObserver);
        }
        if (this$0.state == TripSessionState.STARTED) {
            this$0.navigator.addNavigatorObserver(this$0.navigatorObserver);
        }
    }

    private final void checkBannerInstructionEvent(Function1<? super BannerInstructions, Unit> action) {
        BannerInstructions bannerInstructions = this.bannerInstructionEvent.getBannerInstructions();
        if (bannerInstructions != null) {
            action.invoke(bannerInstructions);
        }
    }

    private final void checkLatestValidBannerInstructionEvent(Function1<? super BannerInstructions, Unit> action) {
        BannerInstructions latestBannerInstructions = this.bannerInstructionEvent.getLatestBannerInstructions();
        if (latestBannerInstructions != null) {
            action.invoke(latestBannerInstructions);
        }
    }

    private final void checkVoiceInstructionEvent(VoiceInstructions currentVoiceInstructions, Function1<? super VoiceInstructions, Unit> action) {
        if (currentVoiceInstructions != null) {
            action.invoke(currentVoiceInstructions);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getLastVoiceInstruction$libnavigation_core_release$annotations() {
    }

    private static /* synthetic */ void getNavigatorObserver$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPrimaryRoute$libnavigation_core_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateLatestInstructions(BannerInstructionEvent.LatestInstructionWrapper latestInstructionWrapper, VoiceInstructions voiceInstruction) {
        this.bannerInstructionEvent.invalidateLatestBannerInstructions(latestInstructionWrapper);
        if (Intrinsics.e(this.lastVoiceInstruction, voiceInstruction)) {
            this.lastVoiceInstruction = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processNativeStatus(NavigationStatus status) throws IllegalAccessException, InvocationTargetException {
        boolean zIsOccurring;
        LoggerProviderKt.logD("navigatorObserver#onStatus; fixLocation elapsed time: " + status.getLocation().getMonotonicTimestampNanoseconds() + ", state: " + status.getRouteState(), LOG_CATEGORY);
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD("navigatorObserver#onStatus; banner instruction: [" + status.getBannerInstruction() + "], voice instruction: [" + status.getVoiceInstruction() + ']', LOG_CATEGORY);
        }
        TripStatus tripStatusFrom = NavigatorMapper.getTripStatusFrom(status, this.primaryRoute);
        FixLocation location = tripStatusFrom.getNavigationStatus().getLocation();
        Intrinsics.i(location, "tripStatus.navigationStatus.location");
        Location location2 = LocationEx.toLocation(location);
        List<FixLocation> keyPoints = tripStatusFrom.getNavigationStatus().getKeyPoints();
        Intrinsics.i(keyPoints, "tripStatus.navigationStatus.keyPoints");
        updateLocationMatcherResult(NavigatorMapper.getLocationMatcherResult(tripStatusFrom, location2, LocationEx.toLocations(keyPoints), RoadFactory.INSTANCE.buildRoadObject(tripStatusFrom.getNavigationStatus())));
        this.zLevel = status.getLayer();
        if (this.isUpdatingRoute) {
            LoggerProviderKt.logD("route progress update dropped - updating routes", LOG_CATEGORY);
            return;
        }
        RouteProgress routeProgress = null;
        if (tripStatusFrom.getNavigationStatus().getRouteState() != RouteState.INVALID) {
            BannerInstruction bannerInstruction = tripStatusFrom.getNavigationStatus().getBannerInstruction();
            zIsOccurring = this.bannerInstructionEvent.isOccurring(NavigatorMapper.getCurrentBannerInstructions(tripStatusFrom.getNavigationStatus(), this.primaryRoute), bannerInstruction == null ? null : Integer.valueOf(bannerInstruction.getIndex()));
        } else {
            zIsOccurring = false;
        }
        int iCalculateRemainingWaypoints = TripStatusEx.calculateRemainingWaypoints(tripStatusFrom);
        BannerInstructionEvent.LatestInstructionWrapper latestInstructionWrapper = this.bannerInstructionEvent.getLatestInstructionWrapper();
        RoadObjectFactory roadObjectFactory = RoadObjectFactory.INSTANCE;
        List<UpcomingRoadObject> list = this.roadObjects;
        List<UpcomingRouteAlertUpdate> upcomingRouteAlertUpdates = tripStatusFrom.getNavigationStatus().getUpcomingRouteAlertUpdates();
        Intrinsics.i(upcomingRouteAlertUpdates, "tripStatus.navigationSta…upcomingRouteAlertUpdates");
        List<UpcomingRoadObject> updatedObjectsAhead = roadObjectFactory.getUpdatedObjectsAhead(list, upcomingRouteAlertUpdates);
        NavigationRoute route = tripStatusFrom.getRoute();
        if (route != null) {
            RouteProgress routeProgressFrom = NavigatorMapper.getRouteProgressFrom(route, tripStatusFrom.getNavigationStatus(), iCalculateRemainingWaypoints, latestInstructionWrapper == null ? null : latestInstructionWrapper.getLatestBannerInstructions(), latestInstructionWrapper == null ? null : Integer.valueOf(latestInstructionWrapper.getLatestInstructionIndex()), getLastVoiceInstruction(), updatedObjectsAhead, TripStatusEx.getCurrentLegDestination(tripStatusFrom, route));
            if (routeProgressFrom == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("route progress update dropped - currentPrimaryRoute ID: ");
                NavigationRoute primaryRoute = getPrimaryRoute();
                sb.append((Object) (primaryRoute != null ? primaryRoute.getId() : null));
                sb.append("; currentState: ");
                sb.append(status.getRouteState());
                LoggerProviderKt.logD(sb.toString(), LOG_CATEGORY);
            }
            routeProgress = routeProgressFrom;
        }
        updateRouteProgress(routeProgress, zIsOccurring);
        triggerVoiceInstructionEvent(routeProgress, status);
        setOffRoute(tripStatusFrom.getNavigationStatus().getRouteState() == RouteState.OFF_ROUTE);
    }

    private final void reset() {
        z1 z1Var = this.updateLegIndexJob;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        this.locationMatcherResult = null;
        this.rawLocation = null;
        this.zLevel = null;
        this.routeProgress = null;
        setOffRoute(false);
        this.eHorizonSubscriptionManager.reset();
    }

    private final void setOffRoute(boolean z6) {
        if (this.isOffRoute == z6) {
            return;
        }
        this.isOffRoute = z6;
        Iterator<T> it = this.offRouteObservers.iterator();
        while (it.hasNext()) {
            ((OffRouteObserver) it.next()).onOffRouteStateChanged(z6);
        }
    }

    private final void setRoadObjects(List<UpcomingRoadObject> list) {
        if (Intrinsics.e(this.roadObjects, list)) {
            return;
        }
        this.roadObjects = list;
        Iterator<T> it = this.roadObjectsOnRouteObservers.iterator();
        while (it.hasNext()) {
            ((RoadObjectsOnRouteObserver) it.next()).onNewRoadObjectsOnTheRoute(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object setRouteToNativeNavigator(List<NavigationRoute> list, int i7, SetRoutesReason setRoutesReason, Continuation<? super NativeSetRouteResult> continuation) throws Throwable {
        C07861 c07861;
        final MapboxTripSession mapboxTripSession;
        final List<NavigationRoute> list2;
        final NavigationRoute navigationRoute;
        MapboxTripSession mapboxTripSession2;
        if (continuation instanceof C07861) {
            c07861 = (C07861) continuation;
            int i8 = c07861.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c07861.label = i8 - Integer.MIN_VALUE;
            } else {
                c07861 = new C07861(continuation);
            }
        } else {
            c07861 = new C07861(continuation);
        }
        C07861 c07862 = c07861;
        Object obj = c07862.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i9 = c07862.label;
        if (i9 == 0) {
            ResultKt.b(obj);
            this.isUpdatingRoute = true;
            StringBuilder sb = new StringBuilder();
            sb.append("native routes update (route IDs: ");
            List<NavigationRoute> list3 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((NavigationRoute) it.next()).getId());
            }
            sb.append(arrayList);
            sb.append(") - starting");
            LoggerProviderKt.logD(sb.toString(), LOG_CATEGORY);
            NavigationRoute navigationRoute2 = (NavigationRoute) CollectionsKt___CollectionsKt.i0(list);
            MapboxNativeNavigator mapboxNativeNavigator = this.navigator;
            List<NavigationRoute> listA0 = CollectionsKt___CollectionsKt.a0(list3, 1);
            c07862.L$0 = this;
            c07862.L$1 = list;
            c07862.L$2 = this;
            c07862.L$3 = navigationRoute2;
            c07862.label = 1;
            Object routes = mapboxNativeNavigator.setRoutes(navigationRoute2, i7, listA0, setRoutesReason, c07862);
            if (routes == objC) {
                return objC;
            }
            mapboxTripSession = this;
            list2 = list;
            navigationRoute = navigationRoute2;
            obj = routes;
            mapboxTripSession2 = mapboxTripSession;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            navigationRoute = (NavigationRoute) c07862.L$3;
            mapboxTripSession2 = (MapboxTripSession) c07862.L$2;
            list2 = (List) c07862.L$1;
            mapboxTripSession = (MapboxTripSession) c07862.L$0;
            ResultKt.b(obj);
        }
        NativeSetRouteResult nativeSetRouteResult = (NativeSetRouteResult) ((Expected) obj).onValue(new Expected.Action() { // from class: com.mapbox.navigation.core.trip.session.d
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj2) {
                MapboxTripSession.m2051setRouteToNativeNavigator$lambda13$lambda7(this.f45246a, navigationRoute, (SetRoutesResult) obj2);
            }
        }).mapValue(new Expected.Transformer() { // from class: com.mapbox.navigation.core.trip.session.e
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return MapboxTripSession.m2052setRouteToNativeNavigator$lambda13$lambda8((SetRoutesResult) obj2);
            }
        }).fold(new Expected.Transformer() { // from class: com.mapbox.navigation.core.trip.session.f
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return MapboxTripSession.m2053setRouteToNativeNavigator$lambda13$lambda9((String) obj2);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.core.trip.session.g
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return MapboxTripSession.m2050setRouteToNativeNavigator$lambda13$lambda10(list2, (List) obj2);
            }
        });
        StringBuilder sb2 = new StringBuilder();
        sb2.append("native routes update (route IDs: ");
        List<NavigationRoute> list4 = list2;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list4, 10));
        Iterator<T> it2 = list4.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((NavigationRoute) it2.next()).getId());
        }
        sb2.append(arrayList2);
        sb2.append(") - finished");
        LoggerProviderKt.logD(sb2.toString(), LOG_CATEGORY);
        mapboxTripSession2.isUpdatingRoute = false;
        Intrinsics.i(nativeSetRouteResult, "updateRouteTransaction {…        )\n        }\n    }");
        return nativeSetRouteResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRouteToNativeNavigator$lambda-13$lambda-10, reason: not valid java name */
    public static final NativeSetRouteResult m2050setRouteToNativeNavigator$lambda13$lambda10(List routes, List it) {
        Intrinsics.j(routes, "$routes");
        Intrinsics.j(it, "it");
        return new NativeSetRouteValue(routes, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRouteToNativeNavigator$lambda-13$lambda-7, reason: not valid java name */
    public static final void m2051setRouteToNativeNavigator$lambda13$lambda7(MapboxTripSession this$0, NavigationRoute navigationRoute, SetRoutesResult it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        z1 z1Var = this$0.updateLegIndexJob;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        this$0.setPrimaryRoute$libnavigation_core_release(navigationRoute);
        List<UpcomingRoadObject> upcomingRoadObjects = navigationRoute == null ? null : navigationRoute.getUpcomingRoadObjects();
        if (upcomingRoadObjects == null) {
            upcomingRoadObjects = kotlin.collections.f.k();
        }
        this$0.setRoadObjects(upcomingRoadObjects);
        this$0.setOffRoute(false);
        this$0.invalidateLatestInstructions(this$0.bannerInstructionEvent.getLatestInstructionWrapper(), this$0.getLastVoiceInstruction());
        this$0.routeProgress = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRouteToNativeNavigator$lambda-13$lambda-8, reason: not valid java name */
    public static final List m2052setRouteToNativeNavigator$lambda13$lambda8(SetRoutesResult it) {
        Intrinsics.j(it, "it");
        return it.getAlternatives();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRouteToNativeNavigator$lambda-13$lambda-9, reason: not valid java name */
    public static final NativeSetRouteResult m2053setRouteToNativeNavigator$lambda13$lambda9(String it) {
        Intrinsics.j(it, "it");
        return new NativeSetRouteError(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRoutes$lambda-0, reason: not valid java name */
    public static final NativeSetRouteResult m2054setRoutes$lambda0(String it) {
        Intrinsics.j(it, "it");
        return new NativeSetRouteError(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRoutes$lambda-2, reason: not valid java name */
    public static final NativeSetRouteResult m2055setRoutes$lambda2(NavigationRoute primaryRoute, MapboxTripSession this$0, List routes, List value) {
        Intrinsics.j(primaryRoute, "$primaryRoute");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routes, "$routes");
        Intrinsics.j(value, "value");
        NavigationRoute navigationRouteRefreshNativePeer = NavigationRouteEx.refreshNativePeer(primaryRoute);
        this$0.setPrimaryRoute$libnavigation_core_release(navigationRouteRefreshNativePeer);
        this$0.setRoadObjects(navigationRouteRefreshNativePeer.getUpcomingRoadObjects());
        List listU0 = CollectionsKt___CollectionsKt.U0(CollectionsKt___CollectionsKt.a0(routes, 1));
        listU0.add(0, navigationRouteRefreshNativePeer);
        return new NativeSetRouteValue(listU0, value);
    }

    private static final Function0<String> setRoutes$logMessage(final SetRoutes setRoutes, final List<NavigationRoute> list, final String str) {
        return new Function0<String>() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession$setRoutes$logMessage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("routes update (reason: ");
                sb.append(SetRoutesExKt.mapToReason(setRoutes));
                sb.append(", route IDs: ");
                List<NavigationRoute> list2 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((NavigationRoute) it.next()).getId());
                }
                sb.append(arrayList);
                sb.append(") ");
                sb.append(str);
                return sb.toString();
            }
        };
    }

    private final void setState(TripSessionState tripSessionState) {
        if (this.state == tripSessionState) {
            return;
        }
        this.state = tripSessionState;
        Iterator<T> it = this.stateObservers.iterator();
        while (it.hasNext()) {
            ((TripSessionStateObserver) it.next()).onSessionStateChanged(tripSessionState);
        }
    }

    private final void triggerVoiceInstructionEvent(RouteProgress progress, NavigationStatus status) {
        VoiceInstructions voiceInstructions = progress == null ? null : progress.getVoiceInstructions();
        boolean z6 = status.getVoiceInstruction() != null;
        if (voiceInstructions == null || !z6) {
            return;
        }
        Iterator<T> it = this.voiceInstructionsObservers.iterator();
        while (it.hasNext()) {
            ((VoiceInstructionsObserver) it.next()).onNewVoiceInstructions(voiceInstructions);
        }
        this.lastVoiceInstruction = progress.getVoiceInstructions();
    }

    private final void updateLocationMatcherResult(LocationMatcherResult locationMatcherResult) {
        this.locationMatcherResult = locationMatcherResult;
        Iterator<T> it = this.locationObservers.iterator();
        while (it.hasNext()) {
            ((LocationObserver) it.next()).onNewLocationMatcherResult(locationMatcherResult);
        }
    }

    private final void updateRouteProgress(RouteProgress progress, boolean shouldTriggerBannerInstructionsObserver) {
        this.routeProgress = progress;
        getTripService().updateNotification(TripNotificationStateFactory.INSTANCE.buildTripNotificationState(progress));
        if (progress == null) {
            return;
        }
        LoggerProviderKt.logD(Intrinsics.s("dispatching progress update; state: ", progress.getCurrentState()), LOG_CATEGORY);
        Iterator<T> it = this.routeProgressObservers.iterator();
        while (it.hasNext()) {
            ((RouteProgressObserver) it.next()).onRouteProgressChanged(progress);
        }
        if (shouldTriggerBannerInstructionsObserver) {
            checkBannerInstructionEvent(new Function1<BannerInstructions, Unit>() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession$updateRouteProgress$1$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((BannerInstructions) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BannerInstructions bannerInstruction) {
                    Intrinsics.j(bannerInstruction, "bannerInstruction");
                    Iterator it2 = this.this$0.bannerInstructionsObservers.iterator();
                    while (it2.hasNext()) {
                        ((BannerInstructionsObserver) it2.next()).onNewBannerInstructions(bannerInstruction);
                    }
                }
            });
        }
    }

    private final <T> T updateRouteTransaction(Function0<? extends T> func) {
        this.isUpdatingRoute = true;
        T t6 = (T) func.invoke();
        this.isUpdatingRoute = false;
        return t6;
    }

    @Nullable
    /* JADX INFO: renamed from: getLastVoiceInstruction$libnavigation_core_release, reason: from getter */
    public final VoiceInstructions getLastVoiceInstruction() {
        return this.lastVoiceInstruction;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @Nullable
    public LocationMatcherResult getLocationMatcherResult() {
        return this.locationMatcherResult;
    }

    @Nullable
    /* JADX INFO: renamed from: getPrimaryRoute$libnavigation_core_release, reason: from getter */
    public final NavigationRoute getPrimaryRoute() {
        return this.primaryRoute;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @Nullable
    public Location getRawLocation() {
        return this.rawLocation;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @Nullable
    public RouteProgress getRouteProgress() {
        return this.routeProgress;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @NotNull
    public TripSessionState getState() {
        return this.state;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @NotNull
    public TripService getTripService() {
        return this.tripService;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @Nullable
    public Integer getZLevel() {
        return this.zLevel;
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public boolean isRunningWithForegroundService() {
        return getTripService().hasServiceStarted();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerBannerInstructionsObserver(@NotNull final BannerInstructionsObserver bannerInstructionsObserver) {
        Intrinsics.j(bannerInstructionsObserver, "bannerInstructionsObserver");
        this.bannerInstructionsObservers.add(bannerInstructionsObserver);
        checkLatestValidBannerInstructionEvent(new Function1<BannerInstructions, Unit>() { // from class: com.mapbox.navigation.core.trip.session.MapboxTripSession.registerBannerInstructionsObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((BannerInstructions) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull BannerInstructions bannerInstruction) {
                Intrinsics.j(bannerInstruction, "bannerInstruction");
                bannerInstructionsObserver.onNewBannerInstructions(bannerInstruction);
            }
        });
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerEHorizonObserver(@NotNull EHorizonObserver eHorizonObserver) {
        Intrinsics.j(eHorizonObserver, "eHorizonObserver");
        this.eHorizonSubscriptionManager.registerObserver(eHorizonObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerFallbackVersionsObserver(@NotNull FallbackVersionsObserver fallbackVersionsObserver) {
        Intrinsics.j(fallbackVersionsObserver, "fallbackVersionsObserver");
        if (this.fallbackVersionsObservers.isEmpty()) {
            this.navigator.setFallbackVersionsObserver(this.nativeFallbackVersionsObserver);
        }
        this.fallbackVersionsObservers.add(fallbackVersionsObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerLocationObserver(@NotNull LocationObserver locationObserver) {
        Intrinsics.j(locationObserver, "locationObserver");
        this.locationObservers.add(locationObserver);
        Location location = this.rawLocation;
        if (location != null) {
            locationObserver.onNewRawLocation(location);
        }
        LocationMatcherResult locationMatcherResult = getLocationMatcherResult();
        if (locationMatcherResult == null) {
            return;
        }
        locationObserver.onNewLocationMatcherResult(locationMatcherResult);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerOffRouteObserver(@NotNull OffRouteObserver offRouteObserver) {
        Intrinsics.j(offRouteObserver, "offRouteObserver");
        this.offRouteObservers.add(offRouteObserver);
        offRouteObserver.onOffRouteStateChanged(this.isOffRoute);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerRoadObjectsOnRouteObserver(@NotNull RoadObjectsOnRouteObserver roadObjectsOnRouteObserver) {
        Intrinsics.j(roadObjectsOnRouteObserver, "roadObjectsOnRouteObserver");
        this.roadObjectsOnRouteObservers.add(roadObjectsOnRouteObserver);
        roadObjectsOnRouteObserver.onNewRoadObjectsOnTheRoute(this.roadObjects);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerRouteProgressObserver(@NotNull RouteProgressObserver routeProgressObserver) {
        Intrinsics.j(routeProgressObserver, "routeProgressObserver");
        this.routeProgressObservers.add(routeProgressObserver);
        RouteProgress routeProgress = this.routeProgress;
        if (routeProgress == null) {
            return;
        }
        routeProgressObserver.onRouteProgressChanged(routeProgress);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerStateObserver(@NotNull TripSessionStateObserver stateObserver) {
        Intrinsics.j(stateObserver, "stateObserver");
        this.stateObservers.add(stateObserver);
        stateObserver.onSessionStateChanged(this.state);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void registerVoiceInstructionsObserver(@NotNull VoiceInstructionsObserver voiceInstructionsObserver) {
        Intrinsics.j(voiceInstructionsObserver, "voiceInstructionsObserver");
        this.voiceInstructionsObservers.add(voiceInstructionsObserver);
    }

    public final void setLastVoiceInstruction$libnavigation_core_release(@Nullable VoiceInstructions voiceInstructions) {
        this.lastVoiceInstruction = voiceInstructions;
    }

    public final void setPrimaryRoute$libnavigation_core_release(@Nullable NavigationRoute navigationRoute) {
        this.primaryRoute = navigationRoute;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0184  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:0x0241  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x01a2 -> B:63:0x01a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.mapbox.navigation.core.trip.session.TripSession
    @org.jetbrains.annotations.Nullable
    public java.lang.Object setRoutes(@org.jetbrains.annotations.NotNull java.util.List<com.mapbox.navigation.base.route.NavigationRoute> r13, @org.jetbrains.annotations.NotNull com.mapbox.navigation.core.SetRoutes r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.mapbox.navigation.core.trip.session.NativeSetRouteResult> r15) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.core.trip.session.MapboxTripSession.setRoutes(java.util.List, com.mapbox.navigation.core.SetRoutes, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void start(boolean withTripService, boolean withReplayEnabled) {
        TripSessionState tripSessionState = this.state;
        TripSessionState tripSessionState2 = TripSessionState.STARTED;
        if (tripSessionState != tripSessionState2) {
            this.navigator.addNavigatorObserver(this.navigatorObserver);
            this.navigator.startNavigationSession();
            if (withTripService) {
                getTripService().startService();
            }
            setState(tripSessionState2);
        }
        this.tripSessionLocationEngine.startLocationUpdates(withReplayEnabled, this.onRawLocationUpdate);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void stop() {
        TripSessionState tripSessionState = this.state;
        TripSessionState tripSessionState2 = TripSessionState.STOPPED;
        if (tripSessionState == tripSessionState2) {
            return;
        }
        this.navigator.stopNavigationSession();
        this.navigator.removeNavigatorObserver(this.navigatorObserver);
        getTripService().stopService();
        this.tripSessionLocationEngine.stopLocationUpdates();
        f2.f(this.mainJobController.getJob(), null, 1, null);
        reset();
        setState(tripSessionState2);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllBannerInstructionsObservers() {
        this.bannerInstructionsObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllEHorizonObservers() {
        this.eHorizonSubscriptionManager.unregisterAllObservers();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllFallbackVersionsObservers() {
        this.fallbackVersionsObservers.clear();
        this.navigator.setFallbackVersionsObserver(null);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllLocationObservers() {
        this.locationObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllOffRouteObservers() {
        this.offRouteObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllRoadObjectsOnRouteObservers() {
        this.roadObjectsOnRouteObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllRouteProgressObservers() {
        this.routeProgressObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllStateObservers() {
        this.stateObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterAllVoiceInstructionsObservers() {
        this.voiceInstructionsObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterBannerInstructionsObserver(@NotNull BannerInstructionsObserver bannerInstructionsObserver) {
        Intrinsics.j(bannerInstructionsObserver, "bannerInstructionsObserver");
        this.bannerInstructionsObservers.remove(bannerInstructionsObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterEHorizonObserver(@NotNull EHorizonObserver eHorizonObserver) {
        Intrinsics.j(eHorizonObserver, "eHorizonObserver");
        this.eHorizonSubscriptionManager.unregisterObserver(eHorizonObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterFallbackVersionsObserver(@NotNull FallbackVersionsObserver fallbackVersionsObserver) {
        Intrinsics.j(fallbackVersionsObserver, "fallbackVersionsObserver");
        this.fallbackVersionsObservers.remove(fallbackVersionsObserver);
        if (this.fallbackVersionsObservers.isEmpty()) {
            this.navigator.setFallbackVersionsObserver(null);
        }
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterLocationObserver(@NotNull LocationObserver locationObserver) {
        Intrinsics.j(locationObserver, "locationObserver");
        this.locationObservers.remove(locationObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterOffRouteObserver(@NotNull OffRouteObserver offRouteObserver) {
        Intrinsics.j(offRouteObserver, "offRouteObserver");
        this.offRouteObservers.remove(offRouteObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterRoadObjectsOnRouteObserver(@NotNull RoadObjectsOnRouteObserver roadObjectsOnRouteObserver) {
        Intrinsics.j(roadObjectsOnRouteObserver, "roadObjectsOnRouteObserver");
        this.roadObjectsOnRouteObservers.remove(roadObjectsOnRouteObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterRouteProgressObserver(@NotNull RouteProgressObserver routeProgressObserver) {
        Intrinsics.j(routeProgressObserver, "routeProgressObserver");
        this.routeProgressObservers.remove(routeProgressObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterStateObserver(@NotNull TripSessionStateObserver stateObserver) {
        Intrinsics.j(stateObserver, "stateObserver");
        this.stateObservers.remove(stateObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void unregisterVoiceInstructionsObserver(@NotNull VoiceInstructionsObserver voiceInstructionsObserver) {
        Intrinsics.j(voiceInstructionsObserver, "voiceInstructionsObserver");
        this.voiceInstructionsObservers.remove(voiceInstructionsObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSession
    public void updateLegIndex(int legIndex, @NotNull LegIndexUpdatedCallback callback) {
        Intrinsics.j(callback, "callback");
        this.updateLegIndexJob = l.d(this.mainJobController.getScope(), null, null, new C07881(new Ref.BooleanRef(), legIndex, callback, null), 3, null);
    }
}
