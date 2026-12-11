package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i26 {

    /* JADX INFO: renamed from: a */
    public static final i26 f6936a;

    /* JADX INFO: renamed from: b */
    public static final i26 f6937b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ i26[] f6938c;

    static {
        i26 i26Var = new i26("CONSENT", 0);
        f6936a = i26Var;
        i26 i26Var2 = new i26("LEGITIMATE_INTEREST", 1);
        i26 i26Var3 = new i26("FLEXIBLE_CONSENT", 2);
        i26 i26Var4 = new i26("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        f6937b = i26Var4;
        f6938c = new i26[]{i26Var, i26Var2, i26Var3, i26Var4};
    }

    public static i26[] values() {
        return (i26[]) f6938c.clone();
    }
}
