package p000;

import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y66 extends a76 implements t66 {

    /* JADX INFO: renamed from: a */
    public final FileOutputStream f19454a;

    /* JADX INFO: renamed from: b */
    public final File f19455b;

    public y66(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.f19454a = fileOutputStream;
        this.f19455b = file;
    }

    @Override // p000.t66
    public final File zza() {
        return this.f19455b;
    }
}
