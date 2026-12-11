package p008j$.nio.file.attribute;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.nio.file.attribute.v */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2186v {
    public static final EnumC2186v GROUP_EXECUTE;
    public static final EnumC2186v GROUP_READ;
    public static final EnumC2186v GROUP_WRITE;
    public static final EnumC2186v OTHERS_EXECUTE;
    public static final EnumC2186v OTHERS_READ;
    public static final EnumC2186v OTHERS_WRITE;
    public static final EnumC2186v OWNER_EXECUTE;
    public static final EnumC2186v OWNER_READ;
    public static final EnumC2186v OWNER_WRITE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2186v[] f7756a;

    static {
        EnumC2186v enumC2186v = new EnumC2186v("OWNER_READ", 0);
        OWNER_READ = enumC2186v;
        EnumC2186v enumC2186v2 = new EnumC2186v("OWNER_WRITE", 1);
        OWNER_WRITE = enumC2186v2;
        EnumC2186v enumC2186v3 = new EnumC2186v("OWNER_EXECUTE", 2);
        OWNER_EXECUTE = enumC2186v3;
        EnumC2186v enumC2186v4 = new EnumC2186v("GROUP_READ", 3);
        GROUP_READ = enumC2186v4;
        EnumC2186v enumC2186v5 = new EnumC2186v("GROUP_WRITE", 4);
        GROUP_WRITE = enumC2186v5;
        EnumC2186v enumC2186v6 = new EnumC2186v("GROUP_EXECUTE", 5);
        GROUP_EXECUTE = enumC2186v6;
        EnumC2186v enumC2186v7 = new EnumC2186v("OTHERS_READ", 6);
        OTHERS_READ = enumC2186v7;
        EnumC2186v enumC2186v8 = new EnumC2186v("OTHERS_WRITE", 7);
        OTHERS_WRITE = enumC2186v8;
        EnumC2186v enumC2186v9 = new EnumC2186v("OTHERS_EXECUTE", 8);
        OTHERS_EXECUTE = enumC2186v9;
        f7756a = new EnumC2186v[]{enumC2186v, enumC2186v2, enumC2186v3, enumC2186v4, enumC2186v5, enumC2186v6, enumC2186v7, enumC2186v8, enumC2186v9};
    }

    public static EnumC2186v valueOf(String str) {
        return (EnumC2186v) Enum.valueOf(EnumC2186v.class, str);
    }

    public static EnumC2186v[] values() {
        return (EnumC2186v[]) f7756a.clone();
    }
}
