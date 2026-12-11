package p000;

/* JADX INFO: renamed from: z1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3070z1 implements r42 {
    /* JADX INFO: renamed from: a */
    public r42 mo5751a(p50 p50Var, String str) {
        kx3 kx3VarMo7732a = p50Var.mo7732a();
        d42 d42VarMo1435c = mo1435c();
        ((cx3) kx3VarMo7732a).getClass();
        d42VarMo1435c.getClass();
        im4.m4996o(1, null);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public r42 mo5752b(y64 y64Var, Object obj) {
        obj.getClass();
        kx3 kx3VarMo10106a = y64Var.mo10106a();
        d42 d42VarMo1435c = mo1435c();
        ((cx3) kx3VarMo10106a).getClass();
        d42VarMo1435c.getClass();
        if (!((C1337dz) d42VarMo1435c).m3240g(obj)) {
            return null;
        }
        im4.m4996o(1, null);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract d42 mo1435c();

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        ww3 descriptor = getDescriptor();
        p50 p50VarMo3016c = nh0Var.mo3016c(descriptor);
        Object objMo3035x = null;
        String strMo3021i = null;
        while (true) {
            int iMo6241v = p50VarMo3016c.mo6241v(getDescriptor());
            if (iMo6241v == -1) {
                if (objMo3035x != null) {
                    p50VarMo3016c.mo3015b(descriptor);
                    return objMo3035x;
                }
                C0522cg.m1951k(n32.m7632h("Polymorphic value has not been read for class ", strMo3021i));
                return null;
            }
            if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(getDescriptor(), iMo6241v);
            } else {
                if (iMo6241v != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strMo3021i == null) {
                        strMo3021i = "unknown class";
                    }
                    sb.append(strMo3021i);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iMo6241v);
                    throw new fx3(sb.toString());
                }
                if (strMo3021i == null) {
                    C0522cg.m1952l("Cannot read polymorphic value before its type token");
                    return null;
                }
                objMo3035x = p50VarMo3016c.mo3035x(getDescriptor(), iMo6241v, dc0.m2977S(this, p50VarMo3016c, strMo3021i), null);
            }
        }
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        obj.getClass();
        r42 r42VarM2978T = dc0.m2978T(this, (y64) tr0Var, obj);
        ww3 descriptor = getDescriptor();
        y64 y64Var = (y64) tr0Var.mo10107c(descriptor);
        y64Var.m11502z(getDescriptor(), 0, r42VarM2978T.getDescriptor().mo356h());
        y64Var.m11501y(getDescriptor(), 1, r42VarM2978T, obj);
        y64Var.mo9036b(descriptor);
    }
}
