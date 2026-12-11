package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dh3 extends AbstractC1287cv implements q42 {
    private final boolean syntheticJavaProperty;

    public dh3(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }

    @Override // p000.AbstractC1287cv
    public c42 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dh3) {
            dh3 dh3Var = (dh3) obj;
            return getOwner().equals(dh3Var.getOwner()) && getName().equals(dh3Var.getName()) && getSignature().equals(dh3Var.getSignature()) && nz1.m7903b(getBoundReceiver(), dh3Var.getBoundReceiver());
        }
        if (obj instanceof q42) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p000.AbstractC1287cv
    public q42 getReflected() {
        if (this.syntheticJavaProperty) {
            a34.m138k("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        c42 c42VarCompute = compute();
        if (c42VarCompute != this) {
            return (q42) c42VarCompute;
        }
        throw new ua0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // p000.q42
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // p000.q42
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        c42 c42VarCompute = compute();
        if (c42VarCompute != this) {
            return c42VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
