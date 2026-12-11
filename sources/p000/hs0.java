package p000;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hs0 extends AbstractC1340e1 implements gs0, RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final Enum[] f6769a;

    public hs0(Enum[] enumArr) {
        enumArr.getClass();
        this.f6769a = enumArr;
    }

    @Override // p000.AbstractC2815t
    /* JADX INFO: renamed from: a */
    public final int mo2843a() {
        return this.f6769a.length;
    }

    @Override // p000.AbstractC2815t, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) AbstractC2606oe.m8048C(r3.ordinal(), this.f6769a)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        Enum[] enumArr = this.f6769a;
        int length = enumArr.length;
        c0003a1.getClass();
        C0003a1.m7b(i, length);
        return enumArr[i];
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) AbstractC2606oe.m8048C(iOrdinal, this.f6769a)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) AbstractC2606oe.m8048C(iOrdinal, this.f6769a)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
