package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class in3 {
    public static final C1577a Companion = new C1577a(null);

    /* JADX INFO: renamed from: a */
    public final List f7324a;

    /* JADX INFO: renamed from: b */
    public final String f7325b;

    static {
        new in3(mr0.f10746a, null);
    }

    public in3(List<String> list, String str) {
        list.getClass();
        this.f7324a = list;
        this.f7325b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof in3)) {
            return false;
        }
        in3 in3Var = (in3) obj;
        return this.f7324a.equals(in3Var.f7324a) && nz1.m7903b(this.f7325b, in3Var.f7325b);
    }

    public final int hashCode() {
        int iHashCode = this.f7324a.hashCode() * 31;
        String str = this.f7325b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteFeatureFlagsResult(enabledKeys=");
        sb.append(this.f7324a);
        sb.append(", metadataJson=");
        return ba0.m1379r(sb, this.f7325b, ')');
    }

    /* JADX INFO: renamed from: in3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1577a {
        public /* synthetic */ C1577a(si0 si0Var) {
            this();
        }

        private C1577a() {
        }
    }
}
