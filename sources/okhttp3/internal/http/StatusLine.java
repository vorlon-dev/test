package okhttp3.internal.http;

import java.net.ProtocolException;
import okhttp3.Protocol;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StatusLine {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final Protocol f12450a;

    /* JADX INFO: renamed from: b */
    public final int f12451b;

    /* JADX INFO: renamed from: c */
    public final String f12452c;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static StatusLine m8423a(String str) throws ProtocolException {
            int i;
            String strSubstring;
            boolean zM10604R0 = v74.m10604R0(str, "HTTP/1.", false);
            Protocol protocol = Protocol.HTTP_1_0;
            Protocol protocol2 = Protocol.HTTP_1_1;
            if (zM10604R0) {
                i = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt != 0) {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                    protocol = protocol2;
                }
            } else if (v74.m10604R0(str, "ICY ", false)) {
                i = 4;
            } else {
                if (!v74.m10604R0(str, "SOURCETABLE ", false)) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                i = 12;
                protocol = protocol2;
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            Integer numM10606T0 = v74.m10606T0(str.substring(i, i2));
            if (numM10606T0 == null) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iIntValue = numM10606T0.intValue();
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new StatusLine(protocol, iIntValue, strSubstring);
        }
    }

    public StatusLine(Protocol protocol, int i, String str) {
        protocol.getClass();
        str.getClass();
        this.f12450a = protocol;
        this.f12451b = i;
        this.f12452c = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f12450a == Protocol.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f12451b);
        sb.append(' ');
        sb.append(this.f12452c);
        return sb.toString();
    }
}
