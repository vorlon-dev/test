package p000;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mz0 implements Closeable {
    public static final lz0 Companion = new lz0();

    /* JADX INFO: renamed from: a */
    public static final v32 f10890a;

    static {
        v32 v32Var;
        try {
            Class.forName("j$.nio.file.Files");
            v32Var = new vt2();
        } catch (ClassNotFoundException unused) {
            v32Var = new v32();
        }
        f10890a = v32Var;
        ca3 ca3Var = da3.Companion;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        ca3Var.getClass();
        ca3.m1890a(property);
        ClassLoader classLoader = wo3.class.getClassLoader();
        classLoader.getClass();
        new wo3(classLoader);
    }

    /* JADX INFO: renamed from: L */
    public abstract List mo3269L(da3 da3Var);

    /* JADX INFO: renamed from: Q */
    public final C1466g5 m7596Q(da3 da3Var) throws FileNotFoundException {
        da3Var.getClass();
        C1466g5 c1466g5Mo3270S = mo3270S(da3Var);
        if (c1466g5Mo3270S != null) {
            return c1466g5Mo3270S;
        }
        gu0.m4314e(da3Var, "no such file: ");
        return null;
    }

    /* JADX INFO: renamed from: S */
    public abstract C1466g5 mo3270S(da3 da3Var);

    /* JADX INFO: renamed from: T */
    public abstract u32 mo3271T(da3 da3Var);

    /* JADX INFO: renamed from: U */
    public abstract x34 mo3272U(da3 da3Var);

    /* JADX INFO: renamed from: V */
    public abstract h44 mo3273V(da3 da3Var);

    /* JADX INFO: renamed from: b */
    public abstract x34 mo3274b(da3 da3Var);

    /* JADX INFO: renamed from: i */
    public abstract void mo3275i(da3 da3Var, da3 da3Var2);

    /* JADX INFO: renamed from: o */
    public abstract void mo3276o(da3 da3Var);

    /* JADX INFO: renamed from: p */
    public abstract void mo3277p(da3 da3Var);

    /* JADX INFO: renamed from: z */
    public final boolean m7597z(da3 da3Var) {
        da3Var.getClass();
        return mo3270S(da3Var) != null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
