package com.carbit.map.sdk.ui.view;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.LayoutFilePickerBinding;
import com.carbit.map.sdk.ui.adapter.FileChooseAdapter;
import com.github.mjdev.libaums.UsbMassStorageDevice;
import com.github.mjdev.libaums.fs.FileSystem;
import com.github.mjdev.libaums.fs.UsbFile;
import com.lxj.xpopup.impl.LoadingPopupView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "使用ReadUsbView")
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019BB\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012%\b\u0002\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0002\u0010\u000eJ\u0012\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\rH\u0014J\b\u00100\u001a\u00020\rH\u0014J\b\u00101\u001a\u00020\rH\u0016J\u0018\u00102\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u00103\u001a\u00020*H\u0002J\u0018\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u001cj\b\u0012\u0004\u0012\u00020\t`\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082.¢\u0006\u0004\n\u0002\u0010+¨\u0006:"}, d2 = {"Lcom/carbit/map/sdk/ui/view/FilePickerView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/LayoutFilePickerBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "onFileChosen", "Lkotlin/Function1;", "Lcom/github/mjdev/libaums/fs/UsbFile;", "Lkotlin/ParameterName;", "name", "f", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Lkotlin/jvm/functions/Function1;)V", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;", "getMAdapter", "()Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;", "setMAdapter", "(Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;)V", "mLoading", "Lcom/lxj/xpopup/impl/LoadingPopupView;", "getMLoading", "()Lcom/lxj/xpopup/impl/LoadingPopupView;", "setMLoading", "(Lcom/lxj/xpopup/impl/LoadingPopupView;)V", "matchedFiles", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getMatchedFiles", "()Ljava/util/ArrayList;", "setMatchedFiles", "(Ljava/util/ArrayList;)V", "receiver", "Landroid/content/BroadcastReceiver;", "getReceiver", "()Landroid/content/BroadcastReceiver;", "setReceiver", "(Landroid/content/BroadcastReceiver;)V", "storageDevices", "", "Lcom/github/mjdev/libaums/UsbMassStorageDevice;", "[Lcom/github/mjdev/libaums/UsbMassStorageDevice;", "getUsbMass", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "onAttachedToWindow", "onDetachedFromWindow", "onThemeUpdate", "readDevice", EasyDriveProp.DEVICE, "readFromUDisk", "cFolder", "depth", "", "readUDiskDevsList", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FilePickerView extends CustomView<LayoutFilePickerBinding> {

    @NotNull
    public static final String ACTION_USB_PERMISSION = "com.android.example.USB_PERMISSION";
    public static final int MAX_DEPTH = 4;

    @NotNull
    public static final String TAG = "FilePickerView";

    @NotNull
    private FileChooseAdapter mAdapter;

    @Nullable
    private LoadingPopupView mLoading;

    @NotNull
    private ArrayList<UsbFile> matchedFiles;

    @Nullable
    private BroadcastReceiver receiver;
    private UsbMassStorageDevice[] storageDevices;

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.FilePickerView$readDevice$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.FilePickerView$readDevice$1", f = "FilePickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FilePickerView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            FilePickerView.this.setMLoading(XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null));
            FilePickerView.this.getMAdapter().getData().clear();
            FilePickerView.this.getMAdapter().notifyDataSetChanged();
            FilePickerView.this.getMBinding().dataList.setVisibility(4);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.FilePickerView$readDevice$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.FilePickerView$readDevice$2", f = "FilePickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FilePickerView.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            LoadingPopupView mLoading;
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (FilePickerView.this.getMLoading() != null && (mLoading = FilePickerView.this.getMLoading()) != null) {
                mLoading.dismiss();
            }
            FilePickerView.this.getMBinding().dataList.setVisibility(0);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.FilePickerView$readDevice$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.FilePickerView$readDevice$3", f = "FilePickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05033 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        int label;

        C05033(Continuation<? super C05033> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FilePickerView.this.new C05033(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            LoadingPopupView mLoading;
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (FilePickerView.this.getMLoading() != null && (mLoading = FilePickerView.this.getMLoading()) != null) {
                mLoading.dismiss();
            }
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String string = FilePickerView.this.getResources().getString(R.string.read_err);
            Intrinsics.i(string, "resources.getString(R.string.read_err)");
            String str = String.format(string, Arrays.copyOf(new Object[0], 0));
            Intrinsics.i(str, "format(format, *args)");
            XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C05033) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.FilePickerView$readUDiskDevsList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.FilePickerView$readUDiskDevsList$1", f = "FilePickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05041 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05041(Context context, Continuation<? super C05041> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FilePickerView.this.new C05041(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            FilePickerView filePickerView = FilePickerView.this;
            Context context = this.$context;
            UsbMassStorageDevice[] usbMassStorageDeviceArr = filePickerView.storageDevices;
            if (usbMassStorageDeviceArr == null) {
                Intrinsics.B("storageDevices");
                usbMassStorageDeviceArr = null;
            }
            filePickerView.readDevice(context, usbMassStorageDeviceArr[0]);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C05041) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilePickerView(@NotNull Context context) {
        this(context, null, null, 6, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m1427_init_$lambda1(FilePickerView this$0, Function1 function1, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (function1 != null) {
            UsbFile usbFile = this$0.getMatchedFiles().get(i7);
            Intrinsics.i(usbFile, "matchedFiles[position]");
            function1.invoke(usbFile);
        }
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1428_init_$lambda2(FilePickerView this$0, Context context, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(context, "$context");
        this$0.readUDiskDevsList(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UsbMassStorageDevice getUsbMass(UsbDevice usbDevice) {
        UsbMassStorageDevice[] usbMassStorageDeviceArr = this.storageDevices;
        if (usbMassStorageDeviceArr == null) {
            Intrinsics.B("storageDevices");
            usbMassStorageDeviceArr = null;
        }
        int length = usbMassStorageDeviceArr.length;
        int i7 = 0;
        while (i7 < length) {
            UsbMassStorageDevice usbMassStorageDevice = usbMassStorageDeviceArr[i7];
            i7++;
            if (Intrinsics.e(usbDevice, usbMassStorageDevice.getUsbDevice())) {
                return usbMassStorageDevice;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readDevice(Context context, UsbMassStorageDevice device) {
        kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.c()), null, null, new AnonymousClass1(null), 3, null);
        this.matchedFiles.clear();
        try {
            device.init();
            FileSystem fileSystem = device.getPartitions().get(0).getFileSystem();
            fileSystem.getCapacity();
            L.d(TAG, Intrinsics.s("Capacity: ", Long.valueOf(fileSystem.getCapacity())));
            readFromUDisk(fileSystem.getRootDirectory(), 4);
            kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.c()), null, null, new AnonymousClass2(null), 3, null);
            if (!this.matchedFiles.isEmpty()) {
                getMBinding().setAdapter(this.mAdapter);
                return;
            }
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String string = getResources().getString(R.string.file_not_found);
            Intrinsics.i(string, "resources.getString(R.string.file_not_found)");
            String str = String.format(string, Arrays.copyOf(new Object[]{4}, 1));
            Intrinsics.i(str, "format(format, *args)");
            XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
        } catch (Exception e7) {
            e7.printStackTrace();
            kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.c()), null, null, new C05033(null), 3, null);
        }
    }

    private final void readFromUDisk(UsbFile cFolder, int depth) {
        if (depth < 0) {
            L.d(TAG, "Folder depth > 4 skip !!");
            return;
        }
        UsbFile[] usbFileArrListFiles = new UsbFile[0];
        try {
            usbFileArrListFiles = cFolder.listFiles();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        if (!(usbFileArrListFiles.length == 0)) {
            int length = usbFileArrListFiles.length;
            int i7 = 0;
            while (i7 < length) {
                UsbFile usbFile = usbFileArrListFiles[i7];
                i7++;
                if (usbFile.isDirectory()) {
                    L.d(TAG, Intrinsics.s("check usbDirectory!!.name= ", usbFile.getName()));
                    if (!kotlin.text.m.I(usbFile.getName(), FileUtils.FILE_EXTENSION_SEPARATOR, false, 2, null) && !kotlin.text.m.I(usbFile.getName(), "$", false, 2, null)) {
                        readFromUDisk(usbFile, depth - 1);
                    }
                } else {
                    L.d(TAG, Intrinsics.s("check usbFile!!.name= ", usbFile.getName()));
                    if (kotlin.text.m.u(usbFile.getName(), ".mbtiles", false, 2, null)) {
                        L.d(TAG, Intrinsics.s("Find matched file name= ", usbFile.getName()));
                        this.matchedFiles.add(usbFile);
                    }
                }
            }
        }
    }

    private final void readUDiskDevsList(Context context) {
        Object systemService = context.getSystemService("usb");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.hardware.usb.UsbManager");
        }
        UsbManager usbManager = (UsbManager) systemService;
        this.storageDevices = UsbMassStorageDevice.INSTANCE.getMassStorageDevices(context);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(ACTION_USB_PERMISSION), 0);
        UsbMassStorageDevice[] usbMassStorageDeviceArr = this.storageDevices;
        UsbMassStorageDevice[] usbMassStorageDeviceArr2 = null;
        if (usbMassStorageDeviceArr == null) {
            Intrinsics.B("storageDevices");
            usbMassStorageDeviceArr = null;
        }
        if (usbMassStorageDeviceArr.length == 0) {
            LoadingPopupView loadingPopupView = this.mLoading;
            if (loadingPopupView != null && loadingPopupView != null) {
                loadingPopupView.dismiss();
            }
            this.mAdapter.getData().clear();
            this.mAdapter.notifyDataSetChanged();
            XPopupUtil.INSTANCE.showToast(R.string.insert_u_disk);
            return;
        }
        UsbMassStorageDevice[] usbMassStorageDeviceArr3 = this.storageDevices;
        if (usbMassStorageDeviceArr3 == null) {
            Intrinsics.B("storageDevices");
            usbMassStorageDeviceArr3 = null;
        }
        if (usbManager.hasPermission(usbMassStorageDeviceArr3[0].getUsbDevice())) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.b()), null, null, new C05041(context, null), 3, null);
            return;
        }
        UsbMassStorageDevice[] usbMassStorageDeviceArr4 = this.storageDevices;
        if (usbMassStorageDeviceArr4 == null) {
            Intrinsics.B("storageDevices");
        } else {
            usbMassStorageDeviceArr2 = usbMassStorageDeviceArr4;
        }
        usbManager.requestPermission(usbMassStorageDeviceArr2[0].getUsbDevice(), broadcast);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final FileChooseAdapter getMAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public final LoadingPopupView getMLoading() {
        return this.mLoading;
    }

    @NotNull
    public final ArrayList<UsbFile> getMatchedFiles() {
        return this.matchedFiles;
    }

    @Nullable
    public final BroadcastReceiver getReceiver() {
        return this.receiver;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        getContext().registerReceiver(this.receiver, new IntentFilter(ACTION_USB_PERMISSION));
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getContext().unregisterReceiver(this.receiver);
        super.onDetachedFromWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        getMBinding().toolbar.onThemeUpdate();
        super.onThemeUpdate();
    }

    public final void setMAdapter(@NotNull FileChooseAdapter fileChooseAdapter) {
        Intrinsics.j(fileChooseAdapter, "<set-?>");
        this.mAdapter = fileChooseAdapter;
    }

    public final void setMLoading(@Nullable LoadingPopupView loadingPopupView) {
        this.mLoading = loadingPopupView;
    }

    public final void setMatchedFiles(@NotNull ArrayList<UsbFile> arrayList) {
        Intrinsics.j(arrayList, "<set-?>");
        this.matchedFiles = arrayList;
    }

    public final void setReceiver(@Nullable BroadcastReceiver broadcastReceiver) {
        this.receiver = broadcastReceiver;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ FilePickerView(Context context, AttributeSet attributeSet, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? null : function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilePickerView(@NotNull final Context context, @Nullable AttributeSet attributeSet, @Nullable final Function1<? super UsbFile, Unit> function1) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.matchedFiles = new ArrayList<>();
        inflate(R.layout.layout_file_picker);
        FileChooseAdapter fileChooseAdapter = new FileChooseAdapter();
        this.mAdapter = fileChooseAdapter;
        fileChooseAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.b0
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                FilePickerView.m1427_init_$lambda1(this.f1947a, function1, baseQuickAdapter, view, i7);
            }
        });
        getMBinding().toolbar.getRightTextButton().setBackground(null);
        getMBinding().toolbar.getMBinding().setBtnTextRightEnabled(Boolean.TRUE);
        getMBinding().toolbar.getRightTextButton().setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilePickerView.m1428_init_$lambda2(this.f1951b, context, view);
            }
        });
        getMBinding().setAdapter(this.mAdapter);
        this.receiver = new BroadcastReceiver() { // from class: com.carbit.map.sdk.ui.view.FilePickerView.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context p6, @Nullable Intent p7) {
                if (p7 != null && p7.getBooleanExtra("permission", false)) {
                    UsbDevice usbDevice = (UsbDevice) p7.getParcelableExtra(EasyDriveProp.DEVICE);
                    FilePickerView filePickerView = FilePickerView.this;
                    Intrinsics.g(usbDevice);
                    UsbMassStorageDevice usbMass = filePickerView.getUsbMass(usbDevice);
                    if (usbMass == null) {
                        return;
                    }
                    kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.b()), null, null, new FilePickerView$3$onReceive$1$1(FilePickerView.this, context, usbMass, null), 3, null);
                }
            }
        };
        readUDiskDevsList(context);
    }
}
