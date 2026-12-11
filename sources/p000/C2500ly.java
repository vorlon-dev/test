package p000;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: renamed from: ly */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2500ly {

    /* JADX INFO: renamed from: a */
    public final InputStream f10259a;

    /* JADX INFO: renamed from: b */
    public final CharsetDecoder f10260b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f10261c;

    /* JADX INFO: renamed from: d */
    public boolean f10262d;

    /* JADX INFO: renamed from: e */
    public char f10263e;

    public C2500ly(InputStream inputStream, Charset charset) {
        byte[] bArr;
        charset.getClass();
        this.f10259a = inputStream;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetDecoder charsetDecoderOnUnmappableCharacter = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        charsetDecoderOnUnmappableCharacter.getClass();
        this.f10260b = charsetDecoderOnUnmappableCharacter;
        C2807st c2807st = C2807st.f15681b;
        synchronized (c2807st) {
            C2869ud c2869ud = c2807st.f15682a;
            byte[] bArr2 = (byte[]) (c2869ud.isEmpty() ? null : c2869ud.removeLast());
            bArr = bArr2 != null ? bArr2 : null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        byteBufferWrap.getClass();
        this.f10261c = byteBufferWrap;
        byteBufferWrap.flip();
    }

    /* JADX INFO: renamed from: a */
    public final int m7348a(char[] cArr, int i, int i2) throws CharacterCodingException {
        int i3;
        CharsetDecoder charsetDecoder;
        char c;
        char c2;
        char c3;
        char c4;
        if (i2 == 0) {
            return 0;
        }
        if (i < 0 || i >= cArr.length || i2 < 0 || i + i2 > cArr.length) {
            throw new IllegalArgumentException(("Unexpected arguments: " + i + ", " + i2 + ", " + cArr.length).toString());
        }
        boolean z = true;
        if (this.f10262d) {
            cArr[i] = this.f10263e;
            i++;
            i2--;
            this.f10262d = false;
            if (i2 == 0) {
                return 1;
            }
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (i2 == 1) {
            if (this.f10262d) {
                this.f10262d = false;
                c4 = this.f10263e;
            } else {
                char[] cArr2 = new char[2];
                int iM7348a = m7348a(cArr2, 0, 2);
                if (iM7348a == -1) {
                    c = 65535;
                } else if (iM7348a == 1) {
                    c2 = cArr2[0];
                } else {
                    if (iM7348a != 2) {
                        throw new IllegalStateException(("Unreachable state: " + iM7348a).toString());
                    }
                    this.f10263e = cArr2[1];
                    this.f10262d = true;
                    c3 = cArr2[0];
                }
            }
            if (c != 65535) {
                c = c2;
                c = c3;
                c = c4;
                cArr[i] = c;
                return i3 + 1;
            }
            if (i3 == 0) {
                return -1;
            }
            return i3;
        }
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i, i2);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        CharBuffer charBuffer = charBufferWrap;
        boolean z2 = false;
        while (true) {
            charsetDecoder = this.f10260b;
            ByteBuffer byteBuffer = this.f10261c;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z2);
            if (coderResultDecode.isUnderflow()) {
                if (z2 || !charBuffer.hasRemaining()) {
                    z = z2;
                    break;
                }
                byteBuffer.compact();
                try {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    int iRemaining = this.f10259a.read(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
                    if (iRemaining < 0) {
                        byteBuffer.flip();
                    } else {
                        byteBuffer.position(iPosition + iRemaining);
                        byteBuffer.flip();
                        iRemaining = byteBuffer.remaining();
                    }
                    if (iRemaining < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z2 = true;
                    } else {
                        continue;
                    }
                } catch (Throwable th) {
                    byteBuffer.flip();
                    throw th;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    charBuffer.position();
                    z = z2;
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i3;
    }
}
