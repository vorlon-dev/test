package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q22 extends dc0 {

    /* JADX INFO: renamed from: j */
    public final AbstractC3023y0 f13818j;

    /* JADX INFO: renamed from: k */
    public final kx3 f13819k;

    public q22(AbstractC3023y0 abstractC3023y0, f22 f22Var) {
        f22Var.getClass();
        this.f13818j = abstractC3023y0;
        this.f13819k = f22Var.f4745b;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: C */
    public final byte mo3012C() {
        an4 an4Var;
        AbstractC3023y0 abstractC3023y0 = this.f13818j;
        String strM11440l = abstractC3023y0.m11440l();
        try {
            strM11440l.getClass();
            gn4 gn4VarM11793x = AbstractC3062yw.m11793x(strM11440l);
            if (gn4VarM11793x != null) {
                int i = gn4VarM11793x.f6039a;
                an4Var = Integer.compare(Integer.MIN_VALUE ^ i, -2147483393) > 0 ? null : new an4((byte) i);
            }
            if (an4Var != null) {
                return an4Var.f446a;
            }
            v74.m10600N0(strM11440l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Failed to parse type 'UByte' for input '", strM11440l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.nh0, p000.p50
    /* JADX INFO: renamed from: a */
    public final kx3 mo7732a() {
        return this.f13819k;
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: j */
    public final int mo3022j() {
        AbstractC3023y0 abstractC3023y0 = this.f13818j;
        String strM11440l = abstractC3023y0.m11440l();
        try {
            strM11440l.getClass();
            gn4 gn4VarM11793x = AbstractC3062yw.m11793x(strM11440l);
            if (gn4VarM11793x != null) {
                return gn4VarM11793x.f6039a;
            }
            v74.m10600N0(strM11440l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Failed to parse type 'UInt' for input '", strM11440l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: m */
    public final long mo3025m() {
        AbstractC3023y0 abstractC3023y0 = this.f13818j;
        String strM11440l = abstractC3023y0.m11440l();
        try {
            strM11440l.getClass();
            mn4 mn4VarM11794y = AbstractC3062yw.m11794y(strM11440l);
            if (mn4VarM11794y != null) {
                return mn4VarM11794y.f10711a;
            }
            v74.m10600N0(strM11440l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Failed to parse type 'ULong' for input '", strM11440l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.dc0, p000.nh0
    /* JADX INFO: renamed from: o */
    public final short mo3027o() {
        sn4 sn4Var;
        AbstractC3023y0 abstractC3023y0 = this.f13818j;
        String strM11440l = abstractC3023y0.m11440l();
        try {
            strM11440l.getClass();
            gn4 gn4VarM11793x = AbstractC3062yw.m11793x(strM11440l);
            if (gn4VarM11793x != null) {
                int i = gn4VarM11793x.f6039a;
                sn4Var = Integer.compare(Integer.MIN_VALUE ^ i, -2147418113) > 0 ? null : new sn4((short) i);
            }
            if (sn4Var != null) {
                return sn4Var.f15604a;
            }
            v74.m10600N0(strM11440l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC3023y0.m11430q(abstractC3023y0, ba0.m1371j('\'', "Failed to parse type 'UShort' for input '", strM11440l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: v */
    public final int mo6241v(ww3 ww3Var) {
        ww3Var.getClass();
        throw new IllegalStateException("unsupported");
    }
}
