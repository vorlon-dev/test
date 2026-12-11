package p000;

import android.content.Context;

/* JADX INFO: renamed from: zk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3095zk extends nd0 {

    /* JADX INFO: renamed from: a */
    public final Context f20588a;

    /* JADX INFO: renamed from: b */
    public final dl4 f20589b;

    /* JADX INFO: renamed from: c */
    public final dl4 f20590c;

    /* JADX INFO: renamed from: d */
    public final String f20591d;

    public C3095zk(Context context, dl4 dl4Var, dl4 dl4Var2, String str) {
        if (context == null) {
            C0522cg.m1954n("Null applicationContext");
            throw null;
        }
        this.f20588a = context;
        if (dl4Var == null) {
            C0522cg.m1954n("Null wallClock");
            throw null;
        }
        this.f20589b = dl4Var;
        if (dl4Var2 == null) {
            C0522cg.m1954n("Null monotonicClock");
            throw null;
        }
        this.f20590c = dl4Var2;
        if (str != null) {
            this.f20591d = str;
        } else {
            C0522cg.m1954n("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nd0) {
            C3095zk c3095zk = (C3095zk) ((nd0) obj);
            if (this.f20588a.equals(c3095zk.f20588a) && this.f20589b.equals(c3095zk.f20589b) && this.f20590c.equals(c3095zk.f20590c) && this.f20591d.equals(c3095zk.f20591d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f20591d.hashCode() ^ ((((((this.f20588a.hashCode() ^ 1000003) * 1000003) ^ this.f20589b.hashCode()) * 1000003) ^ this.f20590c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f20588a);
        sb.append(", wallClock=");
        sb.append(this.f20589b);
        sb.append(", monotonicClock=");
        sb.append(this.f20590c);
        sb.append(", backendName=");
        return vc4.m10665r(sb, this.f20591d, "}");
    }
}
