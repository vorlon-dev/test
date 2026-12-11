package p008j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.nio.file.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2161a {
    public static final EnumC2161a EXECUTE;
    public static final EnumC2161a READ;
    public static final EnumC2161a WRITE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2161a[] f7731a;

    static {
        EnumC2161a enumC2161a = new EnumC2161a("READ", 0);
        READ = enumC2161a;
        EnumC2161a enumC2161a2 = new EnumC2161a("WRITE", 1);
        WRITE = enumC2161a2;
        EnumC2161a enumC2161a3 = new EnumC2161a("EXECUTE", 2);
        EXECUTE = enumC2161a3;
        f7731a = new EnumC2161a[]{enumC2161a, enumC2161a2, enumC2161a3};
    }

    public static EnumC2161a valueOf(String str) {
        return (EnumC2161a) Enum.valueOf(EnumC2161a.class, str);
    }

    public static EnumC2161a[] values() {
        return (EnumC2161a[]) f7731a.clone();
    }
}
