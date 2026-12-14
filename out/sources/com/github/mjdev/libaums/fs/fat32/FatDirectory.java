package com.github.mjdev.libaums.fs.fat32;

import android.util.Log;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.fs.AbstractUsbFile;
import com.github.mjdev.libaums.fs.UsbFile;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KDeclarationContainer;
import net.easyconn.carman.utils.FileUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 S2\u00020\u0001:\u0001SB;\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0002\u0010\rJ\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020-H\u0002J\b\u00104\u001a\u000202H\u0016J\u0010\u00105\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020 H\u0016J\u0010\u00106\u001a\u0002072\u0006\u0010\"\u001a\u00020 H\u0016J\b\u00108\u001a\u00020\u0018H\u0016J\b\u00109\u001a\u000202H\u0016J\b\u0010:\u001a\u000202H\u0016J\b\u0010;\u001a\u000202H\u0002J\b\u0010<\u001a\u00020\u0018H\u0016J\b\u0010=\u001a\u00020\u0018H\u0016J\u0013\u0010>\u001a\b\u0012\u0004\u0012\u00020 0?H\u0016¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\b\u0012\u0004\u0012\u00020B0?H\u0016¢\u0006\u0002\u0010CJ\u001d\u0010D\u001a\u0002022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020BH\u0000¢\u0006\u0002\bFJ\u0010\u0010G\u001a\u0002022\u0006\u0010E\u001a\u00020BH\u0016J\u0018\u0010H\u001a\u0002022\u0006\u0010I\u001a\u00020\u00182\u0006\u0010E\u001a\u00020JH\u0016J\b\u0010K\u001a\u000202H\u0002J\u0017\u0010L\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\bMJ\u001f\u0010N\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0002\bOJ\r\u0010P\u001a\u000202H\u0000¢\u0006\u0002\bQJ\u0018\u0010P\u001a\u0002022\u0006\u0010I\u001a\u00020\u00182\u0006\u0010R\u001a\u00020JH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000b0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0000X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010/\u001a\u0004\u0018\u00010 2\b\u0010.\u001a\u0004\u0018\u00010 @BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$¨\u0006T"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;", "Lcom/github/mjdev/libaums/fs/AbstractUsbFile;", "fs", "Lcom/github/mjdev/libaums/fs/fat32/Fat32FileSystem;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "fat", "Lcom/github/mjdev/libaums/fs/fat32/FAT;", "bootSector", "Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;", "entry", "Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry;", "parent", "(Lcom/github/mjdev/libaums/fs/fat32/Fat32FileSystem;Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;Lcom/github/mjdev/libaums/fs/fat32/FAT;Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry;Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;)V", "chain", "Lcom/github/mjdev/libaums/fs/fat32/ClusterChain;", "entries", "", "hasBeenInited", "", "isDirectory", "()Z", "isRoot", "<anonymous parameter 0>", "", "length", "getLength", "()J", "setLength", "(J)V", "lfnMap", "", "", "newName", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getParent", "()Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;", "setParent", "(Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;)V", "shortNameMap", "Lcom/github/mjdev/libaums/fs/fat32/ShortName;", "Lcom/github/mjdev/libaums/fs/fat32/FatDirectoryEntry;", "<set-?>", "volumeLabel", "getVolumeLabel$libaums_release", "addEntry", "", "lfnEntry", "close", "createDirectory", "createFile", "Lcom/github/mjdev/libaums/fs/fat32/FatFile;", "createdAt", "delete", "flush", "init", "lastAccessed", "lastModified", "list", "", "()[Ljava/lang/String;", "listFiles", "Lcom/github/mjdev/libaums/fs/UsbFile;", "()[Lcom/github/mjdev/libaums/fs/UsbFile;", "move", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "move$libaums_release", "moveTo", "read", "offset", "Ljava/nio/ByteBuffer;", "readEntries", "removeEntry", "removeEntry$libaums_release", "renameEntry", "renameEntry$libaums_release", "write", "write$libaums_release", "source", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class FatDirectory extends AbstractUsbFile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG;
    private final BlockDeviceDriver blockDevice;
    private final Fat32BootSector bootSector;
    private ClusterChain chain;
    private List<FatLfnDirectoryEntry> entries;
    private FatLfnDirectoryEntry entry;
    private final FAT fat;
    private final Fat32FileSystem fs;
    private boolean hasBeenInited;
    private final Map<String, FatLfnDirectoryEntry> lfnMap;

    @Nullable
    private FatDirectory parent;
    private final Map<ShortName, FatDirectoryEntry> shortNameMap;

    @Nullable
    private String volumeLabel;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FatDirectory$Companion;", "", "()V", "TAG", "", "readRoot", "Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;", "fs", "Lcom/github/mjdev/libaums/fs/fat32/Fat32FileSystem;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "fat", "Lcom/github/mjdev/libaums/fs/fat32/FAT;", "bootSector", "Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;", "readRoot$libaums_release", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final FatDirectory readRoot$libaums_release(@NotNull Fat32FileSystem fs, @NotNull BlockDeviceDriver blockDevice, @NotNull FAT fat, @NotNull Fat32BootSector bootSector) throws IOException {
            Intrinsics.k(fs, "fs");
            Intrinsics.k(blockDevice, "blockDevice");
            Intrinsics.k(fat, "fat");
            Intrinsics.k(bootSector, "bootSector");
            FatDirectory fatDirectory = new FatDirectory(fs, blockDevice, fat, bootSector, null, null);
            fatDirectory.chain = new ClusterChain(bootSector.getRootDirStartCluster(), blockDevice, fat, bootSector);
            fatDirectory.init();
            return fatDirectory;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.github.mjdev.libaums.fs.fat32.FatDirectory$init$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    final /* synthetic */ class AnonymousClass1 extends MutablePropertyReference0 {
        AnonymousClass1(FatDirectory fatDirectory) {
            super(fatDirectory);
        }

        @Override // kotlin.reflect.KProperty0
        @Nullable
        public Object get() {
            return FatDirectory.access$getChain$p((FatDirectory) this.receiver);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public String getName() {
            return "chain";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.b(FatDirectory.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getChain()Lcom/github/mjdev/libaums/fs/fat32/ClusterChain;";
        }

        public void set(@Nullable Object obj) {
            ((FatDirectory) this.receiver).chain = (ClusterChain) obj;
        }
    }

    static {
        String simpleName = FatDirectory.class.getSimpleName();
        Intrinsics.f(simpleName, "FatDirectory::class.java.simpleName");
        TAG = simpleName;
    }

    public FatDirectory(@NotNull Fat32FileSystem fs, @NotNull BlockDeviceDriver blockDevice, @NotNull FAT fat, @NotNull Fat32BootSector bootSector, @Nullable FatLfnDirectoryEntry fatLfnDirectoryEntry, @Nullable FatDirectory fatDirectory) {
        Intrinsics.k(fs, "fs");
        Intrinsics.k(blockDevice, "blockDevice");
        Intrinsics.k(fat, "fat");
        Intrinsics.k(bootSector, "bootSector");
        this.fs = fs;
        this.blockDevice = blockDevice;
        this.fat = fat;
        this.bootSector = bootSector;
        this.entry = fatLfnDirectoryEntry;
        this.parent = fatDirectory;
        this.lfnMap = new HashMap();
        this.shortNameMap = new HashMap();
    }

    public static final /* synthetic */ ClusterChain access$getChain$p(FatDirectory fatDirectory) {
        ClusterChain clusterChain = fatDirectory.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        return clusterChain;
    }

    private final void addEntry(FatLfnDirectoryEntry lfnEntry, FatDirectoryEntry entry) {
        List<FatLfnDirectoryEntry> list = this.entries;
        if (list == null) {
            Intrinsics.v();
        }
        list.add(lfnEntry);
        Map<String, FatLfnDirectoryEntry> map = this.lfnMap;
        String name$libaums_release = lfnEntry.getName$libaums_release();
        Locale locale = Locale.getDefault();
        Intrinsics.f(locale, "Locale.getDefault()");
        if (name$libaums_release == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = name$libaums_release.toLowerCase(locale);
        Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        map.put(lowerCase, lfnEntry);
        Map<ShortName, FatDirectoryEntry> map2 = this.shortNameMap;
        ShortName shortName = entry.getShortName();
        if (shortName == null) {
            Intrinsics.v();
        }
        map2.put(shortName, entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init() throws IOException {
        if (this.chain == null) {
            FatLfnDirectoryEntry fatLfnDirectoryEntry = this.entry;
            if (fatLfnDirectoryEntry == null) {
                Intrinsics.v();
            }
            this.chain = new ClusterChain(fatLfnDirectoryEntry.getStartCluster(), this.blockDevice, this.fat, this.bootSector);
        }
        if (this.entries == null) {
            this.entries = new ArrayList();
        }
        List<FatLfnDirectoryEntry> list = this.entries;
        if (list == null) {
            Intrinsics.v();
        }
        if (list.size() == 0 && !this.hasBeenInited) {
            readEntries();
        }
        this.hasBeenInited = true;
    }

    private final void readEntries() throws IOException {
        FatDirectoryEntry fatDirectoryEntry;
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        ByteBuffer buffer = ByteBuffer.allocate((int) clusterChain.getLength$libaums_release());
        ClusterChain clusterChain2 = this.chain;
        if (clusterChain2 == null) {
            Intrinsics.B("chain");
        }
        Intrinsics.f(buffer, "buffer");
        clusterChain2.read$libaums_release(0L, buffer);
        ArrayList arrayList = new ArrayList();
        buffer.flip();
        while (buffer.remaining() > 0 && (fatDirectoryEntry = FatDirectoryEntry.INSTANCE.read(buffer)) != null) {
            if (fatDirectoryEntry.isLfnEntry()) {
                arrayList.add(fatDirectoryEntry);
            } else if (fatDirectoryEntry.isVolumeLabel()) {
                if (!isRoot()) {
                    Log.w(TAG, "volume label in non root dir!");
                }
                this.volumeLabel = fatDirectoryEntry.getVolumeLabel();
                String str = TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("volume label: ");
                String str2 = this.volumeLabel;
                if (str2 == null) {
                    Intrinsics.v();
                }
                sb.append(str2);
                Log.d(str, sb.toString());
            } else if (fatDirectoryEntry.isDeleted()) {
                arrayList.clear();
            } else {
                addEntry(FatLfnDirectoryEntry.INSTANCE.read(fatDirectoryEntry, arrayList), fatDirectoryEntry);
                arrayList.clear();
            }
        }
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw new UnsupportedOperationException("This is a directory!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long createdAt() {
        if (!(!isRoot())) {
            throw new IllegalStateException("root dir!".toString());
        }
        FatLfnDirectoryEntry fatLfnDirectoryEntry = this.entry;
        if (fatLfnDirectoryEntry == null) {
            Intrinsics.v();
        }
        return fatLfnDirectoryEntry.getActualEntry().getCreatedDateTime();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void delete() throws IOException {
        if (!(!isRoot())) {
            throw new IllegalStateException("Root dir cannot be deleted!".toString());
        }
        init();
        for (UsbFile usbFile : listFiles()) {
            usbFile.delete();
        }
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.removeEntry$libaums_release(this.entry);
        FatDirectory parent2 = getParent();
        if (parent2 == null) {
            Intrinsics.v();
        }
        parent2.write$libaums_release();
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        clusterChain.setLength$libaums_release(0L);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void flush() throws IOException {
        throw new UnsupportedOperationException("This is a directory!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long getLength() {
        throw new UnsupportedOperationException("This is a directory!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public String getName() {
        FatLfnDirectoryEntry fatLfnDirectoryEntry = this.entry;
        if (fatLfnDirectoryEntry == null) {
            return "/";
        }
        if (fatLfnDirectoryEntry == null) {
            Intrinsics.v();
        }
        return fatLfnDirectoryEntry.getName$libaums_release();
    }

    @Nullable
    /* JADX INFO: renamed from: getVolumeLabel$libaums_release, reason: from getter */
    public final String getVolumeLabel() {
        return this.volumeLabel;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public boolean isDirectory() {
        return true;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public boolean isRoot() {
        return this.entry == null;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long lastAccessed() {
        if (!(!isRoot())) {
            throw new IllegalStateException("root dir!".toString());
        }
        FatLfnDirectoryEntry fatLfnDirectoryEntry = this.entry;
        if (fatLfnDirectoryEntry == null) {
            Intrinsics.v();
        }
        return fatLfnDirectoryEntry.getActualEntry().getLastAccessedDateTime();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long lastModified() {
        if (!(!isRoot())) {
            throw new IllegalStateException("root dir!".toString());
        }
        FatLfnDirectoryEntry fatLfnDirectoryEntry = this.entry;
        if (fatLfnDirectoryEntry == null) {
            Intrinsics.v();
        }
        return fatLfnDirectoryEntry.getActualEntry().getLastModifiedDateTime();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public String[] list() throws IOException {
        init();
        List<FatLfnDirectoryEntry> list = this.entries;
        if (list == null) {
            Intrinsics.v();
        }
        ArrayList arrayList = new ArrayList(list.size());
        List<FatLfnDirectoryEntry> list2 = this.entries;
        if (list2 == null) {
            Intrinsics.v();
        }
        Iterator<FatLfnDirectoryEntry> it = list2.iterator();
        while (it.hasNext()) {
            String name$libaums_release = it.next().getName$libaums_release();
            if ((!Intrinsics.e(name$libaums_release, FileUtils.FILE_EXTENSION_SEPARATOR)) && (!Intrinsics.e(name$libaums_release, ".."))) {
                arrayList.add(name$libaums_release);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public UsbFile[] listFiles() throws IOException {
        UsbFile fatDirectory;
        init();
        List<FatLfnDirectoryEntry> list = this.entries;
        if (list == null) {
            Intrinsics.v();
        }
        ArrayList arrayList = new ArrayList(list.size());
        List<FatLfnDirectoryEntry> list2 = this.entries;
        if (list2 == null) {
            Intrinsics.v();
        }
        for (FatLfnDirectoryEntry fatLfnDirectoryEntry : list2) {
            String name$libaums_release = fatLfnDirectoryEntry.getName$libaums_release();
            if (!Intrinsics.e(name$libaums_release, FileUtils.FILE_EXTENSION_SEPARATOR) && !Intrinsics.e(name$libaums_release, "..")) {
                String str = isRoot() ? "/" + fatLfnDirectoryEntry.getName$libaums_release() : getAbsolutePath() + "/" + fatLfnDirectoryEntry.getName$libaums_release();
                if (this.fs.getFileCache$libaums_release().get(str) != null) {
                    UsbFile usbFile = this.fs.getFileCache$libaums_release().get(str);
                    if (usbFile == null) {
                        Intrinsics.v();
                    }
                    fatDirectory = usbFile;
                } else {
                    fatDirectory = fatLfnDirectoryEntry.isDirectory() ? new FatDirectory(this.fs, this.blockDevice, this.fat, this.bootSector, fatLfnDirectoryEntry, this) : new FatFile(this.blockDevice, this.fat, this.bootSector, fatLfnDirectoryEntry, this);
                }
                Intrinsics.f(fatDirectory, "when {\n                f…ntry, this)\n            }");
                this.fs.getFileCache$libaums_release().put(str, fatDirectory);
                arrayList.add(fatDirectory);
            }
        }
        Object[] array = arrayList.toArray(new UsbFile[0]);
        if (array != null) {
            return (UsbFile[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void move$libaums_release(@NotNull FatLfnDirectoryEntry entry, @NotNull UsbFile destination) throws IOException {
        Intrinsics.k(entry, "entry");
        Intrinsics.k(destination, "destination");
        if (!destination.isDirectory()) {
            throw new IllegalStateException("destination cannot be a file!".toString());
        }
        if (!(destination instanceof FatDirectory)) {
            throw new IllegalStateException("cannot move between different filesystems!".toString());
        }
        FatDirectory fatDirectory = (FatDirectory) destination;
        Map<String, FatLfnDirectoryEntry> map = fatDirectory.lfnMap;
        String name$libaums_release = entry.getName$libaums_release();
        Locale locale = Locale.getDefault();
        Intrinsics.f(locale, "Locale.getDefault()");
        if (name$libaums_release == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = name$libaums_release.toLowerCase(locale);
        Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (map.containsKey(lowerCase)) {
            throw new IOException("item already exists in destination!");
        }
        init();
        fatDirectory.init();
        removeEntry$libaums_release(entry);
        fatDirectory.addEntry(entry, entry.getActualEntry());
        write$libaums_release();
        fatDirectory.write$libaums_release();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void moveTo(@NotNull UsbFile destination) throws IOException {
        Intrinsics.k(destination, "destination");
        if (!(!isRoot())) {
            throw new IllegalStateException("cannot move root dir!".toString());
        }
        if (!destination.isDirectory()) {
            throw new IllegalStateException("destination cannot be a file!".toString());
        }
        if (!(destination instanceof FatDirectory)) {
            throw new IllegalStateException("cannot move between different filesystems!".toString());
        }
        FatDirectory fatDirectory = (FatDirectory) destination;
        Map<String, FatLfnDirectoryEntry> map = fatDirectory.lfnMap;
        FatLfnDirectoryEntry fatLfnDirectoryEntry = this.entry;
        if (fatLfnDirectoryEntry == null) {
            Intrinsics.v();
        }
        String name$libaums_release = fatLfnDirectoryEntry.getName$libaums_release();
        Locale locale = Locale.getDefault();
        Intrinsics.f(locale, "Locale.getDefault()");
        if (name$libaums_release == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = name$libaums_release.toLowerCase(locale);
        Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (map.containsKey(lowerCase)) {
            throw new IOException("item already exists in destination!");
        }
        init();
        fatDirectory.init();
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.removeEntry$libaums_release(this.entry);
        FatLfnDirectoryEntry fatLfnDirectoryEntry2 = this.entry;
        if (fatLfnDirectoryEntry2 == null) {
            Intrinsics.v();
        }
        FatLfnDirectoryEntry fatLfnDirectoryEntry3 = this.entry;
        if (fatLfnDirectoryEntry3 == null) {
            Intrinsics.v();
        }
        fatDirectory.addEntry(fatLfnDirectoryEntry2, fatLfnDirectoryEntry3.getActualEntry());
        FatDirectory parent2 = getParent();
        if (parent2 == null) {
            Intrinsics.v();
        }
        parent2.write$libaums_release();
        fatDirectory.write$libaums_release();
        setParent(fatDirectory);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void read(long offset, @NotNull ByteBuffer destination) throws IOException {
        Intrinsics.k(destination, "destination");
        throw new UnsupportedOperationException("This is a directory!");
    }

    public final void removeEntry$libaums_release(@Nullable FatLfnDirectoryEntry lfnEntry) {
        List<FatLfnDirectoryEntry> list = this.entries;
        if (list == null) {
            Intrinsics.v();
        }
        List<FatLfnDirectoryEntry> list2 = list;
        if (list2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        }
        TypeIntrinsics.a(list2).remove(lfnEntry);
        Map<String, FatLfnDirectoryEntry> map = this.lfnMap;
        if (lfnEntry == null) {
            Intrinsics.v();
        }
        String name$libaums_release = lfnEntry.getName$libaums_release();
        Locale locale = Locale.getDefault();
        Intrinsics.f(locale, "Locale.getDefault()");
        if (name$libaums_release == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = name$libaums_release.toLowerCase(locale);
        Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        map.remove(lowerCase);
        Map<ShortName, FatDirectoryEntry> map2 = this.shortNameMap;
        ShortName shortName = lfnEntry.getActualEntry().getShortName();
        if (map2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
        TypeIntrinsics.d(map2).remove(shortName);
    }

    public final void renameEntry$libaums_release(@Nullable FatLfnDirectoryEntry lfnEntry, @NotNull String newName) throws IOException {
        Intrinsics.k(newName, "newName");
        if (lfnEntry == null) {
            Intrinsics.v();
        }
        if (Intrinsics.e(lfnEntry.getName$libaums_release(), newName)) {
            return;
        }
        removeEntry$libaums_release(lfnEntry);
        lfnEntry.setName(newName, ShortNameGenerator.INSTANCE.generateShortName(newName, this.shortNameMap.keySet()));
        addEntry(lfnEntry, lfnEntry.getActualEntry());
        write$libaums_release();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void setLength(long j7) {
        throw new UnsupportedOperationException("This is a directory!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void setName(@NotNull String newName) throws IOException {
        Intrinsics.k(newName, "newName");
        if (!(!isRoot())) {
            throw new IllegalStateException("Cannot rename root dir!".toString());
        }
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.renameEntry$libaums_release(this.entry, newName);
    }

    public void setParent(@Nullable FatDirectory fatDirectory) {
        this.parent = fatDirectory;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void write(long offset, @NotNull ByteBuffer source) throws IOException {
        Intrinsics.k(source, "source");
        throw new UnsupportedOperationException("This is a directory!");
    }

    public final void write$libaums_release() throws IOException {
        init();
        int entryCount = 0;
        boolean z6 = isRoot() && this.volumeLabel != null;
        List<FatLfnDirectoryEntry> list = this.entries;
        if (list == null) {
            Intrinsics.v();
        }
        Iterator<FatLfnDirectoryEntry> it = list.iterator();
        while (it.hasNext()) {
            entryCount += it.next().getEntryCount();
        }
        if (z6) {
            entryCount++;
        }
        long j7 = entryCount * 32;
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        clusterChain.setLength$libaums_release(j7);
        ClusterChain clusterChain2 = this.chain;
        if (clusterChain2 == null) {
            Intrinsics.B("chain");
        }
        ByteBuffer buffer = ByteBuffer.allocate((int) clusterChain2.getLength$libaums_release());
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        if (z6) {
            FatDirectoryEntry.Companion companion = FatDirectoryEntry.INSTANCE;
            String str = this.volumeLabel;
            if (str == null) {
                Intrinsics.v();
            }
            FatDirectoryEntry fatDirectoryEntryCreateVolumeLabel = companion.createVolumeLabel(str);
            Intrinsics.f(buffer, "buffer");
            fatDirectoryEntryCreateVolumeLabel.serialize(buffer);
        }
        List<FatLfnDirectoryEntry> list2 = this.entries;
        if (list2 == null) {
            Intrinsics.v();
        }
        for (FatLfnDirectoryEntry fatLfnDirectoryEntry : list2) {
            Intrinsics.f(buffer, "buffer");
            fatLfnDirectoryEntry.serialize(buffer);
        }
        if (j7 % ((long) this.bootSector.getBytesPerCluster()) != 0 || j7 == 0) {
            buffer.put(new byte[buffer.remaining()]);
        }
        buffer.flip();
        ClusterChain clusterChain3 = this.chain;
        if (clusterChain3 == null) {
            Intrinsics.B("chain");
        }
        Intrinsics.f(buffer, "buffer");
        clusterChain3.write$libaums_release(0L, buffer);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public FatDirectory createDirectory(@NotNull String name) throws IOException {
        long startCluster;
        Intrinsics.k(name, "name");
        Map<String, FatLfnDirectoryEntry> map = this.lfnMap;
        Locale locale = Locale.getDefault();
        Intrinsics.f(locale, "Locale.getDefault()");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (map.containsKey(lowerCase)) {
            throw new IOException("Item already exists!");
        }
        init();
        ShortName shortNameGenerateShortName = ShortNameGenerator.INSTANCE.generateShortName(name, this.shortNameMap.keySet());
        FatLfnDirectoryEntry fatLfnDirectoryEntry = new FatLfnDirectoryEntry(name, shortNameGenerateShortName);
        fatLfnDirectoryEntry.setDirectory();
        long jLongValue = this.fat.alloc$libaums_release(new Long[0], 1)[0].longValue();
        fatLfnDirectoryEntry.setStartCluster(jLongValue);
        Log.d(TAG, "adding entry: " + fatLfnDirectoryEntry + " with short name: " + shortNameGenerateShortName);
        addEntry(fatLfnDirectoryEntry, fatLfnDirectoryEntry.getActualEntry());
        write$libaums_release();
        FatDirectory fatDirectory = new FatDirectory(this.fs, this.blockDevice, this.fat, this.bootSector, fatLfnDirectoryEntry, this);
        fatDirectory.hasBeenInited = true;
        fatDirectory.entries = new ArrayList();
        FatLfnDirectoryEntry fatLfnDirectoryEntry2 = new FatLfnDirectoryEntry((String) null, new ShortName(FileUtils.FILE_EXTENSION_SEPARATOR, ""));
        fatLfnDirectoryEntry2.setDirectory();
        fatLfnDirectoryEntry2.setStartCluster(jLongValue);
        FatLfnDirectoryEntry.Companion companion = FatLfnDirectoryEntry.INSTANCE;
        companion.copyDateTime(fatLfnDirectoryEntry, fatLfnDirectoryEntry2);
        fatDirectory.addEntry(fatLfnDirectoryEntry2, fatLfnDirectoryEntry2.getActualEntry());
        FatLfnDirectoryEntry fatLfnDirectoryEntry3 = new FatLfnDirectoryEntry((String) null, new ShortName("..", ""));
        fatLfnDirectoryEntry3.setDirectory();
        if (isRoot()) {
            startCluster = 0;
        } else {
            FatLfnDirectoryEntry fatLfnDirectoryEntry4 = this.entry;
            if (fatLfnDirectoryEntry4 == null) {
                Intrinsics.v();
            }
            startCluster = fatLfnDirectoryEntry4.getStartCluster();
        }
        fatLfnDirectoryEntry3.setStartCluster(startCluster);
        companion.copyDateTime(fatLfnDirectoryEntry, fatLfnDirectoryEntry3);
        fatDirectory.addEntry(fatLfnDirectoryEntry3, fatLfnDirectoryEntry3.getActualEntry());
        fatDirectory.write$libaums_release();
        this.fs.getFileCache$libaums_release().put(fatDirectory.getAbsolutePath(), fatDirectory);
        return fatDirectory;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public FatFile createFile(@NotNull String name) throws IOException {
        Intrinsics.k(name, "name");
        Map<String, FatLfnDirectoryEntry> map = this.lfnMap;
        Locale locale = Locale.getDefault();
        Intrinsics.f(locale, "Locale.getDefault()");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (map.containsKey(lowerCase)) {
            throw new IOException("Item already exists!");
        }
        init();
        ShortName shortNameGenerateShortName = ShortNameGenerator.INSTANCE.generateShortName(name, this.shortNameMap.keySet());
        FatLfnDirectoryEntry fatLfnDirectoryEntry = new FatLfnDirectoryEntry(name, shortNameGenerateShortName);
        fatLfnDirectoryEntry.setStartCluster(this.fat.alloc$libaums_release(new Long[0], 1)[0].longValue());
        Log.d(TAG, "adding entry: " + fatLfnDirectoryEntry + " with short name: " + shortNameGenerateShortName);
        addEntry(fatLfnDirectoryEntry, fatLfnDirectoryEntry.getActualEntry());
        write$libaums_release();
        FatFile fatFile = new FatFile(this.blockDevice, this.fat, this.bootSector, fatLfnDirectoryEntry, this);
        this.fs.getFileCache$libaums_release().put(fatFile.getAbsolutePath(), fatFile);
        return fatFile;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @Nullable
    public FatDirectory getParent() {
        return this.parent;
    }
}
