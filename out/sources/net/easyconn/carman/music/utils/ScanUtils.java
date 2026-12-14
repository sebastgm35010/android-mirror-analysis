package net.easyconn.carman.music.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/easyconn/carman/music/utils/ScanUtils;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "mFinishReceiver", "Landroid/content/BroadcastReceiver;", "mMediaScanner", "Landroid/media/MediaScannerConnection;", "destroy", "", "context", "Landroid/content/Context;", "init", "Companion", "module_music_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ScanUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static ScanUtils utils;
    private final String TAG;

    @Nullable
    private BroadcastReceiver mFinishReceiver;

    @Nullable
    private MediaScannerConnection mMediaScanner;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/easyconn/carman/music/utils/ScanUtils$Companion;", "", "()V", "utils", "Lnet/easyconn/carman/music/utils/ScanUtils;", "get", "module_music_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final synchronized ScanUtils get() {
            try {
                if (ScanUtils.utils == null) {
                    synchronized (ScanUtils.class) {
                        try {
                            if (ScanUtils.utils == null) {
                                ScanUtils.utils = new ScanUtils(null);
                            }
                            Unit unit = Unit.f48771a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return ScanUtils.utils;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ScanUtils(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void destroy(@NotNull Context context) {
        Intrinsics.j(context, "context");
        BroadcastReceiver broadcastReceiver = this.mFinishReceiver;
        if (broadcastReceiver != null) {
            context.unregisterReceiver(broadcastReceiver);
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.j(context, "context");
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context, new MediaScannerConnection.MediaScannerConnectionClient() { // from class: net.easyconn.carman.music.utils.ScanUtils.init.1
            @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
            public void onMediaScannerConnected() {
                L.e(ScanUtils.this.getTAG(), "------------onMediaScannerConnected-------------------" + Environment.getExternalStorageDirectory().getAbsolutePath());
                final ScanUtils scanUtils = ScanUtils.this;
                ThreadsKt.b(false, false, null, null, 0, new Function0<Unit>() { // from class: net.easyconn.carman.music.utils.ScanUtils$init$1$onMediaScannerConnected$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2464invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2464invoke() {
                        MediaScannerConnection mediaScannerConnection2 = scanUtils.mMediaScanner;
                        if (mediaScannerConnection2 == null || !mediaScannerConnection2.isConnected()) {
                            L.w(scanUtils.getTAG(), "mMediaScanner not connected");
                            return;
                        }
                        L.d(scanUtils.getTAG(), "MediaScannerConnection scanFile");
                        MediaScannerConnection mediaScannerConnection3 = scanUtils.mMediaScanner;
                        Intrinsics.g(mediaScannerConnection3);
                        mediaScannerConnection3.scanFile(Environment.getExternalStorageDirectory().getAbsolutePath(), null);
                    }
                }, 31, null);
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(@Nullable String path, @Nullable Uri uri) {
                L.e(ScanUtils.this.getTAG(), "------------onScanCompleted-------------------" + path);
                MediaScannerConnection mediaScannerConnection2 = ScanUtils.this.mMediaScanner;
                Intrinsics.g(mediaScannerConnection2);
                mediaScannerConnection2.disconnect();
            }
        });
        this.mMediaScanner = mediaScannerConnection;
        Intrinsics.g(mediaScannerConnection);
        mediaScannerConnection.connect();
    }

    private ScanUtils() {
        this.TAG = ScanUtils.class.getSimpleName();
    }
}
