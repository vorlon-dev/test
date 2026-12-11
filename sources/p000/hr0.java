package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hr0 implements dw1 {

    /* JADX INFO: renamed from: a */
    public final boolean f6753a;

    public hr0(boolean z) {
        this.f6753a = z;
    }

    @Override // p000.dw1
    /* JADX INFO: renamed from: a */
    public final eu2 mo2801a() {
        return null;
    }

    @Override // p000.dw1
    public final boolean isActive() {
        return this.f6753a;
    }

    public final String toString() {
        return ba0.m1379r(new StringBuilder("Empty{"), this.f6753a ? "Active" : "New", '}');
    }
}
