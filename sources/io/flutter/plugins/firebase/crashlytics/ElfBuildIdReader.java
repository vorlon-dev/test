package io.flutter.plugins.firebase.crashlytics;

import android.content.Context;
import android.util.Log;
import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Unit;
import p000.AbstractC3062yw;
import p000.C2511m7;
import p000.C2608og;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ElfBuildIdReader {
    private static final int ELF32_HEADER_BYTES = 52;
    private static final int ELF32_PHDR_MIN_BYTES = 32;
    private static final int ELF64_HEADER_BYTES = 64;
    private static final int ELF64_PHDR_MIN_BYTES = 56;
    private static final int ELFCLASS32 = 1;
    private static final int ELFCLASS64 = 2;
    private static final int ELFDATA2LSB = 1;
    private static final int ELFDATA2MSB = 2;
    private static final String GNU_NOTE_NAME = "GNU";
    private static final int INITIAL_PREFIX_BYTES = 4096;
    private static final int MAX_DESC_BYTES = 1024;
    private static final int MAX_PREFIX_BYTES = 262144;
    private static final int NOTE_HEADER_BYTES = 12;
    private static final int NT_GNU_BUILD_ID = 3;
    private static final int PT_NOTE = 4;
    private static final String TAG = "FLTFirebaseCrashlytics";
    public static final Companion Companion = new Companion(null);
    private static final byte[] ELF_MAGIC = {127, 69, 76, 70};

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface StreamSource {
        InputStream open() throws IOException;
    }

    private ElfBuildIdReader() {
    }

    public static final String readBuildId(Context context) {
        return Companion.readBuildId(context);
    }

    public static final ParseResult readBuildIdFromBytes(byte[] bArr) {
        return Companion.readBuildIdFromBytes(bArr);
    }

    public static final String readBuildIdFromSource(StreamSource streamSource) throws IOException {
        return Companion.readBuildIdFromSource(streamSource);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ParseResult {
        public static final Companion Companion = new Companion(null);
        public static final ParseResult NOT_FOUND = new ParseResult(null, 0);
        public final String buildId;
        public final int bytesNeeded;

        public ParseResult(String str, int i) {
            this.buildId = str;
            this.bytesNeeded = i;
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
            public /* synthetic */ Companion(si0 si0Var) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private final int align4(int i) {
            return (i + 3) & (-4);
        }

        private final String bytesToHex(byte[] bArr) {
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (byte b : bArr) {
                sb.append(String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1)));
            }
            return sb.toString();
        }

        private final String findGnuBuildIdInBuffer(ByteBuffer byteBuffer, int i, int i2) {
            int i3 = i2 + i;
            while (i <= i3 - 12) {
                int i4 = byteBuffer.getInt(i);
                int i5 = byteBuffer.getInt(i + 4);
                int i6 = byteBuffer.getInt(i + 8);
                if (i4 < 0 || i5 < 0 || i4 > 256 || i5 > 1024) {
                    return null;
                }
                int i7 = i + 12;
                int iAlign4 = align4(i4) + i7;
                if (i4 > 0 && i6 == 3 && iAlign4 + i5 <= i3) {
                    byte[] bArr = new byte[i4];
                    for (int i8 = 0; i8 < i4; i8++) {
                        bArr[i8] = byteBuffer.get(i7 + i8);
                    }
                    int iMax = Math.max(0, i4 - 1);
                    Charset charset = StandardCharsets.US_ASCII;
                    charset.getClass();
                    if (new String(bArr, 0, iMax, charset).equals(ElfBuildIdReader.GNU_NOTE_NAME) && i5 > 0) {
                        byte[] bArr2 = new byte[i5];
                        for (int i9 = 0; i9 < i5; i9++) {
                            bArr2[i9] = byteBuffer.get(iAlign4 + i9);
                        }
                        return bytesToHex(bArr2);
                    }
                }
                i = align4(i5) + iAlign4;
            }
            return null;
        }

        private final String readBuildIdFromApk(Context context) throws IOException {
            String str = context.getApplicationInfo().sourceDir;
            str.getClass();
            String buildIdFromZip = readBuildIdFromZip(str);
            if (buildIdFromZip != null) {
                return buildIdFromZip;
            }
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            if (strArr == null) {
                return null;
            }
            for (String str2 : strArr) {
                Companion companion = ElfBuildIdReader.Companion;
                str2.getClass();
                String buildIdFromZip2 = companion.readBuildIdFromZip(str2);
                if (buildIdFromZip2 != null) {
                    return buildIdFromZip2;
                }
            }
            return null;
        }

        private final String readBuildIdFromFile(File file) {
            return readBuildIdFromSource(new C2608og(file, 14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream readBuildIdFromFile$lambda$0(File file) {
            return new FileInputStream(file);
        }

        private final String readBuildIdFromZip(String str) throws IOException {
            ZipFile zipFile = new ZipFile(str);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    String name = zipEntryNextElement.getName();
                    name.getClass();
                    if (v74.m10598L0(name, "/libapp.so", false)) {
                        String buildIdFromSource = ElfBuildIdReader.Companion.readBuildIdFromSource(new C2511m7(15, zipFile, zipEntryNextElement));
                        zipFile.close();
                        return buildIdFromSource;
                    }
                }
                Unit unit = Unit.INSTANCE;
                zipFile.close();
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(zipFile, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream readBuildIdFromZip$lambda$0$0(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            inputStream.getClass();
            return inputStream;
        }

        private final byte[] readPrefix(InputStream inputStream, int i) throws IOException {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            }
            return i2 == i ? bArr : Arrays.copyOf(bArr, i2);
        }

        private final int saturateToInt(long j) {
            return (int) Math.min(j, 2147483647L);
        }

        public final String readBuildId(Context context) {
            context.getClass();
            try {
                File file = new File(context.getApplicationInfo().nativeLibraryDir, "libapp.so");
                return file.exists() ? readBuildIdFromFile(file) : readBuildIdFromApk(context);
            } catch (Exception e) {
                Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e);
                return null;
            } catch (OutOfMemoryError e2) {
                Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e2);
                return null;
            }
        }

        public final ParseResult readBuildIdFromBytes(byte[] bArr) {
            boolean z;
            ByteOrder byteOrder;
            long j;
            int i;
            int i2;
            int i3;
            long j2;
            long j3;
            int i4;
            long j4;
            bArr.getClass();
            if (bArr.length < ElfBuildIdReader.ELF32_HEADER_BYTES) {
                return new ParseResult(null, ElfBuildIdReader.ELF32_HEADER_BYTES);
            }
            int length = ElfBuildIdReader.ELF_MAGIC.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (bArr[i5] != ElfBuildIdReader.ELF_MAGIC[i5]) {
                    return ParseResult.NOT_FOUND;
                }
            }
            int i6 = 4;
            int i7 = bArr[4] & 255;
            if (i7 == 1) {
                z = false;
            } else {
                if (i7 != 2) {
                    return ParseResult.NOT_FOUND;
                }
                if (bArr.length < 64) {
                    return new ParseResult(null, 64);
                }
                z = true;
            }
            int i8 = bArr[5] & 255;
            if (i8 == 1) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else {
                if (i8 != 2) {
                    return ParseResult.NOT_FOUND;
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(byteOrder);
            if (z) {
                j = byteBufferOrder.getLong(32);
                i3 = byteBufferOrder.getShort(54) & 65535;
                i2 = ElfBuildIdReader.ELF64_PHDR_MIN_BYTES;
                i = 65535 & byteBufferOrder.getShort(ElfBuildIdReader.ELF64_PHDR_MIN_BYTES);
            } else {
                j = ((long) byteBufferOrder.getInt(28)) & KeyboardMap.kValueMask;
                int i9 = byteBufferOrder.getShort(42) & 65535;
                i = 65535 & byteBufferOrder.getShort(44);
                i2 = 32;
                i3 = i9;
            }
            if (j <= 0 || i3 < i2 || i <= 0) {
                return ParseResult.NOT_FOUND;
            }
            long j5 = i3;
            long j6 = ((long) i) * j5;
            if (j > Long.MAX_VALUE - j6) {
                return ParseResult.NOT_FOUND;
            }
            long j7 = j6 + j;
            boolean z2 = z;
            if (j7 > bArr.length) {
                return new ParseResult(null, saturateToInt(j7));
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < i) {
                long j8 = (((long) i10) * j5) + j;
                if (j8 > 2147483647L) {
                    return ParseResult.NOT_FOUND;
                }
                int i12 = (int) j8;
                if (byteBufferOrder.getInt(i12) != i6) {
                    i4 = i;
                    j4 = j;
                    j5 = j5;
                } else {
                    if (z2) {
                        j2 = byteBufferOrder.getLong(i12 + 8);
                        j3 = byteBufferOrder.getLong(i12 + 32);
                    } else {
                        j2 = ((long) byteBufferOrder.getInt(i12 + 4)) & KeyboardMap.kValueMask;
                        j3 = ((long) byteBufferOrder.getInt(i12 + 16)) & KeyboardMap.kValueMask;
                    }
                    if (j2 < 0 || j3 <= 0 || j2 > Long.MAX_VALUE - j3) {
                        i4 = i;
                        j4 = j;
                    } else {
                        long j9 = j2 + j3;
                        i4 = i;
                        j4 = j;
                        if (j9 > bArr.length) {
                            int iSaturateToInt = saturateToInt(j9);
                            if (i11 == 0 || iSaturateToInt < i11) {
                                i11 = iSaturateToInt;
                            }
                        } else {
                            String strFindGnuBuildIdInBuffer = findGnuBuildIdInBuffer(byteBufferOrder, (int) j2, (int) j3);
                            if (strFindGnuBuildIdInBuffer != null) {
                                return new ParseResult(strFindGnuBuildIdInBuffer, 0);
                            }
                        }
                    }
                }
                i10++;
                j5 = j5;
                i = i4;
                j = j4;
                i6 = 4;
            }
            return i11 == 0 ? ParseResult.NOT_FOUND : new ParseResult(null, i11);
        }

        public final String readBuildIdFromSource(StreamSource streamSource) throws IOException {
            streamSource.getClass();
            int i = 4096;
            while (true) {
                InputStream inputStreamOpen = streamSource.open();
                try {
                    byte[] prefix = ElfBuildIdReader.Companion.readPrefix(inputStreamOpen, i);
                    AbstractC3062yw.m11776e(inputStreamOpen, null);
                    ParseResult buildIdFromBytes = readBuildIdFromBytes(prefix);
                    String str = buildIdFromBytes.buildId;
                    if (str != null) {
                        return str;
                    }
                    int i2 = buildIdFromBytes.bytesNeeded;
                    if (i2 <= prefix.length || prefix.length < i) {
                        return null;
                    }
                    if (i2 > 262144) {
                        Log.w("FLTFirebaseCrashlytics", "The ELF build ID of libapp.so lies beyond the first 262144 bytes; Crashlytics may not match symbols for this build.");
                        return null;
                    }
                    i = i2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3062yw.m11776e(inputStreamOpen, th);
                        throw th2;
                    }
                }
            }
        }

        private Companion() {
        }
    }
}
