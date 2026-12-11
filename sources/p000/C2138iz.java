package p000;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: iz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2138iz {

    /* JADX INFO: renamed from: a */
    public final int f7639a;

    /* JADX INFO: renamed from: b */
    public final Method f7640b;

    public C2138iz(int i, Method method) {
        this.f7639a = i;
        this.f7640b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2138iz)) {
            return false;
        }
        C2138iz c2138iz = (C2138iz) obj;
        return this.f7639a == c2138iz.f7639a && this.f7640b.getName().equals(c2138iz.f7640b.getName());
    }

    public final int hashCode() {
        return this.f7640b.getName().hashCode() + (this.f7639a * 31);
    }
}
