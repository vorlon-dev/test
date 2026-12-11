package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum i85 implements ea5 {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f7052a;

    i85(int i) {
        this.f7052a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f7052a);
    }

    @Override // p000.ea5
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.f7052a;
        }
        C0522cg.m1952l("Can't get the number of an unknown enum value.");
        return 0;
    }
}
