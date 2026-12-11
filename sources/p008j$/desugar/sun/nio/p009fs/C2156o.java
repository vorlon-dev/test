package p008j$.desugar.sun.nio.p009fs;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import p008j$.nio.file.AbstractC2203h;
import p008j$.nio.file.C2200f0;
import p008j$.nio.file.C2202g0;
import p008j$.nio.file.C2204h0;
import p008j$.nio.file.C2207k;
import p008j$.nio.file.C2210n;
import p008j$.nio.file.EnumC2161a;
import p008j$.nio.file.InterfaceC2198e0;
import p008j$.nio.file.LinkOption;
import p008j$.nio.file.Path;
import p008j$.util.stream.AbstractC2347f;
import p008j$.util.stream.C2342a;
import p008j$.util.stream.C2343b;
import p008j$.util.stream.C2344c;
import p008j$.util.stream.C2345d;
import p008j$.util.stream.C2346e;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2156o implements Path {

    /* JADX INFO: renamed from: h */
    public static final Pattern f7713h = Pattern.compile("/+");

    /* JADX INFO: renamed from: a */
    public final AbstractC2203h f7714a;

    /* JADX INFO: renamed from: b */
    public final String f7715b;

    /* JADX INFO: renamed from: c */
    public final List f7716c;

    /* JADX INFO: renamed from: d */
    public final boolean f7717d;

    /* JADX INFO: renamed from: e */
    public final String f7718e;

    /* JADX INFO: renamed from: f */
    public final String f7719f;

    /* JADX INFO: renamed from: g */
    public volatile byte[] f7720g;

    public C2156o(AbstractC2203h abstractC2203h, String str, String str2, String str3) {
        this(abstractC2203h, str.startsWith("/"), str.isEmpty() ? Collections.singletonList("") : (List) Arrays.stream(f7713h.split(str)).filter(new C2155n()).collect(new C2346e(new C2342a(), new C2343b(), new C2344c(), new C2345d(), AbstractC2347f.f8082a)), str2, str3);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C2156o getParent() {
        int size = this.f7716c.size();
        if (size == 0) {
            return null;
        }
        if (size == 1 && !this.f7717d) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f7717d) {
            sb.append("/");
        }
        sb.append(AbstractC2148g.m5841l(this.f7716c.subList(0, size - 1)));
        return new C2156o(this.f7714a, sb.toString(), this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final C2156o resolve(Path path) {
        if (!(path instanceof C2156o)) {
            throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
        }
        if (((C2156o) path).f7717d) {
            return (C2156o) path;
        }
        return new C2156o(this.f7714a, this.f7715b + "/" + path, this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C2156o mo5890B(Path path) {
        Objects.requireNonNull(path);
        if (!(path instanceof C2156o)) {
            throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
        }
        C2156o parent = getParent();
        return parent == null ? (C2156o) path : parent.resolve(path);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final C2156o toAbsolutePath() {
        if (this.f7717d) {
            return this;
        }
        AbstractC2203h abstractC2203h = this.f7714a;
        String str = this.f7718e;
        return new C2156o(abstractC2203h, str, str, this.f7719f).resolve(this);
    }

    @Override // p008j$.nio.file.Path
    public final boolean endsWith(String str) {
        return mo5900z(new C2156o(this.f7714a, str, this.f7718e, this.f7719f));
    }

    @Override // p008j$.nio.file.Path
    public final boolean equals(Object obj) {
        return (obj instanceof C2156o) && compareTo((C2156o) obj) == 0;
    }

    @Override // p008j$.nio.file.Path
    public final Path getFileName() {
        if (this.f7716c.isEmpty()) {
            if (this.f7717d) {
                return null;
            }
            return this;
        }
        AbstractC2203h abstractC2203h = this.f7714a;
        List list = this.f7716c;
        return new C2156o(abstractC2203h, (String) list.get(list.size() - 1), this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    public final AbstractC2203h getFileSystem() {
        return this.f7714a;
    }

    @Override // p008j$.nio.file.Path
    public final int getNameCount() {
        return this.f7716c.size();
    }

    @Override // p008j$.nio.file.Path
    public final Path getRoot() {
        if (!this.f7717d) {
            return null;
        }
        AbstractC2203h abstractC2203h = this.f7714a;
        String str = this.f7719f;
        return new C2156o(abstractC2203h, str, this.f7718e, str);
    }

    public final int hashCode() {
        return this.f7715b.hashCode();
    }

    @Override // p008j$.nio.file.Path
    public final boolean isAbsolute() {
        return this.f7717d;
    }

    @Override // p008j$.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        return new C2210n(this);
    }

    @Override // p008j$.nio.file.Path
    public final Path normalize() {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (String str : this.f7716c) {
            str.getClass();
            if (!str.equals(".")) {
                if (str.equals("..")) {
                    arrayDeque.removeLast();
                } else {
                    arrayDeque.add(str);
                }
            }
        }
        return new C2156o(this.f7714a, (this.f7717d ? "/" : "").concat(AbstractC2148g.m5841l(arrayDeque)), this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: q */
    public final C2202g0 mo5895q(C2204h0 c2204h0, InterfaceC2198e0[] interfaceC2198e0Arr, C2200f0... c2200f0Arr) {
        throw new UnsupportedOperationException("Watch Service is not supported");
    }

    @Override // p008j$.nio.file.Path
    public final Path relativize(Path path) {
        if (!(path instanceof C2156o)) {
            throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
        }
        if (this.f7717d != ((C2156o) path).f7717d) {
            C2207k.m5927a("'other' is different type of Path in absolute property.");
            return null;
        }
        List list = ((C2156o) path).f7716c;
        int size = this.f7716c.size();
        int size2 = list.size();
        int i = 0;
        while (i < size && i < size2 && ((String) this.f7716c.get(i)).equals(list.get(i))) {
            i++;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = i; i2 < size; i2++) {
            arrayList.add("..");
        }
        while (i < size2) {
            arrayList.add((String) list.get(i));
            i++;
        }
        return new C2156o(this.f7714a, false, arrayList, this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    public final Path resolveSibling(String str) {
        return mo5890B(new C2156o(this.f7714a, str, this.f7718e, this.f7719f));
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C2156o getName(int i) {
        if (i < 0 || i >= this.f7716c.size()) {
            throw new IllegalArgumentException(String.format("Requested name for index (%d) is out of bound in \n%s.", Integer.valueOf(i), this));
        }
        return new C2156o(this.f7714a, (String) this.f7716c.get(i), this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    public final boolean startsWith(String str) {
        return mo5899x(new C2156o(this.f7714a, str, this.f7718e, this.f7719f));
    }

    @Override // p008j$.nio.file.Path
    public final Path subpath(int i, int i2) {
        return new C2156o(this.f7714a, AbstractC2148g.m5841l(this.f7716c.subList(i, i2)), this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: t */
    public final Path mo5897t(LinkOption[] linkOptionArr) {
        this.f7714a.mo5861i().mo5867a(this, EnumC2161a.READ);
        return Arrays.asList(linkOptionArr).contains(LinkOption.NOFOLLOW_LINKS) ? toAbsolutePath() : new C2156o(this.f7714a, toFile().getCanonicalPath(), this.f7718e, this.f7719f);
    }

    @Override // p008j$.nio.file.Path
    public final File toFile() {
        return new File(this.f7715b);
    }

    @Override // p008j$.nio.file.Path
    public final String toString() {
        return this.f7715b;
    }

    @Override // p008j$.nio.file.Path
    public final URI toUri() {
        char[] cArr = AbstractC2157p.f7723c;
        C2156o absolutePath = toAbsolutePath();
        if (absolutePath.f7720g == null) {
            absolutePath.f7720g = absolutePath.f7715b.getBytes(AbstractC2158q.f7724a);
        }
        byte[] bArr = absolutePath.f7720g;
        StringBuilder sb = new StringBuilder("file:///");
        for (int i = 1; i < bArr.length; i++) {
            char c = (char) (bArr[i] & 255);
            long j = AbstractC2157p.f7721a;
            long j2 = AbstractC2157p.f7722b;
            if (c >= '@' ? c >= 128 || ((1 << (c - '@')) & j2) == 0 : (j & (1 << c)) == 0) {
                sb.append('%');
                char[] cArr2 = AbstractC2157p.f7723c;
                sb.append(cArr2[(c >> 4) & 15]);
                sb.append(cArr2[c & 15]);
            } else {
                sb.append(c);
            }
        }
        if (sb.charAt(sb.length() - 1) != '/' && toFile().isDirectory()) {
            sb.append('/');
        }
        try {
            return new URI(sb.toString());
        } catch (URISyntaxException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p008j$.nio.file.Path, java.lang.Comparable
    /* JADX INFO: renamed from: v */
    public final int compareTo(Path path) {
        return this.f7715b.compareTo(((C2156o) path).f7715b);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: x */
    public final boolean mo5899x(Path path) {
        int nameCount;
        Objects.requireNonNull(path);
        if (!(path instanceof C2156o) || this.f7717d != path.isAbsolute() || this.f7716c.size() < (nameCount = path.getNameCount())) {
            return false;
        }
        for (int i = 0; i < nameCount; i++) {
            if (!getName(i).equals(path.getName(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: z */
    public final boolean mo5900z(Path path) {
        Objects.requireNonNull(path);
        if (!(path instanceof C2156o)) {
            return false;
        }
        if (path.isAbsolute()) {
            return equals(path);
        }
        int nameCount = path.getNameCount();
        if (this.f7716c.size() < nameCount) {
            return false;
        }
        int size = this.f7716c.size();
        for (int i = nameCount - 1; i >= 0; i--) {
            if (!getName((i - nameCount) + size).equals(path.getName(i))) {
                return false;
            }
        }
        return true;
    }

    public C2156o(AbstractC2203h abstractC2203h, boolean z, List list, String str, String str2) {
        this.f7714a = abstractC2203h;
        this.f7717d = z;
        this.f7716c = list;
        this.f7715b = (z ? "/" : "").concat(AbstractC2148g.m5841l(list));
        this.f7718e = str;
        this.f7719f = str2;
    }
}
