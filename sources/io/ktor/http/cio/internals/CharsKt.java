package io.ktor.http.cio.internals;

import io.ktor.http.HttpMethod;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1407ey;
import p000.C2440ky;
import p000.C2996xd;
import p000.ey1;
import p000.h10;
import p000.j10;
import p000.j40;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CharsKt {
    private static final AsciiCharTree<HttpMethod> DefaultHttpMethods = AsciiCharTree.Companion.build(HttpMethod.Companion.getDefaultMethods(), new C2440ky(0), new C2996xd(5));
    public static final char HTAB = '\t';
    private static final byte[] HexLetterTable;
    private static final long[] HexTable;

    /* JADX INFO: renamed from: io.ktor.http.cio.internals.CharsKt$writeIntHex$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.internals.CharsKt", m6770f = "Chars.kt", m6771l = {110, 118}, m6772m = "writeIntHex")
    public static final class C19781 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19781(Continuation<? super C19781> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CharsKt.writeIntHex(null, 0, this);
        }
    }

    static {
        long j;
        long j2;
        long j3;
        ey1 ey1Var = new ey1(0, 255, 1);
        ArrayList arrayList = new ArrayList(j10.m6215t0(ey1Var, 10));
        Iterator it = ey1Var.iterator();
        while (true) {
            C1407ey c1407ey = (C1407ey) it;
            if (!c1407ey.f4660d) {
                break;
            }
            int iNextInt = c1407ey.nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        HexTable = h10.m4387c1(arrayList);
        ey1 ey1Var2 = new ey1(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(ey1Var2, 10));
        Iterator it2 = ey1Var2.iterator();
        while (true) {
            C1407ey c1407ey2 = (C1407ey) it2;
            if (!c1407ey2.f4660d) {
                HexLetterTable = h10.m4383Y0(arrayList2);
                return;
            } else {
                int iNextInt2 = c1407ey2.nextInt();
                arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DefaultHttpMethods$lambda$0(HttpMethod httpMethod) {
        httpMethod.getClass();
        return httpMethod.getValue().length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final char DefaultHttpMethods$lambda$1(HttpMethod httpMethod, int i) {
        httpMethod.getClass();
        return httpMethod.getValue().charAt(i);
    }

    public static final boolean equalsLowerCase(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 - i != charSequence2.length()) {
            return false;
        }
        for (int i3 = i; i3 < i2; i3++) {
            int iCharAt = charSequence.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence2.charAt(i3 - i);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean equalsLowerCase$default(CharSequence charSequence, int i, int i2, CharSequence charSequence2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        return equalsLowerCase(charSequence, i, i2, charSequence2);
    }

    public static final AsciiCharTree<HttpMethod> getDefaultHttpMethods() {
        return DefaultHttpMethods;
    }

    public static final byte[] getHexLetterTable() {
        return HexLetterTable;
    }

    public static final int hashCodeLowerCase(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static /* synthetic */ int hashCodeLowerCase$default(CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        return hashCodeLowerCase(charSequence, i, i2);
    }

    private static final Void hexNumberFormatException(CharSequence charSequence, int i) {
        throw new NumberFormatException("Invalid HEX number: " + ((Object) charSequence) + ", wrong digit: " + charSequence.charAt(i));
    }

    private static final void numberFormatException(CharSequence charSequence, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) charSequence) + ", wrong digit: " + charSequence.charAt(i) + " at position " + i);
    }

    public static final long parseDecLong(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length();
        if (length > 19) {
            numberFormatException(charSequence);
        }
        if (length == 19) {
            return parseDecLongWithCheck(charSequence);
        }
        long j = 0;
        for (int i = 0; i < length; i++) {
            long jCharAt = ((long) charSequence.charAt(i)) - 48;
            if (jCharAt < 0 || jCharAt > 9) {
                numberFormatException(charSequence, i);
            }
            j = (j << 3) + (j << 1) + jCharAt;
        }
        return j;
    }

    private static final long parseDecLongWithCheck(CharSequence charSequence) {
        int length = charSequence.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            long jCharAt = ((long) charSequence.charAt(i)) - 48;
            if (jCharAt < 0 || jCharAt > 9) {
                numberFormatException(charSequence, i);
            }
            j = (j << 3) + (j << 1) + jCharAt;
            if (j < 0) {
                numberFormatException(charSequence);
            }
        }
        return j;
    }

    public static final long parseHexLong(CharSequence charSequence) {
        charSequence.getClass();
        long[] jArr = HexTable;
        int length = charSequence.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            int iCharAt = charSequence.charAt(i) & 65535;
            long j2 = iCharAt < 255 ? jArr[iCharAt] : -1L;
            if (j2 == -1) {
                hexNumberFormatException(charSequence, i);
                throw new j40(3);
            }
            j = (j << 4) | j2;
        }
        return j;
    }

    private static final int toLowerCase(int i) {
        return (65 > i || i >= 91) ? i : i + 32;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object writeIntHex(ByteWriteChannel byteWriteChannel, int i, Continuation<? super Unit> continuation) {
        C19781 c19781;
        byte[] bArr;
        int i2;
        if (continuation instanceof C19781) {
            c19781 = (C19781) continuation;
            int i3 = c19781.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c19781.label = i3 - Integer.MIN_VALUE;
            } else {
                c19781 = new C19781(continuation);
            }
        } else {
            c19781 = new C19781(continuation);
        }
        Object obj = c19781.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = c19781.label;
        if (i4 != 0) {
            if (i4 != 1 && i4 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = c19781.I$1;
            i = c19781.I$0;
            bArr = (byte[]) c19781.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) c19781.L$0;
            AbstractC2425a.m6890b(obj);
            i2 = i5;
            byteWriteChannel = byteWriteChannel2;
            break;
        }
        AbstractC2425a.m6890b(obj);
        if (i <= 0) {
            C0522cg.m1952l("Does only work for positive numbers");
            return null;
        }
        bArr = HexLetterTable;
        int i6 = 0;
        while (true) {
            i2 = i6 + 1;
            if (i6 < 8) {
                int i7 = i >>> 28;
                i <<= 4;
                if (i7 != 0) {
                    byte b = bArr[i7];
                    c19781.L$0 = byteWriteChannel;
                    c19781.L$1 = bArr;
                    c19781.I$0 = i;
                    c19781.I$1 = i2;
                    c19781.label = 1;
                    if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, b, c19781) != coroutine_suspended) {
                        break;
                    }
                } else {
                    i6 = i2;
                }
            }
            return coroutine_suspended;
        }
        while (true) {
            int i8 = i2 + 1;
            if (i2 >= 8) {
                return Unit.INSTANCE;
            }
            int i9 = i >>> 28;
            i <<= 4;
            byte b2 = bArr[i9];
            c19781.L$0 = byteWriteChannel;
            c19781.L$1 = bArr;
            c19781.I$0 = i;
            c19781.I$1 = i8;
            c19781.label = 2;
            if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, b2, c19781) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i8;
        }
    }

    private static final void numberFormatException(CharSequence charSequence) {
        throw new NumberFormatException("Invalid number " + ((Object) charSequence) + ": too large for Long type");
    }
}
