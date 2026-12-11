package p000;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nm3 implements om3 {

    /* JADX INFO: renamed from: a */
    public final Matcher f11269a;

    public nm3(Matcher matcher, int i) {
        switch (i) {
            case 1:
                matcher.getClass();
                this.f11269a = matcher;
                break;
            default:
                this.f11269a = matcher;
                break;
        }
    }

    @Override // p000.om3
    /* JADX INFO: renamed from: a */
    public boolean mo4282a() {
        return this.f11269a.find();
    }
}
