package p008j$.desugar.sun.nio.p009fs;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.util.Iterator;
import p008j$.nio.file.Path;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2153l implements Iterator {

    /* JADX INFO: renamed from: a */
    public final C2149h f7706a;

    /* JADX INFO: renamed from: b */
    public final File[] f7707b;

    /* JADX INFO: renamed from: c */
    public int f7708c = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2154m f7709d;

    public C2153l(C2154m c2154m, Path path, C2149h c2149h) {
        this.f7709d = c2154m;
        File[] fileArrListFiles = path.toFile().listFiles();
        this.f7707b = fileArrListFiles == null ? new File[0] : fileArrListFiles;
        this.f7706a = c2149h;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2156o next() {
        C2156o c2156o;
        do {
            int i = this.f7708c;
            File[] fileArr = this.f7707b;
            if (i >= fileArr.length) {
                return null;
            }
            this.f7708c = i + 1;
            File file = fileArr[i];
            C2150i c2150i = this.f7709d.f7712d;
            String path = file.getPath();
            C2154m c2154m = this.f7709d;
            c2156o = new C2156o(c2150i, path, c2154m.f7710b, c2154m.f7711c);
            try {
            } catch (IOException e) {
                throw new DirectoryIteratorException(e);
            }
        } while (!this.f7706a.accept(c2156o));
        return c2156o;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (next() == null) {
            return false;
        }
        this.f7708c--;
        return true;
    }
}
