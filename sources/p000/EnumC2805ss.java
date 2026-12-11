package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ss */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2805ss {

    /* JADX INFO: renamed from: a */
    public static final EnumC2805ss f15665a;

    /* JADX INFO: renamed from: b */
    public static final EnumC2805ss f15666b;

    /* JADX INFO: renamed from: c */
    public static final EnumC2805ss f15667c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ EnumC2805ss[] f15668d;

    static {
        EnumC2805ss enumC2805ss = new EnumC2805ss("SUSPEND", 0);
        f15665a = enumC2805ss;
        EnumC2805ss enumC2805ss2 = new EnumC2805ss("DROP_OLDEST", 1);
        f15666b = enumC2805ss2;
        EnumC2805ss enumC2805ss3 = new EnumC2805ss("DROP_LATEST", 2);
        f15667c = enumC2805ss3;
        f15668d = new EnumC2805ss[]{enumC2805ss, enumC2805ss2, enumC2805ss3};
    }

    public static EnumC2805ss valueOf(String str) {
        return (EnumC2805ss) Enum.valueOf(EnumC2805ss.class, str);
    }

    public static EnumC2805ss[] values() {
        return (EnumC2805ss[]) f15668d.clone();
    }
}
