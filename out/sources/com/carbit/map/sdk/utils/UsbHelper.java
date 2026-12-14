package com.carbit.map.sdk.utils;

import android.content.Context;
import android.content.IntentFilter;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.R;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import net.easyconn.carman.utils.FileUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0004H\u0002J\u000e\u0010'\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R9\u0010\u0007\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bj\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015RR\u0010\u0016\u001a:\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0010\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/carbit/map/sdk/utils/UsbHelper;", "", "()V", "MAX_DEPTH", "", "TAG", "", "fileMap", "Ljava/util/HashMap;", "", "Ljava/io/File;", "Lkotlin/collections/HashMap;", "getFileMap", "()Ljava/util/HashMap;", "mUsbReceiver", "Lcom/carbit/map/sdk/utils/USBBroadCastReceiver;", "mounted", "", "getMounted", "()Z", "setMounted", "(Z)V", "usbStateChangedListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "mbtilesFiles", "", "getUsbStateChangedListener", "()Lkotlin/jvm/functions/Function2;", "setUsbStateChangedListener", "(Lkotlin/jvm/functions/Function2;)V", "getDiskName", "context", "Landroid/content/Context;", "getFinalFiles", "readMbtiles", "folder", "depth", "registerReceiver", "unregisterReceiver", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UsbHelper {
    private static final int MAX_DEPTH = 4;

    @NotNull
    private static final String TAG = "UsbHelper";
    private static USBBroadCastReceiver mUsbReceiver;
    private static boolean mounted;

    @Nullable
    private static Function2<? super Boolean, ? super List<File>, Unit> usbStateChangedListener;

    @NotNull
    public static final UsbHelper INSTANCE = new UsbHelper();

    @NotNull
    private static final HashMap<String, List<File>> fileMap = new HashMap<>();

    private UsbHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<File> readMbtiles(File folder, int depth) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        if (depth >= 0 && (fileArrListFiles = folder.listFiles()) != null) {
            ArrayList<File> arrayList2 = new ArrayList();
            int length = fileArrListFiles.length;
            int i7 = 0;
            while (i7 < length) {
                File file = fileArrListFiles[i7];
                i7++;
                String name = file.getName();
                Intrinsics.i(name, "it.name");
                if (!m.I(name, FileUtils.FILE_EXTENSION_SEPARATOR, false, 2, null)) {
                    arrayList2.add(file);
                }
            }
            for (File it : arrayList2) {
                if (it.isDirectory()) {
                    UsbHelper usbHelper = INSTANCE;
                    Intrinsics.i(it, "it");
                    arrayList.addAll(usbHelper.readMbtiles(it, depth - 1));
                } else {
                    String name2 = it.getName();
                    Intrinsics.i(name2, "it.name");
                    if (m.u(name2, ".mbtiles", false, 2, null)) {
                        Intrinsics.i(it, "it");
                        arrayList.add(it);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void getDiskName(@NotNull Context context) {
        Intrinsics.j(context, "context");
        Object systemService = context.getSystemService((Class<Object>) StorageManager.class);
        Intrinsics.i(systemService, "context.getSystemService…orageManager::class.java)");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService).getStorageVolumes();
        Intrinsics.i(storageVolumes, "storageManager.storageVolumes");
        ArrayList<StorageVolume> arrayList = new ArrayList();
        for (Object obj : storageVolumes) {
            if (((StorageVolume) obj).isRemovable()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            XPopupUtil.INSTANCE.showToast(R.string.insert_u_disk);
        }
        for (StorageVolume storageVolume : arrayList) {
            Intrinsics.i(storageVolume.getDescription(context), "volume.getDescription(context)");
            Intrinsics.i(storageVolume.getState(), "volume.state");
            storageVolume.isEmulated();
            storageVolume.isRemovable();
            try {
                Method method = Class.forName(storageVolume.getClass().getName()).getMethod("getPath", new Class[0]);
                Intrinsics.i(method, "storageVolumeClass.getMethod(\"getPath\")");
                method.setAccessible(true);
                Object objInvoke = method.invoke(storageVolume, new Object[0]);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                String str = (String) objInvoke;
                File file = new File(str);
                if (file.exists()) {
                    UsbHelper usbHelper = INSTANCE;
                    usbHelper.getFileMap().put(str, usbHelper.readMbtiles(file, 4));
                    Function2<Boolean, List<File>, Unit> usbStateChangedListener2 = usbHelper.getUsbStateChangedListener();
                    if (usbStateChangedListener2 != null) {
                        usbStateChangedListener2.invoke(Boolean.TRUE, usbHelper.getFinalFiles());
                    }
                }
            } catch (ClassNotFoundException e7) {
                e7.printStackTrace();
            } catch (IllegalAccessException e8) {
                e8.printStackTrace();
            } catch (NoSuchMethodException e9) {
                e9.printStackTrace();
            } catch (InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    @NotNull
    public final HashMap<String, List<File>> getFileMap() {
        return fileMap;
    }

    @NotNull
    public final List<File> getFinalFiles() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<File>>> it = fileMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getValue());
        }
        return arrayList;
    }

    public final boolean getMounted() {
        return mounted;
    }

    @Nullable
    public final Function2<Boolean, List<File>, Unit> getUsbStateChangedListener() {
        return usbStateChangedListener;
    }

    public final void registerReceiver(@NotNull Context context) {
        Intrinsics.j(context, "context");
        mUsbReceiver = new USBBroadCastReceiver(new Function2<Boolean, String, Unit>() { // from class: com.carbit.map.sdk.utils.UsbHelper.registerReceiver.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Boolean) obj).booleanValue(), (String) obj2);
                return Unit.f48771a;
            }

            public final void invoke(boolean z6, @NotNull String path) {
                Intrinsics.j(path, "path");
                UsbHelper.this.setMounted(z6);
                if (z6) {
                    File file = new File(path);
                    UsbHelper usbHelper = UsbHelper.INSTANCE;
                    usbHelper.getFileMap().put(path, usbHelper.readMbtiles(file, 4));
                } else {
                    UsbHelper.INSTANCE.getFileMap().remove(path);
                }
                UsbHelper usbHelper2 = UsbHelper.INSTANCE;
                Function2<Boolean, List<File>, Unit> usbStateChangedListener2 = usbHelper2.getUsbStateChangedListener();
                if (usbStateChangedListener2 == null) {
                    return;
                }
                usbStateChangedListener2.invoke(Boolean.valueOf(z6), usbHelper2.getFinalFiles());
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addDataScheme("file");
        USBBroadCastReceiver uSBBroadCastReceiver = mUsbReceiver;
        if (uSBBroadCastReceiver == null) {
            Intrinsics.B("mUsbReceiver");
            uSBBroadCastReceiver = null;
        }
        context.registerReceiver(uSBBroadCastReceiver, intentFilter, "android.permission.READ_EXTERNAL_STORAGE", null);
    }

    public final void setMounted(boolean z6) {
        mounted = z6;
    }

    public final void setUsbStateChangedListener(@Nullable Function2<? super Boolean, ? super List<File>, Unit> function2) {
        usbStateChangedListener = function2;
    }

    public final void unregisterReceiver(@NotNull Context context) {
        Intrinsics.j(context, "context");
        USBBroadCastReceiver uSBBroadCastReceiver = mUsbReceiver;
        if (uSBBroadCastReceiver == null) {
            Intrinsics.B("mUsbReceiver");
            uSBBroadCastReceiver = null;
        }
        context.unregisterReceiver(uSBBroadCastReceiver);
    }
}
