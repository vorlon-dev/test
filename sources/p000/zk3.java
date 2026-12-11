package p000;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zk3 extends qm3 {

    /* JADX INFO: renamed from: d */
    public static final Pattern f20598d = Pattern.compile("");

    /* JADX INFO: renamed from: c */
    public final fa3 f20599c;

    public zk3(fa3 fa3Var) {
        super(f20598d);
        this.f20599c = fa3Var;
    }

    @Override // p000.qm3
    /* JADX INFO: renamed from: b */
    public final om3 mo9293b(String str) {
        return new gr3(new mh2(this.f20599c, str), 19);
    }

    @Override // p000.qm3
    public final String toString() {
        return this.f20599c.f4909a;
    }
}
