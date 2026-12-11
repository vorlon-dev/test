package p000;

/* JADX INFO: renamed from: al */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0038al {

    /* JADX INFO: renamed from: a */
    public final Object f414a;

    /* JADX INFO: renamed from: b */
    public final wf3 f415b;

    /* JADX INFO: renamed from: c */
    public final C2877ul f416c;

    public C0038al(Object obj, wf3 wf3Var, C2877ul c2877ul) {
        this.f414a = obj;
        this.f415b = wf3Var;
        this.f416c = c2877ul;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0038al)) {
            return false;
        }
        C0038al c0038al = (C0038al) obj;
        if (!this.f414a.equals(c0038al.f414a) || !this.f415b.equals(c0038al.f415b)) {
            return false;
        }
        C2877ul c2877ul = c0038al.f416c;
        C2877ul c2877ul2 = this.f416c;
        if (c2877ul2 == null) {
            return c2877ul == null;
        }
        return c2877ul2.equals(c2877ul);
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f414a.hashCode()) * 1000003) ^ this.f415b.hashCode()) * 1000003;
        C2877ul c2877ul = this.f416c;
        return ((c2877ul == null ? 0 : c2877ul.hashCode()) ^ iHashCode) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f414a + ", priority=" + this.f415b + ", productData=" + this.f416c + ", eventContext=null}";
    }
}
