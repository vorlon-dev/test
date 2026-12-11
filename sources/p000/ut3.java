package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ut3 {

    /* JADX INFO: renamed from: a */
    public static final ut3 f17197a;

    /* JADX INFO: renamed from: b */
    public static final ut3 f17198b;

    /* JADX INFO: renamed from: c */
    public static final ut3 f17199c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ ut3[] f17200d;

    static {
        ut3 ut3Var = new ut3("NETWORK_UNMETERED", 0);
        f17197a = ut3Var;
        ut3 ut3Var2 = new ut3("DEVICE_IDLE", 1);
        f17198b = ut3Var2;
        ut3 ut3Var3 = new ut3("DEVICE_CHARGING", 2);
        f17199c = ut3Var3;
        f17200d = new ut3[]{ut3Var, ut3Var2, ut3Var3};
    }

    public static ut3 valueOf(String str) {
        return (ut3) Enum.valueOf(ut3.class, str);
    }

    public static ut3[] values() {
        return (ut3[]) f17200d.clone();
    }
}
