package kotlin.collections.builders;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.d;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u000e\b\u0000\u0018\u0000 \u0091\u0001*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\f\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001BI\b\u0002\u0012\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0016\u0012\u0006\u0010b\u001a\u00020_\u0012\u0006\u0010d\u001a\u00020_\u0012\u0006\u0010g\u001a\u00020\f\u0012\u0006\u0010i\u001a\u00020\f¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001B\n\b\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u000bB\u0013\b\u0016\u0012\u0007\u0010\u0090\u0001\u001a\u00020\f¢\u0006\u0005\b\u008e\u0001\u0010\u000fJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u0017\u0010\u0002\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0002\u0010\u000fJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0013J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u000fJ\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u000fJ\u001f\u0010)\u001a\u00020\u00112\u000e\u0010(\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030'H\u0002¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00112\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+H\u0002¢\u0006\u0004\b-\u0010.J)\u00101\u001a\u00020\u00112\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+0/H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010'¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00112\u0006\u0010!\u001a\u00028\u0001H\u0016¢\u0006\u0004\b9\u00108J\u001a\u0010:\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u0001H\u0016¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020\t2\u0014\u00100\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010'H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b@\u0010;J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u000bJ\u001a\u0010B\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\bB\u00108J\u000f\u0010C\u001a\u00020\fH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\tH\u0000¢\u0006\u0004\bH\u0010\u000bJ\u0017\u0010I\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00028\u0000H\u0000¢\u0006\u0004\bI\u0010\u001bJ\u0017\u0010J\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00028\u0000H\u0000¢\u0006\u0004\bJ\u00108J#\u0010K\u001a\u00020\u00112\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+H\u0000¢\u0006\u0004\bK\u0010.J\u001b\u0010M\u001a\u00020\u00112\n\u0010L\u001a\u0006\u0012\u0002\b\u00030/H\u0000¢\u0006\u0004\bM\u00102J#\u0010N\u001a\u00020\u00112\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+H\u0000¢\u0006\u0004\bN\u0010.J\u0017\u0010P\u001a\u00020\u00112\u0006\u0010O\u001a\u00028\u0001H\u0000¢\u0006\u0004\bP\u00108J\u001b\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010QH\u0000¢\u0006\u0004\bR\u0010SJ\u001b\u0010U\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010TH\u0000¢\u0006\u0004\bU\u0010VJ\u001b\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010WH\u0000¢\u0006\u0004\bX\u0010YR\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010g\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010fR\u0016\u0010k\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010fR\u0016\u0010m\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010fR$\u0010q\u001a\u00020\f2\u0006\u0010n\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bo\u0010f\u001a\u0004\bp\u0010DR\u001e\u0010u\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001e\u0010y\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR$\u0010}\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R%\u0010\u0080\u0001\u001a\u00020\u00112\u0006\u0010n\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b~\u0010J\u001a\u0004\b\u007f\u00106R\u0015\u0010\u0081\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010DR\u001e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0086\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R+\u0010\u008c\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008a\u00010\u0082\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0084\u0001R\u0015\u0010\u008d\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010D¨\u0006\u0098\u0001"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "", "U", "()V", "", "n", ExifInterface.LONGITUDE_EAST, "(I)V", "extraCapacity", "", "b0", "(I)Z", "minCapacity", "D", "", bc.aK, "()[Ljava/lang/Object;", "key", "O", "(Ljava/lang/Object;)I", bc.aJ, "newHashSize", bc.aI, ExifInterface.GPS_DIRECTION_TRUE, "G", EasyDriveProp.VALUE, "H", "index", "X", "removedHash", "Y", "", "other", "C", "(Ljava/util/Map;)Z", "", "entry", ExifInterface.LATITUDE_SOUTH, "(Ljava/util/Map$Entry;)Z", "", TypedValues.TransitionType.S_FROM, "R", "(Ljava/util/Collection;)Z", "w", "()Ljava/util/Map;", "isEmpty", "()Z", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "y", "r", "Z", "B", "m", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.LONGITUDE_WEST, "element", "a0", "Lkotlin/collections/builders/MapBuilder$KeysItr;", "Q", "()Lkotlin/collections/builders/MapBuilder$KeysItr;", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "c0", "()Lkotlin/collections/builders/MapBuilder$ValuesItr;", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "F", "()Lkotlin/collections/builders/MapBuilder$EntriesItr;", "b", "[Ljava/lang/Object;", "keysArray", "f0", "valuesArray", "", "g0", "[I", "presenceArray", "h0", "hashArray", "i0", "I", "maxProbeDistance", "j0", "length", "k0", "hashShift", "l0", "modCount", "<set-?>", "m0", "M", "size", "Lkotlin/collections/builders/MapBuilderKeys;", "n0", "Lkotlin/collections/builders/MapBuilderKeys;", "keysView", "Lkotlin/collections/builders/MapBuilderValues;", "o0", "Lkotlin/collections/builders/MapBuilderValues;", "valuesView", "Lkotlin/collections/builders/MapBuilderEntries;", "p0", "Lkotlin/collections/builders/MapBuilderEntries;", "entriesView", "q0", "P", "isReadOnly", "hashSize", "", "L", "()Ljava/util/Set;", "keys", "", "N", "()Ljava/util/Collection;", "values", "", "J", "entries", "capacity", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "initialCapacity", "r0", "Companion", "EntriesItr", "EntryRef", "Itr", "KeysItr", "ValuesItr", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,728:1\n1#2:729\n*E\n"})
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final MapBuilder f48891s0;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object[] keysArray;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private Object[] valuesArray;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private int[] presenceArray;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private int[] hashArray;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private int maxProbeDistance;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private int length;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private int hashShift;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private int modCount;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private MapBuilderKeys keysView;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private MapBuilderValues valuesView;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private MapBuilderEntries entriesView;

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private boolean isReadOnly;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\f\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "", "capacity", bc.aL, "(I)I", "hashSize", "d", "Lkotlin/collections/builders/MapBuilder;", "", "Empty", "Lkotlin/collections/builders/MapBuilder;", "e", "()Lkotlin/collections/builders/MapBuilder;", "INITIAL_CAPACITY", "I", "INITIAL_MAX_PROBE_DISTANCE", "MAGIC", "TOMBSTONE", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int capacity) {
            return Integer.highestOneBit(d.f(capacity, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int hashSize) {
            return Integer.numberOfLeadingZeros(hashSize) + 1;
        }

        public final MapBuilder e() {
            return MapBuilder.f48891s0;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0004B\u001b\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "o", "()Lkotlin/collections/builders/MapBuilder$EntryRef;", "", "q", "()I", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "", "p", "(Ljava/lang/StringBuilder;)V", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntriesItr(MapBuilder map) {
            super(map);
            Intrinsics.j(map, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public EntryRef next() {
            f();
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m(index + 1);
            n(index);
            EntryRef entryRef = new EntryRef(getMap(), getLastIndex());
            l();
            return entryRef;
        }

        public final void p(StringBuilder sb) {
            Intrinsics.j(sb, "sb");
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m(index + 1);
            n(index);
            Object obj = getMap().keysArray[getLastIndex()];
            if (obj == getMap()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = getMap().valuesArray;
            Intrinsics.g(objArr);
            Object obj2 = objArr[getLastIndex()];
            if (obj2 == getMap()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            l();
        }

        public final int q() {
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m(index + 1);
            n(index);
            Object obj = getMap().keysArray[getLastIndex()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = getMap().valuesArray;
            Intrinsics.g(objArr);
            Object obj2 = objArr[getLastIndex()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            l();
            return iHashCode2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B#\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0012\u0012\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u0005\u001a\u00028\u00032\u0006\u0010\u0004\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006 "}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/collections/builders/MapBuilder;", "b", "Lkotlin/collections/builders/MapBuilder;", "map", "f0", "I", "index", "getKey", "()Ljava/lang/Object;", "key", "getValue", EasyDriveProp.VALUE, "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final MapBuilder map;

        /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
        private final int index;

        public EntryRef(MapBuilder map, int i7) {
            Intrinsics.j(map, "map");
            this.map = map;
            this.index = i7;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object other) {
            if (other instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) other;
                if (Intrinsics.e(entry.getKey(), getKey()) && Intrinsics.e(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.map.keysArray[this.index];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            Object[] objArr = this.map.valuesArray;
            Intrinsics.g(objArr);
            return objArr[this.index];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object newValue) {
            this.map.y();
            Object[] objArrV = this.map.v();
            int i7 = this.index;
            Object obj = objArrV[i7];
            objArrV[i7] = newValue;
            return obj;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f¢\u0006\u0004\b \u0010!J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\u0006R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014¨\u0006\""}, d2 = {"Lkotlin/collections/builders/MapBuilder$Itr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "", "l", "()V", "", "hasNext", "()Z", "remove", "f", "Lkotlin/collections/builders/MapBuilder;", "b", "Lkotlin/collections/builders/MapBuilder;", "k", "()Lkotlin/collections/builders/MapBuilder;", "map", "", "f0", "I", "g", "()I", "m", "(I)V", "index", "g0", bc.aM, "n", "lastIndex", "h0", "expectedModCount", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,728:1\n1#2:729\n*E\n"})
    public static class Itr<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final MapBuilder map;

        /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
        private int index;

        /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
        private int lastIndex;

        /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
        private int expectedModCount;

        public Itr(MapBuilder map) {
            Intrinsics.j(map, "map");
            this.map = map;
            this.lastIndex = -1;
            this.expectedModCount = map.modCount;
            l();
        }

        public final void f() {
            if (this.map.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getLastIndex() {
            return this.lastIndex;
        }

        public final boolean hasNext() {
            return this.index < this.map.length;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final MapBuilder getMap() {
            return this.map;
        }

        public final void l() {
            while (this.index < this.map.length) {
                int[] iArr = this.map.presenceArray;
                int i7 = this.index;
                if (iArr[i7] >= 0) {
                    return;
                } else {
                    this.index = i7 + 1;
                }
            }
        }

        public final void m(int i7) {
            this.index = i7;
        }

        public final void n(int i7) {
            this.lastIndex = i7;
        }

        public final void remove() {
            f();
            if (this.lastIndex == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
            }
            this.map.y();
            this.map.X(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = this.map.modCount;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeysItr(MapBuilder map) {
            super(map);
            Intrinsics.j(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            f();
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m(index + 1);
            n(index);
            Object obj = getMap().keysArray[getLastIndex()];
            l();
            return obj;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValuesItr(MapBuilder map) {
            super(map);
            Intrinsics.j(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            f();
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m(index + 1);
            n(index);
            Object[] objArr = getMap().valuesArray;
            Intrinsics.g(objArr);
            Object obj = objArr[getLastIndex()];
            l();
            return obj;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        f48891s0 = mapBuilder;
    }

    private MapBuilder(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i7, int i8) {
        this.keysArray = objArr;
        this.valuesArray = objArr2;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i7;
        this.length = i8;
        this.hashShift = INSTANCE.d(K());
    }

    private final boolean C(Map other) {
        return size() == other.size() && A(other.entrySet());
    }

    private final void D(int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > I()) {
            int iE = AbstractList.INSTANCE.e(I(), minCapacity);
            this.keysArray = ListBuilderKt.e(this.keysArray, iE);
            Object[] objArr = this.valuesArray;
            this.valuesArray = objArr != null ? ListBuilderKt.e(objArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iE);
            Intrinsics.i(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iC = INSTANCE.c(iE);
            if (iC > K()) {
                V(iC);
            }
        }
    }

    private final void E(int n6) {
        if (b0(n6)) {
            V(K());
        } else {
            D(this.length + n6);
        }
    }

    private final int G(Object key) {
        int iO = O(key);
        int i7 = this.maxProbeDistance;
        while (true) {
            int i8 = this.hashArray[iO];
            if (i8 == 0) {
                return -1;
            }
            if (i8 > 0) {
                int i9 = i8 - 1;
                if (Intrinsics.e(this.keysArray[i9], key)) {
                    return i9;
                }
            }
            i7--;
            if (i7 < 0) {
                return -1;
            }
            iO = iO == 0 ? K() - 1 : iO - 1;
        }
    }

    private final int H(Object value) {
        int i7 = this.length;
        while (true) {
            i7--;
            if (i7 < 0) {
                return -1;
            }
            if (this.presenceArray[i7] >= 0) {
                Object[] objArr = this.valuesArray;
                Intrinsics.g(objArr);
                if (Intrinsics.e(objArr[i7], value)) {
                    return i7;
                }
            }
        }
    }

    private final int K() {
        return this.hashArray.length;
    }

    private final int O(Object key) {
        return ((key != null ? key.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    private final boolean R(Collection from) {
        boolean z6 = false;
        if (from.isEmpty()) {
            return false;
        }
        E(from.size());
        Iterator it = from.iterator();
        while (it.hasNext()) {
            if (S((Map.Entry) it.next())) {
                z6 = true;
            }
        }
        return z6;
    }

    private final boolean S(Map.Entry entry) {
        int iR = r(entry.getKey());
        Object[] objArrV = v();
        if (iR >= 0) {
            objArrV[iR] = entry.getValue();
            return true;
        }
        int i7 = (-iR) - 1;
        if (Intrinsics.e(entry.getValue(), objArrV[i7])) {
            return false;
        }
        objArrV[i7] = entry.getValue();
        return true;
    }

    private final boolean T(int i7) {
        int iO = O(this.keysArray[i7]);
        int i8 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iO] == 0) {
                iArr[iO] = i7 + 1;
                this.presenceArray[i7] = iO;
                return true;
            }
            i8--;
            if (i8 < 0) {
                return false;
            }
            iO = iO == 0 ? K() - 1 : iO - 1;
        }
    }

    private final void U() {
        this.modCount++;
    }

    private final void V(int newHashSize) {
        U();
        if (this.length > size()) {
            z();
        }
        int i7 = 0;
        if (newHashSize != K()) {
            this.hashArray = new int[newHashSize];
            this.hashShift = INSTANCE.d(newHashSize);
        } else {
            ArraysKt___ArraysJvmKt.n(this.hashArray, 0, 0, K());
        }
        while (i7 < this.length) {
            int i8 = i7 + 1;
            if (!T(i7)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i7 = i8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(int index) {
        ListBuilderKt.f(this.keysArray, index);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            ListBuilderKt.f(objArr, index);
        }
        Y(this.presenceArray[index]);
        this.presenceArray[index] = -1;
        this.size = size() - 1;
        U();
    }

    private final void Y(int removedHash) {
        int iJ = d.j(this.maxProbeDistance * 2, K() / 2);
        int i7 = 0;
        int i8 = removedHash;
        do {
            removedHash = removedHash == 0 ? K() - 1 : removedHash - 1;
            i7++;
            if (i7 > this.maxProbeDistance) {
                this.hashArray[i8] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i9 = iArr[removedHash];
            if (i9 == 0) {
                iArr[i8] = 0;
                return;
            }
            if (i9 < 0) {
                iArr[i8] = -1;
            } else {
                int i10 = i9 - 1;
                if (((O(this.keysArray[i10]) - removedHash) & (K() - 1)) >= i7) {
                    this.hashArray[i8] = i9;
                    this.presenceArray[i10] = i8;
                }
                iJ--;
            }
            i8 = removedHash;
            i7 = 0;
            iJ--;
        } while (iJ >= 0);
        this.hashArray[i8] = -1;
    }

    private final boolean b0(int extraCapacity) {
        int I = I();
        int i7 = this.length;
        int i8 = I - i7;
        int size = i7 - size();
        return i8 < extraCapacity && i8 + size >= extraCapacity && size >= I() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] v() {
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = ListBuilderKt.d(I());
        this.valuesArray = objArrD;
        return objArrD;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    private final void z() {
        int i7;
        Object[] objArr = this.valuesArray;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.length;
            if (i8 >= i7) {
                break;
            }
            if (this.presenceArray[i8] >= 0) {
                Object[] objArr2 = this.keysArray;
                objArr2[i9] = objArr2[i8];
                if (objArr != null) {
                    objArr[i9] = objArr[i8];
                }
                i9++;
            }
            i8++;
        }
        ListBuilderKt.g(this.keysArray, i9, i7);
        if (objArr != null) {
            ListBuilderKt.g(objArr, i9, this.length);
        }
        this.length = i9;
    }

    public final boolean A(Collection m6) {
        Intrinsics.j(m6, "m");
        for (Object obj : m6) {
            if (obj != null) {
                try {
                    if (!B((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean B(Map.Entry entry) {
        Intrinsics.j(entry, "entry");
        int iG = G(entry.getKey());
        if (iG < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.g(objArr);
        return Intrinsics.e(objArr[iG], entry.getValue());
    }

    public final EntriesItr F() {
        return new EntriesItr(this);
    }

    public final int I() {
        return this.keysArray.length;
    }

    public Set J() {
        MapBuilderEntries mapBuilderEntries = this.entriesView;
        if (mapBuilderEntries != null) {
            return mapBuilderEntries;
        }
        MapBuilderEntries mapBuilderEntries2 = new MapBuilderEntries(this);
        this.entriesView = mapBuilderEntries2;
        return mapBuilderEntries2;
    }

    public Set L() {
        MapBuilderKeys mapBuilderKeys = this.keysView;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys mapBuilderKeys2 = new MapBuilderKeys(this);
        this.keysView = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public int getSize() {
        return this.size;
    }

    public Collection N() {
        MapBuilderValues mapBuilderValues = this.valuesView;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues mapBuilderValues2 = new MapBuilderValues(this);
        this.valuesView = mapBuilderValues2;
        return mapBuilderValues2;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    public final KeysItr Q() {
        return new KeysItr(this);
    }

    public final boolean W(Map.Entry entry) {
        Intrinsics.j(entry, "entry");
        y();
        int iG = G(entry.getKey());
        if (iG < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.g(objArr);
        if (!Intrinsics.e(objArr[iG], entry.getValue())) {
            return false;
        }
        X(iG);
        return true;
    }

    public final boolean Z(Object key) {
        y();
        int iG = G(key);
        if (iG < 0) {
            return false;
        }
        X(iG);
        return true;
    }

    public final boolean a0(Object element) {
        y();
        int iH = H(element);
        if (iH < 0) {
            return false;
        }
        X(iH);
        return true;
    }

    public final ValuesItr c0() {
        return new ValuesItr(this);
    }

    @Override // java.util.Map
    public void clear() {
        y();
        int i7 = this.length - 1;
        if (i7 >= 0) {
            int i8 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i9 = iArr[i8];
                if (i9 >= 0) {
                    this.hashArray[i9] = 0;
                    iArr[i8] = -1;
                }
                if (i8 == i7) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        ListBuilderKt.g(this.keysArray, 0, this.length);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            ListBuilderKt.g(objArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        U();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return G(key) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return H(value) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return J();
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        return other == this || ((other instanceof Map) && C((Map) other));
    }

    @Override // java.util.Map
    public Object get(Object key) {
        int iG = G(key);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.g(objArr);
        return objArr[iG];
    }

    @Override // java.util.Map
    public int hashCode() {
        EntriesItr entriesItrF = F();
        int iQ = 0;
        while (entriesItrF.hasNext()) {
            iQ += entriesItrF.q();
        }
        return iQ;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return L();
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        y();
        int iR = r(key);
        Object[] objArrV = v();
        if (iR >= 0) {
            objArrV[iR] = value;
            return null;
        }
        int i7 = (-iR) - 1;
        Object obj = objArrV[i7];
        objArrV[i7] = value;
        return obj;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        Intrinsics.j(from, "from");
        y();
        R(from.entrySet());
    }

    public final int r(Object key) {
        y();
        while (true) {
            int iO = O(key);
            int iJ = d.j(this.maxProbeDistance * 2, K() / 2);
            int i7 = 0;
            while (true) {
                int i8 = this.hashArray[iO];
                if (i8 <= 0) {
                    if (this.length >= I()) {
                        E(1);
                        break;
                    }
                    int i9 = this.length;
                    int i10 = i9 + 1;
                    this.length = i10;
                    this.keysArray[i9] = key;
                    this.presenceArray[i9] = iO;
                    this.hashArray[iO] = i10;
                    this.size = size() + 1;
                    U();
                    if (i7 > this.maxProbeDistance) {
                        this.maxProbeDistance = i7;
                    }
                    return i9;
                }
                if (Intrinsics.e(this.keysArray[i8 - 1], key)) {
                    return -i8;
                }
                i7++;
                if (i7 > iJ) {
                    V(K() * 2);
                    break;
                }
                iO = iO == 0 ? K() - 1 : iO - 1;
            }
        }
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        y();
        int iG = G(key);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.g(objArr);
        Object obj = objArr[iG];
        X(iG);
        return obj;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        EntriesItr entriesItrF = F();
        int i7 = 0;
        while (entriesItrF.hasNext()) {
            if (i7 > 0) {
                sb.append(SearchAddress.SEPARATOR);
            }
            entriesItrF.p(sb);
            i7++;
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return N();
    }

    public final Map w() {
        y();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = f48891s0;
        Intrinsics.h(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    public final void y() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i7) {
        this(ListBuilderKt.d(i7), null, new int[i7], new int[INSTANCE.c(i7)], 2, 0);
    }
}
