package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nb5 implements yb5 {

    /* JADX INFO: renamed from: a */
    public final o85 f11091a;

    /* JADX INFO: renamed from: b */
    public final xp0 f11092b;

    public nb5(xp0 xp0Var, o85 o85Var) {
        dl4 dl4Var = r95.f14664a;
        this.f11092b = xp0Var;
        this.f11091a = o85Var;
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: a */
    public final int mo7159a(aa5 aa5Var) {
        return aa5Var.zzc.hashCode();
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: b */
    public final int mo7160b(o85 o85Var) {
        hc5 hc5Var = ((aa5) o85Var).zzc;
        int i = hc5Var.f6506d;
        if (i != -1) {
            return i;
        }
        int iM10659l = 0;
        for (int i2 = 0; i2 < hc5Var.f6503a; i2++) {
            int i3 = hc5Var.f6504b[i2] >>> 3;
            v85 v85Var = (v85) hc5Var.f6505c[i2];
            int iM6370a = j95.m6370a(8);
            int iM6370a2 = j95.m6370a(i3) + j95.m6370a(16);
            int iM6370a3 = j95.m6370a(24);
            int iMo9762b = v85Var.mo9762b();
            iM10659l += iM6370a + iM6370a + iM6370a2 + vc4.m10659l(iMo9762b, iMo9762b, iM6370a3);
        }
        hc5Var.f6506d = iM10659l;
        return iM10659l;
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: c */
    public final boolean mo7161c(aa5 aa5Var, aa5 aa5Var2) {
        return aa5Var.zzc.equals(aa5Var2.zzc);
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: d */
    public final void mo7162d(Object obj, a10 a10Var, o95 o95Var) {
        this.f11092b.getClass();
        xp0.m11358k(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: e */
    public final void mo7163e(Object obj, l95 l95Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: f */
    public final void mo7164f(Object obj, Object obj2) {
        zb5.m11914b(obj, obj2);
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: g */
    public final void mo7165g(Object obj, byte[] bArr, int i, int i2, r85 r85Var) {
        aa5 aa5Var = (aa5) obj;
        if (aa5Var.zzc == hc5.f6502f) {
            aa5Var.zzc = hc5.m4477a();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.yb5
    /* JADX INFO: renamed from: h */
    public final void mo7166h(Object obj) {
        this.f11092b.getClass();
        hc5 hc5Var = ((aa5) obj).zzc;
        if (hc5Var.f6507e) {
            hc5Var.f6507e = false;
        }
        dl4 dl4Var = r95.f14664a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.yb5
    public final aa5 zza() {
        o85 o85Var = this.f11091a;
        if (o85Var instanceof aa5) {
            return ((aa5) o85Var).m280i();
        }
        x95 x95Var = (x95) ((aa5) o85Var).mo285s(5);
        boolean zM278g = x95Var.f18811b.m278g();
        aa5 aa5Var = x95Var.f18811b;
        if (!zM278g) {
            return aa5Var;
        }
        aa5Var.getClass();
        tb5.f16027c.m10008a(aa5Var.getClass()).mo7166h(aa5Var);
        aa5Var.m279h();
        return x95Var.f18811b;
    }

    @Override // p000.yb5
    public final boolean zzl(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }
}
