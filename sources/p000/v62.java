package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v62 {

    /* JADX INFO: renamed from: a */
    public static final v62 f17489a;

    /* JADX INFO: renamed from: b */
    public static final v62 f17490b;

    /* JADX INFO: renamed from: c */
    public static final v62 f17491c;

    /* JADX INFO: renamed from: d */
    public static final v62 f17492d;

    /* JADX INFO: renamed from: e */
    public static final v62 f17493e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ v62[] f17494f;

    static {
        v62 v62Var = new v62("DESTROYED", 0);
        f17489a = v62Var;
        v62 v62Var2 = new v62("INITIALIZED", 1);
        f17490b = v62Var2;
        v62 v62Var3 = new v62("CREATED", 2);
        f17491c = v62Var3;
        v62 v62Var4 = new v62("STARTED", 3);
        f17492d = v62Var4;
        v62 v62Var5 = new v62("RESUMED", 4);
        f17493e = v62Var5;
        f17494f = new v62[]{v62Var, v62Var2, v62Var3, v62Var4, v62Var5};
    }

    public static v62 valueOf(String str) {
        return (v62) Enum.valueOf(v62.class, str);
    }

    public static v62[] values() {
        return (v62[]) f17494f.clone();
    }
}
