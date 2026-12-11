package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum pv5 {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");


    /* JADX INFO: renamed from: a */
    public final String f13719a;

    pv5(String str) {
        this.f13719a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f13719a;
    }
}
