package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class na1 extends AbstractC1287cv implements ma1, g42 {
    private final int arity;

    public na1(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
    }

    @Override // p000.AbstractC1287cv
    public c42 computeReflected() {
        fm3.f5138a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof na1) {
            na1 na1Var = (na1) obj;
            return getName().equals(na1Var.getName()) && getSignature().equals(na1Var.getSignature()) && nz1.m7903b(getBoundReceiver(), na1Var.getBoundReceiver()) && nz1.m7903b(getOwner(), na1Var.getOwner());
        }
        if (obj instanceof g42) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p000.ma1
    public int getArity() {
        return this.arity;
    }

    @Override // p000.AbstractC1287cv
    public g42 getReflected() {
        c42 c42VarCompute = compute();
        if (c42VarCompute != this) {
            return (g42) c42VarCompute;
        }
        throw new ua0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p000.g42
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p000.g42
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p000.g42
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p000.g42
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p000.AbstractC1287cv, p000.c42
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        c42 c42VarCompute = compute();
        if (c42VarCompute != this) {
            return c42VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
