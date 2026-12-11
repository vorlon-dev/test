package p008j$.time.chrono;

import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.chrono.r */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2257r implements InterfaceC2252m {

    /* JADX INFO: renamed from: AH */
    public static final EnumC2257r f7870AH;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2257r[] f7871a;

    static {
        EnumC2257r enumC2257r = new EnumC2257r("AH", 0);
        f7870AH = enumC2257r;
        f7871a = new EnumC2257r[]{enumC2257r};
    }

    public static EnumC2257r valueOf(String str) {
        return (EnumC2257r) Enum.valueOf(EnumC2257r.class, str);
    }

    public static EnumC2257r[] values() {
        return (EnumC2257r[]) f7871a.clone();
    }

    @Override // p008j$.time.chrono.InterfaceC2252m
    public final int getValue() {
        return 1;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q == EnumC2307a.ERA ? C2326t.m6178f(1L, 1L) : super.mo5967l(interfaceC2323q);
    }
}
