package p008j$.time.temporal;

/* JADX INFO: renamed from: j$.time.temporal.o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2321o implements InterfaceC2320n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8019b;

    public /* synthetic */ C2321o(int i, int i2) {
        this.f8018a = i2;
        this.f8019b = i;
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        int i = this.f8018a;
        int i2 = this.f8019b;
        switch (i) {
            case 0:
                int iMo5951g = interfaceC2318l.mo5951g(EnumC2307a.DAY_OF_WEEK);
                if (iMo5951g == i2) {
                    return interfaceC2318l;
                }
                int i3 = iMo5951g - i2;
                return interfaceC2318l.mo5949d(i3 >= 0 ? 7 - i3 : -i3, ChronoUnit.DAYS);
            default:
                int iMo5951g2 = interfaceC2318l.mo5951g(EnumC2307a.DAY_OF_WEEK);
                if (iMo5951g2 == i2) {
                    return interfaceC2318l;
                }
                int i4 = i2 - iMo5951g2;
                return interfaceC2318l.mo5946a(i4 >= 0 ? 7 - i4 : -i4, ChronoUnit.DAYS);
        }
    }
}
