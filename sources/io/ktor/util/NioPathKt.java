package io.ktor.util;

import java.io.File;
import java.nio.file.InvalidPathException;
import java.util.Iterator;
import p000.a73;
import p000.i10;
import p000.nz1;
import p008j$.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NioPathKt {
    public static final Path combineSafe(Path path, Path path2) {
        path.getClass();
        path2.getClass();
        Path pathNormalizeAndRelativize = normalizeAndRelativize(path2);
        if (pathNormalizeAndRelativize.startsWith("..")) {
            throw new InvalidPathException(path2.toString(), "Relative path " + path2 + " beginning with .. is invalid");
        }
        if (pathNormalizeAndRelativize.isAbsolute()) {
            a73.m207r(path2, "Bad relative path ");
            return null;
        }
        if (path.getNameCount() == 0) {
            return pathNormalizeAndRelativize;
        }
        Path pathResolve = path.resolve(pathNormalizeAndRelativize);
        pathResolve.getClass();
        return pathResolve;
    }

    private static final Path dropLeadingTopDirs(Path path) {
        Iterator<Path> it = path.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            Path next = it.next();
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            if (!nz1.m7903b(next.toString(), "..")) {
                break;
            }
            i++;
        }
        if (i <= 0) {
            return path;
        }
        Path pathSubpath = path.subpath(i, path.getNameCount());
        pathSubpath.getClass();
        return pathSubpath;
    }

    public static final Path normalizeAndRelativize(Path path) {
        Path pathRelativize;
        Path pathNormalize;
        Path pathDropLeadingTopDirs;
        path.getClass();
        Path root = path.getRoot();
        if (root != null && (pathRelativize = root.relativize(path)) != null && (pathNormalize = pathRelativize.normalize()) != null && (pathDropLeadingTopDirs = dropLeadingTopDirs(pathNormalize)) != null) {
            return pathDropLeadingTopDirs;
        }
        Path pathNormalize2 = path.normalize();
        pathNormalize2.getClass();
        return dropLeadingTopDirs(pathNormalize2);
    }

    public static final File combineSafe(File file, Path path) {
        file.getClass();
        path.getClass();
        Path pathNormalizeAndRelativize = normalizeAndRelativize(path);
        if (!pathNormalizeAndRelativize.startsWith("..")) {
            if (!pathNormalizeAndRelativize.isAbsolute()) {
                return new File(file, pathNormalizeAndRelativize.toString());
            }
            a73.m207r(path, "Bad relative path ");
            return null;
        }
        throw new InvalidPathException(path.toString(), "Relative path " + path + " beginning with .. is invalid");
    }
}
