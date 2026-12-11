package p000;

/* JADX INFO: renamed from: fl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1445fl extends ov0 {

    /* JADX INFO: renamed from: a */
    public final Integer f5115a;

    public C1445fl(Integer num) {
        this.f5115a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ov0)) {
            return false;
        }
        Integer num = this.f5115a;
        C1445fl c1445fl = (C1445fl) ((ov0) obj);
        if (num == null) {
            return c1445fl.f5115a == null;
        }
        return num.equals(c1445fl.f5115a);
    }

    public final int hashCode() {
        Integer num = this.f5115a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f5115a + "}";
    }
}
