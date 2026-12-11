package p008j$.nio.file;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import p008j$.desugar.sun.nio.p009fs.C2149h;
import p008j$.nio.file.attribute.EnumC2186v;

/* JADX INFO: renamed from: j$.nio.file.a0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2162a0 {

    /* JADX INFO: renamed from: a */
    public static final C2149h f7732a;

    static {
        EnumC2186v enumC2186v = EnumC2186v.OWNER_READ;
        EnumC2186v enumC2186v2 = EnumC2186v.OWNER_WRITE;
        HashSet hashSet = new HashSet(EnumSet.of(enumC2186v, enumC2186v2));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((EnumC2186v) it.next()).getClass();
        }
        new C2149h(hashSet, 3);
        HashSet hashSet2 = new HashSet(EnumSet.of(enumC2186v, enumC2186v2, EnumC2186v.OWNER_EXECUTE));
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            ((EnumC2186v) it2.next()).getClass();
        }
        f7732a = new C2149h(hashSet2, 3);
    }
}
