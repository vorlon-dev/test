package p000;

import androidx.media3.common.C0104C;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdData;
import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ap0 implements Comparable {
    public static final zo0 Companion = new zo0();

    /* JADX INFO: renamed from: b */
    public static final long f1040b = q65.m9083k(4611686018427387903L);

    /* JADX INFO: renamed from: c */
    public static final long f1041c = q65.m9083k(-4611686018427387903L);

    /* JADX INFO: renamed from: d */
    public static final long f1042d = 9223372036854759646L;

    /* JADX INFO: renamed from: a */
    public final long f1043a;

    /* JADX INFO: renamed from: a */
    public static final long m1198a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jM9078f = q65.m9078f(j, j3);
        if (-4611686018426L > jM9078f || jM9078f >= 4611686018427L) {
            return q65.m9083k(jM9078f);
        }
        return q65.m9084l((jM9078f * 1000000) + (j2 - (j3 * 1000000)));
    }

    /* JADX INFO: renamed from: b */
    public static final void m1199b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strM7992m1 = o74.m7992m1(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strM7992m1.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strM7992m1.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strM7992m1, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strM7992m1, 0, i6);
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m1200c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return nz1.m7912k(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    /* JADX INFO: renamed from: d */
    public static final long m1201d(long j) {
        return ((((int) j) & 1) != 1 || m1203f(j)) ? m1205h(j, dp0.MILLISECONDS) : j >> 1;
    }

    /* JADX INFO: renamed from: e */
    public static final int m1202e(long j) {
        if (m1203f(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % C0104C.NANOS_PER_SECOND);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m1203f(long j) {
        return j == f1040b || j == f1041c;
    }

    /* JADX INFO: renamed from: g */
    public static final long m1204g(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m1198a(j >> 1, j2 >> 1) : m1198a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            return (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? q65.m9083k(j3 / 1000000) : q65.m9084l(j3);
        }
        long jM9078f = q65.m9078f(j >> 1, j2 >> 1);
        if (jM9078f == 9223372036854759646L) {
            C0522cg.m1952l("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jM9078f == 4611686018427387903L || jM9078f == -4611686018427387903L) {
            return q65.m9083k(jM9078f);
        }
        return (-4611686018426L > jM9078f || jM9078f >= 4611686018427L) ? q65.m9083k(w95.m10944g(jM9078f, -4611686018427387903L, 4611686018427387903L)) : q65.m9084l(jM9078f * 1000000);
    }

    /* JADX INFO: renamed from: h */
    public static final long m1205h(long j, dp0 dp0Var) {
        if (j == f1040b) {
            return Long.MAX_VALUE;
        }
        if (j == f1041c) {
            return Long.MIN_VALUE;
        }
        return dp0Var.f3836a.convert(j >> 1, ((((int) j) & 1) == 0 ? dp0.NANOSECONDS : dp0.MILLISECONDS).f3836a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m1200c(this.f1043a, ((ap0) obj).f1043a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ap0) {
            return this.f1043a == ((ap0) obj).f1043a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1043a);
    }

    public final String toString() {
        long j = this.f1043a;
        if (j == 0) {
            return "0s";
        }
        if (j == f1040b) {
            return "Infinity";
        }
        if (j == f1041c) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            Companion.getClass();
            int i2 = bp0.f1657a;
            j = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        }
        long jM1205h = m1205h(j, dp0.DAYS);
        int iM1205h = m1203f(j) ? 0 : (int) (m1205h(j, dp0.HOURS) % 24);
        int iM1205h2 = m1203f(j) ? 0 : (int) (m1205h(j, dp0.MINUTES) % 60);
        int iM1205h3 = m1203f(j) ? 0 : (int) (m1205h(j, dp0.SECONDS) % 60);
        int iM1202e = m1202e(j);
        boolean z2 = jM1205h != 0;
        boolean z3 = iM1205h != 0;
        boolean z4 = iM1205h2 != 0;
        boolean z5 = (iM1205h3 == 0 && iM1202e == 0) ? false : true;
        if (z2) {
            sb.append(jM1205h);
            sb.append(GMTDateParser.DAY_OF_MONTH);
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM1205h);
            sb.append(GMTDateParser.HOURS);
            i = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM1205h2);
            sb.append(GMTDateParser.MINUTES);
            i = i4;
        }
        if (z5) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iM1205h3 != 0 || z2 || z3 || z4) {
                m1199b(sb, iM1205h3, iM1202e, 9, CmcdData.STREAMING_FORMAT_SS, false);
            } else if (iM1202e >= 1000000) {
                m1199b(sb, iM1202e / PlaybackException.CUSTOM_ERROR_CODE_BASE, iM1202e % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, "ms", false);
            } else if (iM1202e >= 1000) {
                m1199b(sb, iM1202e / 1000, iM1202e % 1000, 3, "us", false);
            } else {
                sb.append(iM1202e);
                sb.append("ns");
            }
            i = i5;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
