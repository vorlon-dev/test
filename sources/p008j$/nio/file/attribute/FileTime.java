package p008j$.nio.file.attribute;

import androidx.media3.common.C0104C;
import androidx.media3.common.PlaybackException;
import java.util.concurrent.TimeUnit;
import p008j$.time.Instant;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class FileTime implements Comparable<FileTime> {

    /* JADX INFO: renamed from: a */
    public final long f7733a;

    /* JADX INFO: renamed from: b */
    public Instant f7734b = null;

    /* JADX INFO: renamed from: c */
    public String f7735c;

    public FileTime(long j) {
        this.f7733a = j;
    }

    /* JADX INFO: renamed from: K */
    public static long m5912K(long j, long j2, long j3) {
        if (j > j3) {
            return Long.MAX_VALUE;
        }
        if (j < (-j3)) {
            return Long.MIN_VALUE;
        }
        return j * j2;
    }

    /* JADX INFO: renamed from: s */
    public static void m5913s(StringBuilder sb, int i, int i2) {
        while (i > 0) {
            sb.append((char) ((i2 / i) + 48));
            i2 %= i;
            i /= 10;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final int compareTo(FileTime fileTime) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (timeUnit != null) {
            fileTime.getClass();
            return Long.compare(this.f7733a, fileTime.f7733a);
        }
        long epochSecond = toInstant().getEpochSecond();
        int iCompare = Long.compare(epochSecond, fileTime.toInstant().getEpochSecond());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Long.compare(toInstant().getNano(), fileTime.toInstant().getNano());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        if (epochSecond != 31556889864403199L && epochSecond != -31557014167219200L) {
            return 0;
        }
        long epochSecond2 = timeUnit != null ? this.f7733a / 86400000 : toInstant().getEpochSecond() / 86400;
        long epochSecond3 = timeUnit != null ? fileTime.f7733a / 86400000 : fileTime.toInstant().getEpochSecond() / 86400;
        return epochSecond2 == epochSecond3 ? Long.compare(m5915N(epochSecond2), fileTime.m5915N(epochSecond3)) : Long.compare(epochSecond2, epochSecond3);
    }

    /* JADX INFO: renamed from: N */
    public final long m5915N(long j) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        if (timeUnit2 != null) {
            return timeUnit2.toNanos(this.f7733a - timeUnit2.convert(j, timeUnit));
        }
        return TimeUnit.SECONDS.toNanos(toInstant().getEpochSecond() - timeUnit.toSeconds(j));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FileTime) && compareTo((FileTime) obj) == 0;
    }

    public final int hashCode() {
        return toInstant().hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    /* JADX WARN: Code duplicated, block: B:22:0x009f  */
    public final Instant toInstant() {
        long jM5912K;
        int iFloorMod;
        long jFloorDiv;
        if (this.f7734b == null) {
            switch (AbstractC2182r.f7752a[TimeUnit.MILLISECONDS.ordinal()]) {
                case 1:
                    jM5912K = m5912K(this.f7733a, 86400L, 106751991167300L);
                    long j = jM5912K;
                    iFloorMod = 0;
                    jFloorDiv = j;
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                case 2:
                    jM5912K = m5912K(this.f7733a, 3600L, 2562047788015215L);
                    long j2 = jM5912K;
                    iFloorMod = 0;
                    jFloorDiv = j2;
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                case 3:
                    jM5912K = m5912K(this.f7733a, 60L, 153722867280912930L);
                    long j3 = jM5912K;
                    iFloorMod = 0;
                    jFloorDiv = j3;
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                case 4:
                    jM5912K = this.f7733a;
                    long j4 = jM5912K;
                    iFloorMod = 0;
                    jFloorDiv = j4;
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                case 5:
                    jFloorDiv = Math.floorDiv(this.f7733a, 1000L);
                    iFloorMod = ((int) Math.floorMod(this.f7733a, 1000L)) * PlaybackException.CUSTOM_ERROR_CODE_BASE;
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                case 6:
                    jFloorDiv = Math.floorDiv(this.f7733a, 1000000L);
                    iFloorMod = ((int) Math.floorMod(this.f7733a, 1000000L)) * 1000;
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                case 7:
                    jFloorDiv = Math.floorDiv(this.f7733a, C0104C.NANOS_PER_SECOND);
                    iFloorMod = (int) Math.floorMod(this.f7733a, C0104C.NANOS_PER_SECOND);
                    if (jFloorDiv <= -31557014167219200L) {
                        this.f7734b = Instant.f7804d;
                    } else if (jFloorDiv < 31556889864403199L) {
                        this.f7734b = Instant.ofEpochSecond(jFloorDiv, iFloorMod);
                    } else {
                        this.f7734b = Instant.f7805e;
                    }
                    break;
                default:
                    throw new AssertionError("Unit not handled");
            }
        }
        return this.f7734b;
    }

    public long toMillis() {
        if (TimeUnit.MILLISECONDS != null) {
            return this.f7733a;
        }
        long epochSecond = this.f7734b.getEpochSecond();
        int nano = this.f7734b.getNano();
        long j = epochSecond * 1000;
        if (((Math.abs(epochSecond) | 1000) >>> 31) == 0 || j / 1000 == epochSecond) {
            return j + ((long) (nano / PlaybackException.CUSTOM_ERROR_CODE_BASE));
        }
        return epochSecond < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
    }

    public final String toString() {
        long epochSecond;
        int nano;
        long jFloorDiv;
        LocalDateTime localDateTimeM5957V;
        int i;
        if (this.f7735c == null) {
            if (this.f7734b != null || TimeUnit.MILLISECONDS.compareTo(TimeUnit.SECONDS) < 0) {
                epochSecond = toInstant().getEpochSecond();
                nano = toInstant().getNano();
            } else {
                epochSecond = this.f7733a / 1000;
                nano = 0;
            }
            if (epochSecond >= -62167219200L) {
                long j = epochSecond - 253402300800L;
                jFloorDiv = Math.floorDiv(j, 315569520000L) + 1;
                localDateTimeM5957V = LocalDateTime.m5957V(Math.floorMod(j, 315569520000L) - 62167219200L, nano, ZoneOffset.UTC);
                i = localDateTimeM5957V.f7810a.f7967a;
            } else {
                long j2 = epochSecond + 62167219200L;
                jFloorDiv = j2 / 315569520000L;
                localDateTimeM5957V = LocalDateTime.m5957V((j2 % 315569520000L) - 62167219200L, nano, ZoneOffset.UTC);
                i = localDateTimeM5957V.f7810a.f7967a;
            }
            int i2 = (((int) jFloorDiv) * 10000) + i;
            if (i2 <= 0) {
                i2--;
            }
            int i3 = localDateTimeM5957V.f7811b.f7980d;
            StringBuilder sb = new StringBuilder(64);
            sb.append(i2 < 0 ? "-" : "");
            int iAbs = Math.abs(i2);
            if (iAbs < 10000) {
                m5913s(sb, 1000, Math.abs(iAbs));
            } else {
                sb.append(String.valueOf(iAbs));
            }
            sb.append('-');
            m5913s(sb, 10, localDateTimeM5957V.f7810a.f7968b);
            sb.append('-');
            m5913s(sb, 10, localDateTimeM5957V.f7810a.f7969c);
            sb.append('T');
            m5913s(sb, 10, localDateTimeM5957V.f7811b.f7977a);
            sb.append(':');
            m5913s(sb, 10, localDateTimeM5957V.f7811b.f7978b);
            sb.append(':');
            m5913s(sb, 10, localDateTimeM5957V.f7811b.f7979c);
            if (i3 != 0) {
                sb.append('.');
                int i4 = 100000000;
                while (i3 % 10 == 0) {
                    i3 /= 10;
                    i4 /= 10;
                }
                m5913s(sb, i4, i3);
            }
            sb.append('Z');
            this.f7735c = sb.toString();
        }
        return this.f7735c;
    }
}
