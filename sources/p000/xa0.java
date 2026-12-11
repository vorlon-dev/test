package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xa0 {

    /* JADX INFO: renamed from: a */
    public final String f18829a;

    /* JADX INFO: renamed from: b */
    public final String f18830b;

    /* JADX INFO: renamed from: c */
    public final String f18831c;

    /* JADX INFO: renamed from: d */
    public final String f18832d;

    public xa0(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f18829a = str;
        this.f18830b = str2;
        this.f18831c = str3;
        this.f18832d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) obj;
        return this.f18829a.equals(xa0Var.f18829a) && this.f18830b.equals(xa0Var.f18830b) && this.f18831c.equals(xa0Var.f18831c) && this.f18832d.equals(xa0Var.f18832d);
    }

    public final int hashCode() {
        return this.f18832d.hashCode() + ba0.m1367f(ba0.m1367f(this.f18829a.hashCode() * 31, 31, this.f18830b), 31, this.f18831c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashData(threadName=");
        sb.append(this.f18829a);
        sb.append(", exceptionType=");
        sb.append(this.f18830b);
        sb.append(", exceptionMessage=");
        sb.append(this.f18831c);
        sb.append(", stacktrace=");
        return ba0.m1379r(sb, this.f18832d, ')');
    }
}
