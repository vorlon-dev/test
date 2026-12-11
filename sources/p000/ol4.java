package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ol4 implements r42 {

    /* JADX INFO: renamed from: a */
    public final r42 f12769a;

    /* JADX INFO: renamed from: b */
    public final r42 f12770b;

    /* JADX INFO: renamed from: c */
    public final r42 f12771c;

    /* JADX INFO: renamed from: d */
    public final yw3 f12772d;

    public ol4(r42 r42Var, r42 r42Var2, r42 r42Var3) {
        r42Var.getClass();
        r42Var2.getClass();
        r42Var3.getClass();
        this.f12769a = r42Var;
        this.f12770b = r42Var2;
        this.f12771c = r42Var3;
        this.f12772d = t93.m9968c("kotlin.Triple", new ww3[0], new C2771s(this, 29));
    }

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        yw3 yw3Var = this.f12772d;
        p50 p50VarMo3016c = nh0Var.mo3016c(yw3Var);
        Object obj = AbstractC3062yw.f20064n;
        Object objMo3035x = obj;
        Object objMo3035x2 = objMo3035x;
        Object objMo3035x3 = objMo3035x2;
        while (true) {
            int iMo6241v = p50VarMo3016c.mo6241v(yw3Var);
            if (iMo6241v == -1) {
                p50VarMo3016c.mo3015b(yw3Var);
                if (objMo3035x == obj) {
                    throw new fx3("Element 'first' is missing");
                }
                if (objMo3035x2 == obj) {
                    throw new fx3("Element 'second' is missing");
                }
                if (objMo3035x3 != obj) {
                    return new nl4(objMo3035x, objMo3035x2, objMo3035x3);
                }
                throw new fx3("Element 'third' is missing");
            }
            if (iMo6241v == 0) {
                objMo3035x = p50VarMo3016c.mo3035x(yw3Var, 0, this.f12769a, null);
            } else if (iMo6241v == 1) {
                objMo3035x2 = p50VarMo3016c.mo3035x(yw3Var, 1, this.f12770b, null);
            } else {
                if (iMo6241v != 2) {
                    throw new fx3(n32.m7629e(iMo6241v, "Unexpected index "));
                }
                objMo3035x3 = p50VarMo3016c.mo3035x(yw3Var, 2, this.f12771c, null);
            }
        }
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return this.f12772d;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        nl4 nl4Var = (nl4) obj;
        nl4Var.getClass();
        yw3 yw3Var = this.f12772d;
        y64 y64Var = (y64) tr0Var.mo10107c(yw3Var);
        y64Var.m11501y(yw3Var, 0, this.f12769a, nl4Var.f11262a);
        y64Var.m11501y(yw3Var, 1, this.f12770b, nl4Var.f11263b);
        y64Var.m11501y(yw3Var, 2, this.f12771c, nl4Var.f11264c);
        y64Var.mo9036b(yw3Var);
    }
}
