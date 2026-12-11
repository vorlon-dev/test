package p000;

import androidx.media3.extractor.p003ts.PsExtractor;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qn0 {

    /* JADX INFO: renamed from: a */
    public final String f14252a;

    /* JADX INFO: renamed from: b */
    public final int f14253b;

    /* JADX INFO: renamed from: c */
    public int f14254c;

    /* JADX INFO: renamed from: d */
    public int f14255d;

    /* JADX INFO: renamed from: e */
    public int f14256e;

    /* JADX INFO: renamed from: f */
    public int f14257f;

    /* JADX INFO: renamed from: g */
    public char[] f14258g;

    public qn0(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f14252a = name;
        this.f14253b = name.length();
    }

    /* JADX INFO: renamed from: a */
    public final int m9302a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        int i5 = this.f14253b;
        String str = this.f14252a;
        if (i4 >= i5) {
            a73.m202m(str, "Malformed DN: ");
            return 0;
        }
        char[] cArr = this.f14258g;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                a73.m202m(str, "Malformed DN: ");
                return 0;
            }
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                a73.m202m(str, "Malformed DN: ");
                return 0;
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    /* JADX INFO: renamed from: b */
    public final char m9303b() {
        int i;
        int i2;
        int i3 = this.f14254c + 1;
        this.f14254c = i3;
        int i4 = this.f14253b;
        if (i3 == i4) {
            a73.m196g(this.f14252a, "Unexpected end of DN: ");
            return (char) 0;
        }
        char c = this.f14258g[i3];
        if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
            switch (c) {
                default:
                    switch (c) {
                        case ';':
                        case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                        case '=':
                        case '>':
                            break;
                        default:
                            int iM9302a = m9302a(i3);
                            this.f14254c++;
                            if (iM9302a < 128) {
                                return (char) iM9302a;
                            }
                            if (iM9302a < 192 || iM9302a > 247) {
                                return '?';
                            }
                            if (iM9302a <= 223) {
                                i = iM9302a & 31;
                                i2 = 1;
                            } else if (iM9302a <= 239) {
                                i = iM9302a & 15;
                                i2 = 2;
                            } else {
                                i = iM9302a & 7;
                                i2 = 3;
                            }
                            for (int i5 = 0; i5 < i2; i5++) {
                                int i6 = this.f14254c;
                                int i7 = i6 + 1;
                                this.f14254c = i7;
                                if (i7 == i4 || this.f14258g[i7] != '\\') {
                                    return '?';
                                }
                                int i8 = i6 + 2;
                                this.f14254c = i8;
                                int iM9302a2 = m9302a(i8);
                                this.f14254c++;
                                if ((iM9302a2 & PsExtractor.AUDIO_STREAM) != 128) {
                                    return '?';
                                }
                                i = (i << 6) + (iM9302a2 & 63);
                            }
                            return (char) i;
                    }
                case '*':
                case '+':
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    return c;
            }
        }
        return c;
    }

    /* JADX INFO: renamed from: c */
    public final String m9304c() {
        int i;
        int i2;
        int i3;
        char c;
        int i4;
        char c2;
        char c3;
        while (true) {
            i = this.f14254c;
            i2 = this.f14253b;
            if (i >= i2 || this.f14258g[i] != ' ') {
                break;
            }
            this.f14254c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.f14255d = i;
        this.f14254c = i + 1;
        while (true) {
            i3 = this.f14254c;
            if (i3 >= i2 || (c3 = this.f14258g[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.f14254c = i3 + 1;
        }
        String str = this.f14252a;
        if (i3 >= i2) {
            a73.m202m(str, "Unexpected end of DN: ");
            return null;
        }
        this.f14256e = i3;
        if (this.f14258g[i3] == ' ') {
            while (true) {
                i4 = this.f14254c;
                if (i4 >= i2 || (c2 = this.f14258g[i4]) == '=' || c2 != ' ') {
                    break;
                }
                this.f14254c = i4 + 1;
            }
            if (this.f14258g[i4] != '=' || i4 == i2) {
                a73.m202m(str, "Unexpected end of DN: ");
                return null;
            }
        }
        this.f14254c++;
        while (true) {
            int i5 = this.f14254c;
            if (i5 >= i2 || this.f14258g[i5] != ' ') {
                break;
            }
            this.f14254c = i5 + 1;
        }
        int i6 = this.f14256e;
        int i7 = this.f14255d;
        if (i6 - i7 > 4) {
            char[] cArr = this.f14258g;
            if (cArr[i7 + 3] == '.' && (((c = cArr[i7]) == 'O' || c == 'o') && ((cArr[i7 + 1] == 'I' || cArr[i7 + 1] == 'i') && (cArr[i7 + 2] == 'D' || cArr[i7 + 2] == 'd')))) {
                this.f14255d = i7 + 4;
            }
        }
        char[] cArr2 = this.f14258g;
        int i8 = this.f14255d;
        return new String(cArr2, i8, i6 - i8);
    }
}
