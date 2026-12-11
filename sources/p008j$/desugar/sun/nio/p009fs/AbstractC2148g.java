package p008j$.desugar.sun.nio.p009fs;

import java.nio.file.CopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p008j$.nio.file.AbstractC2225z;
import p008j$.nio.file.C2191b;
import p008j$.nio.file.C2193c;
import p008j$.nio.file.C2194c0;
import p008j$.nio.file.C2196d0;
import p008j$.nio.file.C2208l;
import p008j$.nio.file.C2209m;
import p008j$.nio.file.C2211o;
import p008j$.nio.file.C2212p;
import p008j$.nio.file.EnumC2223x;
import p008j$.nio.file.InterfaceC2198e0;
import p008j$.nio.file.LinkOption;
import p008j$.nio.file.OpenOption;
import p008j$.nio.file.Path;
import p008j$.nio.file.StandardCopyOption;
import p008j$.nio.file.attribute.C2163a;
import p008j$.nio.file.attribute.C2171g;
import p008j$.nio.file.attribute.C2172h;
import p008j$.nio.file.attribute.C2173i;
import p008j$.nio.file.attribute.C2174j;
import p008j$.nio.file.attribute.C2175k;
import p008j$.nio.file.attribute.C2184t;
import p008j$.nio.file.attribute.C2185u;
import p008j$.nio.file.attribute.C2187w;
import p008j$.nio.file.attribute.EnumC2186v;
import p008j$.nio.file.attribute.FileAttribute;
import p008j$.nio.file.attribute.FileTime;
import p008j$.nio.file.attribute.InterfaceC2168d;
import p008j$.nio.file.attribute.InterfaceC2181q;
import p008j$.util.C2341a;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2148g {
    /* JADX INFO: renamed from: a */
    public static FileTime m5830a(java.nio.file.attribute.FileTime fileTime) {
        if (fileTime == null) {
            return null;
        }
        return new FileTime(fileTime.toMillis());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ StandardOpenOption m5831b(EnumC2223x enumC2223x) {
        if (enumC2223x == null) {
            return null;
        }
        if (enumC2223x == EnumC2223x.READ) {
            return StandardOpenOption.READ;
        }
        if (enumC2223x == EnumC2223x.WRITE) {
            return StandardOpenOption.WRITE;
        }
        if (enumC2223x == EnumC2223x.APPEND) {
            return StandardOpenOption.APPEND;
        }
        if (enumC2223x == EnumC2223x.TRUNCATE_EXISTING) {
            return StandardOpenOption.TRUNCATE_EXISTING;
        }
        if (enumC2223x == EnumC2223x.CREATE) {
            return StandardOpenOption.CREATE;
        }
        if (enumC2223x == EnumC2223x.CREATE_NEW) {
            return StandardOpenOption.CREATE_NEW;
        }
        if (enumC2223x == EnumC2223x.DELETE_ON_CLOSE) {
            return StandardOpenOption.DELETE_ON_CLOSE;
        }
        if (enumC2223x == EnumC2223x.SPARSE) {
            return StandardOpenOption.SPARSE;
        }
        return enumC2223x == EnumC2223x.SYNC ? StandardOpenOption.SYNC : StandardOpenOption.DSYNC;
    }

    /* JADX INFO: renamed from: c */
    public static java.nio.file.attribute.FileTime m5832c(FileTime fileTime) {
        if (fileTime == null) {
            return null;
        }
        return java.nio.file.attribute.FileTime.fromMillis(fileTime.toMillis());
    }

    /* JADX INFO: renamed from: d */
    public static Object m5833d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Path) {
            return C2212p.m5939s((Path) obj);
        }
        return obj instanceof java.nio.file.Path ? C2211o.m5938s((java.nio.file.Path) obj) : obj;
    }

    /* JADX INFO: renamed from: e */
    public static Class m5834e(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls == BasicFileAttributeView.class) {
            return InterfaceC2168d.class;
        }
        if (cls == InterfaceC2168d.class) {
            return BasicFileAttributeView.class;
        }
        if (cls == PosixFileAttributeView.class) {
            return C2184t.class;
        }
        if (cls == C2184t.class) {
            return PosixFileAttributeView.class;
        }
        if (cls == FileOwnerAttributeView.class) {
            return InterfaceC2181q.class;
        }
        if (cls == InterfaceC2181q.class) {
            return FileOwnerAttributeView.class;
        }
        if (cls == C2171g.class) {
            return DosFileAttributeView.class;
        }
        if (cls == DosFileAttributeView.class) {
            return C2171g.class;
        }
        if (cls == C2187w.class) {
            return UserDefinedFileAttributeView.class;
        }
        if (cls == UserDefinedFileAttributeView.class) {
            return C2187w.class;
        }
        if (cls == C2163a.class) {
            return AclFileAttributeView.class;
        }
        if (cls == AclFileAttributeView.class) {
            return C2163a.class;
        }
        C2341a.m6213a("java.nio.file.attribute.FileAttributeView", cls);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static Class m5835f(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls == BasicFileAttributes.class) {
            return p008j$.nio.file.attribute.BasicFileAttributes.class;
        }
        if (cls == p008j$.nio.file.attribute.BasicFileAttributes.class) {
            return BasicFileAttributes.class;
        }
        if (cls == PosixFileAttributes.class) {
            return C2185u.class;
        }
        if (cls == C2185u.class) {
            return PosixFileAttributes.class;
        }
        if (cls == C2172h.class) {
            return DosFileAttributes.class;
        }
        if (cls == DosFileAttributes.class) {
            return C2172h.class;
        }
        C2341a.m6213a("java.nio.file.attribute.BasicFileAttributes", cls);
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static Map m5836g(Map map) {
        if (map == null || map.isEmpty()) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            map2.put(str, m5837h(map.get(str)));
        }
        return map2;
    }

    /* JADX INFO: renamed from: h */
    public static Object m5837h(Object obj) {
        if (obj instanceof java.nio.file.attribute.FileTime) {
            try {
                return m5830a((java.nio.file.attribute.FileTime) obj);
            } catch (ClassCastException e) {
                C2341a.m6213a("java.nio.file.attribute.FileTime", e);
                throw null;
            }
        }
        if (!(obj instanceof FileTime)) {
            return obj;
        }
        try {
            return m5832c((FileTime) obj);
        } catch (ClassCastException e2) {
            C2341a.m6213a("java.nio.file.attribute.FileTime", e2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Set m5838i(Set set) {
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof OpenOption) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(C2209m.m5937a((OpenOption) it.next()));
                } catch (ClassCastException e) {
                    C2341a.m6213a("java.nio.file.OpenOption", e);
                    throw null;
                }
            }
        } else {
            if (!(next instanceof java.nio.file.OpenOption)) {
                C2341a.m6213a("java.nio.file.OpenOption", next.getClass());
                throw null;
            }
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                try {
                    hashSet.add(C2208l.m5936a((java.nio.file.OpenOption) it2.next()));
                } catch (ClassCastException e2) {
                    C2341a.m6213a("java.nio.file.OpenOption", e2);
                    throw null;
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: j */
    public static Set m5839j(Set set) {
        EnumC2186v enumC2186v;
        PosixFilePermission posixFilePermission;
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof EnumC2186v) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    EnumC2186v enumC2186v2 = (EnumC2186v) it.next();
                    if (enumC2186v2 == null) {
                        posixFilePermission = null;
                    } else if (enumC2186v2 == EnumC2186v.OWNER_READ) {
                        posixFilePermission = PosixFilePermission.OWNER_READ;
                    } else if (enumC2186v2 == EnumC2186v.OWNER_WRITE) {
                        posixFilePermission = PosixFilePermission.OWNER_WRITE;
                    } else if (enumC2186v2 == EnumC2186v.OWNER_EXECUTE) {
                        posixFilePermission = PosixFilePermission.OWNER_EXECUTE;
                    } else if (enumC2186v2 == EnumC2186v.GROUP_READ) {
                        posixFilePermission = PosixFilePermission.GROUP_READ;
                    } else if (enumC2186v2 == EnumC2186v.GROUP_WRITE) {
                        posixFilePermission = PosixFilePermission.GROUP_WRITE;
                    } else if (enumC2186v2 == EnumC2186v.GROUP_EXECUTE) {
                        posixFilePermission = PosixFilePermission.GROUP_EXECUTE;
                    } else if (enumC2186v2 == EnumC2186v.OTHERS_READ) {
                        posixFilePermission = PosixFilePermission.OTHERS_READ;
                    } else {
                        posixFilePermission = enumC2186v2 == EnumC2186v.OTHERS_WRITE ? PosixFilePermission.OTHERS_WRITE : PosixFilePermission.OTHERS_EXECUTE;
                    }
                    hashSet.add(posixFilePermission);
                } catch (ClassCastException e) {
                    C2341a.m6213a("java.nio.file.attribute.PosixFilePermission", e);
                    throw null;
                }
            }
        } else {
            if (!(next instanceof PosixFilePermission)) {
                C2341a.m6213a("java.nio.file.attribute.PosixFilePermission", next.getClass());
                throw null;
            }
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                try {
                    PosixFilePermission posixFilePermission2 = (PosixFilePermission) it2.next();
                    if (posixFilePermission2 == null) {
                        enumC2186v = null;
                    } else if (posixFilePermission2 == PosixFilePermission.OWNER_READ) {
                        enumC2186v = EnumC2186v.OWNER_READ;
                    } else if (posixFilePermission2 == PosixFilePermission.OWNER_WRITE) {
                        enumC2186v = EnumC2186v.OWNER_WRITE;
                    } else if (posixFilePermission2 == PosixFilePermission.OWNER_EXECUTE) {
                        enumC2186v = EnumC2186v.OWNER_EXECUTE;
                    } else if (posixFilePermission2 == PosixFilePermission.GROUP_READ) {
                        enumC2186v = EnumC2186v.GROUP_READ;
                    } else if (posixFilePermission2 == PosixFilePermission.GROUP_WRITE) {
                        enumC2186v = EnumC2186v.GROUP_WRITE;
                    } else if (posixFilePermission2 == PosixFilePermission.GROUP_EXECUTE) {
                        enumC2186v = EnumC2186v.GROUP_EXECUTE;
                    } else if (posixFilePermission2 == PosixFilePermission.OTHERS_READ) {
                        enumC2186v = EnumC2186v.OTHERS_READ;
                    } else {
                        enumC2186v = posixFilePermission2 == PosixFilePermission.OTHERS_WRITE ? EnumC2186v.OTHERS_WRITE : EnumC2186v.OTHERS_EXECUTE;
                    }
                    hashSet.add(enumC2186v);
                } catch (ClassCastException e2) {
                    C2341a.m6213a("java.nio.file.attribute.PosixFilePermission", e2);
                    throw null;
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5840k(Object obj) {
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set.isEmpty()) {
            return false;
        }
        Object next = set.iterator().next();
        return (next instanceof EnumC2186v) || (next instanceof PosixFilePermission);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ String m5841l(Iterable iterable) {
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) "/");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ List m5842m(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Set m5843n(Object[] objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new IllegalArgumentException("duplicate element: " + obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ LinkOption[] m5844o(java.nio.file.LinkOption[] linkOptionArr) {
        if (linkOptionArr == null) {
            return null;
        }
        int length = linkOptionArr.length;
        LinkOption[] linkOptionArr2 = new LinkOption[length];
        for (int i = 0; i < length; i++) {
            linkOptionArr2[i] = linkOptionArr[i] == null ? null : LinkOption.NOFOLLOW_LINKS;
        }
        return linkOptionArr2;
    }

    /* JADX INFO: renamed from: p */
    public static InterfaceC2198e0[] m5845p(WatchEvent.Kind[] kindArr) {
        InterfaceC2198e0 c2194c0;
        if (kindArr == null) {
            return null;
        }
        int length = kindArr.length;
        InterfaceC2198e0[] interfaceC2198e0Arr = new InterfaceC2198e0[length];
        for (int i = 0; i < length; i++) {
            WatchEvent.Kind kind = kindArr[i];
            if (kind == null) {
                c2194c0 = null;
            } else if (kind == StandardWatchEventKinds.ENTRY_CREATE) {
                c2194c0 = AbstractC2225z.f7798b;
            } else if (kind == StandardWatchEventKinds.ENTRY_DELETE) {
                c2194c0 = AbstractC2225z.f7799c;
            } else if (kind == StandardWatchEventKinds.ENTRY_MODIFY) {
                c2194c0 = AbstractC2225z.f7800d;
            } else if (kind == StandardWatchEventKinds.OVERFLOW) {
                c2194c0 = AbstractC2225z.f7797a;
            } else {
                c2194c0 = kind instanceof C2196d0 ? ((C2196d0) kind).f7767a : new C2194c0(kind);
            }
            interfaceC2198e0Arr[i] = c2194c0;
        }
        return interfaceC2198e0Arr;
    }

    /* JADX INFO: renamed from: q */
    public static FileAttribute[] m5846q(java.nio.file.attribute.FileAttribute[] fileAttributeArr) {
        FileAttribute c2173i;
        if (fileAttributeArr == null) {
            return null;
        }
        int length = fileAttributeArr.length;
        FileAttribute[] fileAttributeArr2 = new FileAttribute[length];
        for (int i = 0; i < length; i++) {
            java.nio.file.attribute.FileAttribute fileAttribute = fileAttributeArr[i];
            if (fileAttribute == null) {
                c2173i = null;
            } else if (m5840k(fileAttribute.value())) {
                c2173i = new C2149h(fileAttribute, 2);
            } else {
                c2173i = fileAttribute instanceof C2174j ? ((C2174j) fileAttribute).f7746a : new C2173i(fileAttribute);
            }
            fileAttributeArr2[i] = c2173i;
        }
        return fileAttributeArr2;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ CopyOption[] m5847r(p008j$.nio.file.CopyOption[] copyOptionArr) {
        CopyOption c2193c;
        if (copyOptionArr == null) {
            return null;
        }
        int length = copyOptionArr.length;
        CopyOption[] copyOptionArr2 = new CopyOption[length];
        for (int i = 0; i < length; i++) {
            p008j$.nio.file.CopyOption copyOption = copyOptionArr[i];
            if (copyOption == null) {
                c2193c = null;
            } else if (copyOption instanceof C2191b) {
                c2193c = ((C2191b) copyOption).f7760a;
            } else if (copyOption instanceof LinkOption) {
                c2193c = java.nio.file.LinkOption.NOFOLLOW_LINKS;
            } else if (copyOption instanceof StandardCopyOption) {
                StandardCopyOption standardCopyOption = (StandardCopyOption) copyOption;
                c2193c = standardCopyOption == StandardCopyOption.REPLACE_EXISTING ? java.nio.file.StandardCopyOption.REPLACE_EXISTING : standardCopyOption == StandardCopyOption.COPY_ATTRIBUTES ? java.nio.file.StandardCopyOption.COPY_ATTRIBUTES : java.nio.file.StandardCopyOption.ATOMIC_MOVE;
            } else {
                c2193c = new C2193c(copyOption);
            }
            copyOptionArr2[i] = c2193c;
        }
        return copyOptionArr2;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ java.nio.file.LinkOption[] m5848s(LinkOption[] linkOptionArr) {
        if (linkOptionArr == null) {
            return null;
        }
        int length = linkOptionArr.length;
        java.nio.file.LinkOption[] linkOptionArr2 = new java.nio.file.LinkOption[length];
        for (int i = 0; i < length; i++) {
            linkOptionArr2[i] = linkOptionArr[i] == null ? null : java.nio.file.LinkOption.NOFOLLOW_LINKS;
        }
        return linkOptionArr2;
    }

    /* JADX INFO: renamed from: t */
    public static WatchEvent.Kind[] m5849t(InterfaceC2198e0[] interfaceC2198e0Arr) {
        WatchEvent.Kind c2196d0;
        if (interfaceC2198e0Arr == null) {
            return null;
        }
        int length = interfaceC2198e0Arr.length;
        WatchEvent.Kind[] kindArr = new WatchEvent.Kind[length];
        for (int i = 0; i < length; i++) {
            InterfaceC2198e0 interfaceC2198e0 = interfaceC2198e0Arr[i];
            if (interfaceC2198e0 == null) {
                c2196d0 = null;
            } else if (interfaceC2198e0 == AbstractC2225z.f7798b) {
                c2196d0 = StandardWatchEventKinds.ENTRY_CREATE;
            } else if (interfaceC2198e0 == AbstractC2225z.f7799c) {
                c2196d0 = StandardWatchEventKinds.ENTRY_DELETE;
            } else if (interfaceC2198e0 == AbstractC2225z.f7800d) {
                c2196d0 = StandardWatchEventKinds.ENTRY_MODIFY;
            } else if (interfaceC2198e0 == AbstractC2225z.f7797a) {
                c2196d0 = StandardWatchEventKinds.OVERFLOW;
            } else {
                c2196d0 = interfaceC2198e0 instanceof C2194c0 ? ((C2194c0) interfaceC2198e0).f7765a : new C2196d0(interfaceC2198e0);
            }
            kindArr[i] = c2196d0;
        }
        return kindArr;
    }

    /* JADX INFO: renamed from: u */
    public static java.nio.file.attribute.FileAttribute[] m5850u(FileAttribute[] fileAttributeArr) {
        java.nio.file.attribute.FileAttribute c2174j;
        if (fileAttributeArr == null) {
            return null;
        }
        int length = fileAttributeArr.length;
        java.nio.file.attribute.FileAttribute[] fileAttributeArr2 = new java.nio.file.attribute.FileAttribute[length];
        for (int i = 0; i < length; i++) {
            FileAttribute fileAttribute = fileAttributeArr[i];
            if (fileAttribute == null) {
                c2174j = null;
            } else if (m5840k(fileAttribute.value())) {
                c2174j = new C2175k(fileAttribute);
            } else {
                c2174j = fileAttribute instanceof C2173i ? ((C2173i) fileAttribute).f7745a : new C2174j(fileAttribute);
            }
            fileAttributeArr2[i] = c2174j;
        }
        return fileAttributeArr2;
    }

    /* JADX INFO: renamed from: v */
    public static char m5851v(String str, int i) {
        if (i < str.length()) {
            return str.charAt(i);
        }
        return (char) 0;
    }
}
