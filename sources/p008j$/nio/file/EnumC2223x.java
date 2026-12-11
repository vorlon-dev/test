package p008j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.nio.file.x */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2223x implements OpenOption {
    public static final EnumC2223x APPEND;
    public static final EnumC2223x CREATE;
    public static final EnumC2223x CREATE_NEW;
    public static final EnumC2223x DELETE_ON_CLOSE;
    public static final EnumC2223x DSYNC;
    public static final EnumC2223x READ;
    public static final EnumC2223x SPARSE;
    public static final EnumC2223x SYNC;
    public static final EnumC2223x TRUNCATE_EXISTING;
    public static final EnumC2223x WRITE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2223x[] f7793a;

    static {
        EnumC2223x enumC2223x = new EnumC2223x("READ", 0);
        READ = enumC2223x;
        EnumC2223x enumC2223x2 = new EnumC2223x("WRITE", 1);
        WRITE = enumC2223x2;
        EnumC2223x enumC2223x3 = new EnumC2223x("APPEND", 2);
        APPEND = enumC2223x3;
        EnumC2223x enumC2223x4 = new EnumC2223x("TRUNCATE_EXISTING", 3);
        TRUNCATE_EXISTING = enumC2223x4;
        EnumC2223x enumC2223x5 = new EnumC2223x("CREATE", 4);
        CREATE = enumC2223x5;
        EnumC2223x enumC2223x6 = new EnumC2223x("CREATE_NEW", 5);
        CREATE_NEW = enumC2223x6;
        EnumC2223x enumC2223x7 = new EnumC2223x("DELETE_ON_CLOSE", 6);
        DELETE_ON_CLOSE = enumC2223x7;
        EnumC2223x enumC2223x8 = new EnumC2223x("SPARSE", 7);
        SPARSE = enumC2223x8;
        EnumC2223x enumC2223x9 = new EnumC2223x("SYNC", 8);
        SYNC = enumC2223x9;
        EnumC2223x enumC2223x10 = new EnumC2223x("DSYNC", 9);
        DSYNC = enumC2223x10;
        f7793a = new EnumC2223x[]{enumC2223x, enumC2223x2, enumC2223x3, enumC2223x4, enumC2223x5, enumC2223x6, enumC2223x7, enumC2223x8, enumC2223x9, enumC2223x10};
    }

    public static EnumC2223x valueOf(String str) {
        return (EnumC2223x) Enum.valueOf(EnumC2223x.class, str);
    }

    public static EnumC2223x[] values() {
        return (EnumC2223x[]) f7793a.clone();
    }
}
