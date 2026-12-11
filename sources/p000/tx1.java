package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tx1 implements vx1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16540a = 0;

    /* JADX INFO: renamed from: b */
    public final String f16541b;

    /* JADX INFO: renamed from: c */
    public final String f16542c;

    public tx1(C2393jy c2393jy, String str, Object[] objArr) {
        c2393jy.getClass();
        this.f16541b = c2393jy.m6633h0();
        this.f16542c = String.format(str, objArr);
    }

    @Override // p000.vx1
    public qx1 toInstant() {
        throw new sx1(this.f16541b + " when parsing an Instant from \"" + AbstractC2606oe.m8081e0(64, this.f16542c) + '\"');
    }

    public String toString() {
        switch (this.f16540a) {
            case 1:
                return "<" + this.f16541b + ">: " + this.f16542c;
            default:
                return super.toString();
        }
    }

    public tx1(C2393jy c2393jy, String str) {
        c2393jy.getClass();
        this.f16541b = c2393jy.m6633h0();
        this.f16542c = str;
    }

    public tx1(String str, String str2) {
        this.f16541b = str;
        this.f16542c = str2;
    }
}
