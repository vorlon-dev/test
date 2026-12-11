package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ro4 extends to4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f14924b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro4(Unsafe unsafe, int i) {
        super(unsafe);
        this.f14924b = i;
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: c */
    public final boolean mo9618c(Object obj, long j) {
        switch (this.f14924b) {
            case 0:
                return uo4.f17108g ? uo4.m10404b(obj, j) : uo4.m10405c(obj, j);
            default:
                return uo4.f17108g ? uo4.m10404b(obj, j) : uo4.m10405c(obj, j);
        }
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: d */
    public final double mo9619d(Object obj, long j) {
        switch (this.f14924b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m10085g(obj, j));
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: e */
    public final float mo9620e(Object obj, long j) {
        switch (this.f14924b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m10084f(obj, j));
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: j */
    public final void mo9621j(Object obj, long j, boolean z) {
        switch (this.f14924b) {
            case 0:
                if (!uo4.f17108g) {
                    uo4.m10414l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    uo4.m10413k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!uo4.f17108g) {
                    uo4.m10414l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    uo4.m10413k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: k */
    public final void mo9622k(Object obj, long j, byte b) {
        switch (this.f14924b) {
            case 0:
                if (!uo4.f17108g) {
                    uo4.m10414l(obj, j, b);
                } else {
                    uo4.m10413k(obj, j, b);
                }
                break;
            default:
                if (!uo4.f17108g) {
                    uo4.m10414l(obj, j, b);
                } else {
                    uo4.m10413k(obj, j, b);
                }
                break;
        }
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: l */
    public final void mo9623l(Object obj, long j, double d) {
        switch (this.f14924b) {
            case 0:
                m10089o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                m10089o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: m */
    public final void mo9624m(Object obj, long j, float f) {
        switch (this.f14924b) {
            case 0:
                m10088n(obj, j, Float.floatToIntBits(f));
                break;
            default:
                m10088n(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: r */
    public final boolean mo9625r() {
        switch (this.f14924b) {
        }
        return false;
    }
}
