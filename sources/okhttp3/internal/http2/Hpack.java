package okhttp3.internal.http2;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.webkit.ProxyConfig;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.internal._UtilCommonKt;
import p000.AbstractC2606oe;
import p000.C1545hu;
import p000.C2714qs;
import p000.gu0;
import p000.ll3;
import p000.nz1;
import p000.qg1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Hpack {

    /* JADX INFO: renamed from: a */
    public static final Header[] f12496a;

    /* JADX INFO: renamed from: b */
    public static final Map f12497b;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Reader {

        /* JADX INFO: renamed from: c */
        public final ll3 f12500c;

        /* JADX INFO: renamed from: f */
        public int f12503f;

        /* JADX INFO: renamed from: g */
        public int f12504g;

        /* JADX INFO: renamed from: a */
        public int f12498a = 4096;

        /* JADX INFO: renamed from: b */
        public final ArrayList f12499b = new ArrayList();

        /* JADX INFO: renamed from: d */
        public Header[] f12501d = new Header[8];

        /* JADX INFO: renamed from: e */
        public int f12502e = 7;

        public Reader(Http2Reader.ContinuationSource continuationSource) {
            this.f12500c = new ll3(continuationSource);
        }

        /* JADX INFO: renamed from: a */
        public final int m8431a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f12501d.length;
                while (true) {
                    length--;
                    i2 = this.f12502e;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    Header header = this.f12501d[length];
                    header.getClass();
                    int i4 = header.f12495c;
                    i -= i4;
                    this.f12504g -= i4;
                    this.f12503f--;
                    i3++;
                }
                Header[] headerArr = this.f12501d;
                System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.f12503f);
                this.f12502e += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: b */
        public final C1545hu m8432b(int i) throws IOException {
            if (i >= 0) {
                Header[] headerArr = Hpack.f12496a;
                if (i <= headerArr.length - 1) {
                    return headerArr[i].f12493a;
                }
            }
            int length = this.f12502e + 1 + (i - Hpack.f12496a.length);
            if (length >= 0) {
                Header[] headerArr2 = this.f12501d;
                if (length < headerArr2.length) {
                    Header header = headerArr2[length];
                    header.getClass();
                    return header.f12493a;
                }
            }
            qg1.m9197e(i + 1, "Header index too large ");
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final void m8433c(Header header) {
            this.f12499b.add(header);
            int i = header.f12495c;
            int i2 = this.f12498a;
            if (i > i2) {
                Header[] headerArr = this.f12501d;
                AbstractC2606oe.m8106v(headerArr, 0, headerArr.length);
                this.f12502e = this.f12501d.length - 1;
                this.f12503f = 0;
                this.f12504g = 0;
                return;
            }
            m8431a((this.f12504g + i) - i2);
            int i3 = this.f12503f + 1;
            Header[] headerArr2 = this.f12501d;
            if (i3 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.f12502e = this.f12501d.length - 1;
                this.f12501d = headerArr3;
            }
            int i4 = this.f12502e;
            this.f12502e = i4 - 1;
            this.f12501d[i4] = header;
            this.f12503f++;
            this.f12504g += i;
        }

        /* JADX INFO: renamed from: d */
        public final C1545hu m8434d() {
            ll3 ll3Var = this.f12500c;
            byte b = ll3Var.readByte();
            byte[] bArr = _UtilCommonKt.f12192a;
            int i = b & 255;
            int i2 = 0;
            boolean z = (b & 128) == 128;
            long jM8435e = m8435e(i, 127);
            if (!z) {
                return ll3Var.mo1218A(jM8435e);
            }
            C2714qs c2714qs = new C2714qs();
            int[] iArr = Huffman.f12604a;
            ll3Var.getClass();
            Huffman.Node node = Huffman.f12606c;
            Huffman.Node node2 = node;
            int i3 = 0;
            for (long j = 0; j < jM8435e; j++) {
                byte b2 = ll3Var.readByte();
                byte[] bArr2 = _UtilCommonKt.f12192a;
                i2 = (i2 << 8) | (b2 & 255);
                i3 += 8;
                while (i3 >= 8) {
                    Huffman.Node[] nodeArr = node2.f12607a;
                    nodeArr.getClass();
                    node2 = nodeArr[(i2 >>> (i3 - 8)) & 255];
                    node2.getClass();
                    if (node2.f12607a == null) {
                        c2714qs.m9337c0(node2.f12608b);
                        i3 -= node2.f12609c;
                        node2 = node;
                    } else {
                        i3 -= 8;
                    }
                }
            }
            while (i3 > 0) {
                Huffman.Node[] nodeArr2 = node2.f12607a;
                nodeArr2.getClass();
                Huffman.Node node3 = nodeArr2[(i2 << (8 - i3)) & 255];
                node3.getClass();
                int i4 = node3.f12609c;
                if (node3.f12607a != null || i4 > i3) {
                    break;
                }
                c2714qs.m9337c0(node3.f12608b);
                i3 -= i4;
                node2 = node;
            }
            return c2714qs.mo1218A(c2714qs.f14365b);
        }

        /* JADX INFO: renamed from: e */
        public final int m8435e(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte b = this.f12500c.readByte();
                byte[] bArr = _UtilCommonKt.f12192a;
                int i5 = b & 255;
                if ((b & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (b & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Writer {

        /* JADX INFO: renamed from: a */
        public final C2714qs f12505a;

        /* JADX INFO: renamed from: c */
        public boolean f12507c;

        /* JADX INFO: renamed from: g */
        public int f12511g;

        /* JADX INFO: renamed from: h */
        public int f12512h;

        /* JADX INFO: renamed from: b */
        public int f12506b = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: d */
        public int f12508d = 4096;

        /* JADX INFO: renamed from: e */
        public Header[] f12509e = new Header[8];

        /* JADX INFO: renamed from: f */
        public int f12510f = 7;

        public Writer(C2714qs c2714qs) {
            this.f12505a = c2714qs;
        }

        /* JADX INFO: renamed from: a */
        public final void m8436a(int i) {
            int i2;
            if (i > 0) {
                int length = this.f12509e.length - 1;
                int i3 = 0;
                while (true) {
                    i2 = this.f12510f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    Header header = this.f12509e[length];
                    header.getClass();
                    i -= header.f12495c;
                    int i4 = this.f12512h;
                    Header header2 = this.f12509e[length];
                    header2.getClass();
                    this.f12512h = i4 - header2.f12495c;
                    this.f12511g--;
                    i3++;
                    length--;
                }
                Header[] headerArr = this.f12509e;
                int i5 = i2 + 1;
                System.arraycopy(headerArr, i5, headerArr, i5 + i3, this.f12511g);
                Header[] headerArr2 = this.f12509e;
                int i6 = this.f12510f + 1;
                Arrays.fill(headerArr2, i6, i6 + i3, (Object) null);
                this.f12510f += i3;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m8437b(Header header) {
            int i = header.f12495c;
            int i2 = this.f12508d;
            if (i > i2) {
                Header[] headerArr = this.f12509e;
                AbstractC2606oe.m8106v(headerArr, 0, headerArr.length);
                this.f12510f = this.f12509e.length - 1;
                this.f12511g = 0;
                this.f12512h = 0;
                return;
            }
            m8436a((this.f12512h + i) - i2);
            int i3 = this.f12511g + 1;
            Header[] headerArr2 = this.f12509e;
            if (i3 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.f12510f = this.f12509e.length - 1;
                this.f12509e = headerArr3;
            }
            int i4 = this.f12510f;
            this.f12510f = i4 - 1;
            this.f12509e[i4] = header;
            this.f12511g++;
            this.f12512h += i;
        }

        /* JADX INFO: renamed from: c */
        public final void m8438c(C1545hu c1545hu) throws EOFException {
            c1545hu.getClass();
            int[] iArr = Huffman.f12604a;
            int iMo3213d = c1545hu.mo3213d();
            long j = 0;
            long j2 = 0;
            for (int i = 0; i < iMo3213d; i++) {
                byte bMo3217i = c1545hu.mo3217i(i);
                byte[] bArr = _UtilCommonKt.f12192a;
                j2 += (long) Huffman.f12605b[bMo3217i & 255];
            }
            int i2 = (int) ((j2 + 7) >> 3);
            int iMo3213d2 = c1545hu.mo3213d();
            C2714qs c2714qs = this.f12505a;
            if (i2 >= iMo3213d2) {
                m8440e(c1545hu.mo3213d(), 127, 0);
                c2714qs.m9336b0(c1545hu);
                return;
            }
            C2714qs c2714qs2 = new C2714qs();
            int[] iArr2 = Huffman.f12604a;
            int iMo3213d3 = c1545hu.mo3213d();
            int i3 = 0;
            for (int i4 = 0; i4 < iMo3213d3; i4++) {
                byte bMo3217i2 = c1545hu.mo3217i(i4);
                byte[] bArr2 = _UtilCommonKt.f12192a;
                int i5 = bMo3217i2 & 255;
                int i6 = Huffman.f12604a[i5];
                byte b = Huffman.f12605b[i5];
                j = (j << b) | ((long) i6);
                i3 += b;
                while (i3 >= 8) {
                    i3 -= 8;
                    c2714qs2.m9337c0((int) (j >> i3));
                }
            }
            if (i3 > 0) {
                c2714qs2.m9337c0((int) ((j << (8 - i3)) | (255 >>> i3)));
            }
            C1545hu c1545huMo1218A = c2714qs2.mo1218A(c2714qs2.f14365b);
            m8440e(c1545huMo1218A.mo3213d(), 127, 128);
            c2714qs.m9336b0(c1545huMo1218A);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX INFO: renamed from: d */
        public final void m8439d(ArrayList arrayList) throws EOFException {
            int length;
            int length2;
            if (this.f12507c) {
                int i = this.f12506b;
                if (i < this.f12508d) {
                    m8440e(i, 31, 32);
                }
                this.f12507c = false;
                this.f12506b = Integer.MAX_VALUE;
                m8440e(this.f12508d, 31, 32);
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Header header = (Header) arrayList.get(i2);
                C1545hu c1545huMo3223q = header.f12493a.mo3223q();
                C1545hu c1545hu = header.f12494b;
                Integer num = (Integer) Hpack.f12497b.get(c1545huMo3223q);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        Header[] headerArr = Hpack.f12496a;
                        if (nz1.m7903b(headerArr[iIntValue].f12494b, c1545hu)) {
                            length = length2;
                        } else if (nz1.m7903b(headerArr[length2].f12494b, c1545hu)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        } else {
                            length = length2;
                            length2 = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f12509e.length;
                    for (int i3 = this.f12510f + 1; i3 < length3; i3++) {
                        Header header2 = this.f12509e[i3];
                        header2.getClass();
                        if (nz1.m7903b(header2.f12493a, c1545huMo3223q)) {
                            Header header3 = this.f12509e[i3];
                            header3.getClass();
                            if (nz1.m7903b(header3.f12494b, c1545hu)) {
                                length2 = Hpack.f12496a.length + (i3 - this.f12510f);
                                break;
                            } else if (length == -1) {
                                length = (i3 - this.f12510f) + Hpack.f12496a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    m8440e(length2, 127, 128);
                } else if (length == -1) {
                    this.f12505a.m9337c0(64);
                    m8438c(c1545huMo3223q);
                    m8438c(c1545hu);
                    m8437b(header);
                } else {
                    C1545hu c1545hu2 = Header.f12487d;
                    c1545huMo3223q.getClass();
                    c1545hu2.getClass();
                    if (!c1545huMo3223q.mo3219l(0, c1545hu2, c1545hu2.mo3213d()) || nz1.m7903b(Header.f12492i, c1545huMo3223q)) {
                        m8440e(length, 63, 64);
                        m8438c(c1545hu);
                        m8437b(header);
                    } else {
                        m8440e(length, 15, 0);
                        m8438c(c1545hu);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m8440e(int i, int i2, int i3) {
            C2714qs c2714qs = this.f12505a;
            if (i < i2) {
                c2714qs.m9337c0(i | i3);
                return;
            }
            c2714qs.m9337c0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                c2714qs.m9337c0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            c2714qs.m9337c0(i4);
        }
    }

    static {
        Header header = new Header(Header.f12492i, "");
        C1545hu c1545hu = Header.f12489f;
        Header header2 = new Header(c1545hu, "GET");
        Header header3 = new Header(c1545hu, HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
        C1545hu c1545hu2 = Header.f12490g;
        Header header4 = new Header(c1545hu2, "/");
        Header header5 = new Header(c1545hu2, "/index.html");
        C1545hu c1545hu3 = Header.f12491h;
        Header header6 = new Header(c1545hu3, ProxyConfig.MATCH_HTTP);
        Header header7 = new Header(c1545hu3, ProxyConfig.MATCH_HTTPS);
        C1545hu c1545hu4 = Header.f12488e;
        Header[] headerArr = {header, header2, header3, header4, header5, header6, header7, new Header(c1545hu4, "200"), new Header(c1545hu4, "204"), new Header(c1545hu4, "206"), new Header(c1545hu4, "304"), new Header(c1545hu4, "400"), new Header(c1545hu4, "404"), new Header(c1545hu4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header(SessionDescription.ATTR_RANGE, ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f12496a = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(headerArr[i].f12493a)) {
                linkedHashMap.put(headerArr[i].f12493a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        f12497b = mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: a */
    public static void m8430a(C1545hu c1545hu) throws IOException {
        c1545hu.getClass();
        int iMo3213d = c1545hu.mo3213d();
        for (int i = 0; i < iMo3213d; i++) {
            byte bMo3217i = c1545hu.mo3217i(i);
            if (65 <= bMo3217i && bMo3217i < 91) {
                gu0.m4318i("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c1545hu.m4565s()));
                return;
            }
        }
    }
}
