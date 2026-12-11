package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f22 implements b74 {

    /* JADX INFO: renamed from: d */
    public static final e22 f4743d = new e22(new k22(false, false, false, false, true, "    ", "type", false, true, EnumC0499bz.f1886b), rl5.f14869b);

    /* JADX INFO: renamed from: a */
    public final k22 f4744a;

    /* JADX INFO: renamed from: b */
    public final kx3 f4745b;

    /* JADX INFO: renamed from: c */
    public final kl5 f4746c = new kl5(9);

    public f22(k22 k22Var, kx3 kx3Var) {
        this.f4744a = k22Var;
        this.f4745b = kx3Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3516a(r42 r42Var, String str) {
        r42Var.getClass();
        str.getClass();
        c74 c74Var = new c74(str);
        Object objMo3031s = new x64(this, ey4.OBJ, c74Var, r42Var.getDescriptor(), null).mo3031s(r42Var);
        c74Var.m11442o();
        return objMo3031s;
    }

    /* JADX INFO: renamed from: b */
    public final String m3517b(r42 r42Var, Object obj) {
        r42Var.getClass();
        C2990x7 c2990x7 = new C2990x7(2);
        c2990x7.f18755c = C2390jx.f8762d.m6941A(128);
        try {
            AbstractC3062yw.m11777f(this, c2990x7, r42Var, obj);
            return c2990x7.toString();
        } finally {
            C2390jx c2390jx = C2390jx.f8762d;
            char[] cArr = (char[]) c2990x7.f18755c;
            c2390jx.getClass();
            cArr.getClass();
            c2390jx.m6970x(cArr);
        }
    }
}
