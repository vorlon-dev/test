package p008j$.nio.file;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemException;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.FileAttribute;
import p008j$.nio.file.attribute.InterfaceC2168d;
import p008j$.nio.file.spi.AbstractC2218c;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class Files {
    static {
        AbstractC2148g.m5843n(new Object[]{EnumC2223x.CREATE_NEW, EnumC2223x.WRITE});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m5908a(InputStream inputStream, Path path, CopyOption... copyOptionArr) throws IOException {
        Objects.requireNonNull(inputStream);
        int length = copyOptionArr.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            CopyOption copyOption = copyOptionArr[i];
            if (copyOption != StandardCopyOption.REPLACE_EXISTING) {
                if (copyOption == null) {
                    throw new NullPointerException("options contains 'null'");
                }
                throw new UnsupportedOperationException(copyOption + " not supported");
            }
            i++;
            z = true;
        }
        if (z) {
            try {
                deleteIfExists(path);
            } catch (SecurityException e) {
                e = e;
            }
        }
        e = null;
        try {
            OutputStream outputStreamMo5942w = path.getFileSystem().mo5861i().mo5942w(path, EnumC2223x.CREATE_NEW, EnumC2223x.WRITE);
            try {
                if (inputStream instanceof InputStreamRetargetInterface) {
                    ((InputStreamRetargetInterface) inputStream).transferTo(outputStreamMo5942w);
                } else {
                    DesugarInputStream.transferTo(inputStream, outputStreamMo5942w);
                }
                if (outputStreamMo5942w != null) {
                    outputStreamMo5942w.close();
                }
            } catch (Throwable th) {
                if (outputStreamMo5942w != null) {
                    try {
                        outputStreamMo5942w.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (FileAlreadyExistsException e2) {
            if (e == null) {
                throw e2;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5909b(Path path, LinkOption... linkOptionArr) {
        if (linkOptionArr.length == 0) {
            m5910c(path);
        }
        try {
            int length = linkOptionArr.length;
            int i = 0;
            boolean z = true;
            while (i < length) {
                LinkOption linkOption = linkOptionArr[i];
                if (linkOption != LinkOption.NOFOLLOW_LINKS) {
                    linkOption.getClass();
                    throw new AssertionError("Should not get here");
                }
                i++;
                z = false;
            }
            if (z) {
                m5910c(path).mo5867a(path, new EnumC2161a[0]);
                return true;
            }
            readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC2218c m5910c(Path path) {
        return path.getFileSystem().mo5861i();
    }

    public static Path createDirectories(Path path, FileAttribute<?>... fileAttributeArr) throws FileSystemException {
        boolean zIsDirectory;
        boolean zIsDirectory2;
        try {
            try {
                m5910c(path).mo5869c(path, fileAttributeArr);
            } catch (FileAlreadyExistsException e) {
                try {
                    try {
                        zIsDirectory2 = readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS).isDirectory();
                    } catch (IOException unused) {
                        zIsDirectory2 = false;
                    }
                    if (!zIsDirectory2) {
                        throw e;
                    }
                } catch (FileAlreadyExistsException e2) {
                    throw e2;
                }
            }
            return path;
        } catch (IOException unused2) {
            try {
                path = path.toAbsolutePath();
                e = null;
            } catch (SecurityException e3) {
                e = e3;
            }
            Path parent = path.getParent();
            while (parent != null) {
                try {
                    parent.getFileSystem().mo5861i().mo5867a(parent, new EnumC2161a[0]);
                    break;
                } catch (NoSuchFileException unused3) {
                    parent = parent.getParent();
                }
            }
            if (parent == null) {
                if (e == null) {
                    throw new FileSystemException(path.toString(), null, "Unable to determine if root directory exists");
                }
                throw e;
            }
            Iterator it = parent.relativize(path).iterator();
            while (it.hasNext()) {
                parent = parent.resolve((Path) it.next());
                try {
                    m5910c(parent).mo5869c(parent, fileAttributeArr);
                } catch (FileAlreadyExistsException e4) {
                    try {
                        zIsDirectory = readAttributes(parent, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS).isDirectory();
                    } catch (IOException unused4) {
                        zIsDirectory = false;
                    }
                    if (!zIsDirectory) {
                        throw e4;
                    }
                }
            }
            return path;
        }
    }

    public static Path createTempDirectory(String str, FileAttribute<?>... fileAttributeArr) {
        Path path = AbstractC2192b0.f7761a;
        if (str == null) {
            str = "";
        }
        if (AbstractC2192b0.f7762b && path.getFileSystem() == AbstractC2206j.f7774a) {
            if (fileAttributeArr.length != 0) {
                int i = 0;
                while (true) {
                    if (i >= fileAttributeArr.length) {
                        int length = fileAttributeArr.length;
                        FileAttribute<?>[] fileAttributeArr2 = new FileAttribute[length + 1];
                        System.arraycopy(fileAttributeArr, 0, fileAttributeArr2, 0, fileAttributeArr.length);
                        fileAttributeArr2[length] = AbstractC2162a0.f7732a;
                        fileAttributeArr = fileAttributeArr2;
                        break;
                    }
                    if (fileAttributeArr[i].name().equals("posix:permissions")) {
                        break;
                    }
                    i++;
                }
            } else {
                fileAttributeArr = new FileAttribute[]{AbstractC2162a0.f7732a};
            }
        }
        SecurityManager securityManager = System.getSecurityManager();
        while (true) {
            try {
                Path pathM5922a = AbstractC2192b0.m5922a(str, "", path);
                try {
                    m5910c(pathM5922a).mo5869c(pathM5922a, fileAttributeArr);
                    return pathM5922a;
                } catch (SecurityException e) {
                    if (securityManager != null) {
                        throw new SecurityException("Unable to create temporary file or directory");
                    }
                    throw e;
                } catch (FileAlreadyExistsException unused) {
                }
            } catch (InvalidPathException e2) {
                if (securityManager == null) {
                    throw e2;
                }
                C2207k.m5927a("Invalid prefix or suffix");
                return null;
            }
        }
    }

    public static boolean deleteIfExists(Path path) {
        return m5910c(path).mo5873g(path);
    }

    public static Path move(Path path, Path path2, CopyOption... copyOptionArr) {
        AbstractC2218c abstractC2218cM5910c = m5910c(path);
        if (m5910c(path2).equals(abstractC2218cM5910c)) {
            abstractC2218cM5910c.mo5881o(path, path2, copyOptionArr);
            return path2;
        }
        int length = copyOptionArr.length;
        int i = length + 2;
        CopyOption[] copyOptionArr2 = new CopyOption[i];
        for (int i2 = 0; i2 < length; i2++) {
            CopyOption copyOption = copyOptionArr[i2];
            if (copyOption == StandardCopyOption.ATOMIC_MOVE) {
                throw new AtomicMoveNotSupportedException(null, null, "Atomic move between providers is not supported");
            }
            copyOptionArr2[i2] = copyOption;
        }
        copyOptionArr2[length] = LinkOption.NOFOLLOW_LINKS;
        copyOptionArr2[length + 1] = StandardCopyOption.COPY_ATTRIBUTES;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < i; i3++) {
            CopyOption copyOption2 = copyOptionArr2[i3];
            if (copyOption2 == StandardCopyOption.REPLACE_EXISTING) {
                z2 = true;
            } else if (copyOption2 == LinkOption.NOFOLLOW_LINKS) {
                z = false;
            } else {
                if (copyOption2 != StandardCopyOption.COPY_ATTRIBUTES) {
                    copyOption2.getClass();
                    C2207k.m5931e("'", copyOption2, "' is not a recognized copy option");
                    return null;
                }
                z3 = true;
            }
        }
        BasicFileAttributes attributes = readAttributes(path, BasicFileAttributes.class, z ? new LinkOption[0] : new LinkOption[]{LinkOption.NOFOLLOW_LINKS});
        if (attributes.isSymbolicLink()) {
            throw new IOException("Copying of symbolic links not supported");
        }
        if (z2) {
            deleteIfExists(path2);
        } else if (m5909b(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (attributes.isDirectory()) {
            m5910c(path2).mo5869c(path2, new FileAttribute[0]);
        } else {
            InputStream inputStreamMo5941v = path.getFileSystem().mo5861i().mo5941v(path, new OpenOption[0]);
            try {
                m5908a(inputStreamMo5941v, path2, new CopyOption[0]);
                inputStreamMo5941v.close();
            } catch (Throwable th) {
                if (inputStreamMo5941v != null) {
                    try {
                        inputStreamMo5941v.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (z3) {
            try {
                ((InterfaceC2168d) path2.getFileSystem().mo5861i().mo5874h(path2, InterfaceC2168d.class, new LinkOption[0])).mo5829a(attributes.lastModifiedTime(), attributes.lastAccessTime(), attributes.creationTime());
            } catch (Throwable th3) {
                try {
                    path2.getFileSystem().mo5861i().mo5872f(path2);
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        path.getFileSystem().mo5861i().mo5872f(path);
        return path2;
    }

    public static SeekableByteChannel newByteChannel(Path path, OpenOption... openOptionArr) {
        Set set;
        if (openOptionArr.length == 0) {
            set = Collections.EMPTY_SET;
        } else {
            HashSet hashSet = new HashSet();
            Collections.addAll(hashSet, openOptionArr);
            set = hashSet;
        }
        return m5910c(path).mo5883q(path, set, new FileAttribute[0]);
    }

    public static <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> cls, LinkOption... linkOptionArr) {
        return (A) m5910c(path).mo5887x(path, cls, linkOptionArr);
    }

    public static Path readSymbolicLink(Path path) {
        return m5910c(path).mo5889z(path);
    }

    public static long size(Path path) {
        return readAttributes(path, BasicFileAttributes.class, new LinkOption[0]).size();
    }
}
