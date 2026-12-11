package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u62 {
    private static final /* synthetic */ gs0 $ENTRIES;
    private static final /* synthetic */ u62[] $VALUES;
    public static final s62 Companion;
    public static final u62 ON_ANY;
    public static final u62 ON_CREATE;
    public static final u62 ON_DESTROY;
    public static final u62 ON_PAUSE;
    public static final u62 ON_RESUME;
    public static final u62 ON_START;
    public static final u62 ON_STOP;

    static {
        u62 u62Var = new u62("ON_CREATE", 0);
        ON_CREATE = u62Var;
        u62 u62Var2 = new u62("ON_START", 1);
        ON_START = u62Var2;
        u62 u62Var3 = new u62("ON_RESUME", 2);
        ON_RESUME = u62Var3;
        u62 u62Var4 = new u62("ON_PAUSE", 3);
        ON_PAUSE = u62Var4;
        u62 u62Var5 = new u62("ON_STOP", 4);
        ON_STOP = u62Var5;
        u62 u62Var6 = new u62("ON_DESTROY", 5);
        ON_DESTROY = u62Var6;
        u62 u62Var7 = new u62("ON_ANY", 6);
        ON_ANY = u62Var7;
        u62[] u62VarArr = {u62Var, u62Var2, u62Var3, u62Var4, u62Var5, u62Var6, u62Var7};
        $VALUES = u62VarArr;
        $ENTRIES = new hs0(u62VarArr);
        Companion = new s62();
    }

    public static u62 valueOf(String str) {
        return (u62) Enum.valueOf(u62.class, str);
    }

    public static u62[] values() {
        return (u62[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final v62 m10321a() {
        switch (t62.f15907a[ordinal()]) {
            case 1:
            case 2:
                return v62.f17491c;
            case 3:
            case 4:
                return v62.f17492d;
            case 5:
                return v62.f17493e;
            case 6:
                return v62.f17489a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                C0522cg.m1945e();
                return null;
        }
    }
}
