package p008j$.desugar.sun.nio.p009fs;

import androidx.webkit.ProxyConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URI;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import p008j$.nio.channels.C2159a;
import p008j$.nio.file.AbstractC2203h;
import p008j$.nio.file.C2195d;
import p008j$.nio.file.C2207k;
import p008j$.nio.file.CopyOption;
import p008j$.nio.file.EnumC2161a;
import p008j$.nio.file.EnumC2223x;
import p008j$.nio.file.Files;
import p008j$.nio.file.LinkOption;
import p008j$.nio.file.OpenOption;
import p008j$.nio.file.Path;
import p008j$.nio.file.StandardCopyOption;
import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.FileAttribute;
import p008j$.nio.file.attribute.FileTime;
import p008j$.nio.file.attribute.InterfaceC2168d;
import p008j$.nio.file.attribute.InterfaceC2178n;
import p008j$.nio.file.spi.AbstractC2218c;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2154m extends AbstractC2218c {

    /* JADX INFO: renamed from: b */
    public final String f7710b;

    /* JADX INFO: renamed from: c */
    public final String f7711c = "/";

    /* JADX INFO: renamed from: d */
    public volatile C2150i f7712d;

    public C2154m(String str) {
        this.f7710b = str;
    }

    /* JADX INFO: renamed from: B */
    public static void m5864B(URI uri) {
        if (!uri.getScheme().equalsIgnoreCase(Constants.FILE)) {
            C2207k.m5927a("URI does not match this provider");
            return;
        }
        if (uri.getRawAuthority() != null) {
            C2207k.m5927a("Authority component present");
            return;
        }
        String path = uri.getPath();
        if (path == null) {
            C2207k.m5927a("Path component is undefined");
            return;
        }
        if (!path.equals("/")) {
            C2207k.m5927a("Path component should be '/'");
        } else if (uri.getRawQuery() != null) {
            C2207k.m5927a("Query component present");
        } else {
            if (uri.getRawFragment() == null) {
                return;
            }
            C2207k.m5927a("Fragment component present");
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m5865C(CopyOption[] copyOptionArr, StandardCopyOption standardCopyOption) {
        for (CopyOption copyOption : copyOptionArr) {
            if (copyOption == standardCopyOption) {
                return true;
            }
        }
        return false;
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: A */
    public final void mo5866A(Path path, String str, Object obj, LinkOption... linkOptionArr) {
        int iIndexOf = str.indexOf(ServerSentEventKt.COLON);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!"basic".equals(strSubstring)) {
                C2207k.m5931e("Requested attribute type for: ", strSubstring, " is not available.");
                return;
            }
            str = str.substring(iIndexOf + 1);
        }
        C2143b c2143b = new C2143b(path);
        if (str.equals("lastModifiedTime")) {
            c2143b.mo5829a((FileTime) obj, null, null);
            return;
        }
        if (str.equals("lastAccessTime")) {
            c2143b.mo5829a(null, (FileTime) obj, null);
        } else {
            if (str.equals("creationTime")) {
                return;
            }
            throw new IllegalArgumentException("'basic:" + str + "' not recognized");
        }
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: a */
    public final void mo5867a(Path path, EnumC2161a... enumC2161aArr) throws IOException {
        boolean zCanRead;
        File file = path.toFile();
        if (!file.exists()) {
            throw new NoSuchFileException(path.toString());
        }
        boolean z = true;
        for (EnumC2161a enumC2161a : enumC2161aArr) {
            int i = AbstractC2151j.f7704a[enumC2161a.ordinal()];
            if (i == 1) {
                zCanRead = file.canRead();
            } else if (i != 2) {
                if (i == 3) {
                    zCanRead = file.canExecute();
                }
            } else {
                zCanRead = file.canWrite();
            }
            z &= zCanRead;
        }
        if (!z) {
            throw new IOException(String.format("Unable to access file %s", path));
        }
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: b */
    public final void mo5868b(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        if (!m5865C(copyOptionArr, StandardCopyOption.REPLACE_EXISTING) && Files.m5909b(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (m5865C(copyOptionArr, StandardCopyOption.ATOMIC_MOVE)) {
            throw new UnsupportedOperationException("Unsupported copy option");
        }
        FileInputStream fileInputStream = new FileInputStream(path.toFile());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path2.toFile());
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr, 0, 8192);
                    if (i < 0) {
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                    try {
                        fileInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream.close();
            throw th4;
        }
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: c */
    public final void mo5869c(Path path, FileAttribute... fileAttributeArr) throws NoSuchFileException, FileAlreadyExistsException {
        if (path.getParent() != null && !Files.m5909b(path.getParent(), new LinkOption[0])) {
            throw new NoSuchFileException(path.toString());
        }
        if (!path.toFile().mkdirs()) {
            throw new FileAlreadyExistsException(path.toString());
        }
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: d */
    public final void mo5870d(Path path, Path path2) {
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: e */
    public final void mo5871e(Path path, Path path2, FileAttribute... fileAttributeArr) {
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: f */
    public final void mo5872f(Path path) throws NoSuchFileException {
        try {
            mo5867a(path, new EnumC2161a[0]);
            mo5873g(path);
        } catch (IOException unused) {
            throw new NoSuchFileException(path.toString());
        }
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: g */
    public final boolean mo5873g(Path path) {
        return path.toFile().delete();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: h */
    public final InterfaceC2178n mo5874h(Path path, Class cls, LinkOption... linkOptionArr) {
        cls.getClass();
        if (cls == InterfaceC2168d.class) {
            return (InterfaceC2178n) cls.cast(new C2143b(path));
        }
        return null;
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: i */
    public final C2195d mo5875i(Path path) {
        throw new SecurityException("getFileStore");
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: j */
    public final AbstractC2203h mo5876j(URI uri) {
        C2150i c2150i;
        m5864B(uri);
        C2150i c2150i2 = this.f7712d;
        if (c2150i2 != null) {
            return c2150i2;
        }
        synchronized (this) {
            try {
                c2150i = this.f7712d;
                if (c2150i == null) {
                    c2150i = new C2150i(this, this.f7710b, this.f7711c);
                    this.f7712d = c2150i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2150i;
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: k */
    public final Path mo5877k(URI uri) {
        byte bM5901a;
        C2150i c2150i = this.f7712d;
        String str = this.f7710b;
        String str2 = this.f7711c;
        char[] cArr = AbstractC2157p.f7723c;
        if (!uri.isAbsolute()) {
            C2207k.m5927a("URI is not absolute");
            return null;
        }
        if (uri.isOpaque()) {
            C2207k.m5927a("URI is not hierarchical");
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equalsIgnoreCase(Constants.FILE)) {
            C2207k.m5927a("URI scheme is not \"file\"");
            return null;
        }
        if (uri.getRawAuthority() != null) {
            C2207k.m5927a("URI has an authority component");
            return null;
        }
        if (uri.getRawFragment() != null) {
            C2207k.m5927a("URI has a fragment component");
            return null;
        }
        if (uri.getRawQuery() != null) {
            C2207k.m5927a("URI has a query component");
            return null;
        }
        String rawPath = uri.getRawPath();
        int length = rawPath.length();
        if (length == 0) {
            C2207k.m5927a("URI path component is empty");
            return null;
        }
        if (rawPath.endsWith("/") && length > 1) {
            length--;
        }
        byte[] bArrCopyOf = new byte[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = rawPath.charAt(i);
            if (cCharAt == '%') {
                int i4 = i + 2;
                i += 3;
                bM5901a = (byte) ((AbstractC2157p.m5901a(rawPath.charAt(i3)) << 4) | AbstractC2157p.m5901a(rawPath.charAt(i4)));
                if (bM5901a == 0) {
                    C2207k.m5927a("Nul character not allowed");
                    return null;
                }
            } else {
                if (cCharAt == 0 || cCharAt >= 128) {
                    C2207k.m5927a("Bad escape");
                    return null;
                }
                bM5901a = (byte) cCharAt;
                i = i3;
            }
            bArrCopyOf[i2] = bM5901a;
            i2++;
        }
        if (i2 != length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i2);
        }
        return new C2156o(c2150i, new String(bArrCopyOf, AbstractC2158q.f7724a), str, str2);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: l */
    public final String mo5878l() {
        return Constants.FILE;
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: m */
    public final boolean mo5879m(Path path) {
        return path.toFile().isHidden();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: n */
    public final boolean mo5880n(Path path, Path path2) throws IOException {
        if (path.equals(path2)) {
            return true;
        }
        mo5867a(path, new EnumC2161a[0]);
        mo5867a(path2, new EnumC2161a[0]);
        return path.toFile().equals(path2.toFile());
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: o */
    public final void mo5881o(Path path, Path path2, CopyOption... copyOptionArr) throws FileAlreadyExistsException {
        if (!m5865C(copyOptionArr, StandardCopyOption.REPLACE_EXISTING) && Files.m5909b(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (m5865C(copyOptionArr, StandardCopyOption.COPY_ATTRIBUTES)) {
            throw new UnsupportedOperationException("Unsupported copy option");
        }
        path.toFile().renameTo(path2.toFile());
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: p */
    public final C2159a mo5882p(Path path, Set set, ExecutorService executorService, FileAttribute... fileAttributeArr) {
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: q */
    public final SeekableByteChannel mo5883q(Path path, Set set, FileAttribute... fileAttributeArr) {
        return mo5885s(path, set, fileAttributeArr);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: r */
    public final DirectoryStream mo5884r(Path path, C2149h c2149h) {
        C2152k c2152k = new C2152k();
        c2152k.f7705a = new C2153l(this, path, c2149h);
        return c2152k;
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: s */
    public final FileChannel mo5885s(Path path, Set set, FileAttribute... fileAttributeArr) throws IOException {
        String str;
        if (path.toFile().isDirectory()) {
            throw new UnsupportedOperationException("The desugar library does not support creating a file channel on a directory: " + path);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((OpenOption) it.next()).getClass();
        }
        if (path.toFile().exists()) {
            if (set.contains(EnumC2223x.CREATE_NEW) && set.contains(EnumC2223x.WRITE)) {
                throw new FileAlreadyExistsException(path.toString());
            }
        } else if (!set.contains(EnumC2223x.CREATE) && !set.contains(EnumC2223x.CREATE_NEW)) {
            throw new NoSuchFileException(path.toString());
        }
        if (set.contains(EnumC2223x.READ) && set.contains(EnumC2223x.APPEND)) {
            C2207k.m5927a("READ + APPEND not allowed");
            return null;
        }
        EnumC2223x enumC2223x = EnumC2223x.APPEND;
        if (set.contains(enumC2223x) && set.contains(EnumC2223x.TRUNCATE_EXISTING)) {
            C2207k.m5927a("APPEND + TRUNCATE_EXISTING not allowed");
            return null;
        }
        File file = path.toFile();
        EnumC2223x enumC2223x2 = EnumC2223x.WRITE;
        if (!set.contains(enumC2223x2) && !set.contains(enumC2223x)) {
            str = "r";
        } else if (set.contains(EnumC2223x.SYNC)) {
            str = "rws";
        } else {
            str = set.contains(EnumC2223x.DSYNC) ? "rwd" : "rw";
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, str);
        if (set.contains(EnumC2223x.TRUNCATE_EXISTING) && set.contains(enumC2223x2)) {
            randomAccessFile.setLength(0L);
        }
        if (!set.contains(enumC2223x) && !set.contains(EnumC2223x.DELETE_ON_CLOSE)) {
            return randomAccessFile.getChannel();
        }
        FileChannel channel = randomAccessFile.getChannel();
        int i = C2146e.f7693e;
        if (channel instanceof C2146e) {
            channel = ((C2146e) channel).f7694a;
        }
        return new C2146e(channel, set.contains(EnumC2223x.DELETE_ON_CLOSE), set.contains(enumC2223x), path);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: u */
    public final AbstractC2203h mo5886u(URI uri, Map map) {
        m5864B(uri);
        throw new FileSystemAlreadyExistsException();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: x */
    public final BasicFileAttributes mo5887x(Path path, Class cls, LinkOption... linkOptionArr) {
        if (cls == BasicFileAttributes.class) {
            return (BasicFileAttributes) cls.cast(((InterfaceC2168d) mo5874h(path, InterfaceC2168d.class, linkOptionArr)).readAttributes());
        }
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: y */
    public final Map mo5888y(Path path, String str, LinkOption... linkOptionArr) {
        String[] strArrSplit;
        int iIndexOf = str.indexOf(ServerSentEventKt.COLON);
        if (iIndexOf == -1) {
            strArrSplit = str.split(",");
        } else {
            String strSubstring = str.substring(0, iIndexOf);
            if (!"basic".equals(strSubstring)) {
                C2207k.m5931e("Requested attribute type for: ", strSubstring, " is not available.");
                return null;
            }
            strArrSplit = str.substring(iIndexOf + 1).split(",");
        }
        C2143b c2143b = new C2143b(path);
        Set set = C2143b.f7681b;
        C2142a c2142a = new C2142a();
        c2142a.f7678a = new HashSet();
        c2142a.f7679b = new HashMap();
        for (String str2 : strArrSplit) {
            if (str2.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                c2142a.f7680c = true;
            } else {
                if (!((HashSet) set).contains(str2)) {
                    throw new IllegalArgumentException("'" + str2 + "' not recognized");
                }
                ((HashSet) c2142a.f7678a).add(str2);
            }
        }
        BasicFileAttributes attributes = c2143b.readAttributes();
        if (c2142a.m5828b(ContentDisposition.Parameters.Size)) {
            c2142a.m5827a(ContentDisposition.Parameters.Size, Long.valueOf(((C2144c) attributes).f7690h));
        }
        if (c2142a.m5828b("creationTime")) {
            c2142a.m5827a("creationTime", ((C2144c) attributes).f7685c);
        }
        if (c2142a.m5828b("lastAccessTime")) {
            c2142a.m5827a("lastAccessTime", ((C2144c) attributes).f7684b);
        }
        if (c2142a.m5828b("lastModifiedTime")) {
            c2142a.m5827a("lastModifiedTime", ((C2144c) attributes).f7683a);
        }
        if (c2142a.m5828b("fileKey")) {
            c2142a.m5827a("fileKey", ((C2144c) attributes).f7691i);
        }
        if (c2142a.m5828b("isDirectory")) {
            c2142a.m5827a("isDirectory", Boolean.valueOf(((C2144c) attributes).f7687e));
        }
        if (c2142a.m5828b("isRegularFile")) {
            c2142a.m5827a("isRegularFile", Boolean.valueOf(((C2144c) attributes).f7686d));
        }
        if (c2142a.m5828b("isSymbolicLink")) {
            c2142a.m5827a("isSymbolicLink", Boolean.valueOf(((C2144c) attributes).f7688f));
        }
        if (c2142a.m5828b("isOther")) {
            c2142a.m5827a("isOther", Boolean.valueOf(((C2144c) attributes).f7689g));
        }
        return Collections.unmodifiableMap(c2142a.f7679b);
    }

    @Override // p008j$.nio.file.spi.AbstractC2218c
    /* JADX INFO: renamed from: z */
    public final Path mo5889z(Path path) {
        return new C2156o(this.f7712d, path.toFile().getCanonicalPath(), this.f7710b, this.f7711c);
    }
}
