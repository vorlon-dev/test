package p000;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mj3 {

    /* JADX INFO: renamed from: a */
    public final Class f10649a;

    /* JADX INFO: renamed from: b */
    public final Class f10650b;

    public mj3(Class cls, Class cls2) {
        this.f10649a = cls;
        this.f10650b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static mj3 m7512a(Class cls) {
        return new mj3(lj3.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mj3.class != obj.getClass()) {
            return false;
        }
        mj3 mj3Var = (mj3) obj;
        if (this.f10650b.equals(mj3Var.f10650b)) {
            return this.f10649a.equals(mj3Var.f10649a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10649a.hashCode() + (this.f10650b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f10650b;
        Class cls2 = this.f10649a;
        if (cls2 == lj3.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + ServerSentEventKt.SPACE + cls.getName();
    }
}
