package p000;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x66 extends z66 implements t66 {

    /* JADX INFO: renamed from: a */
    public final File f18752a;

    public x66(FileInputStream fileInputStream, File file) {
        super(fileInputStream);
        this.f18752a = file;
    }

    @Override // p000.t66
    public final File zza() {
        return this.f18752a;
    }
}
