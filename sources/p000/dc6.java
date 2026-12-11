package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc6 {

    /* JADX INFO: renamed from: d */
    public static final ac6 f3587d = new ac6();

    /* JADX INFO: renamed from: a */
    public final dc6 f3588a;

    /* JADX INFO: renamed from: b */
    public final w24 f3589b;

    /* JADX INFO: renamed from: c */
    public boolean f3590c = false;

    public /* synthetic */ dc6(dc6 dc6Var, w24 w24Var) {
        if (dc6Var != null) {
            jd1.m6441n(dc6Var.f3590c);
        }
        this.f3588a = dc6Var;
        this.f3589b = w24Var;
    }

    /* JADX INFO: renamed from: a */
    public static dc6 m3040a(dc6 dc6Var, dc6 dc6Var2) {
        dc6Var.getClass();
        dc6 dc6Var3 = cc6.f2175e;
        if (dc6Var == dc6Var3) {
            return dc6Var2;
        }
        dc6Var2.getClass();
        if (dc6Var2 == dc6Var3) {
            return dc6Var;
        }
        xr1<dc6> xr1VarM11375i = xr1.m11375i(2, dc6Var, dc6Var2);
        if (xr1VarM11375i.isEmpty()) {
            return dc6Var3;
        }
        if (xr1VarM11375i.size() == 1) {
            return (dc6) xr1VarM11375i.iterator().next();
        }
        int i = 0;
        for (dc6 dc6Var4 : xr1VarM11375i) {
            do {
                i += dc6Var4.f3589b.f18035c;
                dc6Var4 = dc6Var4.f3588a;
            } while (dc6Var4 != null);
        }
        if (i == 0) {
            return cc6.f2175e;
        }
        w24 w24Var = new w24(i);
        for (dc6 dc6Var5 : xr1VarM11375i) {
            do {
                int i2 = 0;
                while (true) {
                    w24 w24Var2 = dc6Var5.f3589b;
                    if (i2 >= w24Var2.f18035c) {
                        break;
                    }
                    jd1.m6437l(w24Var2.m10832f(i2), "Duplicate bindings: %s", w24Var.put((ac6) w24Var2.m10832f(i2), w24Var2.m10835i(i2)) == null);
                    i2++;
                }
                dc6Var5 = dc6Var5.f3588a;
            } while (dc6Var5 != null);
        }
        return new cc6(null, w24Var).m3041b();
    }

    /* JADX INFO: renamed from: b */
    public final dc6 m3041b() {
        if (this.f3590c) {
            C0522cg.m1953m("Already frozen");
            return null;
        }
        this.f3590c = true;
        dc6 dc6Var = this.f3588a;
        return (dc6Var == null || !this.f3589b.isEmpty()) ? this : dc6Var;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3042c() {
        if (this.f3589b.containsKey(f3587d)) {
            return true;
        }
        dc6 dc6Var = this.f3588a;
        return dc6Var != null && dc6Var.m3042c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (dc6 dc6Var = this; dc6Var != null; dc6Var = dc6Var.f3588a) {
            for (int i = 0; i < dc6Var.f3589b.f18035c; i++) {
                sb.append("[");
                sb.append(this.f3589b.m10835i(i));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }
}
