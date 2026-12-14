package kotlin.collections.builders;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0016\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0000\u0018\u0000 c*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003deWB\u0011\u0012\b\b\u0002\u0010a\u001a\u00020\u000e¢\u0006\u0004\bb\u0010\u0011J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0001\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\u001bJ5\u0010)\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b0\u0010$J \u00101\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u00104J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0096\u0002¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00028\u000009H\u0016¢\u0006\u0004\b:\u0010;J\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000092\u0006\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010<J\u0017\u0010=\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010=\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u0010\u001eJ\u001d\u0010?\u001a\u00020\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b?\u0010@J%\u0010?\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b?\u0010AJ\u000f\u0010B\u001a\u00020\u000bH\u0016¢\u0006\u0004\bB\u0010\rJ\u0017\u0010C\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010$J\u0017\u0010D\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\bD\u0010>J\u001d\u0010E\u001a\u00020\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\bE\u0010@J\u001d\u0010F\u001a\u00020\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\bF\u0010@J%\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u000eH\u0016¢\u0006\u0004\bI\u0010JJ)\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00010L\"\u0004\b\u0001\u0010K2\f\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00010LH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0LH\u0016¢\u0006\u0004\bN\u0010PJ\u001a\u0010Q\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\bQ\u0010>J\u000f\u0010R\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VR\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010\u001aR\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010S¨\u0006f"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", ExifInterface.LONGITUDE_EAST, "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "", "L", "()V", "", "n", "H", "(I)V", "minCapacity", "G", "", "other", "", "F", "(Ljava/util/List;)Z", bc.aI, "I", "(II)V", "element", "C", "(ILjava/lang/Object;)V", "", "elements", "B", "(ILjava/util/Collection;I)V", "M", "(I)Ljava/lang/Object;", "rangeOffset", "rangeLength", "N", "retain", "O", "(IILjava/util/Collection;Z)I", "D", "()Ljava/util/List;", "isEmpty", "()Z", "index", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", EasyDriveProp.APP_ADD, "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "clear", "r", "remove", "removeAll", "retainAll", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", ExifInterface.GPS_DIRECTION_TRUE, "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "[Ljava/lang/Object;", "backing", "f0", "length", "g0", "Z", "isReadOnly", "g", "size", "initialCapacity", "<init>", "h0", "BuilderSubList", bc.aB, "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final a f48872h0 = new a(null);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final ListBuilder f48873i0;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object[] backing;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private int length;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private boolean isReadOnly;

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0016\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001eBC\u0012\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010G\u0012\u0006\u0010V\u001a\u00020\u0015\u0012\u0006\u0010X\u001a\u00020\u0015\u0012\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000\u0012\f\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00010\\¢\u0006\u0004\bc\u0010dJ\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001b\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J5\u0010&\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00028\u00012\u0006\u0010*\u001a\u00020\u0015H\u0096\u0002¢\u0006\u0004\b+\u0010 J \u0010,\u001a\u00028\u00012\u0006\u0010*\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0004\b0\u0010/J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00028\u000101H\u0096\u0002¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00028\u000104H\u0016¢\u0006\u0004\b5\u00106J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00028\u0001042\u0006\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\b5\u00107J\u0017\u00108\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0004\b8\u00109J\u001f\u00108\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0004\b8\u0010\u0019J\u001d\u0010:\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b:\u0010;J%\u0010:\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b:\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\rJ\u0017\u0010>\u001a\u00028\u00012\u0006\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\b>\u0010 J\u0017\u0010?\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00028\u0001H\u0016¢\u0006\u0004\b?\u00109J\u001d\u0010@\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b@\u0010;J\u001d\u0010A\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\bA\u0010;J%\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010B\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010EJ)\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00020G\"\u0004\b\u0002\u0010F2\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0GH\u0016¢\u0006\u0004\bI\u0010KJ\u001a\u0010L\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\bL\u00109J\u000f\u0010M\u001a\u00020\u0015H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010&R\u0016\u0010X\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010&R\u001c\u0010[\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00010\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010)R\u0014\u0010b\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010N¨\u0006f"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList;", ExifInterface.LONGITUDE_EAST, "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "", "F", "()V", "B", "C", "", "other", "", "D", "(Ljava/util/List;)Z", "", bc.aI, "element", "y", "(ILjava/lang/Object;)V", "", "elements", "n", "x", "(ILjava/util/Collection;I)V", "G", "(I)Ljava/lang/Object;", "rangeOffset", "rangeLength", "H", "(II)V", "retain", "I", "(IILjava/util/Collection;Z)I", "isEmpty", "()Z", "index", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", EasyDriveProp.APP_ADD, "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "clear", "r", "remove", "removeAll", "retainAll", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", ExifInterface.GPS_DIRECTION_TRUE, "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "[Ljava/lang/Object;", "backing", "f0", "offset", "g0", "length", "h0", "Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "parent", "Lkotlin/collections/builders/ListBuilder;", "i0", "Lkotlin/collections/builders/ListBuilder;", "root", "isReadOnly", "g", "size", "<init>", "([Ljava/lang/Object;IILkotlin/collections/builders/ListBuilder$BuilderSubList;Lkotlin/collections/builders/ListBuilder;)V", bc.aB, "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class BuilderSubList<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Object[] backing;

        /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
        private final int offset;

        /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
        private int length;

        /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
        private final BuilderSubList parent;

        /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
        private final ListBuilder root;

        private static final class a implements ListIterator, KMutableListIterator {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final BuilderSubList f48882b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f48883f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f48884g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f48885h0;

            public a(BuilderSubList list, int i7) {
                Intrinsics.j(list, "list");
                this.f48882b = list;
                this.f48883f0 = i7;
                this.f48884g0 = -1;
                this.f48885h0 = ((AbstractList) list).modCount;
            }

            private final void f() {
                if (((AbstractList) this.f48882b.root).modCount != this.f48885h0) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                f();
                BuilderSubList builderSubList = this.f48882b;
                int i7 = this.f48883f0;
                this.f48883f0 = i7 + 1;
                builderSubList.add(i7, obj);
                this.f48884g0 = -1;
                this.f48885h0 = ((AbstractList) this.f48882b).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f48883f0 < this.f48882b.length;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f48883f0 > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                f();
                if (this.f48883f0 >= this.f48882b.length) {
                    throw new NoSuchElementException();
                }
                int i7 = this.f48883f0;
                this.f48883f0 = i7 + 1;
                this.f48884g0 = i7;
                return this.f48882b.backing[this.f48882b.offset + this.f48884g0];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f48883f0;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                f();
                int i7 = this.f48883f0;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f48883f0 = i8;
                this.f48884g0 = i8;
                return this.f48882b.backing[this.f48882b.offset + this.f48884g0];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f48883f0 - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                f();
                int i7 = this.f48884g0;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                this.f48882b.remove(i7);
                this.f48883f0 = this.f48884g0;
                this.f48884g0 = -1;
                this.f48885h0 = ((AbstractList) this.f48882b).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                f();
                int i7 = this.f48884g0;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                this.f48882b.set(i7, obj);
            }
        }

        public BuilderSubList(Object[] backing, int i7, int i8, BuilderSubList builderSubList, ListBuilder root) {
            Intrinsics.j(backing, "backing");
            Intrinsics.j(root, "root");
            this.backing = backing;
            this.offset = i7;
            this.length = i8;
            this.parent = builderSubList;
            this.root = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void B() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void C() {
            if (E()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean D(List other) {
            return ListBuilderKt.h(this.backing, this.offset, this.length, other);
        }

        private final boolean E() {
            return this.root.isReadOnly;
        }

        private final void F() {
            ((AbstractList) this).modCount++;
        }

        private final Object G(int i7) {
            F();
            BuilderSubList builderSubList = this.parent;
            Object objG = builderSubList != null ? builderSubList.G(i7) : this.root.M(i7);
            this.length--;
            return objG;
        }

        private final void H(int rangeOffset, int rangeLength) {
            if (rangeLength > 0) {
                F();
            }
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.H(rangeOffset, rangeLength);
            } else {
                this.root.N(rangeOffset, rangeLength);
            }
            this.length -= rangeLength;
        }

        private final int I(int rangeOffset, int rangeLength, Collection elements, boolean retain) {
            BuilderSubList builderSubList = this.parent;
            int I = builderSubList != null ? builderSubList.I(rangeOffset, rangeLength, elements, retain) : this.root.O(rangeOffset, rangeLength, elements, retain);
            if (I > 0) {
                F();
            }
            this.length -= I;
            return I;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (E()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        private final void x(int i7, Collection elements, int n6) {
            F();
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.x(i7, elements, n6);
            } else {
                this.root.B(i7, elements, n6);
            }
            this.backing = this.root.backing;
            this.length += n6;
        }

        private final void y(int i7, Object element) {
            F();
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.y(i7, element);
            } else {
                this.root.C(i7, element);
            }
            this.backing = this.root.backing;
            this.length++;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object element) {
            C();
            B();
            y(this.offset + this.length, element);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection elements) {
            Intrinsics.j(elements, "elements");
            C();
            B();
            int size = elements.size();
            x(this.offset + this.length, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            C();
            B();
            H(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object other) {
            B();
            return other == this || ((other instanceof List) && D((List) other));
        }

        @Override // kotlin.collections.AbstractMutableList
        /* JADX INFO: renamed from: g */
        public int getLength() {
            B();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int index) {
            B();
            kotlin.collections.AbstractList.INSTANCE.b(index, this.length);
            return this.backing[this.offset + index];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            B();
            return ListBuilderKt.i(this.backing, this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object element) {
            B();
            for (int i7 = 0; i7 < this.length; i7++) {
                if (Intrinsics.e(this.backing[this.offset + i7], element)) {
                    return i7;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            B();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object element) {
            B();
            for (int i7 = this.length - 1; i7 >= 0; i7--) {
                if (Intrinsics.e(this.backing[this.offset + i7], element)) {
                    return i7;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // kotlin.collections.AbstractMutableList
        public Object r(int index) {
            C();
            B();
            kotlin.collections.AbstractList.INSTANCE.b(index, this.length);
            return G(this.offset + index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object element) {
            C();
            B();
            int iIndexOf = indexOf(element);
            if (iIndexOf >= 0) {
                remove(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection elements) {
            Intrinsics.j(elements, "elements");
            C();
            B();
            return I(this.offset, this.length, elements, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection elements) {
            Intrinsics.j(elements, "elements");
            C();
            B();
            return I(this.offset, this.length, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int index, Object element) {
            C();
            B();
            kotlin.collections.AbstractList.INSTANCE.b(index, this.length);
            Object[] objArr = this.backing;
            int i7 = this.offset;
            Object obj = objArr[i7 + index];
            objArr[i7 + index] = element;
            return obj;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int fromIndex, int toIndex) {
            kotlin.collections.AbstractList.INSTANCE.d(fromIndex, toIndex, this.length);
            return new BuilderSubList(this.backing, this.offset + fromIndex, toIndex - fromIndex, this, this.root);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] array) {
            Intrinsics.j(array, "array");
            B();
            int length = array.length;
            int i7 = this.length;
            if (length >= i7) {
                Object[] objArr = this.backing;
                int i8 = this.offset;
                ArraysKt___ArraysJvmKt.i(objArr, array, 0, i8, i7 + i8);
                return e.f(this.length, array);
            }
            Object[] objArr2 = this.backing;
            int i9 = this.offset;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i9, i7 + i9, array.getClass());
            Intrinsics.i(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            B();
            return ListBuilderKt.j(this.backing, this.offset, this.length, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int index) {
            B();
            kotlin.collections.AbstractList.INSTANCE.c(index, this.length);
            return new a(this, index);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, Object element) {
            C();
            B();
            kotlin.collections.AbstractList.INSTANCE.c(index, this.length);
            y(this.offset + index, element);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int index, Collection elements) {
            Intrinsics.j(elements, "elements");
            C();
            B();
            kotlin.collections.AbstractList.INSTANCE.c(index, this.length);
            int size = elements.size();
            x(this.offset + index, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            B();
            Object[] objArr = this.backing;
            int i7 = this.offset;
            return ArraysKt___ArraysJvmKt.m(objArr, i7, this.length + i7);
        }
    }

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private static final class b implements ListIterator, KMutableListIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ListBuilder f48886b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private int f48887f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f48888g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f48889h0;

        public b(ListBuilder list, int i7) {
            Intrinsics.j(list, "list");
            this.f48886b = list;
            this.f48887f0 = i7;
            this.f48888g0 = -1;
            this.f48889h0 = ((AbstractList) list).modCount;
        }

        private final void f() {
            if (((AbstractList) this.f48886b).modCount != this.f48889h0) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            f();
            ListBuilder listBuilder = this.f48886b;
            int i7 = this.f48887f0;
            this.f48887f0 = i7 + 1;
            listBuilder.add(i7, obj);
            this.f48888g0 = -1;
            this.f48889h0 = ((AbstractList) this.f48886b).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f48887f0 < this.f48886b.length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f48887f0 > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            f();
            if (this.f48887f0 >= this.f48886b.length) {
                throw new NoSuchElementException();
            }
            int i7 = this.f48887f0;
            this.f48887f0 = i7 + 1;
            this.f48888g0 = i7;
            return this.f48886b.backing[this.f48888g0];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f48887f0;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            f();
            int i7 = this.f48887f0;
            if (i7 <= 0) {
                throw new NoSuchElementException();
            }
            int i8 = i7 - 1;
            this.f48887f0 = i8;
            this.f48888g0 = i8;
            return this.f48886b.backing[this.f48888g0];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f48887f0 - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            f();
            int i7 = this.f48888g0;
            if (i7 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.f48886b.remove(i7);
            this.f48887f0 = this.f48888g0;
            this.f48888g0 = -1;
            this.f48889h0 = ((AbstractList) this.f48886b).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            f();
            int i7 = this.f48888g0;
            if (i7 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.f48886b.set(i7, obj);
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        f48873i0 = listBuilder;
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(int i7, Collection elements, int n6) {
        L();
        I(i7, n6);
        Iterator<E> it = elements.iterator();
        for (int i8 = 0; i8 < n6; i8++) {
            this.backing[i7 + i8] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i7, Object element) {
        L();
        I(i7, 1);
        this.backing[i7] = element;
    }

    private final void E() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean F(List other) {
        return ListBuilderKt.h(this.backing, 0, this.length, other);
    }

    private final void G(int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.backing;
        if (minCapacity > objArr.length) {
            this.backing = ListBuilderKt.e(this.backing, kotlin.collections.AbstractList.INSTANCE.e(objArr.length, minCapacity));
        }
    }

    private final void H(int n6) {
        G(this.length + n6);
    }

    private final void I(int i7, int n6) {
        H(n6);
        Object[] objArr = this.backing;
        ArraysKt___ArraysJvmKt.i(objArr, objArr, i7 + n6, i7, this.length);
        this.length += n6;
    }

    private final void L() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object M(int i7) {
        L();
        Object[] objArr = this.backing;
        Object obj = objArr[i7];
        ArraysKt___ArraysJvmKt.i(objArr, objArr, i7, i7 + 1, this.length);
        ListBuilderKt.f(this.backing, this.length - 1);
        this.length--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(int rangeOffset, int rangeLength) {
        if (rangeLength > 0) {
            L();
        }
        Object[] objArr = this.backing;
        ArraysKt___ArraysJvmKt.i(objArr, objArr, rangeOffset, rangeOffset + rangeLength, this.length);
        Object[] objArr2 = this.backing;
        int i7 = this.length;
        ListBuilderKt.g(objArr2, i7 - rangeLength, i7);
        this.length -= rangeLength;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int rangeOffset, int rangeLength, Collection elements, boolean retain) {
        int i7 = 0;
        int i8 = 0;
        while (i7 < rangeLength) {
            int i9 = rangeOffset + i7;
            if (elements.contains(this.backing[i9]) == retain) {
                Object[] objArr = this.backing;
                i7++;
                objArr[i8 + rangeOffset] = objArr[i9];
                i8++;
            } else {
                i7++;
            }
        }
        int i10 = rangeLength - i8;
        Object[] objArr2 = this.backing;
        ArraysKt___ArraysJvmKt.i(objArr2, objArr2, rangeOffset + i8, rangeLength + rangeOffset, this.length);
        Object[] objArr3 = this.backing;
        int i11 = this.length;
        ListBuilderKt.g(objArr3, i11 - i10, i11);
        if (i10 > 0) {
            L();
        }
        this.length -= i10;
        return i10;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public final List D() {
        E();
        this.isReadOnly = true;
        return this.length > 0 ? this : f48873i0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) {
        E();
        C(this.length, element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        Intrinsics.j(elements, "elements");
        E();
        int size = elements.size();
        B(this.length, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        E();
        N(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object other) {
        return other == this || ((other instanceof List) && F((List) other));
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getLength() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        kotlin.collections.AbstractList.INSTANCE.b(index, this.length);
        return this.backing[index];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return ListBuilderKt.i(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        for (int i7 = 0; i7 < this.length; i7++) {
            if (Intrinsics.e(this.backing[i7], element)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        for (int i7 = this.length - 1; i7 >= 0; i7--) {
            if (Intrinsics.e(this.backing[i7], element)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractMutableList
    public Object r(int index) {
        E();
        kotlin.collections.AbstractList.INSTANCE.b(index, this.length);
        return M(index);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        E();
        int iIndexOf = indexOf(element);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        Intrinsics.j(elements, "elements");
        E();
        return O(0, this.length, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        Intrinsics.j(elements, "elements");
        E();
        return O(0, this.length, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        E();
        kotlin.collections.AbstractList.INSTANCE.b(index, this.length);
        Object[] objArr = this.backing;
        Object obj = objArr[index];
        objArr[index] = element;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int fromIndex, int toIndex) {
        kotlin.collections.AbstractList.INSTANCE.d(fromIndex, toIndex, this.length);
        return new BuilderSubList(this.backing, fromIndex, toIndex - fromIndex, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Intrinsics.j(array, "array");
        int length = array.length;
        int i7 = this.length;
        if (length >= i7) {
            ArraysKt___ArraysJvmKt.i(this.backing, array, 0, 0, i7);
            return e.f(this.length, array);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.backing, 0, i7, array.getClass());
        Intrinsics.i(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return ListBuilderKt.j(this.backing, 0, this.length, this);
    }

    public ListBuilder(int i7) {
        this.backing = ListBuilderKt.d(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        kotlin.collections.AbstractList.INSTANCE.c(index, this.length);
        return new b(this, index);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        E();
        kotlin.collections.AbstractList.INSTANCE.c(index, this.length);
        C(index, element);
    }

    public /* synthetic */ ListBuilder(int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 10 : i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection elements) {
        Intrinsics.j(elements, "elements");
        E();
        kotlin.collections.AbstractList.INSTANCE.c(index, this.length);
        int size = elements.size();
        B(index, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return ArraysKt___ArraysJvmKt.m(this.backing, 0, this.length);
    }
}
