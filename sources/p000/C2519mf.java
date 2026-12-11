package p000;

/* JADX INFO: renamed from: mf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2519mf implements mh3 {

    /* JADX INFO: renamed from: b */
    public final int f10535b;

    public C2519mf(int i) {
        this.f10535b = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return mh3.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mh3)) {
            return false;
        }
        mh3 mh3Var = (mh3) obj;
        return this.f10535b == mh3Var.tag() && lh3.f9944a.equals(mh3Var.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f10535b ^ 14552422) + (lh3.f9944a.hashCode() ^ 2041407134);
    }

    @Override // p000.mh3
    public final lh3 intEncoding() {
        return lh3.f9944a;
    }

    @Override // p000.mh3
    public final int tag() {
        return this.f10535b;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f10535b + "intEncoding=" + lh3.f9944a + ')';
    }
}
