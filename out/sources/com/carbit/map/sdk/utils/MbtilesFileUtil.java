package com.carbit.map.sdk.utils;

import android.os.StatFs;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.server.MapResourceUtil;
import com.carbit.map.server.MapResourceUtilKt;
import com.carbit.map.server.MbtilesInfo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadLargeFileListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.s1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010C\u001a\u00020\u0019J5\u0010D\u001a\u00020\u00192\u0006\u0010E\u001a\u00020F2%\b\u0002\u0010G\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u0019\u0018\u00010HJ\u001e\u0010J\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u000bJ\u0010\u0010N\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010\u0004J\u0006\u0010P\u001a\u00020\u000bJ\u0006\u0010Q\u001a\u00020\u0019J\u0006\u0010R\u001a\u00020\u0019Jy\u0010S\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020F2\u0006\u0010T\u001a\u00020F2O\b\u0002\u0010U\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00112\u0010\b\u0002\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010%J\u0012\u0010W\u001a\u00020\u0017*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fRa\u0010\u0010\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dRa\u0010\u001e\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dRa\u0010!\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\"\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R²\u0001\u0010*\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00112M\u0010\n\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u0088\u0001\u00100\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0019\u0018\u00010-28\u0010\n\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0019\u0018\u00010-@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010;\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010@\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?¨\u0006X"}, d2 = {"Lcom/carbit/map/sdk/utils/MbtilesFileUtil;", "", "()V", MbtilesFileUtil.IS_ONLINE_UPDATING, "", MbtilesFileUtil.ONLINE_UPDATE_TYPE, MbtilesFileUtil.ONLINE_UPDATE_URL, MbtilesFileUtil.ONLINE_UPDATING_CUR_SIZE, MbtilesFileUtil.ONLINE_UPDATING_TOTAL_SIZE, "TAG", EasyDriveProp.VALUE, "", "isOnlineUpdating", "()Z", "setOnlineUpdating", "(Z)V", "onLocalContoursProgress", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "curSize", "totalSize", "", "progress", "", "getOnLocalContoursProgress", "()Lkotlin/jvm/functions/Function3;", "setOnLocalContoursProgress", "(Lkotlin/jvm/functions/Function3;)V", "onLocalOsmProgress", "getOnLocalOsmProgress", "setOnLocalOsmProgress", "onLocalTrailProgress", "getOnLocalTrailProgress", "setOnLocalTrailProgress", "onUpdateCompleted", "Lkotlin/Function0;", "getOnUpdateCompleted", "()Lkotlin/jvm/functions/Function0;", "setOnUpdateCompleted", "(Lkotlin/jvm/functions/Function0;)V", "onlineDownloadProgressCallback", "getOnlineDownloadProgressCallback", "setOnlineDownloadProgressCallback", "Lkotlin/Function2;", TtmlNode.START, "pause", "onlineDownloadStateCallback", "getOnlineDownloadStateCallback", "()Lkotlin/jvm/functions/Function2;", "setOnlineDownloadStateCallback", "(Lkotlin/jvm/functions/Function2;)V", "onlineDownloadTask", "Lcom/liulishuo/filedownloader/BaseDownloadTask;", "getOnlineDownloadTask", "()Lcom/liulishuo/filedownloader/BaseDownloadTask;", "setOnlineDownloadTask", "(Lcom/liulishuo/filedownloader/BaseDownloadTask;)V", "onlineUpdateCurSize", "getOnlineUpdateCurSize", "()J", "setOnlineUpdateCurSize", "(J)V", "onlineUpdateTotalSize", "getOnlineUpdateTotalSize", "setOnlineUpdateTotalSize", "cancelDownloadTask", "copy", "file", "Ljava/io/File;", "onError", "Lkotlin/Function1;", NotificationCompat.CATEGORY_MESSAGE, "download", "mapType", "url", "resume", "getTotalSpaceBytes", FileDownloadModel.PATH, "hasDownloadTask", "pauseOrNot", "reDownload", "writeFileFromIS", "srcFile", "progressListener", "completedListener", "percent", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MbtilesFileUtil {

    @NotNull
    public static final MbtilesFileUtil INSTANCE = new MbtilesFileUtil();

    @NotNull
    public static final String IS_ONLINE_UPDATING = "IS_ONLINE_UPDATING";

    @NotNull
    public static final String ONLINE_UPDATE_TYPE = "ONLINE_UPDATE_TYPE";

    @NotNull
    public static final String ONLINE_UPDATE_URL = "ONLINE_UPDATE_URL";

    @NotNull
    public static final String ONLINE_UPDATING_CUR_SIZE = "ONLINE_UPDATING_CUR_SIZE";

    @NotNull
    public static final String ONLINE_UPDATING_TOTAL_SIZE = "ONLINE_UPDATING_TOTAL_SIZE";

    @NotNull
    public static final String TAG = "MbtilesFileUtil";
    private static boolean isOnlineUpdating;

    @Nullable
    private static Function3<? super Long, ? super Long, ? super Integer, Unit> onLocalContoursProgress;

    @Nullable
    private static Function3<? super Long, ? super Long, ? super Integer, Unit> onLocalOsmProgress;

    @Nullable
    private static Function3<? super Long, ? super Long, ? super Integer, Unit> onLocalTrailProgress;

    @Nullable
    private static Function0<Unit> onUpdateCompleted;

    @Nullable
    private static Function3<? super Long, ? super Long, ? super Integer, Unit> onlineDownloadProgressCallback;

    @Nullable
    private static Function2<? super Boolean, ? super Boolean, Unit> onlineDownloadStateCallback;

    @Nullable
    private static BaseDownloadTask onlineDownloadTask;
    private static long onlineUpdateCurSize;
    private static long onlineUpdateTotalSize;

    /* JADX INFO: renamed from: com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $destFile;
        final /* synthetic */ File $file;
        final /* synthetic */ String $maptype;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, File file2, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$destFile = file;
            this.$file = file2;
            this.$maptype = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$destFile, this.$file, this.$maptype, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
            File destFile = this.$destFile;
            Intrinsics.i(destFile, "destFile");
            final File file = this.$file;
            final File file2 = this.$destFile;
            final String str = this.$maptype;
            mbtilesFileUtil.writeFileFromIS(destFile, file, new Function3<Long, Long, Integer, Unit>() { // from class: com.carbit.map.sdk.utils.MbtilesFileUtil.copy.1.1

                /* JADX INFO: renamed from: com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                @DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$1$1", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01061 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ long $curSize;
                    final /* synthetic */ int $progress;
                    final /* synthetic */ long $totalSize;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C01061(long j7, long j8, int i7, Continuation<? super C01061> continuation) {
                        super(2, continuation);
                        this.$curSize = j7;
                        this.$totalSize = j8;
                        this.$progress = i7;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C01061(this.$curSize, this.$totalSize, this.$progress, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        kotlin.coroutines.intrinsics.a.c();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                        Function3<Long, Long, Integer, Unit> onLocalOsmProgress = MbtilesFileUtil.INSTANCE.getOnLocalOsmProgress();
                        if (onLocalOsmProgress != null) {
                            onLocalOsmProgress.invoke(Boxing.e(this.$curSize), Boxing.e(this.$totalSize), Boxing.d(this.$progress));
                        }
                        return Unit.f48771a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                        return ((C01061) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                    }
                }

                /* JADX INFO: renamed from: com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                @DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$1$2", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ long $curSize;
                    final /* synthetic */ int $progress;
                    final /* synthetic */ long $totalSize;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass2(long j7, long j8, int i7, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$curSize = j7;
                        this.$totalSize = j8;
                        this.$progress = i7;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass2(this.$curSize, this.$totalSize, this.$progress, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        kotlin.coroutines.intrinsics.a.c();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                        Function3<Long, Long, Integer, Unit> onLocalContoursProgress = MbtilesFileUtil.INSTANCE.getOnLocalContoursProgress();
                        if (onLocalContoursProgress != null) {
                            onLocalContoursProgress.invoke(Boxing.e(this.$curSize), Boxing.e(this.$totalSize), Boxing.d(this.$progress));
                        }
                        return Unit.f48771a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                    }
                }

                /* JADX INFO: renamed from: com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$1$3, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                @DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$1$3", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ long $curSize;
                    final /* synthetic */ int $progress;
                    final /* synthetic */ long $totalSize;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass3(long j7, long j8, int i7, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.$curSize = j7;
                        this.$totalSize = j8;
                        this.$progress = i7;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass3(this.$curSize, this.$totalSize, this.$progress, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        kotlin.coroutines.intrinsics.a.c();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                        Function3<Long, Long, Integer, Unit> onLocalTrailProgress = MbtilesFileUtil.INSTANCE.getOnLocalTrailProgress();
                        if (onLocalTrailProgress != null) {
                            onLocalTrailProgress.invoke(Boxing.e(this.$curSize), Boxing.e(this.$totalSize), Boxing.d(this.$progress));
                        }
                        return Unit.f48771a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke(((Number) obj2).longValue(), ((Number) obj3).longValue(), ((Number) obj4).intValue());
                    return Unit.f48771a;
                }

                public final void invoke(long j7, long j8, int i7) {
                    if (i7 >= 100) {
                        FileUtils.rename(file2, file.getName());
                    }
                    String str2 = str;
                    if (str2 != null) {
                        int iHashCode = str2.hashCode();
                        if (iHashCode == -567017255) {
                            if (str2.equals("contours")) {
                                l.d(s1.f53158b, d1.c(), null, new AnonymousClass2(j7, j8, i7, null), 2, null);
                            }
                        } else if (iHashCode == 110345) {
                            if (str2.equals("osm")) {
                                l.d(s1.f53158b, d1.c(), null, new C01061(j7, j8, i7, null), 2, null);
                            }
                        } else if (iHashCode == 110621190 && str2.equals(MapExtensionsKt.TRAIL_SOURCE_LAYER)) {
                            l.d(s1.f53158b, d1.c(), null, new AnonymousClass3(j7, j8, i7, null), 2, null);
                        }
                    }
                }
            }, new Function0<Unit>() { // from class: com.carbit.map.sdk.utils.MbtilesFileUtil.copy.1.2

                /* JADX INFO: renamed from: com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$2$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                @DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$copy$1$2$1", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01071 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    int label;

                    C01071(Continuation<? super C01071> continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C01071(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        kotlin.coroutines.intrinsics.a.c();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                        Function0<Unit> onUpdateCompleted = MbtilesFileUtil.INSTANCE.getOnUpdateCompleted();
                        if (onUpdateCompleted != null) {
                            onUpdateCompleted.invoke();
                        }
                        return Unit.f48771a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                        return ((C01071) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1761invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1761invoke() {
                    l.d(o0.a(d1.c()), null, null, new C01071(null), 3, null);
                }
            });
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.utils.MbtilesFileUtil$reDownload$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$reDownload$1", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05421 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mapType;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05421(String str, String str2, Continuation<? super C05421> continuation) {
            super(2, continuation);
            this.$mapType = str;
            this.$url = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05421(this.$mapType, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
            String mapType = this.$mapType;
            Intrinsics.i(mapType, "mapType");
            String url = this.$url;
            Intrinsics.i(url, "url");
            mbtilesFileUtil.download(mapType, url, true);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C05421) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    static {
        FileDownloader.setup(Utils.getApp());
    }

    private MbtilesFileUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void copy$default(MbtilesFileUtil mbtilesFileUtil, File file, Function1 function1, int i7, Object obj) throws Throwable {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        mbtilesFileUtil.copy(file, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean writeFileFromIS$default(MbtilesFileUtil mbtilesFileUtil, File file, File file2, Function3 function3, Function0 function0, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            function3 = null;
        }
        if ((i7 & 8) != 0) {
            function0 = null;
        }
        return mbtilesFileUtil.writeFileFromIS(file, file2, function3, function0);
    }

    public final void cancelDownloadTask() {
        setOnlineUpdating(false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    public final void copy(@NotNull File file, @Nullable Function1<? super String, Unit> onError) throws Throwable {
        String contoursFolder$default;
        Intrinsics.j(file, "file");
        MbtilesInfo info = MapResourceUtilKt.getInfo(file);
        String mapType = info == null ? null : info.getMapType();
        if (mapType == null) {
            contoursFolder$default = null;
        } else {
            int iHashCode = mapType.hashCode();
            if (iHashCode != -567017255) {
                if (iHashCode != 110345) {
                    if (iHashCode == 110621190 && mapType.equals(MapExtensionsKt.TRAIL_SOURCE_LAYER)) {
                        contoursFolder$default = MapResourceUtil.getRoutesFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                    } else {
                        contoursFolder$default = null;
                    }
                } else if (mapType.equals("osm")) {
                    contoursFolder$default = MapResourceUtil.getBasicFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                } else {
                    contoursFolder$default = null;
                }
            } else if (mapType.equals("contours")) {
                contoursFolder$default = MapResourceUtil.getContoursFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
            } else {
                contoursFolder$default = null;
            }
        }
        if (contoursFolder$default == null) {
            return;
        }
        String str = contoursFolder$default + ((Object) file.getName()) + ".tempU";
        if (!FileUtils.createOrExistsFile(str)) {
            XPopupUtil.showToast$default(XPopupUtil.INSTANCE, "create file <" + str + "> failed.", 0L, 2, null);
            if (onError != null) {
                onError.invoke("create file <" + str + "> failed.");
            }
        }
        l.d(s1.f53158b, d1.b(), null, new AnonymousClass1(FileUtils.getFileByPath(str), file, mapType, null), 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    public final void download(@NotNull String mapType, @NotNull final String url, boolean resume) {
        String basicFolder$default;
        Intrinsics.j(mapType, "mapType");
        Intrinsics.j(url, "url");
        switch (mapType) {
            case "satellite":
                basicFolder$default = MapResourceUtil.getSatelliteFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                break;
            case "contours":
                basicFolder$default = MapResourceUtil.getContoursFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                break;
            case "osm":
                basicFolder$default = MapResourceUtil.getBasicFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                break;
            case "trail":
                basicFolder$default = MapResourceUtil.getRoutesFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                break;
            default:
                basicFolder$default = MapResourceUtil.getBasicFolder$default(MapResourceUtil.INSTANCE, null, 1, null);
                break;
        }
        if (!resume) {
            FileUtils.deleteAllInDir(basicFolder$default);
        }
        L.d(TAG, "start update, url:" + url + ", path:" + basicFolder$default + mapType + ".mbtiles");
        BaseDownloadTask wifiRequired = FileDownloader.getImpl().create(url).setWifiRequired(true);
        StringBuilder sb = new StringBuilder();
        sb.append(basicFolder$default);
        sb.append(mapType);
        sb.append(".mbtiles");
        BaseDownloadTask path = wifiRequired.setPath(sb.toString());
        onlineDownloadTask = path;
        if (path != null) {
            path.setPath(basicFolder$default + mapType + ".mbtiles");
        }
        BaseDownloadTask baseDownloadTask = onlineDownloadTask;
        if (baseDownloadTask != null) {
            baseDownloadTask.setTag(mapType);
        }
        BaseDownloadTask baseDownloadTask2 = onlineDownloadTask;
        if (baseDownloadTask2 != null) {
            baseDownloadTask2.setCallbackProgressTimes(10000);
        }
        BaseDownloadTask baseDownloadTask3 = onlineDownloadTask;
        if (baseDownloadTask3 != null) {
            baseDownloadTask3.setMinIntervalUpdateSpeed(400);
        }
        BaseDownloadTask baseDownloadTask4 = onlineDownloadTask;
        if (baseDownloadTask4 != null) {
            baseDownloadTask4.setListener(new FileDownloadLargeFileListener() { // from class: com.carbit.map.sdk.utils.MbtilesFileUtil.download.1
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void completed(@Nullable BaseDownloadTask task) {
                    MbtilesFileUtil.INSTANCE.setOnlineUpdating(false);
                    l.d(o0.a(d1.c()), null, null, new MbtilesFileUtil$download$1$completed$1(null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void error(@Nullable BaseDownloadTask task, @Nullable Throwable e7) {
                    String message;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("error, exception:");
                    sb2.append(e7 == null ? null : e7.getClass());
                    sb2.append(", message:");
                    sb2.append((Object) (e7 == null ? null : e7.getMessage()));
                    L.e(MbtilesFileUtil.TAG, sb2.toString());
                    BaseDownloadTask onlineDownloadTask2 = MbtilesFileUtil.INSTANCE.getOnlineDownloadTask();
                    L.d(MbtilesFileUtil.TAG, Intrinsics.s("error, status:", onlineDownloadTask2 == null ? null : Byte.valueOf(onlineDownloadTask2.getStatus())));
                    l.d(o0.a(d1.c()), null, null, new MbtilesFileUtil$download$1$error$1(null), 3, null);
                    if (e7 == null || (message = e7.getMessage()) == null) {
                        return;
                    }
                    XPopupUtil.showToast$default(XPopupUtil.INSTANCE, message, 0L, 2, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLargeFileListener
                protected void paused(@Nullable BaseDownloadTask task, long soFarBytes, long totalBytes) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("paused, soFarBytes:");
                    sb2.append(soFarBytes);
                    sb2.append(", totalBytes:");
                    sb2.append(totalBytes);
                    sb2.append(", status:");
                    MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
                    BaseDownloadTask onlineDownloadTask2 = mbtilesFileUtil.getOnlineDownloadTask();
                    sb2.append(onlineDownloadTask2 == null ? null : Byte.valueOf(onlineDownloadTask2.getStatus()));
                    L.d(MbtilesFileUtil.TAG, sb2.toString());
                    mbtilesFileUtil.setOnlineUpdateCurSize(soFarBytes);
                    if (totalBytes > 0 && mbtilesFileUtil.getOnlineUpdateTotalSize() != totalBytes) {
                        mbtilesFileUtil.setOnlineUpdateTotalSize(totalBytes);
                    }
                    l.d(o0.a(d1.c()), null, null, new MbtilesFileUtil$download$1$paused$1(null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLargeFileListener
                protected void pending(@Nullable BaseDownloadTask task, long soFarBytes, long totalBytes) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("pending, soFarBytes:");
                    sb2.append(soFarBytes);
                    sb2.append(", totalBytes:");
                    sb2.append(totalBytes);
                    sb2.append(", status:");
                    MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
                    BaseDownloadTask onlineDownloadTask2 = mbtilesFileUtil.getOnlineDownloadTask();
                    sb2.append(onlineDownloadTask2 == null ? null : Byte.valueOf(onlineDownloadTask2.getStatus()));
                    L.d(MbtilesFileUtil.TAG, sb2.toString());
                    mbtilesFileUtil.setOnlineUpdateCurSize(soFarBytes);
                    if (totalBytes <= 0 || mbtilesFileUtil.getOnlineUpdateTotalSize() == totalBytes) {
                        return;
                    }
                    mbtilesFileUtil.setOnlineUpdateTotalSize(totalBytes);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLargeFileListener
                protected void progress(@Nullable BaseDownloadTask task, long soFarBytes, long totalBytes) {
                    MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
                    int iPercent = mbtilesFileUtil.percent(soFarBytes, totalBytes);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("progress, soFarBytes:");
                    sb2.append(soFarBytes);
                    sb2.append(", totalBytes:");
                    sb2.append(totalBytes);
                    sb2.append(", progress:");
                    sb2.append(iPercent);
                    sb2.append(", status:");
                    BaseDownloadTask onlineDownloadTask2 = mbtilesFileUtil.getOnlineDownloadTask();
                    sb2.append(onlineDownloadTask2 == null ? null : Byte.valueOf(onlineDownloadTask2.getStatus()));
                    L.d(MbtilesFileUtil.TAG, sb2.toString());
                    mbtilesFileUtil.setOnlineUpdateCurSize(soFarBytes);
                    l.d(o0.a(d1.c()), null, null, new MbtilesFileUtil$download$1$progress$1(soFarBytes, totalBytes, iPercent, null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void started(@Nullable BaseDownloadTask task) {
                    MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
                    BaseDownloadTask onlineDownloadTask2 = mbtilesFileUtil.getOnlineDownloadTask();
                    L.d(MbtilesFileUtil.TAG, Intrinsics.s("started, status:", onlineDownloadTask2 == null ? null : Byte.valueOf(onlineDownloadTask2.getStatus())));
                    mbtilesFileUtil.setOnlineUpdating(true);
                    SPUtils.getInstance().put(MbtilesFileUtil.ONLINE_UPDATE_URL, url);
                    l.d(o0.a(d1.c()), null, null, new MbtilesFileUtil$download$1$started$1(null), 3, null);
                    super.started(task);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void warn(@Nullable BaseDownloadTask task) {
                }
            });
        }
        BaseDownloadTask baseDownloadTask5 = onlineDownloadTask;
        if (baseDownloadTask5 == null) {
            return;
        }
        baseDownloadTask5.start();
    }

    @Nullable
    public final Function3<Long, Long, Integer, Unit> getOnLocalContoursProgress() {
        return onLocalContoursProgress;
    }

    @Nullable
    public final Function3<Long, Long, Integer, Unit> getOnLocalOsmProgress() {
        return onLocalOsmProgress;
    }

    @Nullable
    public final Function3<Long, Long, Integer, Unit> getOnLocalTrailProgress() {
        return onLocalTrailProgress;
    }

    @Nullable
    public final Function0<Unit> getOnUpdateCompleted() {
        return onUpdateCompleted;
    }

    @Nullable
    public final Function3<Long, Long, Integer, Unit> getOnlineDownloadProgressCallback() {
        return onlineDownloadProgressCallback;
    }

    @Nullable
    public final Function2<Boolean, Boolean, Unit> getOnlineDownloadStateCallback() {
        return onlineDownloadStateCallback;
    }

    @Nullable
    public final BaseDownloadTask getOnlineDownloadTask() {
        return onlineDownloadTask;
    }

    public final long getOnlineUpdateCurSize() {
        return onlineUpdateCurSize;
    }

    public final long getOnlineUpdateTotalSize() {
        return onlineUpdateTotalSize;
    }

    public final long getTotalSpaceBytes(@Nullable String path) {
        return new StatFs(path).getTotalBytes();
    }

    public final boolean hasDownloadTask() {
        setOnlineUpdating(SPUtils.getInstance().getBoolean(IS_ONLINE_UPDATING, false));
        return isOnlineUpdating;
    }

    public final boolean isOnlineUpdating() {
        return isOnlineUpdating;
    }

    public final void pauseOrNot() {
        BaseDownloadTask baseDownloadTask = onlineDownloadTask;
        if (baseDownloadTask == null) {
            return;
        }
        if (baseDownloadTask.getStatus() != -2 && baseDownloadTask.getStatus() != -1) {
            baseDownloadTask.pause();
        } else {
            baseDownloadTask.reuse();
            baseDownloadTask.start();
        }
    }

    public final int percent(long j7, long j8) {
        if (j7 <= 0 || j8 <= 0) {
            return 0;
        }
        return new BigDecimal(j7).multiply(new BigDecimal(100)).divide(new BigDecimal(j8), 0, RoundingMode.HALF_UP).intValue();
    }

    public final void reDownload() {
        String string = SPUtils.getInstance().getString(ONLINE_UPDATE_TYPE);
        String string2 = SPUtils.getInstance().getString(ONLINE_UPDATE_URL);
        setOnlineUpdateCurSize(SPUtils.getInstance().getLong(ONLINE_UPDATING_CUR_SIZE));
        setOnlineUpdateTotalSize(SPUtils.getInstance().getLong(ONLINE_UPDATING_TOTAL_SIZE));
        l.d(o0.a(d1.b()), null, null, new C05421(string, string2, null), 3, null);
    }

    public final void setOnLocalContoursProgress(@Nullable Function3<? super Long, ? super Long, ? super Integer, Unit> function3) {
        onLocalContoursProgress = function3;
    }

    public final void setOnLocalOsmProgress(@Nullable Function3<? super Long, ? super Long, ? super Integer, Unit> function3) {
        onLocalOsmProgress = function3;
    }

    public final void setOnLocalTrailProgress(@Nullable Function3<? super Long, ? super Long, ? super Integer, Unit> function3) {
        onLocalTrailProgress = function3;
    }

    public final void setOnUpdateCompleted(@Nullable Function0<Unit> function0) {
        onUpdateCompleted = function0;
    }

    public final void setOnlineDownloadProgressCallback(@Nullable Function3<? super Long, ? super Long, ? super Integer, Unit> function3) {
        Function3<? super Long, ? super Long, ? super Integer, Unit> function4;
        onlineDownloadProgressCallback = function3;
        BaseDownloadTask baseDownloadTask = onlineDownloadTask;
        if (baseDownloadTask != null) {
            Intrinsics.g(baseDownloadTask);
            if (baseDownloadTask.getStatus() == -3 || onlineUpdateTotalSize <= 0 || (function4 = onlineDownloadProgressCallback) == null) {
                return;
            }
            function4.invoke(Long.valueOf(onlineUpdateCurSize), Long.valueOf(onlineUpdateTotalSize), Integer.valueOf(percent(onlineUpdateCurSize, onlineUpdateTotalSize)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public final void setOnlineDownloadStateCallback(@Nullable Function2<? super Boolean, ? super Boolean, Unit> function2) {
        Function2<? super Boolean, ? super Boolean, Unit> function3;
        boolean z6;
        onlineDownloadStateCallback = function2;
        BaseDownloadTask baseDownloadTask = onlineDownloadTask;
        if (baseDownloadTask != null) {
            Intrinsics.g(baseDownloadTask);
            if (baseDownloadTask.getStatus() == -3 || (function3 = onlineDownloadStateCallback) == null) {
                return;
            }
            Boolean boolValueOf = Boolean.valueOf(isOnlineUpdating);
            BaseDownloadTask baseDownloadTask2 = onlineDownloadTask;
            Intrinsics.g(baseDownloadTask2);
            if (baseDownloadTask2.getStatus() != -2) {
                BaseDownloadTask baseDownloadTask3 = onlineDownloadTask;
                Intrinsics.g(baseDownloadTask3);
                if (baseDownloadTask3.getStatus() == -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else {
                z6 = true;
            }
            function3.invoke(boolValueOf, Boolean.valueOf(z6));
        }
    }

    public final void setOnlineDownloadTask(@Nullable BaseDownloadTask baseDownloadTask) {
        onlineDownloadTask = baseDownloadTask;
    }

    public final void setOnlineUpdateCurSize(long j7) {
        SPUtils.getInstance().put(ONLINE_UPDATING_CUR_SIZE, j7);
        onlineUpdateCurSize = j7;
    }

    public final void setOnlineUpdateTotalSize(long j7) {
        SPUtils.getInstance().put(ONLINE_UPDATING_TOTAL_SIZE, j7);
        onlineUpdateTotalSize = j7;
    }

    public final void setOnlineUpdating(boolean z6) {
        SPUtils.getInstance().put(IS_ONLINE_UPDATING, z6);
        isOnlineUpdating = z6;
    }

    public final boolean writeFileFromIS(@NotNull File file, @NotNull File srcFile, @Nullable Function3<? super Long, ? super Long, ? super Integer, Unit> progressListener, @Nullable Function0<Unit> completedListener) throws Throwable {
        Intrinsics.j(file, "file");
        Intrinsics.j(srcFile, "srcFile");
        FileInputStream fileInputStream = new FileInputStream(srcFile);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, false), 524288);
            try {
                long length = srcFile.length();
                long j7 = 0;
                if (progressListener != null) {
                    progressListener.invoke(0L, Long.valueOf(length), 0);
                }
                byte[] bArr = new byte[524288];
                while (true) {
                    int i7 = fileInputStream.read(bArr);
                    if (i7 == -1) {
                        break;
                    }
                    bufferedOutputStream2.write(bArr, 0, i7);
                    j7 += (long) i7;
                    L.d(TAG, "curSize:" + j7 + "/totalSize:" + length);
                    if (progressListener != null) {
                        progressListener.invoke(Long.valueOf(j7), Long.valueOf(length), Integer.valueOf(percent(j7, length)));
                    }
                }
                if (completedListener != null) {
                    completedListener.invoke();
                }
                try {
                    fileInputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
                return true;
            } catch (IOException e9) {
                e = e9;
                bufferedOutputStream = bufferedOutputStream2;
                e.printStackTrace();
                try {
                    fileInputStream.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
                if (bufferedOutputStream == null) {
                    return false;
                }
                try {
                    bufferedOutputStream.close();
                    return false;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                try {
                    fileInputStream.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                if (bufferedOutputStream == null) {
                    throw th;
                }
                try {
                    bufferedOutputStream.close();
                    throw th;
                } catch (IOException e13) {
                    e13.printStackTrace();
                    throw th;
                }
            }
        } catch (IOException e14) {
            e = e14;
        }
    }
}
