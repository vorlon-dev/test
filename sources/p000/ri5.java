package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ri5 extends si5 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f14790b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ri5(Unsafe unsafe, int i) {
        super(unsafe);
        this.f14790b = i;
    }

    @Override // p000.si5
    /* JADX INFO: renamed from: a */
    public final double mo9516a(Object obj, long j) {
        switch (this.f14790b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m9849j(j, obj));
    }

    @Override // p000.si5
    /* JADX INFO: renamed from: b */
    public final void mo9517b(Object obj, long j, double d) {
        switch (this.f14790b) {
            case 0:
                m9847e(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                m9847e(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // p000.si5
    /* JADX INFO: renamed from: c */
    public final void mo9518c(Object obj, long j, float f) {
        switch (this.f14790b) {
            case 0:
                m9846d(obj, j, Float.floatToIntBits(f));
                break;
            default:
                m9846d(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // p000.si5
    /* JADX INFO: renamed from: f */
    public final void mo9519f(Object obj, long j, boolean z) {
        switch (this.f14790b) {
            case 0:
                if (!ti5.f16135e) {
                    ti5.m10054h(obj, j, z);
                } else {
                    ti5.m10051e(obj, j, z);
                }
                break;
            default:
                if (!ti5.f16135e) {
                    ti5.m10054h(obj, j, z);
                } else {
                    ti5.m10051e(obj, j, z);
                }
                break;
        }
    }

    @Override // p000.si5
    /* JADX INFO: renamed from: g */
    public final float mo9520g(Object obj, long j) {
        switch (this.f14790b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m9848i(j, obj));
    }

    @Override // p000.si5
    /* JADX INFO: renamed from: h */
    public final boolean mo9521h(long j, Object obj) {
        switch (this.f14790b) {
            case 0:
                if (ti5.f16135e) {
                    if (((byte) (ti5.f16133c.m9848i((-4) & j, obj) >>> ((int) (((~j) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else {
                    if (((byte) (ti5.f16133c.m9848i((-4) & j, obj) >>> ((int) ((j & 3) << 3)))) == 0) {
                        return false;
                    }
                }
                return true;
            default:
                if (ti5.f16135e) {
                    if (((byte) (ti5.f16133c.m9848i((-4) & j, obj) >>> ((int) (((~j) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else {
                    if (((byte) (ti5.f16133c.m9848i((-4) & j, obj) >>> ((int) ((j & 3) << 3)))) == 0) {
                        return false;
                    }
                }
                return true;
        }
    }
}
