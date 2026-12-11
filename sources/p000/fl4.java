package p000;

import java.util.AbstractMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fl4 {

    /* JADX INFO: renamed from: a */
    public final TreeMap f5125a = new TreeMap();

    /* JADX INFO: renamed from: a */
    public final Map m3669a() {
        return new ih2(this, this.f5125a.values());
    }

    /* JADX INFO: renamed from: b */
    public final Map.Entry m3670b(Long l) {
        Map.Entry entryFloorEntry = this.f5125a.floorEntry(new we0(l, 2));
        if (entryFloorEntry == null) {
            return null;
        }
        sk3 sk3Var = ((el4) entryFloorEntry.getValue()).f4461a;
        sk3Var.getClass();
        if (!sk3Var.f15505a.m10999e(l) || sk3Var.f15506b.m10999e(l)) {
            return null;
        }
        return (Map.Entry) entryFloorEntry.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m3671c(sk3 sk3Var, Object obj) {
        we0 we0Var = sk3Var.f15505a;
        we0 we0Var2 = sk3Var.f15506b;
        boolean zEquals = we0Var.equals(we0Var2);
        we0 we0Var3 = sk3Var.f15505a;
        if (zEquals) {
            return;
        }
        obj.getClass();
        boolean zEquals2 = we0Var3.equals(we0Var2);
        TreeMap treeMap = this.f5125a;
        if (!zEquals2) {
            Map.Entry entryLowerEntry = treeMap.lowerEntry(we0Var3);
            if (entryLowerEntry != null) {
                sk3 sk3Var2 = ((el4) entryLowerEntry.getValue()).f4461a;
                we0 we0Var4 = sk3Var2.f15506b;
                we0 we0Var5 = sk3Var2.f15506b;
                if (we0Var4.m10996b(we0Var3) > 0) {
                    if (we0Var5.m10996b(we0Var2) > 0) {
                        m3672d(we0Var2, we0Var5, ((el4) entryLowerEntry.getValue()).f4462b);
                    }
                    m3672d(sk3Var2.f15505a, we0Var3, ((el4) entryLowerEntry.getValue()).f4462b);
                }
            }
            Map.Entry entryLowerEntry2 = treeMap.lowerEntry(we0Var2);
            if (entryLowerEntry2 != null) {
                el4 el4Var = (el4) entryLowerEntry2.getValue();
                if (el4Var.f4461a.f15506b.m10996b(we0Var2) > 0) {
                    m3672d(we0Var2, el4Var.f4461a.f15506b, ((el4) entryLowerEntry2.getValue()).f4462b);
                }
            }
            treeMap.subMap(we0Var3, we0Var2).clear();
        }
        treeMap.put(we0Var3, new el4(sk3Var, obj));
    }

    /* JADX INFO: renamed from: d */
    public final void m3672d(we0 we0Var, we0 we0Var2, Object obj) {
        this.f5125a.put(we0Var, new el4(new sk3(we0Var, we0Var2), obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fl4)) {
            return false;
        }
        return ((AbstractMap) m3669a()).equals(((fl4) obj).m3669a());
    }

    public final int hashCode() {
        return ((AbstractMap) m3669a()).hashCode();
    }

    public final String toString() {
        return this.f5125a.values().toString();
    }
}
