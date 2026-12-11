package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jy3 {

    /* JADX INFO: renamed from: a */
    public final sy3 f8802a;

    /* JADX INFO: renamed from: b */
    public final C3086zc f8803b;

    public jy3(sy3 sy3Var, C3086zc c3086zc) {
        this.f8802a = sy3Var;
        this.f8803b = c3086zc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy3)) {
            return false;
        }
        jy3 jy3Var = (jy3) obj;
        return this.f8802a.equals(jy3Var.f8802a) && this.f8803b.equals(jy3Var.f8803b);
    }

    public final int hashCode() {
        return this.f8803b.hashCode() + ((this.f8802a.hashCode() + (st0.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + st0.SESSION_START + ", sessionData=" + this.f8802a + ", applicationInfo=" + this.f8803b + ')';
    }
}
