package com.mapbox.navigation.copilot;

import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.navigation.copilot.internal.CopilotMetadata;
import com.umeng.analytics.pro.bc;
import j$.util.DesugarTimeZone;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.n0;
import net.easyconn.carman.utils.FileUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0016J\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u000eJ\u0016\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/copilot/HistoryAttachmentsUtils;", "", "()V", "COPILOT", "", "GZ", "HISTORY_FILENAME_SEPARATOR", "HYPHEN", "PATH_SEPARATOR", "PBF", "PBF_GZ_FORMAT", "SDK_PLATFORM", "UNDERSCORE", "copyToAndRemove", "Ljava/io/File;", TypedValues.TransitionType.S_FROM, FileDownloadModel.FILENAME, "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decode", "Lorg/json/JSONObject;", "str", "delete", "", "file", "generateFilename", "copilotMetadata", "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "generateSessionId", "owner", "retrieveIsDebug", "retrieveNavNativeSdkVersion", "retrieveNavSdkVersion", "retrieveOwnerFrom", "accessToken", "retrieveSpecVersion", "size", "", "utcTimeNow", "format", "locale", "Ljava/util/Locale;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryAttachmentsUtils {

    @NotNull
    private static final String COPILOT = "co-pilot";

    @NotNull
    private static final String GZ = "gz";

    @NotNull
    private static final String HISTORY_FILENAME_SEPARATOR = "__";

    @NotNull
    private static final String HYPHEN = "-";

    @NotNull
    public static final HistoryAttachmentsUtils INSTANCE = new HistoryAttachmentsUtils();

    @NotNull
    private static final String PATH_SEPARATOR = "/";

    @NotNull
    private static final String PBF = "pbf";

    @NotNull
    private static final String PBF_GZ_FORMAT = ".pbf.gz";

    @NotNull
    private static final String SDK_PLATFORM = "android";

    @NotNull
    private static final String UNDERSCORE = "_";

    /* JADX INFO: renamed from: com.mapbox.navigation.copilot.HistoryAttachmentsUtils$copyToAndRemove$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/io/File;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.copilot.HistoryAttachmentsUtils$copyToAndRemove$2", f = "HistoryAttachmentsUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super File>, Object> {
        final /* synthetic */ String $filename;
        final /* synthetic */ File $from;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(File file, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$from = file;
            this.$filename = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$from, this.$filename, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            File file = new File(this.$from.getParent(), this.$filename);
            this.$from.renameTo(file);
            return file;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super File> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private HistoryAttachmentsUtils() {
    }

    private final JSONObject decode(String str) {
        byte[] bArrDecode = Base64.decode(StringsKt__StringsKt.m0(str, (((str.length() - 1) / 4) * 4) + 4, '='), 0);
        Intrinsics.i(bArrDecode, "decode(\n                …DEFAULT\n                )");
        return new JSONObject(new String(bArrDecode, Charsets.UTF_8));
    }

    @Nullable
    public final Object copyToAndRemove(@NotNull File file, @NotNull String str, @NotNull Continuation<? super File> continuation) {
        return j.g(d1.b(), new AnonymousClass2(file, str, null), continuation);
    }

    public final boolean delete(@NotNull File file) {
        Intrinsics.j(file, "file");
        return file.delete();
    }

    @NotNull
    public final String generateFilename(@NotNull CopilotMetadata copilotMetadata) {
        Intrinsics.j(copilotMetadata, "copilotMetadata");
        return copilotMetadata.getStartedAt() + HISTORY_FILENAME_SEPARATOR + copilotMetadata.getEndedAt() + "__android__" + copilotMetadata.getNavSdkVersion() + HISTORY_FILENAME_SEPARATOR + copilotMetadata.getNavNativeSdkVersion() + "_____" + copilotMetadata.getAppVersion() + HISTORY_FILENAME_SEPARATOR + copilotMetadata.getAppUserId() + HISTORY_FILENAME_SEPARATOR + copilotMetadata.getAppSessionId() + PBF_GZ_FORMAT;
    }

    @NotNull
    public final String generateSessionId(@NotNull CopilotMetadata copilotMetadata, @NotNull String owner) {
        Intrinsics.j(copilotMetadata, "copilotMetadata");
        Intrinsics.j(owner, "owner");
        return "co-pilot/" + owner + '/' + retrieveSpecVersion() + '/' + copilotMetadata.getAppMode() + "/-/-/" + copilotMetadata.getDriveMode() + "/-/" + copilotMetadata.getDriveId();
    }

    public final boolean retrieveIsDebug() {
        return false;
    }

    @NotNull
    public final String retrieveNavNativeSdkVersion() {
        return com.mapbox.navigation.core.BuildConfig.NAV_NATIVE_SDK_VERSION;
    }

    @NotNull
    public final String retrieveNavSdkVersion() {
        return "2.21.0";
    }

    @NotNull
    public final String retrieveOwnerFrom(@NotNull String accessToken) throws JSONException {
        Intrinsics.j(accessToken, "accessToken");
        String string = decode(m.D(m.D((String) SequencesKt___SequencesKt.r(SequencesKt___SequencesKt.n(StringsKt__StringsKt.F0(accessToken, new String[]{FileUtils.FILE_EXTENSION_SEPARATOR}, false, 0, 6, null), 1)), '-', '+', false, 4, null), '_', '/', false, 4, null)).getString(bc.aN);
        Intrinsics.i(string, "decode(\n            acce…\n        ).getString(\"u\")");
        return string;
    }

    @NotNull
    public final String retrieveSpecVersion() {
        return "1.2";
    }

    public final long size(@NotNull File file) {
        Intrinsics.j(file, "file");
        return file.length();
    }

    @NotNull
    public final String utcTimeNow(@NotNull String format, @NotNull Locale locale) {
        Intrinsics.j(format, "format");
        Intrinsics.j(locale, "locale");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, locale);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        Intrinsics.i(str, "formatter.format(Date())");
        return str;
    }
}
