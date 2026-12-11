package p008j$.nio.file.spi;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.AccessMode;
import java.nio.file.DirectoryStream;
import java.nio.file.FileStore;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.nio.file.spi.FileSystemProvider;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.desugar.sun.nio.p009fs.C2149h;
import p008j$.nio.channels.C2159a;
import p008j$.nio.file.AbstractC2203h;
import p008j$.nio.file.C2195d;
import p008j$.nio.file.C2199f;
import p008j$.nio.file.C2209m;
import p008j$.nio.file.C2211o;
import p008j$.nio.file.C2212p;
import p008j$.nio.file.C2214r;
import p008j$.nio.file.CopyOption;
import p008j$.nio.file.EnumC2161a;
import p008j$.nio.file.LinkOption;
import p008j$.nio.file.OpenOption;
import p008j$.nio.file.Path;
import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.C2163a;
import p008j$.nio.file.attribute.C2165b;
import p008j$.nio.file.attribute.C2167c;
import p008j$.nio.file.attribute.C2169e;
import p008j$.nio.file.attribute.C2171g;
import p008j$.nio.file.attribute.C2176l;
import p008j$.nio.file.attribute.C2177m;
import p008j$.nio.file.attribute.C2179o;
import p008j$.nio.file.attribute.C2180p;
import p008j$.nio.file.attribute.C2184t;
import p008j$.nio.file.attribute.C2187w;
import p008j$.nio.file.attribute.FileAttribute;
import p008j$.nio.file.attribute.InterfaceC2178n;

/* JADX INFO: renamed from: j$.nio.file.spi.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2216a extends AbstractC2218c {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f7785c = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FileSystemProvider f7786b;

    public /* synthetic */ C2216a(FileSystemProvider fileSystemProvider) {
        this.f7786b = fileSystemProvider;
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void mo5866A(Path path, String str, Object obj, LinkOption[] linkOptionArr) throws IOException {
        this.f7786b.setAttribute(C2212p.m5939s(path), str, AbstractC2148g.m5837h(obj), AbstractC2148g.m5848s(linkOptionArr));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo5867a(Path path, EnumC2161a[] enumC2161aArr) throws IOException {
        AccessMode accessMode;
        FileSystemProvider fileSystemProvider = this.f7786b;
        java.nio.file.Path pathM5939s = C2212p.m5939s(path);
        AccessMode[] accessModeArr = null;
        if (enumC2161aArr != null) {
            int length = enumC2161aArr.length;
            AccessMode[] accessModeArr2 = new AccessMode[length];
            for (int i = 0; i < length; i++) {
                EnumC2161a enumC2161a = enumC2161aArr[i];
                if (enumC2161a == null) {
                    accessMode = null;
                } else if (enumC2161a == EnumC2161a.READ) {
                    accessMode = AccessMode.READ;
                } else {
                    accessMode = enumC2161a == EnumC2161a.WRITE ? AccessMode.WRITE : AccessMode.EXECUTE;
                }
                accessModeArr2[i] = accessMode;
            }
            accessModeArr = accessModeArr2;
        }
        fileSystemProvider.checkAccess(pathM5939s, accessModeArr);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void mo5868b(Path path, Path path2, CopyOption[] copyOptionArr) throws IOException {
        this.f7786b.copy(C2212p.m5939s(path), C2212p.m5939s(path2), AbstractC2148g.m5847r(copyOptionArr));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void mo5869c(Path path, FileAttribute[] fileAttributeArr) throws IOException {
        this.f7786b.createDirectory(C2212p.m5939s(path), AbstractC2148g.m5850u(fileAttributeArr));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void mo5870d(Path path, Path path2) throws IOException {
        this.f7786b.createLink(C2212p.m5939s(path), C2212p.m5939s(path2));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void mo5871e(Path path, Path path2, FileAttribute[] fileAttributeArr) throws IOException {
        this.f7786b.createSymbolicLink(C2212p.m5939s(path), C2212p.m5939s(path2), AbstractC2148g.m5850u(fileAttributeArr));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileSystemProvider fileSystemProvider = this.f7786b;
        if (obj instanceof C2216a) {
            obj = ((C2216a) obj).f7786b;
        }
        return fileSystemProvider.equals(obj);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void mo5872f(Path path) throws IOException {
        this.f7786b.delete(C2212p.m5939s(path));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean mo5873g(Path path) {
        return this.f7786b.deleteIfExists(C2212p.m5939s(path));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC2178n mo5874h(Path path, Class cls, LinkOption[] linkOptionArr) {
        FileAttributeView fileAttributeView = this.f7786b.getFileAttributeView(C2212p.m5939s(path), AbstractC2148g.m5834e(cls), AbstractC2148g.m5848s(linkOptionArr));
        if (fileAttributeView == null) {
            return null;
        }
        if (fileAttributeView instanceof C2177m) {
            return ((C2177m) fileAttributeView).f7749a;
        }
        if (fileAttributeView instanceof BasicFileAttributeView) {
            BasicFileAttributeView basicFileAttributeView = (BasicFileAttributeView) fileAttributeView;
            if (basicFileAttributeView instanceof C2167c) {
                return ((C2167c) basicFileAttributeView).f7740a;
            }
            if (basicFileAttributeView instanceof DosFileAttributeView) {
                return new C2171g((DosFileAttributeView) basicFileAttributeView);
            }
            return basicFileAttributeView instanceof PosixFileAttributeView ? new C2184t((PosixFileAttributeView) basicFileAttributeView) : new C2165b(basicFileAttributeView);
        }
        if (!(fileAttributeView instanceof FileOwnerAttributeView)) {
            return fileAttributeView instanceof UserDefinedFileAttributeView ? new C2187w((UserDefinedFileAttributeView) fileAttributeView) : new C2176l(fileAttributeView);
        }
        FileOwnerAttributeView fileOwnerAttributeView = (FileOwnerAttributeView) fileAttributeView;
        if (fileOwnerAttributeView instanceof C2180p) {
            return ((C2180p) fileOwnerAttributeView).f7751a;
        }
        if (fileOwnerAttributeView instanceof AclFileAttributeView) {
            return new C2163a((AclFileAttributeView) fileOwnerAttributeView);
        }
        return fileOwnerAttributeView instanceof PosixFileAttributeView ? new C2184t((PosixFileAttributeView) fileOwnerAttributeView) : new C2179o(fileOwnerAttributeView);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7786b.hashCode();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2195d mo5875i(Path path) throws IOException {
        FileStore fileStore = this.f7786b.getFileStore(C2212p.m5939s(path));
        if (fileStore == null) {
            return null;
        }
        return new C2195d(fileStore);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2203h mo5876j(URI uri) {
        return C2199f.m5923k(this.f7786b.getFileSystem(uri));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Path mo5877k(URI uri) {
        return C2211o.m5938s(this.f7786b.getPath(uri));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String mo5878l() {
        return this.f7786b.getScheme();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean mo5879m(Path path) {
        return this.f7786b.isHidden(C2212p.m5939s(path));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean mo5880n(Path path, Path path2) {
        return this.f7786b.isSameFile(C2212p.m5939s(path), C2212p.m5939s(path2));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void mo5881o(Path path, Path path2, CopyOption[] copyOptionArr) throws IOException {
        this.f7786b.move(C2212p.m5939s(path), C2212p.m5939s(path2), AbstractC2148g.m5847r(copyOptionArr));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2159a mo5882p(Path path, Set set, ExecutorService executorService, FileAttribute[] fileAttributeArr) throws IOException {
        AsynchronousFileChannel asynchronousFileChannelNewAsynchronousFileChannel = this.f7786b.newAsynchronousFileChannel(C2212p.m5939s(path), AbstractC2148g.m5838i(set), executorService, AbstractC2148g.m5850u(fileAttributeArr));
        if (asynchronousFileChannelNewAsynchronousFileChannel == null) {
            return null;
        }
        return new C2159a(asynchronousFileChannelNewAsynchronousFileChannel);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: q */
    public final /* synthetic */ SeekableByteChannel mo5883q(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f7786b.newByteChannel(C2212p.m5939s(path), AbstractC2148g.m5838i(set), AbstractC2148g.m5850u(fileAttributeArr));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: r */
    public final DirectoryStream mo5884r(Path path, C2149h c2149h) {
        return new C2214r(this.f7786b.newDirectoryStream(C2212p.m5939s(path), new C2149h(c2149h, 1)));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ FileChannel mo5885s(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f7786b.newFileChannel(C2212p.m5939s(path), AbstractC2148g.m5838i(set), AbstractC2148g.m5850u(fileAttributeArr));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: t */
    public final /* synthetic */ AbstractC2203h mo5940t(Path path, Map map) {
        return C2199f.m5923k(this.f7786b.newFileSystem(C2212p.m5939s(path), (Map<String, ?>) map));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: u */
    public final /* synthetic */ AbstractC2203h mo5886u(URI uri, Map map) {
        return C2199f.m5923k(this.f7786b.newFileSystem(uri, (Map<String, ?>) map));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: v */
    public final /* synthetic */ InputStream mo5941v(Path path, OpenOption[] openOptionArr) {
        java.nio.file.OpenOption[] openOptionArr2;
        FileSystemProvider fileSystemProvider = this.f7786b;
        java.nio.file.Path pathM5939s = C2212p.m5939s(path);
        if (openOptionArr == null) {
            openOptionArr2 = null;
        } else {
            int length = openOptionArr.length;
            java.nio.file.OpenOption[] openOptionArr3 = new java.nio.file.OpenOption[length];
            for (int i = 0; i < length; i++) {
                openOptionArr3[i] = C2209m.m5937a(openOptionArr[i]);
            }
            openOptionArr2 = openOptionArr3;
        }
        return fileSystemProvider.newInputStream(pathM5939s, openOptionArr2);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: w */
    public final /* synthetic */ OutputStream mo5942w(Path path, OpenOption[] openOptionArr) {
        java.nio.file.OpenOption[] openOptionArr2;
        FileSystemProvider fileSystemProvider = this.f7786b;
        java.nio.file.Path pathM5939s = C2212p.m5939s(path);
        if (openOptionArr == null) {
            openOptionArr2 = null;
        } else {
            int length = openOptionArr.length;
            java.nio.file.OpenOption[] openOptionArr3 = new java.nio.file.OpenOption[length];
            for (int i = 0; i < length; i++) {
                openOptionArr3[i] = C2209m.m5937a(openOptionArr[i]);
            }
            openOptionArr2 = openOptionArr3;
        }
        return fileSystemProvider.newOutputStream(pathM5939s, openOptionArr2);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: x */
    public final /* synthetic */ BasicFileAttributes mo5887x(Path path, Class cls, LinkOption[] linkOptionArr) {
        return C2169e.m5917a(this.f7786b.readAttributes(C2212p.m5939s(path), AbstractC2148g.m5835f(cls), AbstractC2148g.m5848s(linkOptionArr)));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Map mo5888y(Path path, String str, LinkOption[] linkOptionArr) {
        return AbstractC2148g.m5836g(this.f7786b.readAttributes(C2212p.m5939s(path), str, AbstractC2148g.m5848s(linkOptionArr)));
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: z */
    public final /* synthetic */ Path mo5889z(Path path) {
        return C2211o.m5938s(this.f7786b.readSymbolicLink(C2212p.m5939s(path)));
    }
}
