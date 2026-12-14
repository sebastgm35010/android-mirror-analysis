package com.mapbox.navigation.copilot;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.common.UploadOptions;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.PointAsCoordinatesTypeAdapter;
import com.mapbox.navigation.base.options.DeviceType;
import com.mapbox.navigation.base.options.EventsAppMetadata;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.copilot.internal.CopilotMetadata;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.arrival.ArrivalObserver;
import com.mapbox.navigation.core.history.MapboxHistoryRecorder;
import com.mapbox.navigation.core.history.SaveHistoryCallback;
import com.mapbox.navigation.core.internal.HistoryRecordingSessionState;
import com.mapbox.navigation.core.internal.HistoryRecordingStateChangeObserver;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.internal.lifecycle.CarAppLifecycleOwner;
import com.mapbox.navigation.core.internal.telemetry.TelemetryExKt;
import com.mapbox.navigation.core.internal.telemetry.UserFeedback;
import com.mapbox.navigation.core.internal.telemetry.UserFeedbackCallback;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationApp;
import com.mapbox.navigation.utils.internal.DefaultLifecycleObserver;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0004l\u007f\u0083\u0001\b\u0000\u0018\u0000 \u0090\u00012\u00020\u0001:\u0002\u0090\u0001B\u0011\u0012\u0006\u0010L\u001a\u00020K¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\bJ\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0'H\u0002¢\u0006\u0004\b*\u0010+J#\u0010-\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0,H\u0002¢\u0006\u0004\b-\u0010+J#\u00100\u001a\u00020\u00042\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020!H\u0002¢\u0006\u0004\b4\u00105J#\u00109\u001a\u0002082\u0006\u00106\u001a\u00020(2\u0006\u00107\u001a\u000203H\u0082@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J#\u0010=\u001a\u00020\u00042\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040;H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b?\u0010\fJ\u001f\u0010@\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010\fJ\u001f\u0010A\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\bA\u0010\fJ\u0017\u0010C\u001a\u00020$2\u0006\u0010B\u001a\u00020\u0011H\u0002¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0004¢\u0006\u0004\bE\u0010\bJ\r\u0010F\u001a\u00020\u0004¢\u0006\u0004\bF\u0010\bJ\u0015\u0010I\u001a\u00020\u00042\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010_\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00118\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b_\u0010`\"\u0004\ba\u0010\u0014R\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0016\u0010h\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010fR\u0016\u0010i\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010fR\u0016\u0010j\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010fR\u0016\u0010k\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010fR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010o\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010fR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010s\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010u\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010dR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010y\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010dR\u0014\u0010z\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010tR\u0016\u0010{\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010tR\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u0080\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0082\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010tR\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010\u008c\u0001R\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010V\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0091\u0001"}, d2 = {"Lcom/mapbox/navigation/copilot/MapboxCopilotImpl;", "", "", "type", "", "filterOutActiveGuidance", "(Ljava/lang/String;)V", "pushOnActiveGuidance", "()V", "eventType", "eventJson", "pushHistoryJson", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedback;", "userFeedback", "pushFeedbackEvent", "(Lcom/mapbox/navigation/core/internal/telemetry/UserFeedback;)V", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "historyRecordingSessionState", "startRecordingHistory", "(Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;)V", "format", "Ljava/util/Locale;", "locale", "currentUtcTime", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "Lcom/mapbox/navigation/copilot/EventDTO;", NotificationCompat.CATEGORY_EVENT, "toEventJson", "(Lcom/mapbox/navigation/copilot/EventDTO;)Ljava/lang/String;", "restartRecordingHistory", "uploadHistory", "cancelRecordingHistory", "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "buildNavigationSession", "()Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "", "isAppDebuggable", "()Z", "", "Ljava/io/File;", "historyFiles", "limitTotalHistoryFilesSize", "(Ljava/util/Map;)V", "", "pushHistoryFiles", "historyFile", "drive", "pushHistoryFile", "(Ljava/io/File;Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copilotMetadata", "Lcom/mapbox/navigation/copilot/AttachmentMetadata;", "buildAttachmentMetadata", "(Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;)Lcom/mapbox/navigation/copilot/AttachmentMetadata;", TypedValues.TransitionType.S_FROM, TtmlNode.TAG_METADATA, "Lcom/mapbox/common/UploadOptions;", "buildUploadOptions", "(Ljava/io/File;Lcom/mapbox/navigation/copilot/AttachmentMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "callback", "stopRecording", "(Lkotlin/jvm/functions/Function1;)V", "addActiveGuidance", "pushOnFreeDriveOrActiveGuidance", "pushSearchResults", "state", "isRecordingAllowed", "(Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;)Z", TtmlNode.START, "stop", "Lcom/mapbox/navigation/copilot/HistoryEvent;", "historyEvent", "push", "(Lcom/mapbox/navigation/copilot/HistoryEvent;)V", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController", "Lkotlinx/coroutines/z1;", "initRouteSerializationJob", "Lkotlinx/coroutines/z1;", "", "Lcom/mapbox/navigation/copilot/HistoryEventDTO;", "activeGuidanceHistoryEvents", "Ljava/util/Set;", "Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "copilotHistoryRecorder", "Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", EasyDriveProp.VALUE, "currentHistoryRecordingSessionState", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "setCurrentHistoryRecordingSessionState", "", "startSessionTime", "J", "appSessionId", "Ljava/lang/String;", "driveId", "startedAt", "appUserId", "endedAt", "driveMode", "com/mapbox/navigation/copilot/MapboxCopilotImpl$foregroundBackgroundLifecycleObserver$1", "foregroundBackgroundLifecycleObserver", "Lcom/mapbox/navigation/copilot/MapboxCopilotImpl$foregroundBackgroundLifecycleObserver$1;", "accessToken", "Lcom/mapbox/navigation/base/options/DeviceType;", "deviceType", "Lcom/mapbox/navigation/base/options/DeviceType;", "shouldSendHistoryOnlyWithFeedback", "Z", "maxHistoryFileLengthMilliseconds", "", "maxHistoryFilesPerSession", "I", "maxTotalHistoryFilesSizePerSession", "shouldRecordFreeDriveHistories", "hasFeedback", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "userFeedbackCallback", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "com/mapbox/navigation/copilot/MapboxCopilotImpl$historyRecordingStateChangeObserver$1", "historyRecordingStateChangeObserver", "Lcom/mapbox/navigation/copilot/MapboxCopilotImpl$historyRecordingStateChangeObserver$1;", "arrivedAtFinalDestination", "com/mapbox/navigation/copilot/MapboxCopilotImpl$arrivalObserver$1", "arrivalObserver", "Lcom/mapbox/navigation/copilot/MapboxCopilotImpl$arrivalObserver$1;", "Lkotlin/Function0;", "appLifecycleOwnerCleanupAction", "Lkotlin/jvm/functions/Function0;", "Landroidx/lifecycle/LifecycleOwner;", "appLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "Ljava/util/Map;", "restartRecordingHistoryJob", "<init>", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "Companion", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxCopilotImpl {

    @NotNull
    public static final String GZ = "gz";

    @NotNull
    public static final String LOG_CATEGORY = "MapboxCopilot";

    @NotNull
    public static final String MEDIA_TYPE_ZIP = "application/zip";

    @NotNull
    private static final String PROD_BASE_URL = "https://events.mapbox.com";

    @NotNull
    private static final String STAGING_BASE_URL = "https://api-events-staging.tilestream.net";

    @NotNull
    public static final String ZIP = "zip";

    @NotNull
    private final String accessToken;

    @NotNull
    private final Set<HistoryEventDTO> activeGuidanceHistoryEvents;

    @NotNull
    private final LifecycleOwner appLifecycleOwner;

    @NotNull
    private final Function0<Unit> appLifecycleOwnerCleanupAction;

    @NotNull
    private String appSessionId;

    @NotNull
    private String appUserId;

    @NotNull
    private final MapboxCopilotImpl$arrivalObserver$1 arrivalObserver;
    private boolean arrivedAtFinalDestination;

    @NotNull
    private final MapboxHistoryRecorder copilotHistoryRecorder;

    @NotNull
    private HistoryRecordingSessionState currentHistoryRecordingSessionState;

    @NotNull
    private final DeviceType deviceType;

    @NotNull
    private String driveId;

    @NotNull
    private String driveMode;

    @NotNull
    private String endedAt;

    @NotNull
    private final MapboxCopilotImpl$foregroundBackgroundLifecycleObserver$1 foregroundBackgroundLifecycleObserver;
    private boolean hasFeedback;

    @NotNull
    private final Map<File, CopilotMetadata> historyFiles;

    @NotNull
    private final MapboxCopilotImpl$historyRecordingStateChangeObserver$1 historyRecordingStateChangeObserver;

    @Nullable
    private z1 initRouteSerializationJob;

    /* JADX INFO: renamed from: mainJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobController;

    @NotNull
    private final MapboxNavigation mapboxNavigation;
    private final long maxHistoryFileLengthMilliseconds;
    private final int maxHistoryFilesPerSession;
    private final long maxTotalHistoryFilesSizePerSession;

    @Nullable
    private z1 restartRecordingHistoryJob;
    private final boolean shouldRecordFreeDriveHistories;
    private final boolean shouldSendHistoryOnlyWithFeedback;
    private long startSessionTime;

    @NotNull
    private String startedAt;

    @NotNull
    private final UserFeedbackCallback userFeedbackCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final Gson gson = new GsonBuilder().registerTypeAdapterFactory(DirectionsAdapterFactory.create()).registerTypeAdapter(Point.class, new PointAsCoordinatesTypeAdapter()).create();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/copilot/MapboxCopilotImpl$Companion;", "", "()V", "GZ", "", "LOG_CATEGORY", "MEDIA_TYPE_ZIP", "PROD_BASE_URL", "STAGING_BASE_URL", "ZIP", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson$libnavigation_copilot_release", "()Lcom/google/gson/Gson;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gson getGson$libnavigation_copilot_release() {
            return MapboxCopilotImpl.gson;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceType.values().length];
            iArr[DeviceType.HANDHELD.ordinal()] = 1;
            iArr[DeviceType.AUTOMOBILE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.MapboxCopilotImpl$buildUploadOptions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.copilot.MapboxCopilotImpl", f = "MapboxCopilotImpl.kt", i = {0, 0}, l = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, m = "buildUploadOptions", n = {"this", "metadataList"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxCopilotImpl.this.buildUploadOptions(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.MapboxCopilotImpl$pushHistoryFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.copilot.MapboxCopilotImpl", f = "MapboxCopilotImpl.kt", i = {0, 0, 0}, l = {392}, m = "pushHistoryFile", n = {"this", "drive", TtmlNode.TAG_METADATA}, s = {"L$0", "L$1", "L$2"})
    static final class C07401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C07401(Continuation<? super C07401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxCopilotImpl.this.pushHistoryFile(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.MapboxCopilotImpl$pushHistoryFiles$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.copilot.MapboxCopilotImpl$pushHistoryFiles$1", f = "MapboxCopilotImpl.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
    static final class C07411 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CopilotMetadata $drive;
        final /* synthetic */ File $historyFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07411(File file, CopilotMetadata copilotMetadata, Continuation<? super C07411> continuation) {
            super(2, continuation);
            this.$historyFile = file;
            this.$drive = copilotMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxCopilotImpl.this.new C07411(this.$historyFile, this.$drive, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxCopilotImpl mapboxCopilotImpl = MapboxCopilotImpl.this;
                File file = this.$historyFile;
                CopilotMetadata copilotMetadata = this.$drive;
                this.label = 1;
                if (mapboxCopilotImpl.pushHistoryFile(file, copilotMetadata, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07411) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.MapboxCopilotImpl$startRecordingHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.copilot.MapboxCopilotImpl$startRecordingHistory$1", f = "MapboxCopilotImpl.kt", i = {}, l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED}, m = "invokeSuspend", n = {}, s = {})
    static final class C07421 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C07421(Continuation<? super C07421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxCopilotImpl.this.new C07421(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:12:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.c()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.b(r6)
                goto L29
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.b(r6)
            L1a:
                com.mapbox.navigation.copilot.MapboxCopilotImpl r6 = com.mapbox.navigation.copilot.MapboxCopilotImpl.this
                long r3 = com.mapbox.navigation.copilot.MapboxCopilotImpl.access$getMaxHistoryFileLengthMilliseconds$p(r6)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.x0.a(r3, r5)
                if (r6 != r0) goto L29
                return r0
            L29:
                com.mapbox.navigation.copilot.MapboxCopilotImpl r6 = com.mapbox.navigation.copilot.MapboxCopilotImpl.this
                com.mapbox.navigation.copilot.MapboxCopilotImpl.access$restartRecordingHistory(r6)
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.copilot.MapboxCopilotImpl.C07421.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07421) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [com.mapbox.navigation.copilot.MapboxCopilotImpl$historyRecordingStateChangeObserver$1] */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.mapbox.navigation.copilot.MapboxCopilotImpl$arrivalObserver$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.mapbox.navigation.copilot.MapboxCopilotImpl$foregroundBackgroundLifecycleObserver$1] */
    public MapboxCopilotImpl(@NotNull MapboxNavigation mapboxNavigation) {
        String sessionId;
        LifecycleOwner lifecycleOwner;
        String userId;
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.mapboxNavigation = mapboxNavigation;
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
        this.activeGuidanceHistoryEvents = new LinkedHashSet();
        this.copilotHistoryRecorder = MapboxNavigationExtensions.retrieveCopilotHistoryRecorder(mapboxNavigation);
        this.currentHistoryRecordingSessionState = HistoryRecordingSessionState.Idle.INSTANCE;
        EventsAppMetadata eventsAppMetadata = mapboxNavigation.getNavigationOptions().getEventsAppMetadata();
        String str = "_";
        this.appSessionId = (eventsAppMetadata == null || (sessionId = eventsAppMetadata.getSessionId()) == null) ? "_" : sessionId;
        this.driveId = "_";
        this.startedAt = "";
        EventsAppMetadata eventsAppMetadata2 = mapboxNavigation.getNavigationOptions().getEventsAppMetadata();
        if (eventsAppMetadata2 != null && (userId = eventsAppMetadata2.getUserId()) != null) {
            str = userId;
        }
        this.appUserId = str;
        this.endedAt = "";
        this.driveMode = "";
        this.foregroundBackgroundLifecycleObserver = new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl$foregroundBackgroundLifecycleObserver$1
            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onPause(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                this.this$0.push(GoingToBackgroundEvent.INSTANCE);
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onResume(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                this.this$0.push(GoingToForegroundEvent.INSTANCE);
            }
        };
        String accessToken = mapboxNavigation.getNavigationOptions().getAccessToken();
        this.accessToken = accessToken != null ? accessToken : "";
        this.deviceType = mapboxNavigation.getNavigationOptions().getDeviceProfile().getDeviceType();
        this.shouldSendHistoryOnlyWithFeedback = mapboxNavigation.getNavigationOptions().getCopilotOptions().getShouldSendHistoryOnlyWithFeedback();
        this.maxHistoryFileLengthMilliseconds = mapboxNavigation.getNavigationOptions().getCopilotOptions().getMaxHistoryFileLengthMillis();
        this.maxHistoryFilesPerSession = mapboxNavigation.getNavigationOptions().getCopilotOptions().getMaxHistoryFilesPerSession();
        this.maxTotalHistoryFilesSizePerSession = mapboxNavigation.getNavigationOptions().getCopilotOptions().getMaxTotalHistoryFilesSizePerSession();
        this.shouldRecordFreeDriveHistories = mapboxNavigation.getNavigationOptions().getCopilotOptions().getShouldRecordFreeDriveHistories();
        this.userFeedbackCallback = new UserFeedbackCallback() { // from class: com.mapbox.navigation.copilot.a
            @Override // com.mapbox.navigation.core.internal.telemetry.UserFeedbackCallback
            public final void onNewUserFeedback(UserFeedback userFeedback) {
                MapboxCopilotImpl.m1979userFeedbackCallback$lambda0(this.f45189a, userFeedback);
            }
        };
        this.historyRecordingStateChangeObserver = new HistoryRecordingStateChangeObserver() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl$historyRecordingStateChangeObserver$1
            @Override // com.mapbox.navigation.core.internal.HistoryRecordingStateChangeObserver
            public void onShouldCancelRecording(@NotNull HistoryRecordingSessionState state) {
                Intrinsics.j(state, "state");
                this.this$0.cancelRecordingHistory();
            }

            @Override // com.mapbox.navigation.core.internal.HistoryRecordingStateChangeObserver
            public void onShouldStartRecording(@NotNull HistoryRecordingSessionState state) {
                Intrinsics.j(state, "state");
                if (this.this$0.isRecordingAllowed(state)) {
                    this.this$0.startRecordingHistory(state);
                }
            }

            @Override // com.mapbox.navigation.core.internal.HistoryRecordingStateChangeObserver
            public void onShouldStopRecording(@NotNull HistoryRecordingSessionState state) {
                Intrinsics.j(state, "state");
                this.this$0.uploadHistory();
            }
        };
        this.arrivalObserver = new ArrivalObserver() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl$arrivalObserver$1
            @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
            public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
                Intrinsics.j(routeProgress, "routeProgress");
                this.this$0.arrivedAtFinalDestination = true;
            }

            @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
            public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
                Intrinsics.j(routeLegProgress, "routeLegProgress");
            }

            @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
            public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
                Intrinsics.j(routeProgress, "routeProgress");
            }
        };
        if (MapboxNavigationApp.isSetup()) {
            this.appLifecycleOwnerCleanupAction = new Function0<Unit>() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl$appLifecycleOwner$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1980invoke() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1980invoke();
                    return Unit.f48771a;
                }
            };
            lifecycleOwner = MapboxNavigationApp.getLifecycleOwner();
        } else {
            final CarAppLifecycleOwner carAppLifecycleOwner = new CarAppLifecycleOwner();
            final Application application = (Application) mapboxNavigation.getNavigationOptions().getApplicationContext();
            carAppLifecycleOwner.attachAllActivities(application);
            this.appLifecycleOwnerCleanupAction = new Function0<Unit>() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl$appLifecycleOwner$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1981invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1981invoke() {
                    carAppLifecycleOwner.detachAllActivities(application);
                }
            };
            Unit unit = Unit.f48771a;
            lifecycleOwner = carAppLifecycleOwner;
        }
        this.appLifecycleOwner = lifecycleOwner;
        this.historyFiles = new LinkedHashMap();
    }

    private final void addActiveGuidance(String eventType, String eventJson) {
        this.activeGuidanceHistoryEvents.add(new HistoryEventDTO(eventType, eventJson));
    }

    private final AttachmentMetadata buildAttachmentMetadata(CopilotMetadata copilotMetadata) {
        HistoryAttachmentsUtils historyAttachmentsUtils = HistoryAttachmentsUtils.INSTANCE;
        return new AttachmentMetadata(historyAttachmentsUtils.generateFilename(copilotMetadata), copilotMetadata.getStartedAt(), "", GZ, ZIP, historyAttachmentsUtils.generateSessionId(copilotMetadata, historyAttachmentsUtils.retrieveOwnerFrom(this.accessToken)), null, null, null, 448, null);
    }

    private final CopilotMetadata buildNavigationSession() {
        Context applicationContext = this.mapboxNavigation.getNavigationOptions().getApplicationContext();
        String str = isAppDebuggable() ? "mbx-debug" : "mbx-prod";
        String str2 = this.driveMode;
        String str3 = this.driveId;
        String str4 = this.startedAt;
        String str5 = this.endedAt;
        HistoryAttachmentsUtils historyAttachmentsUtils = HistoryAttachmentsUtils.INSTANCE;
        String strRetrieveNavSdkVersion = historyAttachmentsUtils.retrieveNavSdkVersion();
        String strRetrieveNavNativeSdkVersion = historyAttachmentsUtils.retrieveNavNativeSdkVersion();
        String str6 = applicationContext.getPackageManager().getPackageInfo(this.mapboxNavigation.getNavigationOptions().getApplicationContext().getPackageName(), 0).versionName;
        Intrinsics.i(str6, "context.packageManager.g…            ).versionName");
        return new CopilotMetadata(str, str2, str3, str4, str5, strRetrieveNavSdkVersion, strRetrieveNavNativeSdkVersion, str6, this.appUserId, this.appSessionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object buildUploadOptions(File file, AttachmentMetadata attachmentMetadata, Continuation<? super UploadOptions> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MapboxCopilotImpl mapboxCopilotImpl;
        ArrayList arrayList;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(obj);
            ArrayList arrayListG = f.g(attachmentMetadata);
            HistoryAttachmentsUtils historyAttachmentsUtils = HistoryAttachmentsUtils.INSTANCE;
            String name = attachmentMetadata.getName();
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = arrayListG;
            anonymousClass1.label = 1;
            Object objCopyToAndRemove = historyAttachmentsUtils.copyToAndRemove(file, name, anonymousClass1);
            if (objCopyToAndRemove == objC) {
                return objC;
            }
            mapboxCopilotImpl = this;
            obj = objCopyToAndRemove;
            arrayList = arrayListG;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (ArrayList) anonymousClass1.L$1;
            mapboxCopilotImpl = (MapboxCopilotImpl) anonymousClass1.L$0;
            ResultKt.b(obj);
        }
        return new UploadOptions(((File) obj).getAbsolutePath(), (HistoryAttachmentsUtils.INSTANCE.retrieveIsDebug() ? STAGING_BASE_URL : PROD_BASE_URL) + "/attachments/v1?access_token=" + mapboxCopilotImpl.accessToken, new HashMap(), gson.toJson(arrayList), MEDIA_TYPE_ZIP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelRecordingHistory() {
        Iterator<File> it = this.historyFiles.keySet().iterator();
        while (it.hasNext()) {
            HistoryAttachmentsUtils.INSTANCE.delete(it.next());
        }
        stopRecording(new Function1<String, Unit>() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl.cancelRecordingHistory.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull String historyFilePath) {
                Intrinsics.j(historyFilePath, "historyFilePath");
                HistoryAttachmentsUtils.INSTANCE.delete(new File(historyFilePath));
            }
        });
    }

    private final String currentUtcTime(String format, Locale locale) {
        return HistoryAttachmentsUtils.INSTANCE.utcTimeNow(format, locale);
    }

    static /* synthetic */ String currentUtcTime$default(MapboxCopilotImpl mapboxCopilotImpl, String str, Locale US, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
        }
        if ((i7 & 2) != 0) {
            US = Locale.US;
            Intrinsics.i(US, "US");
        }
        return mapboxCopilotImpl.currentUtcTime(str, US);
    }

    private final void filterOutActiveGuidance(String type) {
        int size;
        Set<HistoryEventDTO> set = this.activeGuidanceHistoryEvents;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (Intrinsics.e(((HistoryEventDTO) obj).getType(), type)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 1 || (size = arrayList.size() - 1) <= 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            this.activeGuidanceHistoryEvents.remove(arrayList.get(i7));
            if (i8 >= size) {
                return;
            } else {
                i7 = i8;
            }
        }
    }

    private final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final boolean isAppDebuggable() {
        return (this.mapboxNavigation.getNavigationOptions().getApplicationContext().getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRecordingAllowed(HistoryRecordingSessionState state) {
        return (state instanceof HistoryRecordingSessionState.ActiveGuidance) || ((state instanceof HistoryRecordingSessionState.FreeDrive) && this.shouldRecordFreeDriveHistories);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void limitTotalHistoryFilesSize(Map<File, CopilotMetadata> historyFiles) {
        Iterator<T> it = historyFiles.keySet().iterator();
        long size = 0;
        while (it.hasNext()) {
            size += HistoryAttachmentsUtils.INSTANCE.size((File) it.next());
        }
        while (size > this.maxTotalHistoryFilesSizePerSession) {
            File file = (File) CollectionsKt___CollectionsKt.f0(historyFiles.keySet());
            HistoryAttachmentsUtils historyAttachmentsUtils = HistoryAttachmentsUtils.INSTANCE;
            size -= historyAttachmentsUtils.size(file);
            historyAttachmentsUtils.delete(file);
            historyFiles.remove(file);
        }
    }

    private final void pushFeedbackEvent(UserFeedback userFeedback) {
        double dLatitude = userFeedback.getLocation().latitude();
        double dLongitude = userFeedback.getLocation().longitude();
        String feedbackId = userFeedback.getFeedbackId();
        String feedbackType = userFeedback.getFeedbackType();
        String[] feedbackSubType = userFeedback.getFeedbackSubType();
        Set setS0 = feedbackSubType == null ? null : ArraysKt___ArraysKt.s0(feedbackSubType);
        if (setS0 == null) {
            setS0 = x.e();
        }
        push(new NavFeedbackSubmittedEvent(new NavFeedbackSubmitted(feedbackId, feedbackType, setS0, new HistoryPoint(dLatitude, dLongitude))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object pushHistoryFile(File file, CopilotMetadata copilotMetadata, Continuation<? super Unit> continuation) throws Throwable {
        C07401 c07401;
        MapboxCopilotImpl mapboxCopilotImpl;
        AttachmentMetadata attachmentMetadata;
        if (continuation instanceof C07401) {
            c07401 = (C07401) continuation;
            int i7 = c07401.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c07401.label = i7 - Integer.MIN_VALUE;
            } else {
                c07401 = new C07401(continuation);
            }
        } else {
            c07401 = new C07401(continuation);
        }
        Object obj = c07401.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c07401.label;
        if (i8 == 0) {
            ResultKt.b(obj);
            AttachmentMetadata attachmentMetadataBuildAttachmentMetadata = buildAttachmentMetadata(copilotMetadata);
            c07401.L$0 = this;
            c07401.L$1 = copilotMetadata;
            c07401.L$2 = attachmentMetadataBuildAttachmentMetadata;
            c07401.label = 1;
            Object objBuildUploadOptions = buildUploadOptions(file, attachmentMetadataBuildAttachmentMetadata, c07401);
            if (objBuildUploadOptions == objC) {
                return objC;
            }
            mapboxCopilotImpl = this;
            obj = objBuildUploadOptions;
            attachmentMetadata = attachmentMetadataBuildAttachmentMetadata;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            attachmentMetadata = (AttachmentMetadata) c07401.L$2;
            copilotMetadata = (CopilotMetadata) c07401.L$1;
            mapboxCopilotImpl = (MapboxCopilotImpl) c07401.L$0;
            ResultKt.b(obj);
        }
        HistoryUploadWorker.INSTANCE.uploadHistory(mapboxCopilotImpl.mapboxNavigation.getNavigationOptions().getApplicationContext(), copilotMetadata, (UploadOptions) obj, attachmentMetadata.getSessionId());
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushHistoryFiles(Map<File, CopilotMetadata> historyFiles) {
        for (Map.Entry<File, CopilotMetadata> entry : historyFiles.entrySet()) {
            l.d(getMainJobController().getScope(), null, null, new C07411(entry.getKey(), entry.getValue(), null), 3, null);
        }
    }

    private final void pushHistoryJson(String eventType, String eventJson) {
        this.copilotHistoryRecorder.pushHistory(eventType, eventJson);
    }

    private final void pushOnActiveGuidance() {
        if (this.currentHistoryRecordingSessionState instanceof HistoryRecordingSessionState.ActiveGuidance) {
            for (HistoryEventDTO historyEventDTO : this.activeGuidanceHistoryEvents) {
                pushHistoryJson(historyEventDTO.getType(), historyEventDTO.getJson());
            }
            this.activeGuidanceHistoryEvents.clear();
        }
    }

    private final void pushOnFreeDriveOrActiveGuidance(String eventType, String eventJson) {
        if (isRecordingAllowed(this.currentHistoryRecordingSessionState)) {
            pushHistoryJson(eventType, eventJson);
        }
    }

    private final void pushSearchResults(String eventType, String eventJson) {
        HistoryRecordingSessionState historyRecordingSessionState = this.currentHistoryRecordingSessionState;
        if (historyRecordingSessionState instanceof HistoryRecordingSessionState.ActiveGuidance) {
            return;
        }
        if (!(historyRecordingSessionState instanceof HistoryRecordingSessionState.FreeDrive)) {
            boolean z6 = historyRecordingSessionState instanceof HistoryRecordingSessionState.Idle;
        } else if (this.shouldRecordFreeDriveHistories) {
            pushHistoryJson(eventType, eventJson);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartRecordingHistory() {
        this.endedAt = currentUtcTime$default(this, null, null, 3, null);
        final CopilotMetadata copilotMetadataBuildNavigationSession = buildNavigationSession();
        this.copilotHistoryRecorder.stopRecording(new SaveHistoryCallback() { // from class: com.mapbox.navigation.copilot.b
            @Override // com.mapbox.navigation.core.history.SaveHistoryCallback
            public final void onSaved(String str) {
                MapboxCopilotImpl.m1977restartRecordingHistory$lambda5(this.f45190a, copilotMetadataBuildNavigationSession, str);
            }
        });
        this.copilotHistoryRecorder.startRecording();
        this.startedAt = currentUtcTime$default(this, null, null, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: restartRecordingHistory$lambda-5, reason: not valid java name */
    public static final void m1977restartRecordingHistory$lambda5(MapboxCopilotImpl this$0, CopilotMetadata drive, String str) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(drive, "$drive");
        if (str == null) {
            return;
        }
        this$0.historyFiles.put(new File(str), drive);
        if (this$0.historyFiles.size() == this$0.maxHistoryFilesPerSession) {
            File file = (File) CollectionsKt___CollectionsKt.f0(this$0.historyFiles.keySet());
            HistoryAttachmentsUtils.INSTANCE.delete(file);
            this$0.historyFiles.remove(file);
        }
        this$0.limitTotalHistoryFilesSize(this$0.historyFiles);
    }

    private final void setCurrentHistoryRecordingSessionState(HistoryRecordingSessionState historyRecordingSessionState) {
        if (Intrinsics.e(this.currentHistoryRecordingSessionState, historyRecordingSessionState)) {
            return;
        }
        this.currentHistoryRecordingSessionState = historyRecordingSessionState;
        if (historyRecordingSessionState instanceof HistoryRecordingSessionState.ActiveGuidance) {
            filterOutActiveGuidance("search_results");
            filterOutActiveGuidance(HistoryEventsKt.SEARCH_RESULT_USED_EVENT_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startRecordingHistory(HistoryRecordingSessionState historyRecordingSessionState) {
        String str;
        this.copilotHistoryRecorder.startRecording();
        setCurrentHistoryRecordingSessionState(historyRecordingSessionState);
        this.startSessionTime = SystemClock.elapsedRealtime();
        this.startedAt = currentUtcTime$default(this, null, null, 3, null);
        this.driveId = historyRecordingSessionState.getSessionId();
        if (historyRecordingSessionState instanceof HistoryRecordingSessionState.ActiveGuidance) {
            str = "active-guidance";
        } else {
            if (!(historyRecordingSessionState instanceof HistoryRecordingSessionState.FreeDrive)) {
                throw new IllegalArgumentException("Should not try and track idle state");
            }
            str = "free-drive";
        }
        this.driveMode = str;
        this.mapboxNavigation.registerArrivalObserver(this.arrivalObserver);
        this.restartRecordingHistoryJob = l.d(getMainJobController().getScope(), null, null, new C07421(null), 3, null);
    }

    private final void stopRecording(final Function1<? super String, Unit> callback) {
        z1 z1Var = this.restartRecordingHistoryJob;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        this.restartRecordingHistoryJob = null;
        z1 z1Var2 = this.initRouteSerializationJob;
        if (z1Var2 != null) {
            z1.a.a(z1Var2, null, 1, null);
        }
        this.initRouteSerializationJob = null;
        this.copilotHistoryRecorder.stopRecording(new SaveHistoryCallback() { // from class: com.mapbox.navigation.copilot.c
            @Override // com.mapbox.navigation.core.history.SaveHistoryCallback
            public final void onSaved(String str) {
                MapboxCopilotImpl.m1978stopRecording$lambda7(callback, str);
            }
        });
        this.hasFeedback = false;
        this.mapboxNavigation.unregisterArrivalObserver(this.arrivalObserver);
        this.arrivedAtFinalDestination = false;
        if (this.currentHistoryRecordingSessionState instanceof HistoryRecordingSessionState.ActiveGuidance) {
            this.activeGuidanceHistoryEvents.clear();
        }
        setCurrentHistoryRecordingSessionState(HistoryRecordingSessionState.Idle.INSTANCE);
        this.historyFiles.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: stopRecording$lambda-7, reason: not valid java name */
    public static final void m1978stopRecording$lambda7(Function1 callback, String str) {
        Intrinsics.j(callback, "$callback");
        if (str == null) {
            return;
        }
        callback.invoke(str);
    }

    private final String toEventJson(EventDTO event) {
        String json = gson.toJson(event);
        if (json == null) {
            json = "";
        }
        if (!Intrinsics.e(json, com.google.maps.android.BuildConfig.TRAVIS)) {
            return json;
        }
        throw new IllegalStateException(("The event did not convert to json: " + json + ' ' + event).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadHistory() {
        DriveEndsType driveEndsType;
        if (isRecordingAllowed(this.currentHistoryRecordingSessionState)) {
            if (!this.hasFeedback && this.shouldSendHistoryOnlyWithFeedback) {
                cancelRecordingHistory();
                return;
            }
            this.endedAt = currentUtcTime$default(this, null, null, 3, null);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.startSessionTime;
            pushOnActiveGuidance();
            if (this.arrivedAtFinalDestination) {
                int i7 = WhenMappings.$EnumSwitchMapping$0[this.deviceType.ordinal()];
                if (i7 == 1) {
                    driveEndsType = DriveEndsType.Arrived.INSTANCE;
                } else {
                    if (i7 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    driveEndsType = DriveEndsType.VehicleParked.INSTANCE;
                }
            } else {
                driveEndsType = this.appLifecycleOwner.getViewLifecycleRegistry().getState().isAtLeast(Lifecycle.State.STARTED) ? DriveEndsType.CanceledManually.INSTANCE : DriveEndsType.ApplicationClosed.INSTANCE;
            }
            push(new DriveEndsEvent(new DriveEnds(driveEndsType.getType(), jElapsedRealtime)));
            final CopilotMetadata copilotMetadataBuildNavigationSession = buildNavigationSession();
            final Map mapY = t.y(this.historyFiles);
            stopRecording(new Function1<String, Unit>() { // from class: com.mapbox.navigation.copilot.MapboxCopilotImpl.uploadHistory.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull String historyFilePath) {
                    Intrinsics.j(historyFilePath, "historyFilePath");
                    mapY.put(new File(historyFilePath), copilotMetadataBuildNavigationSession);
                    this.limitTotalHistoryFilesSize(mapY);
                    this.pushHistoryFiles(mapY);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: userFeedbackCallback$lambda-0, reason: not valid java name */
    public static final void m1979userFeedbackCallback$lambda0(MapboxCopilotImpl this$0, UserFeedback userFeedback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(userFeedback, "userFeedback");
        this$0.hasFeedback = true;
        this$0.pushFeedbackEvent(userFeedback);
    }

    public final void push(@NotNull HistoryEvent historyEvent) {
        Intrinsics.j(historyEvent, "historyEvent");
        String snakeCaseEventName = historyEvent.getSnakeCaseEventName();
        String eventJson = toEventJson(historyEvent.getEventDTO());
        if ((historyEvent instanceof DriveEndsEvent) || Intrinsics.e(historyEvent, GoingToBackgroundEvent.INSTANCE) || Intrinsics.e(historyEvent, GoingToForegroundEvent.INSTANCE)) {
            pushHistoryJson(snakeCaseEventName, eventJson);
            return;
        }
        if (historyEvent instanceof NavFeedbackSubmittedEvent) {
            pushOnFreeDriveOrActiveGuidance(snakeCaseEventName, eventJson);
            return;
        }
        if (historyEvent instanceof SearchResultsEvent) {
            addActiveGuidance(snakeCaseEventName, eventJson);
            pushSearchResults(snakeCaseEventName, eventJson);
        } else if (historyEvent instanceof SearchResultUsedEvent) {
            addActiveGuidance(snakeCaseEventName, eventJson);
        }
    }

    public final void start() {
        TelemetryExKt.registerUserFeedbackCallback(this.userFeedbackCallback);
        this.appLifecycleOwner.getViewLifecycleRegistry().addObserver(this.foregroundBackgroundLifecycleObserver);
        MapboxNavigationExtensions.registerHistoryRecordingStateChangeObserver(this.mapboxNavigation, this.historyRecordingStateChangeObserver);
    }

    public final void stop() {
        TelemetryExKt.unregisterUserFeedbackCallback(this.userFeedbackCallback);
        this.appLifecycleOwner.getViewLifecycleRegistry().removeObserver(this.foregroundBackgroundLifecycleObserver);
        this.appLifecycleOwnerCleanupAction.invoke();
        MapboxNavigationExtensions.unregisterHistoryRecordingStateChangeObserver(this.mapboxNavigation, this.historyRecordingStateChangeObserver);
        uploadHistory();
    }
}
