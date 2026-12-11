package p008j$.desugar.sun.nio.p009fs;

import io.ktor.http.ContentDisposition;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p008j$.nio.file.EnumC2161a;
import p008j$.nio.file.Path;
import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.FileTime;
import p008j$.nio.file.attribute.InterfaceC2168d;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2143b implements InterfaceC2168d {

    /* JADX INFO: renamed from: b */
    public static final Set f7681b;

    /* JADX INFO: renamed from: a */
    public final Path f7682a;

    static {
        String[] strArr = {ContentDisposition.Parameters.Size, "creationTime", "lastAccessTime", "lastModifiedTime", "fileKey", "isDirectory", "isRegularFile", "isSymbolicLink", "isOther"};
        Charset charset = AbstractC2158q.f7724a;
        HashSet hashSet = new HashSet();
        for (int i = 0; i < 9; i++) {
            hashSet.add(strArr[i]);
        }
        f7681b = hashSet;
    }

    public C2143b(Path path) {
        this.f7682a = path;
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    /* JADX INFO: renamed from: a */
    public final void mo5829a(FileTime fileTime, FileTime fileTime2, FileTime fileTime3) {
        long jConvert;
        if (fileTime == null && fileTime2 == null) {
            return;
        }
        Path path = this.f7682a;
        path.getFileSystem().mo5861i().mo5867a(path, EnumC2161a.WRITE);
        File file = path.toFile();
        fileTime.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Objects.requireNonNull(timeUnit, "unit");
        if (timeUnit != null) {
            jConvert = fileTime.f7733a;
        } else {
            jConvert = timeUnit.convert(fileTime.f7734b.getEpochSecond(), TimeUnit.SECONDS);
            if (jConvert != Long.MIN_VALUE && jConvert != Long.MAX_VALUE) {
                long nano = ((long) fileTime.f7734b.getNano()) / 1000000;
                long j = jConvert + nano;
                if (((nano ^ j) & (jConvert ^ j)) < 0) {
                    jConvert = jConvert < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
                } else {
                    jConvert = j;
                }
            }
        }
        if (file.setLastModified(jConvert)) {
            return;
        }
        throw new IOException("File.setLastModified did not succeed on " + path);
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final String name() {
        return "basic";
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    public final BasicFileAttributes readAttributes() {
        boolean z;
        Path path = this.f7682a;
        path.getFileSystem().mo5861i().mo5867a(path, new EnumC2161a[0]);
        File file = path.toFile();
        long jLastModified = file.lastModified();
        Objects.requireNonNull(TimeUnit.MILLISECONDS, "unit");
        FileTime fileTime = new FileTime(jLastModified);
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        try {
            File file2 = file.getParent() == null ? file : new File(file.getParentFile().getCanonicalFile(), file.getName());
            z = !file2.getCanonicalFile().equals(file2.getAbsoluteFile());
        } catch (IOException unused) {
            z = false;
        }
        return new C2144c(fileTime, fileTime, fileTime, zIsFile, zIsDirectory, z, (zIsFile || zIsDirectory || z) ? false : true, file.length(), Integer.valueOf(file.hashCode()));
    }
}
