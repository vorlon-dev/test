package p000;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.NoSuchFileException;
import p008j$.nio.file.Files;
import p008j$.nio.file.LinkOption;
import p008j$.nio.file.Path;
import p008j$.nio.file.Paths;
import p008j$.nio.file.StandardCopyOption;
import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.FileTime;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vt2 extends v32 {
    /* JADX INFO: renamed from: W */
    public static Long m10735W(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long lValueOf = Long.valueOf(millis);
        if (millis != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // p000.v32, p000.mz0
    /* JADX INFO: renamed from: S */
    public final C1466g5 mo3270S(da3 da3Var) {
        da3 da3VarM1890a;
        da3Var.getClass();
        Path path = Paths.get(da3Var.f3548a.m4565s(), new String[0]);
        path.getClass();
        try {
            BasicFileAttributes attributes = Files.readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            if (symbolicLink != null) {
                da3.Companion.getClass();
                da3VarM1890a = ca3.m1890a(symbolicLink.toString());
            } else {
                da3VarM1890a = null;
            }
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM10735W = fileTimeCreationTime != null ? m10735W(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM10735W2 = fileTimeLastModifiedTime != null ? m10735W(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C1466g5(zIsRegularFile, zIsDirectory, da3VarM1890a, lValueOf, lM10735W, lM10735W2, fileTimeLastAccessTime != null ? m10735W(fileTimeLastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p000.v32, p000.mz0
    /* JADX INFO: renamed from: i */
    public final void mo3275i(da3 da3Var, da3 da3Var2) throws IOException {
        da3Var.getClass();
        da3Var2.getClass();
        try {
            Path path = Paths.get(da3Var.f3548a.m4565s(), new String[0]);
            path.getClass();
            Path path2 = Paths.get(da3Var2.f3548a.m4565s(), new String[0]);
            path2.getClass();
            Files.move(path, path2, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            gu0.m4318i("atomic move not supported");
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
    }

    @Override // p000.v32
    public final String toString() {
        return "NioSystemFileSystem";
    }
}
