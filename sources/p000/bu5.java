package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bu5 extends AbstractC0438ao {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1760c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bu5(byte[] bArr, int i) {
        super(bArr);
        this.f1760c = i;
    }

    @Override // p000.AbstractC0438ao
    /* JADX INFO: renamed from: d */
    public final AbstractC2439kx mo1191d(int i, byte[] bArr) {
        switch (this.f1760c) {
            case 0:
                return new wt5(bArr, i, 0);
            default:
                return new wt5(bArr, i, 1);
        }
    }
}
