package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mz3 {

    /* JADX INFO: renamed from: a */
    public final String f10896a;

    public mz3(String str) {
        str.getClass();
        this.f10896a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mz3) && nz1.m7903b(this.f10896a, ((mz3) obj).f10896a);
    }

    public final int hashCode() {
        return this.f10896a.hashCode();
    }

    public final String toString() {
        return ba0.m1379r(new StringBuilder("SessionDetails(sessionId="), this.f10896a, ')');
    }
}
