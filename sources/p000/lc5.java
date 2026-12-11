package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lc5 extends xj0 {
    @Override // p000.xj0
    /* JADX INFO: renamed from: A */
    public final boolean mo6725A(long j, Object obj) {
        return mc5.f10497f ? mc5.m7464n(obj, j) : mc5.m7465o(obj, j);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: F */
    public final void mo6726F(Object obj, long j, boolean z) {
        if (mc5.f10497f) {
            mc5.m7452b(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            mc5.m7453c(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: G */
    public final float mo6727G(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.f19021a).getInt(obj, j));
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: L */
    public final void mo6728L(Object obj, long j, float f) {
        ((Unsafe) this.f19021a).putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: M */
    public final double mo6729M(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.f19021a).getLong(obj, j));
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: O */
    public final void mo6730O(Object obj, long j, double d) {
        ((Unsafe) this.f19021a).putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: t */
    public final void mo6731t(Object obj, long j, byte b) {
        if (mc5.f10497f) {
            mc5.m7452b(obj, j, b);
        } else {
            mc5.m7453c(obj, j, b);
        }
    }
}
