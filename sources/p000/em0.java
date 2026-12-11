package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class em0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f4467a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em0(long j) {
        super(1);
        this.f4467a = j;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f4467a - ((Number) obj).longValue() > 30000);
    }
}
