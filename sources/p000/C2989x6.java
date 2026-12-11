package p000;

import java.io.Serializable;

/* JADX INFO: renamed from: x6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C2989x6 implements ma1, Serializable {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public C2989x6(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = false;
        this.arity = i;
        this.flags = i2 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2989x6)) {
            return false;
        }
        C2989x6 c2989x6 = (C2989x6) obj;
        return this.isTopLevel == c2989x6.isTopLevel && this.arity == c2989x6.arity && this.flags == c2989x6.flags && nz1.m7903b(this.receiver, c2989x6.receiver) && nz1.m7903b(this.owner, c2989x6.owner) && this.name.equals(c2989x6.name) && this.signature.equals(c2989x6.signature);
    }

    @Override // p000.ma1
    public int getArity() {
        return this.arity;
    }

    public f42 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return fm3.m3701a(cls);
        }
        fm3.f5138a.getClass();
        return new z83(cls);
    }

    public int hashCode() {
        Object obj = this.receiver;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.owner;
        return ((((ba0.m1367f(ba0.m1367f((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.name), 31, this.signature) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public String toString() {
        fm3.f5138a.getClass();
        return gm3.m4235a(this);
    }

    public C2989x6(Class cls, String str) {
        this(0, AbstractC1287cv.NO_RECEIVER, cls, "<init>", str, 0);
    }
}
