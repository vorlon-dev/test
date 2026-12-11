package p000;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: renamed from: yf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3045yf {

    /* JADX INFO: renamed from: b */
    public static final C3045yf f19635b = new C3045yf(new IdentityHashMap());

    /* JADX INFO: renamed from: a */
    public final IdentityHashMap f19636a;

    public C3045yf(IdentityHashMap identityHashMap) {
        this.f19636a = identityHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3045yf.class != obj.getClass()) {
            return false;
        }
        IdentityHashMap identityHashMap = ((C3045yf) obj).f19636a;
        IdentityHashMap identityHashMap2 = this.f19636a;
        if (identityHashMap2.size() != identityHashMap.size()) {
            return false;
        }
        for (Map.Entry entry : identityHashMap2.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey()) || !tx3.m10184l(entry.getValue(), identityHashMap.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f19636a.entrySet()) {
            iHashCode += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return iHashCode;
    }

    public final String toString() {
        return this.f19636a.toString();
    }
}
