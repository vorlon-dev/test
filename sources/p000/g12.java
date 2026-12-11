package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g12 extends CancellationException implements x90 {

    /* JADX INFO: renamed from: a */
    public final transient f12 f5501a;

    public g12(String str, Throwable th, f12 f12Var) {
        super(str);
        this.f5501a = f12Var;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // p000.x90
    public final /* bridge */ /* synthetic */ Throwable createCopy() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g12)) {
            return false;
        }
        g12 g12Var = (g12) obj;
        if (!nz1.m7903b(g12Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = g12Var.f5501a;
        if (obj2 == null) {
            obj2 = gu2.f6141a;
        }
        Object obj3 = this.f5501a;
        if (obj3 == null) {
            obj3 = gu2.f6141a;
        }
        return nz1.m7903b(obj2, obj3) && nz1.m7903b(g12Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.f5501a;
        if (obj == null) {
            obj = gu2.f6141a;
        }
        int iHashCode2 = (obj.hashCode() + iHashCode) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f5501a;
        if (obj == null) {
            obj = gu2.f6141a;
        }
        sb.append(obj);
        return sb.toString();
    }
}
