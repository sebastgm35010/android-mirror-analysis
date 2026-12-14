package net.easyconn.carman.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u001e\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\f0\nJ\"\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/easyconn/carman/utils/KTUtils;", "", "()V", "TAG", "", "ktClick", "", "view", "Landroid/view/View;", "action", "Lkotlin/Function0;", "ktLongClick", "", "saveImageFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "bitmap", "Landroid/graphics/Bitmap;", "fileName", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class KTUtils {

    @NotNull
    public static final KTUtils INSTANCE = new KTUtils();

    @NotNull
    private static final String TAG = "KTUtils";

    private KTUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ktLongClick$lambda$0(Function0 action, View view) {
        Intrinsics.j(action, "$action");
        return ((Boolean) action.invoke()).booleanValue();
    }

    public final void ktClick(@Nullable View view, @NotNull final Function0<Unit> action) {
        Intrinsics.j(action, "action");
        if (view != null) {
            view.setOnClickListener(new net.easyconn.carman.common.view.f() { // from class: net.easyconn.carman.utils.KTUtils.ktClick.1
                @Override // net.easyconn.carman.common.view.f
                public void onSingleClick(@Nullable View v6) {
                    action.invoke();
                }
            });
        }
    }

    public final void ktLongClick(@Nullable View view, @NotNull final Function0<Boolean> action) {
        Intrinsics.j(action, "action");
        if (view != null) {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.easyconn.carman.utils.a0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return KTUtils.ktLongClick$lambda$0(action, view2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    public final File saveImageFile(@NotNull Context context, @Nullable Bitmap bitmap, @NotNull String fileName) throws Throwable {
        FileOutputStream fileOutputStream;
        Intrinsics.j(context, "context");
        Intrinsics.j(fileName, "fileName");
        String diskCacheDir = FileUtils.getDiskCacheDir(context, fileName);
        FileOutputStream fileOutputStream2 = null;
        if (bitmap != null) {
            File file = new File(diskCacheDir);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (IOException e7) {
                            L.e(TAG, e7);
                        }
                        return file;
                    } catch (FileNotFoundException e8) {
                        e = e8;
                        L.e(TAG, e);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e9) {
                                L.e(TAG, e9);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e10) {
                            L.e(TAG, e10);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e11) {
                e = e11;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
        }
        return null;
    }
}
