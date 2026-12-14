package j$.nio.file;

import j$.nio.file.attribute.C0862a;
import j$.nio.file.attribute.InterfaceC0866e;
import java.nio.file.OpenOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: j$.nio.file.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0878l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f48104a = new I("OVERFLOW", Object.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L f48105b = new I("ENTRY_CREATE", Path.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L f48106c = new I("ENTRY_DELETE", Path.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final L f48107d = new I("ENTRY_MODIFY", Path.class);

    public static /* synthetic */ StandardOpenOption a(H h7) {
        if (h7 == null) {
            return null;
        }
        if (h7 == H.READ) {
            return StandardOpenOption.READ;
        }
        if (h7 == H.WRITE) {
            return StandardOpenOption.WRITE;
        }
        if (h7 == H.APPEND) {
            return StandardOpenOption.APPEND;
        }
        if (h7 == H.TRUNCATE_EXISTING) {
            return StandardOpenOption.TRUNCATE_EXISTING;
        }
        if (h7 == H.CREATE) {
            return StandardOpenOption.CREATE;
        }
        if (h7 == H.CREATE_NEW) {
            return StandardOpenOption.CREATE_NEW;
        }
        if (h7 == H.DELETE_ON_CLOSE) {
            return StandardOpenOption.DELETE_ON_CLOSE;
        }
        if (h7 == H.SPARSE) {
            return StandardOpenOption.SPARSE;
        }
        return h7 == H.SYNC ? StandardOpenOption.SYNC : StandardOpenOption.DSYNC;
    }

    public static Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Path) {
            return Path.Wrapper.convert((Path) obj);
        }
        return obj instanceof java.nio.file.Path ? x.n((java.nio.file.Path) obj) : obj;
    }

    public static Class c(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls == BasicFileAttributeView.class) {
            return InterfaceC0866e.class;
        }
        if (cls == InterfaceC0866e.class) {
            return BasicFileAttributeView.class;
        }
        if (cls == PosixFileAttributeView.class) {
            return j$.nio.file.attribute.x.class;
        }
        if (cls == j$.nio.file.attribute.x.class) {
            return PosixFileAttributeView.class;
        }
        if (cls == FileOwnerAttributeView.class) {
            return j$.nio.file.attribute.t.class;
        }
        if (cls == j$.nio.file.attribute.t.class) {
            return FileOwnerAttributeView.class;
        }
        if (cls == j$.nio.file.attribute.h.class) {
            return DosFileAttributeView.class;
        }
        if (cls == DosFileAttributeView.class) {
            return j$.nio.file.attribute.h.class;
        }
        if (cls == j$.nio.file.attribute.A.class) {
            return UserDefinedFileAttributeView.class;
        }
        if (cls == UserDefinedFileAttributeView.class) {
            return j$.nio.file.attribute.A.class;
        }
        if (cls == C0862a.class) {
            return AclFileAttributeView.class;
        }
        if (cls == AclFileAttributeView.class) {
            return C0862a.class;
        }
        j$.util.a.a("java.nio.file.attribute.FileAttributeView", cls);
        throw null;
    }

    public static Class d(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls == BasicFileAttributes.class) {
            return j$.nio.file.attribute.BasicFileAttributes.class;
        }
        if (cls == j$.nio.file.attribute.BasicFileAttributes.class) {
            return BasicFileAttributes.class;
        }
        if (cls == PosixFileAttributes.class) {
            return j$.nio.file.attribute.y.class;
        }
        if (cls == j$.nio.file.attribute.y.class) {
            return PosixFileAttributes.class;
        }
        if (cls == j$.nio.file.attribute.i.class) {
            return DosFileAttributes.class;
        }
        if (cls == DosFileAttributes.class) {
            return j$.nio.file.attribute.i.class;
        }
        j$.util.a.a("java.nio.file.attribute.BasicFileAttributes", cls);
        throw null;
    }

    public static Map e(Map map) {
        if (map == null || map.isEmpty()) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            map2.put(str, f(map.get(str)));
        }
        return map2;
    }

    public static Object f(Object obj) {
        if (obj instanceof FileTime) {
            try {
                return j$.nio.file.attribute.n.b((FileTime) obj);
            } catch (ClassCastException e7) {
                j$.util.a.a("java.nio.file.attribute.FileTime", e7);
                throw null;
            }
        }
        if (!(obj instanceof j$.nio.file.attribute.v)) {
            return obj;
        }
        try {
            return j$.nio.file.attribute.n.d((j$.nio.file.attribute.v) obj);
        } catch (ClassCastException e8) {
            j$.util.a.a("java.nio.file.attribute.FileTime", e8);
            throw null;
        }
    }

    public static Set g(Set set) {
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof v) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(u.a((v) it.next()));
                } catch (ClassCastException e7) {
                    j$.util.a.a("java.nio.file.OpenOption", e7);
                    throw null;
                }
            }
            return hashSet;
        }
        if (!(next instanceof OpenOption)) {
            j$.util.a.a("java.nio.file.OpenOption", next.getClass());
            throw null;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            try {
                hashSet.add(t.a((OpenOption) it2.next()));
            } catch (ClassCastException e8) {
                j$.util.a.a("java.nio.file.OpenOption", e8);
                throw null;
            }
        }
        return hashSet;
    }

    public static Set h(Set set) {
        j$.nio.file.attribute.z zVar;
        PosixFilePermission posixFilePermission;
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof j$.nio.file.attribute.z) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    j$.nio.file.attribute.z zVar2 = (j$.nio.file.attribute.z) it.next();
                    if (zVar2 == null) {
                        posixFilePermission = null;
                    } else if (zVar2 == j$.nio.file.attribute.z.OWNER_READ) {
                        posixFilePermission = PosixFilePermission.OWNER_READ;
                    } else if (zVar2 == j$.nio.file.attribute.z.OWNER_WRITE) {
                        posixFilePermission = PosixFilePermission.OWNER_WRITE;
                    } else if (zVar2 == j$.nio.file.attribute.z.OWNER_EXECUTE) {
                        posixFilePermission = PosixFilePermission.OWNER_EXECUTE;
                    } else if (zVar2 == j$.nio.file.attribute.z.GROUP_READ) {
                        posixFilePermission = PosixFilePermission.GROUP_READ;
                    } else if (zVar2 == j$.nio.file.attribute.z.GROUP_WRITE) {
                        posixFilePermission = PosixFilePermission.GROUP_WRITE;
                    } else if (zVar2 == j$.nio.file.attribute.z.GROUP_EXECUTE) {
                        posixFilePermission = PosixFilePermission.GROUP_EXECUTE;
                    } else if (zVar2 == j$.nio.file.attribute.z.OTHERS_READ) {
                        posixFilePermission = PosixFilePermission.OTHERS_READ;
                    } else {
                        posixFilePermission = zVar2 == j$.nio.file.attribute.z.OTHERS_WRITE ? PosixFilePermission.OTHERS_WRITE : PosixFilePermission.OTHERS_EXECUTE;
                    }
                    hashSet.add(posixFilePermission);
                } catch (ClassCastException e7) {
                    j$.util.a.a("java.nio.file.attribute.PosixFilePermission", e7);
                    throw null;
                }
            }
            return hashSet;
        }
        if (!(next instanceof PosixFilePermission)) {
            j$.util.a.a("java.nio.file.attribute.PosixFilePermission", next.getClass());
            throw null;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            try {
                PosixFilePermission posixFilePermission2 = (PosixFilePermission) it2.next();
                if (posixFilePermission2 == null) {
                    zVar = null;
                } else if (posixFilePermission2 == PosixFilePermission.OWNER_READ) {
                    zVar = j$.nio.file.attribute.z.OWNER_READ;
                } else if (posixFilePermission2 == PosixFilePermission.OWNER_WRITE) {
                    zVar = j$.nio.file.attribute.z.OWNER_WRITE;
                } else if (posixFilePermission2 == PosixFilePermission.OWNER_EXECUTE) {
                    zVar = j$.nio.file.attribute.z.OWNER_EXECUTE;
                } else if (posixFilePermission2 == PosixFilePermission.GROUP_READ) {
                    zVar = j$.nio.file.attribute.z.GROUP_READ;
                } else if (posixFilePermission2 == PosixFilePermission.GROUP_WRITE) {
                    zVar = j$.nio.file.attribute.z.GROUP_WRITE;
                } else if (posixFilePermission2 == PosixFilePermission.GROUP_EXECUTE) {
                    zVar = j$.nio.file.attribute.z.GROUP_EXECUTE;
                } else if (posixFilePermission2 == PosixFilePermission.OTHERS_READ) {
                    zVar = j$.nio.file.attribute.z.OTHERS_READ;
                } else {
                    zVar = posixFilePermission2 == PosixFilePermission.OTHERS_WRITE ? j$.nio.file.attribute.z.OTHERS_WRITE : j$.nio.file.attribute.z.OTHERS_EXECUTE;
                }
                hashSet.add(zVar);
            } catch (ClassCastException e8) {
                j$.util.a.a("java.nio.file.attribute.PosixFilePermission", e8);
                throw null;
            }
        }
        return hashSet;
    }

    public static AbstractC0875i i() {
        return AbstractC0877k.f48103a;
    }

    public static /* synthetic */ LinkOption[] j(java.nio.file.LinkOption[] linkOptionArr) {
        if (linkOptionArr == null) {
            return null;
        }
        int length = linkOptionArr.length;
        LinkOption[] linkOptionArr2 = new LinkOption[length];
        for (int i7 = 0; i7 < length; i7++) {
            linkOptionArr2[i7] = linkOptionArr[i7] == null ? null : LinkOption.NOFOLLOW_LINKS;
        }
        return linkOptionArr2;
    }

    public static L[] k(WatchEvent.Kind[] kindArr) {
        L lA;
        if (kindArr == null) {
            return null;
        }
        int length = kindArr.length;
        L[] lArr = new L[length];
        for (int i7 = 0; i7 < length; i7++) {
            WatchEvent.Kind kind = kindArr[i7];
            if (kind == null) {
                lA = null;
            } else if (kind == StandardWatchEventKinds.ENTRY_CREATE) {
                lA = f48105b;
            } else if (kind == StandardWatchEventKinds.ENTRY_DELETE) {
                lA = f48106c;
            } else if (kind == StandardWatchEventKinds.ENTRY_MODIFY) {
                lA = f48107d;
            } else {
                lA = kind == StandardWatchEventKinds.OVERFLOW ? f48104a : J.a(kind);
            }
            lArr[i7] = lA;
        }
        return lArr;
    }

    public static /* synthetic */ java.nio.file.LinkOption[] l(LinkOption[] linkOptionArr) {
        if (linkOptionArr == null) {
            return null;
        }
        int length = linkOptionArr.length;
        java.nio.file.LinkOption[] linkOptionArr2 = new java.nio.file.LinkOption[length];
        for (int i7 = 0; i7 < length; i7++) {
            linkOptionArr2[i7] = linkOptionArr[i7] == null ? null : java.nio.file.LinkOption.NOFOLLOW_LINKS;
        }
        return linkOptionArr2;
    }

    public static WatchEvent.Kind[] m(L[] lArr) {
        WatchEvent.Kind kindA;
        if (lArr == null) {
            return null;
        }
        int length = lArr.length;
        WatchEvent.Kind[] kindArr = new WatchEvent.Kind[length];
        for (int i7 = 0; i7 < length; i7++) {
            L l6 = lArr[i7];
            if (l6 == null) {
                kindA = null;
            } else if (l6 == f48105b) {
                kindA = StandardWatchEventKinds.ENTRY_CREATE;
            } else if (l6 == f48106c) {
                kindA = StandardWatchEventKinds.ENTRY_DELETE;
            } else if (l6 == f48107d) {
                kindA = StandardWatchEventKinds.ENTRY_MODIFY;
            } else {
                kindA = l6 == f48104a ? StandardWatchEventKinds.OVERFLOW : K.a(l6);
            }
            kindArr[i7] = kindA;
        }
        return kindArr;
    }
}
