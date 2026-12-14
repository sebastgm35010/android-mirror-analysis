package com.mapbox.navigation.copilot;

import android.content.Context;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpResponseData;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.UploadOptions;
import com.mapbox.common.UploadServiceInterface;
import com.mapbox.common.UploadState;
import com.mapbox.common.UploadStatus;
import com.mapbox.common.UploadStatusCallback;
import com.mapbox.navigation.copilot.internal.CopilotMetadata;
import com.mapbox.navigation.copilot.internal.PushStatus;
import com.mapbox.navigation.copilot.internal.PushStatusObserver;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0011\u0010\u000b\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0002J!\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0013*\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/copilot/HistoryUploadWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "buildNavigationSessionFrom", "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "data", "Landroidx/work/Data;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failure", "", "drive", "success", "uploadHistoryFile", "", "uploadOptions", "Lcom/mapbox/common/UploadOptions;", "(Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;Lcom/mapbox/common/UploadOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSuccessful", "", "(Ljava/lang/Long;)Z", "Companion", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryUploadWorker extends CoroutineWorker {

    @NotNull
    private static final String APP_MODE = "app_mode";

    @NotNull
    private static final String APP_SESSION_ID = "app_session_id";

    @NotNull
    private static final String APP_USER_ID = "app_user_id";

    @NotNull
    private static final String APP_VERSION = "app_version";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long DELAY_IN_SECONDS = 338;

    @NotNull
    private static final String DRIVE_ID = "drive_id";

    @NotNull
    private static final String DRIVE_MODE = "drive_mode";

    @NotNull
    private static final String ENDED_AT = "ended_at";

    @NotNull
    private static final String HISTORY_FILE_PATH = "history_file_path";
    private static final int MAX_RUN_ATTEMPT_COUNT = 8;

    @NotNull
    private static final String NAV_NATIVE_SDK_VERSION = "nav_native_sdk_version";

    @NotNull
    private static final String NAV_SDK_VERSION = "nav_sdk_version";

    @NotNull
    private static final String STARTED_AT = "started_at";

    @NotNull
    private static final String UPLOAD_SESSION_ID = "upload_session_id";

    @NotNull
    private static final String UPLOAD_URL = "upload_url";

    @NotNull
    private final WorkerParameters workerParams;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J&\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/copilot/HistoryUploadWorker$Companion;", "", "()V", "APP_MODE", "", "APP_SESSION_ID", "APP_USER_ID", "APP_VERSION", "DELAY_IN_SECONDS", "", "DRIVE_ID", "DRIVE_MODE", "ENDED_AT", "HISTORY_FILE_PATH", "MAX_RUN_ATTEMPT_COUNT", "", "NAV_NATIVE_SDK_VERSION", "NAV_SDK_VERSION", "STARTED_AT", "UPLOAD_SESSION_ID", "UPLOAD_URL", "buildInputData", "Landroidx/work/Data;", "drive", "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "uploadOptions", "Lcom/mapbox/common/UploadOptions;", "sessionId", "uploadHistory", "", "context", "Landroid/content/Context;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Data buildInputData(CopilotMetadata drive, UploadOptions uploadOptions, String sessionId) throws Throwable {
            Data dataBuild = new Data.Builder().putString(HistoryUploadWorker.HISTORY_FILE_PATH, uploadOptions.getFilePath()).putString(HistoryUploadWorker.APP_MODE, drive.getAppMode()).putString(HistoryUploadWorker.DRIVE_MODE, drive.getDriveMode()).putString(HistoryUploadWorker.DRIVE_ID, drive.getDriveId()).putString(HistoryUploadWorker.STARTED_AT, drive.getStartedAt()).putString(HistoryUploadWorker.ENDED_AT, drive.getEndedAt()).putString(HistoryUploadWorker.NAV_SDK_VERSION, drive.getNavSdkVersion()).putString(HistoryUploadWorker.NAV_NATIVE_SDK_VERSION, drive.getNavNativeSdkVersion()).putString(HistoryUploadWorker.APP_USER_ID, drive.getAppUserId()).putString("app_version", drive.getAppVersion()).putString(HistoryUploadWorker.APP_SESSION_ID, drive.getAppSessionId()).putString(HistoryUploadWorker.UPLOAD_URL, uploadOptions.getUrl()).putString(HistoryUploadWorker.UPLOAD_SESSION_ID, sessionId).build();
            Intrinsics.i(dataBuild, "Builder()\n              …\n                .build()");
            return dataBuild;
        }

        public final void uploadHistory(@NotNull Context context, @NotNull CopilotMetadata drive, @NotNull UploadOptions uploadOptions, @NotNull String sessionId) {
            Intrinsics.j(context, "context");
            Intrinsics.j(drive, "drive");
            Intrinsics.j(uploadOptions, "uploadOptions");
            Intrinsics.j(sessionId, "sessionId");
            OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(HistoryUploadWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, HistoryUploadWorker.DELAY_IN_SECONDS, TimeUnit.SECONDS).setInputData(buildInputData(drive, uploadOptions, sessionId)).build();
            Intrinsics.i(oneTimeWorkRequestBuild, "OneTimeWorkRequestBuilde…\n                .build()");
            WorkManager.getInstance(context).beginWith(oneTimeWorkRequestBuild).enqueue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.HistoryUploadWorker$doWork$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.copilot.HistoryUploadWorker", f = "HistoryUploadWorker.kt", i = {}, l = {43}, m = "doWork", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return HistoryUploadWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.HistoryUploadWorker$doWork$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Landroidx/work/ListenableWorker$Result;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Landroidx/work/ListenableWorker$Result;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.copilot.HistoryUploadWorker$doWork$2", f = "HistoryUploadWorker.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"file"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super ListenableWorker.Result>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HistoryUploadWorker.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objUploadHistoryFile;
            File file;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                HistoryUploadWorker historyUploadWorker = HistoryUploadWorker.this;
                Data inputData = historyUploadWorker.workerParams.getInputData();
                Intrinsics.i(inputData, "workerParams.inputData");
                CopilotMetadata copilotMetadataBuildNavigationSessionFrom = historyUploadWorker.buildNavigationSessionFrom(inputData);
                String string = HistoryUploadWorker.this.workerParams.getInputData().getString(HistoryUploadWorker.HISTORY_FILE_PATH);
                Intrinsics.g(string);
                Intrinsics.i(string, "workerParams.inputData.g…ring(HISTORY_FILE_PATH)!!");
                File file2 = new File(string);
                String string2 = HistoryUploadWorker.this.workerParams.getInputData().getString(HistoryUploadWorker.STARTED_AT);
                Intrinsics.g(string2);
                Intrinsics.i(string2, "workerParams.inputData.getString(STARTED_AT)!!");
                String string3 = HistoryUploadWorker.this.workerParams.getInputData().getString(HistoryUploadWorker.UPLOAD_SESSION_ID);
                Intrinsics.g(string3);
                Intrinsics.i(string3, "workerParams.inputData.g…ring(UPLOAD_SESSION_ID)!!");
                String name = file2.getName();
                Intrinsics.i(name, "file.name");
                ArrayList arrayListG = f.g(new AttachmentMetadata(name, string2, "", MapboxCopilotImpl.GZ, MapboxCopilotImpl.ZIP, string3, null, null, null, 448, null));
                String string4 = HistoryUploadWorker.this.workerParams.getInputData().getString(HistoryUploadWorker.UPLOAD_URL);
                Intrinsics.g(string4);
                Intrinsics.i(string4, "workerParams.inputData.getString(UPLOAD_URL)!!");
                UploadOptions uploadOptions = new UploadOptions(file2.getAbsolutePath(), string4, new HashMap(), MapboxCopilotImpl.INSTANCE.getGson$libnavigation_copilot_release().toJson(arrayListG), MapboxCopilotImpl.MEDIA_TYPE_ZIP);
                HistoryUploadWorker historyUploadWorker2 = HistoryUploadWorker.this;
                this.L$0 = file2;
                this.label = 1;
                objUploadHistoryFile = historyUploadWorker2.uploadHistoryFile(copilotMetadataBuildNavigationSessionFrom, uploadOptions, this);
                if (objUploadHistoryFile == objC) {
                    return objC;
                }
                file = file2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) this.L$0;
                ResultKt.b(obj);
                objUploadHistoryFile = obj;
            }
            if (((Boolean) objUploadHistoryFile).booleanValue()) {
                LoggerProviderKt.logD("Result.success()", MapboxCopilotImpl.LOG_CATEGORY);
                HistoryAttachmentsUtils.INSTANCE.delete(file);
                return ListenableWorker.Result.success();
            }
            if (HistoryUploadWorker.this.getRunAttemptCount() < 8) {
                LoggerProviderKt.logD("Result.retry()", MapboxCopilotImpl.LOG_CATEGORY);
                return ListenableWorker.Result.retry();
            }
            LoggerProviderKt.logD("Result.failure()", MapboxCopilotImpl.LOG_CATEGORY);
            HistoryAttachmentsUtils.INSTANCE.delete(file);
            return ListenableWorker.Result.failure();
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super ListenableWorker.Result> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.j(context, "context");
        Intrinsics.j(workerParams, "workerParams");
        this.workerParams = workerParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CopilotMetadata buildNavigationSessionFrom(Data data) {
        String string = data.getString(APP_MODE);
        Intrinsics.g(string);
        Intrinsics.i(string, "data.getString(APP_MODE)!!");
        String string2 = data.getString(DRIVE_MODE);
        Intrinsics.g(string2);
        Intrinsics.i(string2, "data.getString(DRIVE_MODE)!!");
        String string3 = data.getString(DRIVE_ID);
        Intrinsics.g(string3);
        Intrinsics.i(string3, "data.getString(DRIVE_ID)!!");
        String string4 = data.getString(STARTED_AT);
        Intrinsics.g(string4);
        Intrinsics.i(string4, "data.getString(STARTED_AT)!!");
        String string5 = data.getString(ENDED_AT);
        Intrinsics.g(string5);
        Intrinsics.i(string5, "data.getString(ENDED_AT)!!");
        String string6 = data.getString(NAV_SDK_VERSION);
        Intrinsics.g(string6);
        Intrinsics.i(string6, "data.getString(NAV_SDK_VERSION)!!");
        String string7 = data.getString(NAV_NATIVE_SDK_VERSION);
        Intrinsics.g(string7);
        Intrinsics.i(string7, "data.getString(NAV_NATIVE_SDK_VERSION)!!");
        String string8 = data.getString("app_version");
        Intrinsics.g(string8);
        Intrinsics.i(string8, "data.getString(APP_VERSION)!!");
        String string9 = data.getString(APP_USER_ID);
        Intrinsics.g(string9);
        Intrinsics.i(string9, "data.getString(APP_USER_ID)!!");
        String string10 = data.getString(APP_SESSION_ID);
        Intrinsics.g(string10);
        Intrinsics.i(string10, "data.getString(APP_SESSION_ID)!!");
        return new CopilotMetadata(string, string2, string3, string4, string5, string6, string7, string8, string9, string10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failure(CopilotMetadata drive) {
        PushStatus.Failed failed = new PushStatus.Failed(drive);
        Iterator<T> it = MapboxCopilot.INSTANCE.getPushStatusObservers$libnavigation_copilot_release().iterator();
        while (it.hasNext()) {
            ((PushStatusObserver) it.next()).onPushStatusChanged(failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccessful(Long l6) {
        return l6 != null && new LongRange(200L, 299L).o(l6.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void success(CopilotMetadata drive) {
        PushStatus.Success success = new PushStatus.Success(drive);
        Iterator<T> it = MapboxCopilot.INSTANCE.getPushStatusObservers$libnavigation_copilot_release().iterator();
        while (it.hasNext()) {
            ((PushStatusObserver) it.next()).onPushStatusChanged(success);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uploadHistoryFile(final CopilotMetadata copilotMetadata, UploadOptions uploadOptions, Continuation<? super Boolean> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final UploadServiceInterface uploadServiceInterfaceRetrieveUploadServiceInterface = UploadServiceInterfaceFactory.INSTANCE.retrieveUploadServiceInterface();
        final long jUpload = uploadServiceInterfaceRetrieveUploadServiceInterface.upload(uploadOptions, new UploadStatusCallback() { // from class: com.mapbox.navigation.copilot.HistoryUploadWorker$uploadHistoryFile$2$uploadId$1

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[UploadState.values().length];
                    iArr[UploadState.PENDING.ordinal()] = 1;
                    iArr[UploadState.UPLOADING.ordinal()] = 2;
                    iArr[UploadState.FAILED.ordinal()] = 3;
                    iArr[UploadState.FINISHED.ordinal()] = 4;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.mapbox.common.UploadStatusCallback
            public final void run(@NotNull UploadStatus uploadStatus) {
                HttpResponseData value;
                Intrinsics.j(uploadStatus, "uploadStatus");
                int i7 = WhenMappings.$EnumSwitchMapping$0[uploadStatus.getState().ordinal()];
                if (i7 == 1) {
                    LoggerProviderKt.logD("uploadStatus state = PENDING", MapboxCopilotImpl.LOG_CATEGORY);
                    return;
                }
                if (i7 == 2) {
                    LoggerProviderKt.logD("uploadStatus state = UPLOADING", MapboxCopilotImpl.LOG_CATEGORY);
                    LoggerProviderKt.logD(uploadStatus.getTotalSentBytes() + " total sent bytes", MapboxCopilotImpl.LOG_CATEGORY);
                    LoggerProviderKt.logD(uploadStatus.getTotalBytes() + " total bytes", MapboxCopilotImpl.LOG_CATEGORY);
                    return;
                }
                lValueOf = null;
                Long lValueOf = null;
                if (i7 == 3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("uploadStatus state = FAILED error = ");
                    sb.append(uploadStatus.getError());
                    sb.append(" HttpResponseData = ");
                    Expected<HttpRequestError, HttpResponseData> httpResult = uploadStatus.getHttpResult();
                    sb.append(httpResult != null ? httpResult.getValue() : null);
                    LoggerProviderKt.logD(sb.toString(), MapboxCopilotImpl.LOG_CATEGORY);
                    this.this$0.failure(copilotMetadata);
                    qVar.resumeWith(Result.b(Boolean.FALSE));
                    return;
                }
                if (i7 != 4) {
                    return;
                }
                Expected<HttpRequestError, HttpResponseData> httpResult2 = uploadStatus.getHttpResult();
                if (httpResult2 != null && (value = httpResult2.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getCode());
                }
                LoggerProviderKt.logD(Intrinsics.s("uploadStatus state = FINISHED httpResultCode = ", lValueOf), MapboxCopilotImpl.LOG_CATEGORY);
                if (this.this$0.isSuccessful(lValueOf)) {
                    this.this$0.success(copilotMetadata);
                    qVar.resumeWith(Result.b(Boolean.TRUE));
                } else {
                    this.this$0.failure(copilotMetadata);
                    qVar.resumeWith(Result.b(Boolean.FALSE));
                }
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.copilot.HistoryUploadWorker$uploadHistoryFile$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable final Throwable th) {
                uploadServiceInterfaceRetrieveUploadServiceInterface.cancelUpload(jUpload, new ResultCallback() { // from class: com.mapbox.navigation.copilot.HistoryUploadWorker$uploadHistoryFile$2$1.1
                    @Override // com.mapbox.common.ResultCallback
                    public final void run(boolean z6) {
                        Throwable th2 = th;
                        LoggerProviderKt.logD(Intrinsics.s("cancel upload due to ", th2 == null ? null : th2.getMessage()), MapboxCopilotImpl.LOG_CATEGORY);
                    }
                });
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull Continuation<? super ListenableWorker.Result> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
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
        Object objG = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objG);
            j0 j0VarB = d1.b();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            anonymousClass1.label = 1;
            objG = j.g(j0VarB, anonymousClass2, anonymousClass1);
            if (objG == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(objG);
        }
        Intrinsics.i(objG, "override suspend fun doW…        }\n        }\n    }");
        return objG;
    }
}
