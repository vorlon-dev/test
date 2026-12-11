package p000;

/* JADX INFO: renamed from: g7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1469g7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5664a;

    /* JADX INFO: renamed from: b */
    public final boolean f5665b;

    /* JADX INFO: renamed from: c */
    public final String f5666c;

    public C1469g7(boolean z, String str) {
        this.f5664a = 1;
        this.f5665b = z;
        this.f5666c = str;
    }

    public String toString() {
        switch (this.f5664a) {
            case 0:
                String str = this.f5666c;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.f5665b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1469g7(int i, String str, boolean z) {
        this.f5664a = i;
        this.f5666c = str;
        this.f5665b = z;
    }
}
