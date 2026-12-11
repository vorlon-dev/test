package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qz5 implements InterfaceC2915ve {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ qz5 f14478b = new qz5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ qz5 f14479c = new qz5(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14480a;

    public /* synthetic */ qz5(int i) {
        this.f14480a = i;
    }

    @Override // p000.InterfaceC2915ve
    public final /* synthetic */ ListenableFuture apply(Object obj) {
        switch (this.f14480a) {
            case 0:
                C2865u9 c2865u9 = (C2865u9) obj;
                throw new pz5(c2865u9.getStatusCode(), c2865u9.getMessage(), c2865u9);
            case 1:
                throw null;
            default:
                return va1.m10626d("");
        }
    }
}
