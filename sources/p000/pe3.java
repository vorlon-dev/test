package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pe3 implements je3 {

    /* JADX INFO: renamed from: a */
    public static final le3 f13388a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ pe3[] f13389b;

    static {
        le3 le3Var = new le3();
        f13388a = le3Var;
        f13389b = new pe3[]{le3Var, new pe3() { // from class: me3
            @Override // p000.je3
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new pe3() { // from class: ne3
            @Override // p000.je3
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new pe3() { // from class: oe3
            @Override // p000.je3
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static pe3 valueOf(String str) {
        return (pe3) Enum.valueOf(pe3.class, str);
    }

    public static pe3[] values() {
        return (pe3[]) f13389b.clone();
    }
}
