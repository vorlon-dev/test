package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class tj3 {

    /* JADX INFO: renamed from: d */
    public static final tj3 f16145d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16146a;

    /* JADX INFO: renamed from: b */
    public final int f16147b;

    /* JADX INFO: renamed from: c */
    public int f16148c;

    static {
        int i = 0;
        f16145d = new tj3(i, i, 0);
    }

    public tj3(int i) {
        this.f16146a = 3;
        this.f16147b = 2;
        this.f16148c = i;
    }

    public String toString() {
        switch (this.f16146a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(tj3.class.getSimpleName());
                sb.append("[position = ");
                sb.append(this.f16147b);
                sb.append(", length = ");
                return n32.m7630f(this.f16148c, "]", sb);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ tj3(int i, int i2, int i3) {
        this.f16146a = i3;
        this.f16147b = i;
        this.f16148c = i2;
    }
}
