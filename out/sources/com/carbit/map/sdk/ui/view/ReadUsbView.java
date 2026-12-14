package com.carbit.map.sdk.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.LayoutFilePickerBinding;
import com.carbit.map.sdk.ui.adapter.FileChooseAdapter;
import com.carbit.map.sdk.utils.UsbHelper;
import com.carbit.map.server.MapResourceUtilKt;
import com.carbit.map.server.MbtilesInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#Bx\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0002\u0010\u0015J\u0014\u0010\u001f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110!J\b\u0010\"\u001a\u00020\u000eH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/carbit/map/sdk/ui/view/ReadUsbView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/LayoutFilePickerBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "filterArea", "", "filterType", "filterVersion", "", "noFileCallback", "Lkotlin/Function0;", "", "onFileChosen", "Lkotlin/Function1;", "Ljava/io/File;", "Lkotlin/ParameterName;", "name", "f", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Integer;", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;", "getMAdapter", "()Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;", "setMAdapter", "(Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;)V", "getNoFileCallback", "()Lkotlin/jvm/functions/Function0;", "loadData", "files", "", "onDestroy", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReadUsbView extends CustomView<LayoutFilePickerBinding> {

    @NotNull
    public static final String TAG = "ReadUsbView";

    @Nullable
    private String filterArea;

    @Nullable
    private String filterType;

    @Nullable
    private Integer filterVersion;

    @NotNull
    private FileChooseAdapter mAdapter;

    @Nullable
    private final Function0<Unit> noFileCallback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull Context context) {
        this(context, null, null, null, null, null, null, 126, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1475_init_$lambda0(Context context, View view) {
        Intrinsics.j(context, "$context");
        UsbHelper.INSTANCE.getDiskName(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1476_init_$lambda2(ReadUsbView this$0, Function1 function1, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (function1 != null) {
            function1.invoke(this$0.getMAdapter().getData().get(i7));
        }
        this$0.finish();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final FileChooseAdapter getMAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public final Function0<Unit> getNoFileCallback() {
        return this.noFileCallback;
    }

    public final void loadData(@NotNull List<File> files) throws Throwable {
        Function0<Unit> function0;
        Intrinsics.j(files, "files");
        ArrayList arrayList = new ArrayList();
        for (Object obj : files) {
            File file = (File) obj;
            if (MapResourceUtilKt.getInfo(file) != null) {
                String str = this.filterArea;
                if (str != null) {
                    if (str != null) {
                        MbtilesInfo info = MapResourceUtilKt.getInfo(file);
                        Intrinsics.g(info);
                        String area = info.getArea();
                        String str2 = this.filterArea;
                        Intrinsics.g(str2);
                        if (Intrinsics.e(area, str2)) {
                        }
                    }
                }
                String str3 = this.filterType;
                if (str3 != null) {
                    if (str3 != null) {
                        MbtilesInfo info2 = MapResourceUtilKt.getInfo(file);
                        Intrinsics.g(info2);
                        String mapType = info2.getMapType();
                        String str4 = this.filterType;
                        Intrinsics.g(str4);
                        if (Intrinsics.e(mapType, str4)) {
                        }
                    }
                }
                Integer num = this.filterVersion;
                if (num != null) {
                    if (num != null) {
                        MbtilesInfo info3 = MapResourceUtilKt.getInfo(file);
                        Intrinsics.g(info3);
                        int i7 = Integer.parseInt(info3.getVersion());
                        Integer num2 = this.filterVersion;
                        Intrinsics.g(num2);
                        if (i7 >= num2.intValue()) {
                        }
                    }
                }
                arrayList.add(obj);
            }
        }
        List listU0 = CollectionsKt___CollectionsKt.U0(arrayList);
        L.d(TAG, Intrinsics.s("filterFiles size is ", Integer.valueOf(listU0.size())));
        if (listU0.size() <= 0 && (function0 = this.noFileCallback) != null) {
            function0.invoke();
        }
        this.mAdapter.setData$com_carbit_library(listU0);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onDestroy() {
        super.onDestroy();
    }

    public final void setMAdapter(@NotNull FileChooseAdapter fileChooseAdapter) {
        Intrinsics.j(fileChooseAdapter, "<set-?>");
        this.mAdapter = fileChooseAdapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, null, null, null, null, 124, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str) {
        this(context, attributeSet, str, null, null, null, null, 120, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2) {
        this(context, attributeSet, str, str2, null, null, null, 112, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable Integer num) {
        this(context, attributeSet, str, str2, num, null, null, 96, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Function0<Unit> function0) {
        this(context, attributeSet, str, str2, num, function0, null, 64, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ ReadUsbView(Context context, AttributeSet attributeSet, String str, String str2, Integer num, Function0 function0, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? null : str, (i7 & 8) != 0 ? null : str2, (i7 & 16) != 0 ? null : num, (i7 & 32) != 0 ? null : function0, (i7 & 64) == 0 ? function1 : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadUsbView(@NotNull final Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Function0<Unit> function0, @Nullable final Function1<? super File, Unit> function1) throws Throwable {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.filterArea = str;
        this.filterType = str2;
        this.filterVersion = num;
        this.noFileCallback = function0;
        inflate(R.layout.layout_file_picker);
        this.mAdapter = new FileChooseAdapter();
        UsbHelper usbHelper = UsbHelper.INSTANCE;
        if (usbHelper.getMounted()) {
            loadData(usbHelper.getFinalFiles());
        }
        getMBinding().setAdapter(this.mAdapter);
        getMBinding().toolbar.getMBinding().setBtnTextRightEnabled(Boolean.TRUE);
        getMBinding().toolbar.getRightTextButton().setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadUsbView.m1475_init_$lambda0(context, view);
            }
        });
        usbHelper.setUsbStateChangedListener(new Function2<Boolean, List<File>, Unit>() { // from class: com.carbit.map.sdk.ui.view.ReadUsbView.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                invoke(((Boolean) obj).booleanValue(), (List<File>) obj2);
                return Unit.f48771a;
            }

            public final void invoke(boolean z6, @NotNull List<File> mbtilesFiles) throws Throwable {
                Intrinsics.j(mbtilesFiles, "mbtilesFiles");
                if (z6) {
                    ReadUsbView.this.loadData(mbtilesFiles);
                    ReadUsbView.this.getMAdapter().notifyDataSetChanged();
                }
            }
        });
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.j1
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                ReadUsbView.m1476_init_$lambda2(this.f2073a, function1, baseQuickAdapter, view, i7);
            }
        });
        usbHelper.getDiskName(context);
    }
}
