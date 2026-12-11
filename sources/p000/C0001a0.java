package p000;

/* JADX INFO: renamed from: a0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0001a0 extends Throwable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0001a0(String str, int i) {
        super(str);
        this.f1a = i;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        int i = this.f1a;
        synchronized (this) {
            switch (i) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                default:
                    break;
            }
            return this;
        }
    }
}
