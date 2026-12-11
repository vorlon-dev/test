package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sq5 {

    /* JADX INFO: renamed from: f */
    public static final Object f15647f = new Object();

    /* JADX INFO: renamed from: a */
    public final String f15648a;

    /* JADX INFO: renamed from: b */
    public final al5 f15649b;

    /* JADX INFO: renamed from: c */
    public final Object f15650c;

    /* JADX INFO: renamed from: d */
    public final Object f15651d = new Object();

    /* JADX INFO: renamed from: e */
    public volatile Object f15652e = null;

    public /* synthetic */ sq5(String str, Object obj, al5 al5Var) {
        this.f15648a = str;
        this.f15650c = obj;
        this.f15649b = al5Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m9898a(Object obj) {
        synchronized (this.f15651d) {
        }
        if (obj != null) {
            return obj;
        }
        if (nz1.f11488z == null) {
            return this.f15650c;
        }
        synchronized (f15647f) {
            try {
                if (sl4.m9864e()) {
                    return this.f15652e == null ? this.f15650c : this.f15652e;
                }
                try {
                    for (sq5 sq5Var : tq5.f16389a) {
                        if (sl4.m9864e()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objMo12157zza = null;
                        try {
                            al5 al5Var = sq5Var.f15649b;
                            if (al5Var != null) {
                                objMo12157zza = al5Var.mo12157zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f15647f) {
                            sq5Var.f15652e = objMo12157zza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                al5 al5Var2 = this.f15649b;
                if (al5Var2 != null) {
                    try {
                        return al5Var2.mo12157zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f15650c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
