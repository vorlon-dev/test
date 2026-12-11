package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class v32 extends mz0 {
    @Override // p000.mz0
    /* JADX INFO: renamed from: L */
    public final List mo3269L(da3 da3Var) throws IOException {
        File file = da3Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                a34.m137j(da3Var, "failed to list ");
                return null;
            }
            gu0.m4314e(da3Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(da3Var.m2946d(str));
        }
        l10.m7024u0(arrayList);
        return arrayList;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: S */
    public C1466g5 mo3270S(da3 da3Var) {
        da3Var.getClass();
        File file = da3Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new C1466g5(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: T */
    public final u32 mo3271T(da3 da3Var) {
        return new u32(new RandomAccessFile(da3Var.toFile(), "r"));
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: U */
    public final x34 mo3272U(da3 da3Var) {
        da3Var.getClass();
        return new C1528hf(1, new FileOutputStream(da3Var.toFile(), false), new ze4());
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: V */
    public final h44 mo3273V(da3 da3Var) {
        da3Var.getClass();
        return new C2363jf(new FileInputStream(da3Var.toFile()), ze4.f20463d);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: b */
    public final x34 mo3274b(da3 da3Var) {
        da3Var.getClass();
        return new C1528hf(1, new FileOutputStream(da3Var.toFile(), true), new ze4());
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: i */
    public void mo3275i(da3 da3Var, da3 da3Var2) throws IOException {
        da3Var.getClass();
        da3Var2.getClass();
        if (da3Var.toFile().renameTo(da3Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + da3Var + " to " + da3Var2);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: o */
    public final void mo3276o(da3 da3Var) throws IOException {
        da3Var.getClass();
        if (da3Var.toFile().mkdir()) {
            return;
        }
        C1466g5 c1466g5Mo3270S = mo3270S(da3Var);
        if (c1466g5Mo3270S == null || !c1466g5Mo3270S.f5613c) {
            a34.m137j(da3Var, "failed to create directory: ");
        }
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: p */
    public final void mo3277p(da3 da3Var) throws IOException {
        da3Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = da3Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        a34.m137j(da3Var, "failed to delete ");
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
