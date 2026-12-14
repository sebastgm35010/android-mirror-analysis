package com.mapbox.common.movement;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.Logger;
import com.mapbox.common.MovementInfo;
import com.mapbox.common.MovementMode;
import com.mapbox.common.MovementModeProvider;
import com.mapbox.common.location.GoogleLiveTrackingClientKt;
import com.mapbox.common.location.LocationServiceUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0012\b\u0001\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020!2\u0006\u0010\t\u001a\u00020\nH\u0003J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u001cH\u0017J\b\u0010$\u001a\u00020\u001cH\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mapbox/common/movement/GoogleActivityRecognition;", "Lcom/mapbox/common/movement/ActivityRecognitionClient;", "context", "Landroid/content/Context;", "mode", "Lcom/mapbox/common/movement/GoogleActivityRecognition$Mode;", "(Landroid/content/Context;Lcom/mapbox/common/movement/GoogleActivityRecognition$Mode;)V", "activityClient", "Lcom/mapbox/common/movement/ProxyGoogleActivityRecognitionClient;", "activityUpdatesIntentFilter", "Landroid/content/IntentFilter;", "activityUpdatesPendingIntent", "Landroid/app/PendingIntent;", "getActivityUpdatesPendingIntent", "()Landroid/app/PendingIntent;", "activityUpdatesPendingIntent$delegate", "Lkotlin/Lazy;", "broadcast", "com/mapbox/common/movement/GoogleActivityRecognition$broadcast$1", "Lcom/mapbox/common/movement/GoogleActivityRecognition$broadcast$1;", "isSubscribed", "", "observers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/common/movement/ActivityRecognitionClient$Observer;", "activityRecognitionPermissionName", "", "addObserver", "", "observer", "hasActivityRecognitionPermission", "isPlatformActivityRecognitionAvailable", "registerReceiverCompat", "Landroid/content/BroadcastReceiver;", "removeObserver", TtmlNode.START, "stop", "Companion", "Mode", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class GoogleActivityRecognition implements ActivityRecognitionClient {
    private static final long ACTIVITY_DETECTION_INTERVAL_MILLIS = 1000;

    @NotNull
    public static final String ACTIVITY_UPDATES_ACTION = "com.mapbox.common.movement.action.ACTIVITY_RECOGNITION_UPDATES";
    private static final int ACTIVITY_UPDATES_CODE = 1000;
    private static final int RECEIVER_EXPORTED = 2;

    @NotNull
    public static final String TAG = "ActivityRecognitionObserver";
    private static final int TRANSITION_API_CONFIDENCE_SCORE = 85;

    @NotNull
    private final ProxyGoogleActivityRecognitionClient activityClient;

    @NotNull
    private final IntentFilter activityUpdatesIntentFilter;

    /* JADX INFO: renamed from: activityUpdatesPendingIntent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityUpdatesPendingIntent;

    @NotNull
    private final GoogleActivityRecognition$broadcast$1 broadcast;

    @NotNull
    private final Context context;
    private boolean isSubscribed;

    @NotNull
    private final Mode mode;

    @NotNull
    private final CopyOnWriteArrayList<ActivityRecognitionClient.Observer> observers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<List<ActivityTransition>> TRANSITION_API_MONITORING_TYPES$delegate = LazyKt__LazyJVMKt.b(new Function0<List<? extends ActivityTransition>>() { // from class: com.mapbox.common.movement.GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<ActivityTransition> invoke() {
            List listN = f.n(0, 2, 8, 7, 1, 3);
            ArrayList arrayList = new ArrayList(g.v(listN, 10));
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                arrayList.add(new ActivityTransition.Builder().setActivityType(((Number) it.next()).intValue()).setActivityTransition(0).build());
            }
            return arrayList;
        }
    });

    @NotNull
    public static final String GOOGLE_ACTIVITY_RECOGNITION_CLIENT = "com.google.android.gms.location.ActivityRecognitionClient";
    private static boolean googlePlayActivityRecognitionBundled = LocationServiceUtilsKt.isOnClasspath(GOOGLE_ACTIVITY_RECOGNITION_CLIENT);

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\r\u0010\u001f\u001a\u00020\u0016H\u0000¢\u0006\u0002\b J\u001a\u0010!\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%H\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010&2\b\b\u0002\u0010$\u001a\u00020%H\u0002J&\u0010'\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)*\b\u0012\u0004\u0012\u0002H)0(2\u0006\u0010*\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/mapbox/common/movement/GoogleActivityRecognition$Companion;", "", "()V", "ACTIVITY_DETECTION_INTERVAL_MILLIS", "", "ACTIVITY_UPDATES_ACTION", "", "getACTIVITY_UPDATES_ACTION$annotations", "ACTIVITY_UPDATES_CODE", "", "GOOGLE_ACTIVITY_RECOGNITION_CLIENT", "RECEIVER_EXPORTED", "TAG", "TRANSITION_API_CONFIDENCE_SCORE", "TRANSITION_API_MONITORING_TYPES", "", "Lcom/google/android/gms/location/ActivityTransition;", "getTRANSITION_API_MONITORING_TYPES", "()Ljava/util/List;", "TRANSITION_API_MONITORING_TYPES$delegate", "Lkotlin/Lazy;", "googlePlayActivityRecognitionBundled", "", "getGooglePlayActivityRecognitionBundled$common_release$annotations", "getGooglePlayActivityRecognitionBundled$common_release", "()Z", "setGooglePlayActivityRecognitionBundled$common_release", "(Z)V", "fromGmsType", "Lcom/mapbox/common/MovementMode;", "activityType", "isAvailable", "isAvailable$common_release", "toMovementInfo", "Lcom/mapbox/common/MovementInfo;", "Lcom/google/android/gms/location/ActivityRecognitionResult;", com.umeng.analytics.pro.f.M, "Lcom/mapbox/common/MovementModeProvider;", "Lcom/google/android/gms/location/ActivityTransitionResult;", "withLogs", "Lcom/google/android/gms/tasks/Task;", ExifInterface.GPS_DIRECTION_TRUE, "name", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MovementMode fromGmsType(int activityType) {
            if (activityType == 0) {
                return MovementMode.IN_VEHICLE;
            }
            if (activityType == 1) {
                return MovementMode.CYCLING;
            }
            if (activityType == 2) {
                return MovementMode.ON_FOOT;
            }
            if (activityType == 3) {
                return MovementMode.STATIONARY;
            }
            if (activityType == 7) {
                return MovementMode.WALKING;
            }
            if (activityType != 8) {
                return null;
            }
            return MovementMode.RUNNING;
        }

        @VisibleForTesting
        public static /* synthetic */ void getACTIVITY_UPDATES_ACTION$annotations() {
        }

        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void getGooglePlayActivityRecognitionBundled$common_release$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<ActivityTransition> getTRANSITION_API_MONITORING_TYPES() {
            return (List) GoogleActivityRecognition.TRANSITION_API_MONITORING_TYPES$delegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        }

        private final MovementInfo toMovementInfo(ActivityTransitionResult activityTransitionResult, MovementModeProvider movementModeProvider) {
            List<ActivityTransitionEvent> transitionEvents;
            MovementMode movementModeFromGmsType;
            if (activityTransitionResult == null || (transitionEvents = activityTransitionResult.getTransitionEvents()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (ActivityTransitionEvent activityTransitionEvent : transitionEvents) {
                Pair pairA = (activityTransitionEvent.getTransitionType() == 0 && (movementModeFromGmsType = GoogleActivityRecognition.INSTANCE.fromGmsType(activityTransitionEvent.getActivityType())) != null) ? TuplesKt.a(movementModeFromGmsType, 85) : null;
                if (pairA != null) {
                    arrayList.add(pairA);
                }
            }
            return new MovementInfo(new HashMap(t.s(arrayList)), movementModeProvider);
        }

        static /* synthetic */ MovementInfo toMovementInfo$default(Companion companion, ActivityTransitionResult activityTransitionResult, MovementModeProvider movementModeProvider, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                movementModeProvider = MovementModeProvider.SYSTEM;
            }
            return companion.toMovementInfo(activityTransitionResult, movementModeProvider);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> Task<T> withLogs(Task<T> task, final String str) {
            Task<T> taskAddOnFailureListener = task.addOnSuccessListener(new OnSuccessListener() { // from class: com.mapbox.common.movement.b
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    GoogleActivityRecognition.Companion.m1815withLogs$lambda6(str, obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.mapbox.common.movement.c
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    GoogleActivityRecognition.Companion.m1816withLogs$lambda7(str, exc);
                }
            });
            Intrinsics.i(taskAddOnFailureListener, "addOnSuccessListener {\n …lure: $it\")\n            }");
            return taskAddOnFailureListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: withLogs$lambda-6, reason: not valid java name */
        public static final void m1815withLogs$lambda6(String name, Object obj) {
            Intrinsics.j(name, "$name");
            Logger.d(GoogleActivityRecognition.TAG, Intrinsics.s(name, " success"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: withLogs$lambda-7, reason: not valid java name */
        public static final void m1816withLogs$lambda7(String name, Exception it) {
            Intrinsics.j(name, "$name");
            Intrinsics.j(it, "it");
            Logger.d(GoogleActivityRecognition.TAG, name + " failure: " + it);
        }

        public final boolean getGooglePlayActivityRecognitionBundled$common_release() {
            return GoogleActivityRecognition.googlePlayActivityRecognitionBundled;
        }

        public final boolean isAvailable$common_release() {
            return LocationServiceUtilsKt.getGooglePlayServicesBundled() && getGooglePlayActivityRecognitionBundled$common_release() && ProxyGoogleActivityRecognitionClient.INSTANCE.getAvailable$common_release() && GoogleLiveTrackingClientKt.getGooglePlayServicesHelper().isGooglePlayServicesReady();
        }

        public final void setGooglePlayActivityRecognitionBundled$common_release(boolean z6) {
            GoogleActivityRecognition.googlePlayActivityRecognitionBundled = z6;
        }

        private Companion() {
        }

        static /* synthetic */ MovementInfo toMovementInfo$default(Companion companion, ActivityRecognitionResult activityRecognitionResult, MovementModeProvider movementModeProvider, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                movementModeProvider = MovementModeProvider.SYSTEM;
            }
            return companion.toMovementInfo(activityRecognitionResult, movementModeProvider);
        }

        private final MovementInfo toMovementInfo(ActivityRecognitionResult activityRecognitionResult, MovementModeProvider movementModeProvider) {
            List<DetectedActivity> probableActivities;
            if (activityRecognitionResult == null || (probableActivities = activityRecognitionResult.getProbableActivities()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (DetectedActivity detectedActivity : probableActivities) {
                MovementMode movementModeFromGmsType = GoogleActivityRecognition.INSTANCE.fromGmsType(detectedActivity.getType());
                Pair pairA = movementModeFromGmsType == null ? null : TuplesKt.a(movementModeFromGmsType, Integer.valueOf(detectedActivity.getConfidence()));
                if (pairA != null) {
                    arrayList.add(pairA);
                }
            }
            return new MovementInfo(new HashMap(t.s(arrayList)), movementModeProvider);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/common/movement/GoogleActivityRecognition$Mode;", "", "(Ljava/lang/String;I)V", "TRANSITION_API", "SAMPLING_API", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Mode {
        TRANSITION_API,
        SAMPLING_API
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            iArr[Mode.TRANSITION_API.ordinal()] = 1;
            iArr[Mode.SAMPLING_API.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.mapbox.common.movement.GoogleActivityRecognition$broadcast$1] */
    public GoogleActivityRecognition(@NotNull Context context, @NotNull Mode mode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(mode, "mode");
        this.context = context;
        this.mode = mode;
        this.observers = new CopyOnWriteArrayList<>();
        this.activityClient = new ProxyGoogleActivityRecognitionClient(context);
        this.activityUpdatesIntentFilter = new IntentFilter(ACTIVITY_UPDATES_ACTION);
        this.activityUpdatesPendingIntent = LazyKt__LazyJVMKt.b(new Function0<PendingIntent>() { // from class: com.mapbox.common.movement.GoogleActivityRecognition$activityUpdatesPendingIntent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PendingIntent invoke() {
                int i7 = BuildCompat.isAtLeastS() ? 167772160 : 134217728;
                Intent intent = new Intent(GoogleActivityRecognition.ACTIVITY_UPDATES_ACTION);
                intent.setPackage(this.this$0.context.getPackageName());
                return PendingIntent.getBroadcast(this.this$0.context, 1000, intent, i7);
            }
        });
        this.broadcast = new BroadcastReceiver() { // from class: com.mapbox.common.movement.GoogleActivityRecognition$broadcast$1

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[GoogleActivityRecognition.Mode.values().length];
                    iArr[GoogleActivityRecognition.Mode.TRANSITION_API.ordinal()] = 1;
                    iArr[GoogleActivityRecognition.Mode.SAMPLING_API.ordinal()] = 2;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NotNull Context context2, @NotNull Intent intent) {
                MovementInfo movementInfo$default;
                MovementInfo movementInfo$default2;
                Intrinsics.j(context2, "context");
                Intrinsics.j(intent, "intent");
                int i7 = WhenMappings.$EnumSwitchMapping$0[this.this$0.mode.ordinal()];
                if (i7 == 1) {
                    if (ActivityTransitionResult.hasResult(intent)) {
                        Logger.d(GoogleActivityRecognition.TAG, "Activity transition result received");
                        ActivityTransitionResult activityTransitionResultExtractResult = ActivityTransitionResult.extractResult(intent);
                        if (activityTransitionResultExtractResult == null || (movementInfo$default = GoogleActivityRecognition.Companion.toMovementInfo$default(GoogleActivityRecognition.INSTANCE, activityTransitionResultExtractResult, (MovementModeProvider) null, 1, (Object) null)) == null) {
                            return;
                        }
                        Iterator it = this.this$0.observers.iterator();
                        while (it.hasNext()) {
                            ((ActivityRecognitionClient.Observer) it.next()).onMovementInfo(movementInfo$default);
                        }
                        return;
                    }
                    return;
                }
                if (i7 == 2 && ActivityRecognitionResult.hasResult(intent)) {
                    Logger.d(GoogleActivityRecognition.TAG, "Activity recognition result received");
                    ActivityRecognitionResult activityRecognitionResultExtractResult = ActivityRecognitionResult.extractResult(intent);
                    if (activityRecognitionResultExtractResult == null || (movementInfo$default2 = GoogleActivityRecognition.Companion.toMovementInfo$default(GoogleActivityRecognition.INSTANCE, activityRecognitionResultExtractResult, (MovementModeProvider) null, 1, (Object) null)) == null) {
                        return;
                    }
                    Iterator it2 = this.this$0.observers.iterator();
                    while (it2.hasNext()) {
                        ((ActivityRecognitionClient.Observer) it2.next()).onMovementInfo(movementInfo$default2);
                    }
                }
            }
        };
    }

    private final String activityRecognitionPermissionName() {
        return Build.VERSION.SDK_INT >= 29 ? "android.permission.ACTIVITY_RECOGNITION" : "com.google.android.gms.permission.ACTIVITY_RECOGNITION";
    }

    private final PendingIntent getActivityUpdatesPendingIntent() {
        Object obj = this.activityUpdatesPendingIntent.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        Intrinsics.i(obj, "<get-activityUpdatesPendingIntent>(...)");
        return (PendingIntent) obj;
    }

    private final boolean hasActivityRecognitionPermission() {
        return ContextCompat.checkSelfPermission(this.context, activityRecognitionPermissionName()) == 0;
    }

    @SuppressLint({"WrongConstant"})
    private final void registerReceiverCompat(BroadcastReceiver broadcast, IntentFilter activityUpdatesIntentFilter) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.context.registerReceiver(broadcast, activityUpdatesIntentFilter, 2);
        } else {
            this.context.registerReceiver(broadcast, activityUpdatesIntentFilter);
        }
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void addObserver(@NotNull ActivityRecognitionClient.Observer observer) {
        Intrinsics.j(observer, "observer");
        this.observers.add(observer);
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public boolean isPlatformActivityRecognitionAvailable() {
        return hasActivityRecognitionPermission();
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void removeObserver(@NotNull ActivityRecognitionClient.Observer observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    @SuppressLint({"MissingPermission"})
    public synchronized void start() {
        try {
            if (!this.isSubscribed && hasActivityRecognitionPermission()) {
                this.isSubscribed = true;
                registerReceiverCompat(this.broadcast, this.activityUpdatesIntentFilter);
                int i7 = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
                if (i7 == 1) {
                    Companion companion = INSTANCE;
                    companion.withLogs(this.activityClient.requestActivityTransitionUpdates(new ActivityTransitionRequest(companion.getTRANSITION_API_MONITORING_TYPES()), getActivityUpdatesPendingIntent()), "requestActivityTransitionUpdates");
                } else if (i7 == 2) {
                    INSTANCE.withLogs(this.activityClient.requestActivityUpdates(1000L, getActivityUpdatesPendingIntent()), "requestActivityUpdates");
                }
                return;
            }
            Logger.d(TAG, "start() skipped. isSubscribed: " + this.isSubscribed + ", has permission: " + hasActivityRecognitionPermission());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    @SuppressLint({"MissingPermission"})
    public synchronized void stop() {
        try {
            if (this.isSubscribed && hasActivityRecognitionPermission()) {
                this.isSubscribed = false;
                this.context.unregisterReceiver(this.broadcast);
                int i7 = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
                if (i7 == 1) {
                    INSTANCE.withLogs(this.activityClient.removeActivityTransitionUpdates(getActivityUpdatesPendingIntent()), "removeActivityTransitionUpdates");
                } else if (i7 == 2) {
                    INSTANCE.withLogs(this.activityClient.removeActivityUpdates(getActivityUpdatesPendingIntent()), "removeActivityUpdates");
                }
                return;
            }
            Logger.d(TAG, "stop() skipped. isSubscribed: " + this.isSubscribed + ", has permission: " + hasActivityRecognitionPermission());
        } catch (Throwable th) {
            throw th;
        }
    }

    public /* synthetic */ GoogleActivityRecognition(Context context, Mode mode, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? Mode.TRANSITION_API : mode);
    }
}
