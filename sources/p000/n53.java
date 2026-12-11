package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n53 {
    public static final C2552b Companion = new C2552b(null);

    /* JADX INFO: renamed from: a */
    public final Map f10981a;

    /* JADX INFO: renamed from: b */
    public final Map f10982b;

    /* JADX INFO: renamed from: n53$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2551a {
    }

    private n53(C2551a c2551a) {
        c2551a.getClass();
        nr0 nr0Var = nr0.f11321a;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(jh2.m6514T(nr0Var));
        mapUnmodifiableMap.getClass();
        this.f10981a = mapUnmodifiableMap;
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(jh2.m6514T(nr0Var));
        mapUnmodifiableMap2.getClass();
        this.f10982b = mapUnmodifiableMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n53)) {
            return false;
        }
        n53 n53Var = (n53) obj;
        return nz1.m7903b(this.f10981a, n53Var.f10981a) && nz1.m7903b(this.f10982b, n53Var.f10982b);
    }

    public final int hashCode() {
        return this.f10982b.hashCode() + (this.f10981a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OneSignalUserProfile(email=null, emailEnabled=null, sms=null, smsEnabled=null, tags=");
        Companion.getClass();
        sb.append(this.f10981a.size());
        sb.append(", aliases=");
        sb.append(this.f10982b.size());
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: n53$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2552b {
        public /* synthetic */ C2552b(si0 si0Var) {
            this();
        }

        private C2552b() {
        }
    }

    public /* synthetic */ n53(C2551a c2551a, si0 si0Var) {
        this(c2551a);
    }
}
