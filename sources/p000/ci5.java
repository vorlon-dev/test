package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ci5 implements gi5 {

    /* JADX INFO: renamed from: a */
    public final sg5 f2291a;

    public ci5(sg5 sg5Var) {
        this.f2291a = sg5Var;
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: a */
    public final void mo1974a(Object obj, m75 m75Var) {
        ba0.m1387z(obj);
        throw null;
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: b */
    public final boolean mo1975b(Object obj) {
        ba0.m1387z(obj);
        throw null;
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: c */
    public final void mo1976c(Object obj) {
        qi5 qi5Var = ((mh5) obj).zzb;
        if (qi5Var.f14184e) {
            qi5Var.f14184e = false;
        }
        ba0.m1387z(obj);
        throw null;
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: d */
    public final boolean mo1977d(mh5 mh5Var, mh5 mh5Var2) {
        return mh5Var.zzb.equals(mh5Var2.zzb);
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: e */
    public final int mo1978e(mh5 mh5Var) {
        return mh5Var.zzb.hashCode();
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: f */
    public final void mo1979f(Object obj, byte[] bArr, int i, int i2, r85 r85Var) {
        mh5 mh5Var = (mh5) obj;
        if (mh5Var.zzb == qi5.f14179f) {
            mh5Var.zzb = qi5.m9221e();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: g */
    public final int mo1980g(mh5 mh5Var) {
        qi5 qi5Var = mh5Var.zzb;
        int i = qi5Var.f14183d;
        if (i != -1) {
            return i;
        }
        int iM11314B = 0;
        for (int i2 = 0; i2 < qi5Var.f14180a; i2++) {
            int i3 = qi5Var.f14181b[i2] >>> 3;
            iM11314B += xj0.m11314B(3, (xg5) qi5Var.f14182c[i2]) + vc4.m10670w(i3, xj0.m11316H(16), xj0.m11316H(8) << 1);
        }
        qi5Var.f14183d = iM11314B;
        return iM11314B;
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: h */
    public final void mo1981h(Object obj, Object obj2) {
        w95.m10911F(obj, obj2);
    }

    @Override // p000.gi5
    /* JADX INFO: renamed from: i */
    public final void mo1982i(Object obj, a10 a10Var, hh5 hh5Var) {
        jc4.m6377A(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.gi5
    public final mh5 zza() {
        sg5 sg5Var = this.f2291a;
        if (sg5Var instanceof mh5) {
            return ((mh5) sg5Var).m7494p();
        }
        kh5 kh5Var = (kh5) ((mh5) sg5Var).mo1410d(5);
        boolean zM7497s = kh5Var.f9243b.m7497s();
        mh5 mh5Var = kh5Var.f9243b;
        if (!zM7497s) {
            return mh5Var;
        }
        mh5Var.m7495q();
        return kh5Var.f9243b;
    }
}
