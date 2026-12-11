package p000;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p008j$.util.DesugarTimeZone;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nu0 {

    /* JADX INFO: renamed from: D */
    public static final String[] f11360D;

    /* JADX INFO: renamed from: E */
    public static final int[] f11361E;

    /* JADX INFO: renamed from: F */
    public static final byte[] f11362F;

    /* JADX INFO: renamed from: G */
    public static final ku0 f11363G;

    /* JADX INFO: renamed from: H */
    public static final ku0[][] f11364H;

    /* JADX INFO: renamed from: I */
    public static final ku0[] f11365I;

    /* JADX INFO: renamed from: J */
    public static final HashMap[] f11366J;

    /* JADX INFO: renamed from: K */
    public static final HashMap[] f11367K;

    /* JADX INFO: renamed from: L */
    public static final Set f11368L;

    /* JADX INFO: renamed from: M */
    public static final HashMap f11369M;

    /* JADX INFO: renamed from: N */
    public static final Charset f11370N;

    /* JADX INFO: renamed from: O */
    public static final byte[] f11371O;

    /* JADX INFO: renamed from: P */
    public static final byte[] f11372P;

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f11388a;

    /* JADX INFO: renamed from: b */
    public int f11389b;

    /* JADX INFO: renamed from: c */
    public final HashMap[] f11390c;

    /* JADX INFO: renamed from: d */
    public final HashSet f11391d;

    /* JADX INFO: renamed from: e */
    public ByteOrder f11392e;

    /* JADX INFO: renamed from: f */
    public boolean f11393f;

    /* JADX INFO: renamed from: g */
    public int f11394g;

    /* JADX INFO: renamed from: h */
    public int f11395h;

    /* JADX INFO: renamed from: i */
    public int f11396i;

    /* JADX INFO: renamed from: j */
    public int f11397j;

    /* JADX INFO: renamed from: k */
    public ju0 f11398k;

    /* JADX INFO: renamed from: l */
    public static final boolean f11373l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m */
    public static final List f11374m = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: n */
    public static final List f11375n = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: o */
    public static final int[] f11376o = {8, 8, 8};

    /* JADX INFO: renamed from: p */
    public static final int[] f11377p = {8};

    /* JADX INFO: renamed from: q */
    public static final byte[] f11378q = {-1, -40, -1};

    /* JADX INFO: renamed from: r */
    public static final byte[] f11379r = {102, 116, 121, 112};

    /* JADX INFO: renamed from: s */
    public static final byte[] f11380s = {109, 105, 102, 49};

    /* JADX INFO: renamed from: t */
    public static final byte[] f11381t = {104, 101, 105, 99};

    /* JADX INFO: renamed from: u */
    public static final byte[] f11382u = {97, 118, 105, 102};

    /* JADX INFO: renamed from: v */
    public static final byte[] f11383v = {97, 118, 105, 115};

    /* JADX INFO: renamed from: w */
    public static final byte[] f11384w = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: x */
    public static final byte[] f11385x = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: y */
    public static final byte[] f11386y = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: z */
    public static final byte[] f11387z = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: A */
    public static final byte[] f11357A = {82, 73, 70, 70};

    /* JADX INFO: renamed from: B */
    public static final byte[] f11358B = {87, 69, 66, 80};

    /* JADX INFO: renamed from: C */
    public static final byte[] f11359C = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f11360D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f11361E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f11362F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ku0[] ku0VarArr = {new ku0("NewSubfileType", 254, 4), new ku0("SubfileType", 255, 4), new ku0("ImageWidth", 256, 3, 4), new ku0("ImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new ku0("BitsPerSample", 258, 3), new ku0("Compression", 259, 3), new ku0("PhotometricInterpretation", 262, 3), new ku0("ImageDescription", 270, 2), new ku0("Make", 271, 2), new ku0("Model", 272, 2), new ku0("StripOffsets", 273, 3, 4), new ku0("Orientation", 274, 3), new ku0("SamplesPerPixel", 277, 3), new ku0("RowsPerStrip", 278, 3, 4), new ku0("StripByteCounts", 279, 3, 4), new ku0("XResolution", 282, 5), new ku0("YResolution", 283, 5), new ku0("PlanarConfiguration", 284, 3), new ku0("ResolutionUnit", 296, 3), new ku0("TransferFunction", 301, 3), new ku0("Software", 305, 2), new ku0("DateTime", 306, 2), new ku0("Artist", 315, 2), new ku0("WhitePoint", 318, 5), new ku0("PrimaryChromaticities", 319, 5), new ku0("SubIFDPointer", 330, 4), new ku0("JPEGInterchangeFormat", 513, 4), new ku0("JPEGInterchangeFormatLength", 514, 4), new ku0("YCbCrCoefficients", 529, 5), new ku0("YCbCrSubSampling", 530, 3), new ku0("YCbCrPositioning", 531, 3), new ku0("ReferenceBlackWhite", 532, 5), new ku0("Copyright", 33432, 2), new ku0("ExifIFDPointer", 34665, 4), new ku0("GPSInfoIFDPointer", 34853, 4), new ku0("SensorTopBorder", 4, 4), new ku0("SensorLeftBorder", 5, 4), new ku0("SensorBottomBorder", 6, 4), new ku0("SensorRightBorder", 7, 4), new ku0("ISO", 23, 3), new ku0("JpgFromRaw", 46, 7), new ku0("Xmp", 700, 1)};
        ku0[] ku0VarArr2 = {new ku0("ExposureTime", 33434, 5), new ku0("FNumber", 33437, 5), new ku0("ExposureProgram", 34850, 3), new ku0("SpectralSensitivity", 34852, 2), new ku0("PhotographicSensitivity", 34855, 3), new ku0("OECF", 34856, 7), new ku0("SensitivityType", 34864, 3), new ku0("StandardOutputSensitivity", 34865, 4), new ku0("RecommendedExposureIndex", 34866, 4), new ku0("ISOSpeed", 34867, 4), new ku0("ISOSpeedLatitudeyyy", 34868, 4), new ku0("ISOSpeedLatitudezzz", 34869, 4), new ku0("ExifVersion", 36864, 2), new ku0("DateTimeOriginal", 36867, 2), new ku0("DateTimeDigitized", 36868, 2), new ku0("OffsetTime", 36880, 2), new ku0("OffsetTimeOriginal", 36881, 2), new ku0("OffsetTimeDigitized", 36882, 2), new ku0("ComponentsConfiguration", 37121, 7), new ku0("CompressedBitsPerPixel", 37122, 5), new ku0("ShutterSpeedValue", 37377, 10), new ku0("ApertureValue", 37378, 5), new ku0("BrightnessValue", 37379, 10), new ku0("ExposureBiasValue", 37380, 10), new ku0("MaxApertureValue", 37381, 5), new ku0("SubjectDistance", 37382, 5), new ku0("MeteringMode", 37383, 3), new ku0("LightSource", 37384, 3), new ku0("Flash", 37385, 3), new ku0("FocalLength", 37386, 5), new ku0("SubjectArea", 37396, 3), new ku0("MakerNote", 37500, 7), new ku0("UserComment", 37510, 7), new ku0("SubSecTime", 37520, 2), new ku0("SubSecTimeOriginal", 37521, 2), new ku0("SubSecTimeDigitized", 37522, 2), new ku0("FlashpixVersion", 40960, 7), new ku0("ColorSpace", 40961, 3), new ku0("PixelXDimension", 40962, 3, 4), new ku0("PixelYDimension", 40963, 3, 4), new ku0("RelatedSoundFile", 40964, 2), new ku0("InteroperabilityIFDPointer", 40965, 4), new ku0("FlashEnergy", 41483, 5), new ku0("SpatialFrequencyResponse", 41484, 7), new ku0("FocalPlaneXResolution", 41486, 5), new ku0("FocalPlaneYResolution", 41487, 5), new ku0("FocalPlaneResolutionUnit", 41488, 3), new ku0("SubjectLocation", 41492, 3), new ku0("ExposureIndex", 41493, 5), new ku0("SensingMethod", 41495, 3), new ku0("FileSource", 41728, 7), new ku0("SceneType", 41729, 7), new ku0("CFAPattern", 41730, 7), new ku0("CustomRendered", 41985, 3), new ku0("ExposureMode", 41986, 3), new ku0("WhiteBalance", 41987, 3), new ku0("DigitalZoomRatio", 41988, 5), new ku0("FocalLengthIn35mmFilm", 41989, 3), new ku0("SceneCaptureType", 41990, 3), new ku0("GainControl", 41991, 3), new ku0("Contrast", 41992, 3), new ku0("Saturation", 41993, 3), new ku0("Sharpness", 41994, 3), new ku0("DeviceSettingDescription", 41995, 7), new ku0("SubjectDistanceRange", 41996, 3), new ku0("ImageUniqueID", 42016, 2), new ku0("CameraOwnerName", 42032, 2), new ku0("BodySerialNumber", 42033, 2), new ku0("LensSpecification", 42034, 5), new ku0("LensMake", 42035, 2), new ku0("LensModel", 42036, 2), new ku0("Gamma", 42240, 5), new ku0("DNGVersion", 50706, 1), new ku0("DefaultCropSize", 50720, 3, 4)};
        ku0[] ku0VarArr3 = {new ku0("GPSVersionID", 0, 1), new ku0("GPSLatitudeRef", 1, 2), new ku0("GPSLatitude", 2, 5, 10), new ku0("GPSLongitudeRef", 3, 2), new ku0("GPSLongitude", 4, 5, 10), new ku0("GPSAltitudeRef", 5, 1), new ku0("GPSAltitude", 6, 5), new ku0("GPSTimeStamp", 7, 5), new ku0("GPSSatellites", 8, 2), new ku0("GPSStatus", 9, 2), new ku0("GPSMeasureMode", 10, 2), new ku0("GPSDOP", 11, 5), new ku0("GPSSpeedRef", 12, 2), new ku0("GPSSpeed", 13, 5), new ku0("GPSTrackRef", 14, 2), new ku0("GPSTrack", 15, 5), new ku0("GPSImgDirectionRef", 16, 2), new ku0("GPSImgDirection", 17, 5), new ku0("GPSMapDatum", 18, 2), new ku0("GPSDestLatitudeRef", 19, 2), new ku0("GPSDestLatitude", 20, 5), new ku0("GPSDestLongitudeRef", 21, 2), new ku0("GPSDestLongitude", 22, 5), new ku0("GPSDestBearingRef", 23, 2), new ku0("GPSDestBearing", 24, 5), new ku0("GPSDestDistanceRef", 25, 2), new ku0("GPSDestDistance", 26, 5), new ku0("GPSProcessingMethod", 27, 7), new ku0("GPSAreaInformation", 28, 7), new ku0("GPSDateStamp", 29, 2), new ku0("GPSDifferential", 30, 3), new ku0("GPSHPositioningError", 31, 5)};
        ku0[] ku0VarArr4 = {new ku0("InteroperabilityIndex", 1, 2)};
        ku0[] ku0VarArr5 = {new ku0("NewSubfileType", 254, 4), new ku0("SubfileType", 255, 4), new ku0("ThumbnailImageWidth", 256, 3, 4), new ku0("ThumbnailImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new ku0("BitsPerSample", 258, 3), new ku0("Compression", 259, 3), new ku0("PhotometricInterpretation", 262, 3), new ku0("ImageDescription", 270, 2), new ku0("Make", 271, 2), new ku0("Model", 272, 2), new ku0("StripOffsets", 273, 3, 4), new ku0("ThumbnailOrientation", 274, 3), new ku0("SamplesPerPixel", 277, 3), new ku0("RowsPerStrip", 278, 3, 4), new ku0("StripByteCounts", 279, 3, 4), new ku0("XResolution", 282, 5), new ku0("YResolution", 283, 5), new ku0("PlanarConfiguration", 284, 3), new ku0("ResolutionUnit", 296, 3), new ku0("TransferFunction", 301, 3), new ku0("Software", 305, 2), new ku0("DateTime", 306, 2), new ku0("Artist", 315, 2), new ku0("WhitePoint", 318, 5), new ku0("PrimaryChromaticities", 319, 5), new ku0("SubIFDPointer", 330, 4), new ku0("JPEGInterchangeFormat", 513, 4), new ku0("JPEGInterchangeFormatLength", 514, 4), new ku0("YCbCrCoefficients", 529, 5), new ku0("YCbCrSubSampling", 530, 3), new ku0("YCbCrPositioning", 531, 3), new ku0("ReferenceBlackWhite", 532, 5), new ku0("Copyright", 33432, 2), new ku0("ExifIFDPointer", 34665, 4), new ku0("GPSInfoIFDPointer", 34853, 4), new ku0("DNGVersion", 50706, 1), new ku0("DefaultCropSize", 50720, 3, 4)};
        f11363G = new ku0("StripOffsets", 273, 3);
        f11364H = new ku0[][]{ku0VarArr, ku0VarArr2, ku0VarArr3, ku0VarArr4, ku0VarArr5, ku0VarArr, new ku0[]{new ku0("ThumbnailImage", 256, 7), new ku0("CameraSettingsIFDPointer", 8224, 4), new ku0("ImageProcessingIFDPointer", 8256, 4)}, new ku0[]{new ku0("PreviewImageStart", TsExtractor.TS_STREAM_TYPE_AIT, 4), new ku0("PreviewImageLength", 258, 4)}, new ku0[]{new ku0("AspectFrame", 4371, 3)}, new ku0[]{new ku0("ColorSpace", 55, 3)}};
        f11365I = new ku0[]{new ku0("SubIFDPointer", 330, 4), new ku0("ExifIFDPointer", 34665, 4), new ku0("GPSInfoIFDPointer", 34853, 4), new ku0("InteroperabilityIFDPointer", 40965, 4), new ku0("CameraSettingsIFDPointer", 8224, 1), new ku0("ImageProcessingIFDPointer", 8256, 1)};
        f11366J = new HashMap[10];
        f11367K = new HashMap[10];
        f11368L = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f11369M = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f11370N = charsetForName;
        f11371O = "Exif\u0000\u0000".getBytes(charsetForName);
        f11372P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ku0[][] ku0VarArr6 = f11364H;
            if (i >= ku0VarArr6.length) {
                HashMap map = f11369M;
                ku0[] ku0VarArr7 = f11365I;
                map.put(Integer.valueOf(ku0VarArr7[0].f9459a), 5);
                map.put(Integer.valueOf(ku0VarArr7[1].f9459a), 1);
                map.put(Integer.valueOf(ku0VarArr7[2].f9459a), 2);
                map.put(Integer.valueOf(ku0VarArr7[3].f9459a), 3);
                map.put(Integer.valueOf(ku0VarArr7[4].f9459a), 7);
                map.put(Integer.valueOf(ku0VarArr7[5].f9459a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f11366J[i] = new HashMap();
            f11367K[i] = new HashMap();
            for (ku0 ku0Var : ku0VarArr6[i]) {
                f11366J[i].put(Integer.valueOf(ku0Var.f9459a), ku0Var);
                f11367K[i].put(ku0Var.f9460b, ku0Var);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ad A[Catch: all -> 0x002e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x002e, blocks: (B:3:0x001f, B:5:0x0022, B:12:0x0037, B:18:0x0054, B:25:0x0067, B:31:0x007a, B:28:0x006f, B:29:0x0073, B:30:0x0077, B:32:0x0084, B:34:0x008d, B:36:0x0093, B:38:0x0099, B:40:0x009f, B:45:0x00ad), top: B:55:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public nu0(ByteArrayInputStream byteArrayInputStream) {
        ku0[][] ku0VarArr = f11364H;
        this.f11390c = new HashMap[ku0VarArr.length];
        this.f11391d = new HashSet(ku0VarArr.length);
        this.f11392e = ByteOrder.BIG_ENDIAN;
        boolean z = f11373l;
        this.f11388a = null;
        for (int i = 0; i < ku0VarArr.length; i++) {
            try {
                try {
                    this.f11390c[i] = new HashMap();
                } catch (Throwable th) {
                    m7844a();
                    if (z) {
                        m7859p();
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                if (z) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m7844a();
                if (!z) {
                    return;
                }
            } catch (UnsupportedOperationException e2) {
                e = e2;
                if (z) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m7844a();
                if (!z) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(byteArrayInputStream, 5000);
        int iM7849f = m7849f(bufferedInputStream);
        this.f11389b = iM7849f;
        if (iM7849f == 4 || iM7849f == 9 || iM7849f == 13 || iM7849f == 14) {
            iu0 iu0Var = new iu0(bufferedInputStream);
            int i2 = this.f11389b;
            if (i2 == 4) {
                m7848e(iu0Var, 0, 0);
            } else if (i2 == 13) {
                m7851h(iu0Var);
            } else if (i2 == 9) {
                m7852i(iu0Var);
            } else if (i2 == 14) {
                m7855l(iu0Var);
            }
        } else {
            mu0 mu0Var = new mu0(bufferedInputStream);
            int i3 = this.f11389b;
            if (i3 == 12 || i3 == 15) {
                m7847d(mu0Var, i3);
            } else if (i3 == 7) {
                m7850g(mu0Var);
            } else if (i3 == 10) {
                m7854k(mu0Var);
            } else {
                m7853j(mu0Var);
            }
            mu0Var.m7569i(this.f11394g);
            m7863u(mu0Var);
        }
        m7844a();
        if (!z) {
            return;
        }
        m7859p();
    }

    /* JADX INFO: renamed from: q */
    public static ByteOrder m7843q(iu0 iu0Var) throws IOException {
        short s = iu0Var.readShort();
        boolean z = f11373l;
        if (s == 18761) {
            if (z) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            qg1.m9200h(Integer.toHexString(s), "Invalid byte order: ");
            return null;
        }
        if (z) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public final void m7844a() {
        String strM7845b = m7845b("DateTimeOriginal");
        HashMap[] mapArr = this.f11390c;
        if (strM7845b != null && m7845b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strM7845b.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(f11370N);
            map.put("DateTime", new ju0(bytes, 2, bytes.length));
        }
        if (m7845b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", ju0.m6583a(0L, this.f11392e));
        }
        if (m7845b("ImageLength") == null) {
            mapArr[0].put("ImageLength", ju0.m6583a(0L, this.f11392e));
        }
        if (m7845b("Orientation") == null) {
            mapArr[0].put("Orientation", ju0.m6583a(0L, this.f11392e));
        }
        if (m7845b("LightSource") == null) {
            mapArr[1].put("LightSource", ju0.m6583a(0L, this.f11392e));
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m7845b(String str) {
        ju0 ju0VarM7846c = m7846c(str);
        if (ju0VarM7846c != null) {
            int i = ju0VarM7846c.f8704a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                lu0[] lu0VarArr = (lu0[]) ju0VarM7846c.m6589g(this.f11392e);
                if (lu0VarArr == null || lu0VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(lu0VarArr));
                    return null;
                }
                lu0 lu0Var = lu0VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (lu0Var.f10182a / lu0Var.f10183b));
                lu0 lu0Var2 = lu0VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (lu0Var2.f10182a / lu0Var2.f10183b));
                lu0 lu0Var3 = lu0VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (lu0Var3.f10182a / lu0Var3.f10183b)));
            }
            boolean zContains = f11368L.contains(str);
            ByteOrder byteOrder = this.f11392e;
            if (!zContains) {
                return ju0VarM7846c.m6588f(byteOrder);
            }
            try {
                return Double.toString(ju0VarM7846c.m6586d(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final ju0 m7846c(String str) {
        ju0 ju0Var;
        int i;
        ju0 ju0Var2;
        if ("ISOSpeedRatings".equals(str)) {
            if (f11373l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.f11389b) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (ju0Var2 = this.f11398k) != null)) {
            return ju0Var2;
        }
        for (int i2 = 0; i2 < f11364H.length; i2++) {
            ju0 ju0Var3 = (ju0) this.f11390c[i2].get(str);
            if (ju0Var3 != null) {
                return ju0Var3;
            }
        }
        if (!"Xmp".equals(str) || (ju0Var = this.f11398k) == null) {
            return null;
        }
        return ju0Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m7847d(mu0 mu0Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            a34.m138k("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i == 15 && i3 < 31) {
            a34.m138k("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new hu0(mu0Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f11390c;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", ju0.m6585c(Integer.parseInt(strExtractMetadata), this.f11392e));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", ju0.m6585c(Integer.parseInt(strExtractMetadata3), this.f11392e));
                }
                if (strExtractMetadata2 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata2);
                    if (i4 == 90) {
                        i2 = 6;
                    } else if (i4 != 180) {
                        i2 = i4 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", ju0.m6585c(i2, this.f11392e));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    mu0Var.m7569i(i5);
                    byte[] bArr = new byte[6];
                    mu0Var.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, f11371O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    mu0Var.readFully(bArr2);
                    this.f11394g = i7;
                    m7860r(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata8);
                    int i10 = Integer.parseInt(strExtractMetadata9);
                    long j = i9;
                    mu0Var.m7569i(j);
                    byte[] bArr3 = new byte[i10];
                    mu0Var.readFully(bArr3);
                    this.f11398k = new ju0(j, bArr3, 1, i10);
                }
                if (f11373l) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                    throw th;
                } catch (IOException unused2) {
                    throw th;
                }
            }
        } catch (RuntimeException e) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158 A[LOOP:0: B:10:0x0034->B:55:0x0158, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x015f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: e */
    public final void m7848e(p000.iu0 r23, int r24, int r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nu0.m7848e(iu0, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:147:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:151:0x01b1  */
    /* JADX INFO: renamed from: f */
    public final int m7849f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        iu0 iu0Var;
        int i2;
        iu0 iu0Var2;
        int i3;
        int i4;
        int i5;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i6 = 0;
        while (true) {
            byte[] bArr2 = f11378q;
            if (i6 >= bArr2.length) {
                return 4;
            }
            if (bArr[i6] != bArr2[i6]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i7 = 0; i7 < bytes.length; i7++) {
                    if (bArr[i7] != bytes[i7]) {
                        iu0 iu0Var3 = null;
                        int i8 = 1;
                        try {
                            iu0Var = new iu0(bArr);
                            try {
                                try {
                                    long j2 = iu0Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    iu0Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, f11379r)) {
                                        if (j2 == 1) {
                                            j2 = iu0Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                            iu0Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            iu0Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        iu0Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, f11380s)) {
                                                                    z = true;
                                                                } else if (Arrays.equals(bArr4, f11381t)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, f11382u) || Arrays.equals(bArr4, f11383v)) {
                                                                    z3 = true;
                                                                }
                                                                if (!z) {
                                                                    continue;
                                                                } else if (z2) {
                                                                    iu0Var.close();
                                                                    i2 = 12;
                                                                } else if (z3) {
                                                                    iu0Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (f11373l) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (iu0Var != null) {
                                                                    iu0Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        iu0Var.close();
                                                        i2 = i;
                                                    }
                                                } else {
                                                    i = 0;
                                                }
                                                iu0Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        iu0Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                iu0Var3 = iu0Var;
                                if (iu0Var3 != null) {
                                    iu0Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            iu0Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (iu0Var3 != null) {
                                iu0Var3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            iu0Var2 = new iu0(bArr);
                            try {
                                ByteOrder byteOrderM7843q = m7843q(iu0Var2);
                                this.f11392e = byteOrderM7843q;
                                iu0Var2.f7532c = byteOrderM7843q;
                                short s = iu0Var2.readShort();
                                i3 = (s == 20306 || s == 21330) ? 1 : i;
                                iu0Var2.close();
                            } catch (Exception unused2) {
                                if (iu0Var2 != null) {
                                    iu0Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                iu0Var3 = iu0Var2;
                                if (iu0Var3 != null) {
                                    iu0Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            iu0Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            iu0 iu0Var4 = new iu0(bArr);
                            try {
                                ByteOrder byteOrderM7843q2 = m7843q(iu0Var4);
                                this.f11392e = byteOrderM7843q2;
                                iu0Var4.f7532c = byteOrderM7843q2;
                                i4 = iu0Var4.readShort() == 85 ? 1 : i;
                                iu0Var4.close();
                            } catch (Exception unused4) {
                                iu0Var3 = iu0Var4;
                                if (iu0Var3 != null) {
                                    iu0Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                iu0Var3 = iu0Var4;
                                if (iu0Var3 != null) {
                                    iu0Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i9 = i;
                        while (true) {
                            byte[] bArr5 = f11386y;
                            if (i9 >= bArr5.length) {
                                i5 = 1;
                                break;
                            }
                            if (bArr[i9] != bArr5[i9]) {
                                i5 = i;
                                break;
                            }
                            i9++;
                        }
                        if (i5 != 0) {
                            return 13;
                        }
                        int i10 = i;
                        while (true) {
                            byte[] bArr6 = f11357A;
                            if (i10 >= bArr6.length) {
                                int i11 = i;
                                while (true) {
                                    byte[] bArr7 = f11358B;
                                    if (i11 >= bArr7.length) {
                                        break;
                                    }
                                    if (bArr[bArr6.length + i11 + 4] != bArr7[i11]) {
                                        break;
                                    }
                                    i11++;
                                }
                                if (i8 != 0) {
                                    return 14;
                                }
                                return i;
                            }
                            if (bArr[i10] != bArr6[i10]) {
                                break;
                            }
                            i10++;
                        }
                        i8 = i;
                        if (i8 != 0) {
                            return 14;
                        }
                        return i;
                    }
                }
                return 9;
            }
            i6++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7850g(mu0 mu0Var) throws IOException {
        int i;
        int i2;
        m7853j(mu0Var);
        HashMap[] mapArr = this.f11390c;
        ju0 ju0Var = (ju0) mapArr[1].get("MakerNote");
        if (ju0Var != null) {
            mu0 mu0Var2 = new mu0(ju0Var.f8707d);
            mu0Var2.f7532c = this.f11392e;
            byte[] bArr = f11384w;
            byte[] bArr2 = new byte[bArr.length];
            mu0Var2.readFully(bArr2);
            mu0Var2.m7569i(0L);
            byte[] bArr3 = f11385x;
            byte[] bArr4 = new byte[bArr3.length];
            mu0Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                mu0Var2.m7569i(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                mu0Var2.m7569i(12L);
            }
            m7861s(mu0Var2, 6);
            ju0 ju0Var2 = (ju0) mapArr[7].get("PreviewImageStart");
            ju0 ju0Var3 = (ju0) mapArr[7].get("PreviewImageLength");
            if (ju0Var2 != null && ju0Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", ju0Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", ju0Var3);
            }
            ju0 ju0Var4 = (ju0) mapArr[8].get("AspectFrame");
            if (ju0Var4 != null) {
                int[] iArr = (int[]) ju0Var4.m6589g(this.f11392e);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                ju0 ju0VarM6585c = ju0.m6585c(i5, this.f11392e);
                ju0 ju0VarM6585c2 = ju0.m6585c(i6, this.f11392e);
                mapArr[0].put("ImageWidth", ju0VarM6585c);
                mapArr[0].put("ImageLength", ju0VarM6585c2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m7851h(iu0 iu0Var) throws IOException {
        if (f11373l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + iu0Var);
        }
        iu0Var.f7532c = ByteOrder.BIG_ENDIAN;
        int i = iu0Var.f7531b;
        iu0Var.m5750b(f11386y.length);
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (z && z2) {
                return;
            }
            try {
                int i2 = iu0Var.readInt();
                int i3 = iu0Var.readInt();
                int i4 = iu0Var.f7531b;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z) {
                    this.f11394g = i6;
                    byte[] bArr = new byte[i2];
                    iu0Var.readFully(bArr);
                    int i7 = iu0Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    m7860r(0, bArr);
                    m7866x();
                    m7863u(new iu0(bArr));
                    z = true;
                } else if (i3 == 1767135348 && !z2) {
                    byte[] bArr2 = f11387z;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        iu0Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = iu0Var.f7531b - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            iu0Var.readFully(bArr4);
                            this.f11398k = new ju0(i8, bArr4, 1, i9);
                            z2 = true;
                        }
                    }
                }
                iu0Var.m5750b(i5 - iu0Var.f7531b);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7852i(iu0 iu0Var) throws IOException {
        boolean z = f11373l;
        if (z) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + iu0Var);
        }
        iu0Var.m5750b(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        iu0Var.readFully(bArr);
        iu0Var.readFully(bArr2);
        iu0Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        iu0Var.m5750b(i - iu0Var.f7531b);
        iu0Var.readFully(bArr4);
        m7848e(new iu0(bArr4), i, 5);
        iu0Var.m5750b(i3 - iu0Var.f7531b);
        iu0Var.f7532c = ByteOrder.BIG_ENDIAN;
        int i4 = iu0Var.readInt();
        if (z) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = iu0Var.readUnsignedShort();
            int unsignedShort2 = iu0Var.readUnsignedShort();
            if (unsignedShort == f11363G.f9459a) {
                short s = iu0Var.readShort();
                short s2 = iu0Var.readShort();
                ju0 ju0VarM6585c = ju0.m6585c(s, this.f11392e);
                ju0 ju0VarM6585c2 = ju0.m6585c(s2, this.f11392e);
                HashMap[] mapArr = this.f11390c;
                mapArr[0].put("ImageLength", ju0VarM6585c);
                mapArr[0].put("ImageWidth", ju0VarM6585c2);
                if (z) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            iu0Var.m5750b(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7853j(mu0 mu0Var) throws IOException {
        m7858o(mu0Var);
        m7861s(mu0Var, 0);
        m7865w(mu0Var, 0);
        m7865w(mu0Var, 5);
        m7865w(mu0Var, 4);
        m7866x();
        if (this.f11389b == 8) {
            HashMap[] mapArr = this.f11390c;
            ju0 ju0Var = (ju0) mapArr[1].get("MakerNote");
            if (ju0Var != null) {
                mu0 mu0Var2 = new mu0(ju0Var.f8707d);
                mu0Var2.f7532c = this.f11392e;
                mu0Var2.m5750b(6);
                m7861s(mu0Var2, 9);
                ju0 ju0Var2 = (ju0) mapArr[9].get("ColorSpace");
                if (ju0Var2 != null) {
                    mapArr[1].put("ColorSpace", ju0Var2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7854k(mu0 mu0Var) throws IOException {
        if (f11373l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + mu0Var);
        }
        m7853j(mu0Var);
        HashMap[] mapArr = this.f11390c;
        ju0 ju0Var = (ju0) mapArr[0].get("JpgFromRaw");
        if (ju0Var != null) {
            m7848e(new iu0(ju0Var.f8707d), (int) ju0Var.f8706c, 5);
        }
        ju0 ju0Var2 = (ju0) mapArr[0].get("ISO");
        ju0 ju0Var3 = (ju0) mapArr[1].get("PhotographicSensitivity");
        if (ju0Var2 == null || ju0Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", ju0Var2);
    }

    /* JADX INFO: renamed from: l */
    public final void m7855l(iu0 iu0Var) throws IOException {
        if (f11373l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + iu0Var);
        }
        iu0Var.f7532c = ByteOrder.LITTLE_ENDIAN;
        iu0Var.m5750b(f11357A.length);
        int i = iu0Var.readInt() + 8;
        byte[] bArr = f11358B;
        iu0Var.m5750b(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                iu0Var.readFully(bArr2);
                int i2 = iu0Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(f11359C, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    iu0Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f11371O;
                    if (jd1.m6421b0(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.f11394g = i3;
                    m7860r(0, bArrCopyOfRange);
                    m7863u(new iu0(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iu0Var.m5750b(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7856m(iu0 iu0Var, HashMap map) throws IOException {
        ju0 ju0Var = (ju0) map.get("JPEGInterchangeFormat");
        ju0 ju0Var2 = (ju0) map.get("JPEGInterchangeFormatLength");
        if (ju0Var == null || ju0Var2 == null) {
            return;
        }
        int iM6587e = ju0Var.m6587e(this.f11392e);
        int iM6587e2 = ju0Var2.m6587e(this.f11392e);
        if (this.f11389b == 7) {
            iM6587e += this.f11395h;
        }
        if (iM6587e > 0 && iM6587e2 > 0 && this.f11388a == null) {
            iu0Var.m5750b(iM6587e);
            iu0Var.readFully(new byte[iM6587e2]);
        }
        if (f11373l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM6587e + ", length: " + iM6587e2);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m7857n(HashMap map) {
        ju0 ju0Var = (ju0) map.get("ImageLength");
        ju0 ju0Var2 = (ju0) map.get("ImageWidth");
        if (ju0Var == null || ju0Var2 == null) {
            return false;
        }
        return ju0Var.m6587e(this.f11392e) <= 512 && ju0Var2.m6587e(this.f11392e) <= 512;
    }

    /* JADX INFO: renamed from: o */
    public final void m7858o(mu0 mu0Var) throws IOException {
        ByteOrder byteOrderM7843q = m7843q(mu0Var);
        this.f11392e = byteOrderM7843q;
        mu0Var.f7532c = byteOrderM7843q;
        int unsignedShort = mu0Var.readUnsignedShort();
        int i = this.f11389b;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            qg1.m9200h(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = mu0Var.readInt();
        if (i2 < 8) {
            gu0.m4318i(n32.m7629e(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            mu0Var.m5750b(i3);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7859p() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f11390c;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbM7639o = n32.m7639o(i, "The size of tag group[", "]: ");
            sbM7639o.append(mapArr[i].size());
            Log.d("ExifInterface", sbM7639o.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                ju0 ju0Var = (ju0) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + ju0Var.toString() + ", tagValue: '" + ju0Var.m6588f(this.f11392e) + "'");
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m7860r(int i, byte[] bArr) throws IOException {
        mu0 mu0Var = new mu0(bArr);
        m7858o(mu0Var);
        m7861s(mu0Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0301  */
    /* JADX WARN: Code duplicated, block: B:148:0x032b  */
    /* JADX WARN: Code duplicated, block: B:175:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    /* JADX INFO: renamed from: s */
    public final void m7861s(mu0 mu0Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strM1372k;
        int i3;
        int i4 = mu0Var.f7531b;
        int i5 = mu0Var.f7534e;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.f11391d;
        hashSet2.add(numValueOf);
        short s = mu0Var.readShort();
        boolean z2 = f11373l;
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s));
        }
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (true) {
            mapArr = this.f11390c;
            if (s2 >= s) {
                break;
            }
            int unsignedShort2 = mu0Var.readUnsignedShort();
            int unsignedShort3 = mu0Var.readUnsignedShort();
            int i6 = mu0Var.readInt();
            long j6 = ((long) mu0Var.f7531b) + 4;
            short s3 = s;
            ku0 ku0Var = (ku0) f11366J[i].get(Integer.valueOf(unsignedShort2));
            if (z2) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), ku0Var != null ? ku0Var.f9460b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (ku0Var != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f11361E;
                    if (unsignedShort3 < iArr.length) {
                        int i7 = ku0Var.f9461c;
                        if (i7 == 7 || unsignedShort3 == 7 || i7 == unsignedShort3 || (i2 = ku0Var.f9462d) == unsignedShort3 || (((i7 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i7 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i7 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i7;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z2 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                        } else if (z2 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f11360D[unsignedShort3] + ") is unexpected for tag: " + ku0Var.f9460b);
                        }
                    }
                    if (z) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = mu0Var.readInt();
                            if (z2 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.f11389b == 7) {
                                if ("MakerNote".equals(ku0Var.f9460b)) {
                                    this.f11395h = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(ku0Var.f9460b)) {
                                    this.f11396i = i3;
                                    this.f11397j = i6;
                                    ju0 ju0VarM6585c = ju0.m6585c(6, this.f11392e);
                                    ju0 ju0VarM6583a = ju0.m6583a(this.f11396i, this.f11392e);
                                    ju0 ju0VarM6583a2 = ju0.m6583a(this.f11397j, this.f11392e);
                                    mapArr[4].put("Compression", ju0VarM6585c);
                                    mapArr[4].put("JPEGInterchangeFormat", ju0VarM6583a);
                                    mapArr[4].put("JPEGInterchangeFormatLength", ju0VarM6583a2);
                                }
                            }
                            mu0Var.m7569i(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            ku0Var = ku0Var;
                        }
                        num = (Integer) f11369M.get(Integer.valueOf(unsignedShort2));
                        if (z2 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) mu0Var.readInt()) & KeyboardMap.kValueMask;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = mu0Var.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = mu0Var.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z2 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ku0Var.f9460b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z2 != 0) {
                                        strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strM1372k = strM1372k + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM1372k);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        mu0Var.m7569i(j5);
                                        m7861s(mu0Var, num.intValue());
                                    } else if (z2 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                mu0Var.m7569i(j3);
                            } else {
                                unsignedShort = mu0Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z2 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ku0Var.f9460b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM1372k = strM1372k + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM1372k);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM1372k = strM1372k + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM1372k);
                                }
                            }
                            mu0Var.m7569i(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i8 = mu0Var.f7531b + this.f11394g;
                            byte[] bArr = new byte[(int) j2];
                            mu0Var.readFully(bArr);
                            ju0 ju0Var = new ju0(i8, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str = ku0Var.f9460b;
                            map.put(str, ju0Var);
                            if ("DNGVersion".equals(str)) {
                                this.f11389b = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && ju0Var.m6588f(this.f11392e).contains("PENTAX")) || ("Compression".equals(str) && ju0Var.m6587e(this.f11392e) == 65535)) {
                                this.f11389b = 8;
                            }
                            if (mu0Var.f7531b != j4) {
                                mu0Var.m7569i(j4);
                            }
                        }
                    } else {
                        mu0Var.m7569i(j);
                        hashSet = hashSet2;
                    }
                    s2 = (short) (s2 + 1);
                    hashSet2 = hashSet;
                    s = s3;
                    z2 = z2;
                }
                j = j6;
                if (z2 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z = false;
                if (z) {
                    mu0Var.m7569i(j);
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = mu0Var.readInt();
                        if (z2 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.f11389b == 7) {
                            if ("MakerNote".equals(ku0Var.f9460b)) {
                                this.f11395h = i3;
                            } else if (i != 6) {
                            }
                        }
                        mu0Var.m7569i(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        ku0Var = ku0Var;
                    }
                    num = (Integer) f11369M.get(Integer.valueOf(unsignedShort2));
                    if (z2 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) mu0Var.readInt()) & KeyboardMap.kValueMask;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = mu0Var.readInt();
                            } else {
                                unsignedShort = mu0Var.readShort();
                            }
                            if (z2 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ku0Var.f9460b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM1372k = strM1372k + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM1372k);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM1372k = strM1372k + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM1372k);
                                }
                            }
                            mu0Var.m7569i(j3);
                        } else {
                            unsignedShort = mu0Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z2 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ku0Var.f9460b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z2 != 0) {
                                strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strM1372k = strM1372k + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM1372k);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z2 != 0) {
                                strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strM1372k = strM1372k + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM1372k);
                            }
                        }
                        mu0Var.m7569i(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i9 = mu0Var.f7531b + this.f11394g;
                        byte[] bArr2 = new byte[(int) j2];
                        mu0Var.readFully(bArr2);
                        ju0 ju0Var2 = new ju0(i9, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str = ku0Var.f9460b;
                        map2.put(str, ju0Var2);
                        if ("DNGVersion".equals(str)) {
                            this.f11389b = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f11389b = 8;
                        if (mu0Var.f7531b != j4) {
                            mu0Var.m7569i(j4);
                        }
                    }
                }
                s2 = (short) (s2 + 1);
                hashSet2 = hashSet;
                s = s3;
                z2 = z2;
            } else if (z2) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j6;
            j2 = 0;
            z = false;
            if (z) {
                mu0Var.m7569i(j);
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = mu0Var.readInt();
                    if (z2 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.f11389b == 7) {
                        if ("MakerNote".equals(ku0Var.f9460b)) {
                            this.f11395h = i3;
                        } else if (i != 6) {
                        }
                    }
                    mu0Var.m7569i(i3);
                } else {
                    j3 = j3;
                    unsignedShort2 = unsignedShort2;
                    ku0Var = ku0Var;
                }
                num = (Integer) f11369M.get(Integer.valueOf(unsignedShort2));
                if (z2 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) mu0Var.readInt()) & KeyboardMap.kValueMask;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = mu0Var.readInt();
                        } else {
                            unsignedShort = mu0Var.readShort();
                        }
                        if (z2 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ku0Var.f9460b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z2 != 0) {
                                strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strM1372k = strM1372k + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM1372k);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z2 != 0) {
                                strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strM1372k = strM1372k + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM1372k);
                            }
                        }
                        mu0Var.m7569i(j3);
                    } else {
                        unsignedShort = mu0Var.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z2 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ku0Var.f9460b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z2 != 0) {
                            strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strM1372k = strM1372k + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strM1372k);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z2 != 0) {
                            strM1372k = ba0.m1372k(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strM1372k = strM1372k + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strM1372k);
                        }
                    }
                    mu0Var.m7569i(j3);
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i10 = mu0Var.f7531b + this.f11394g;
                    byte[] bArr3 = new byte[(int) j2];
                    mu0Var.readFully(bArr3);
                    ju0 ju0Var3 = new ju0(i10, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str = ku0Var.f9460b;
                    map3.put(str, ju0Var3);
                    if ("DNGVersion".equals(str)) {
                        this.f11389b = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f11389b = 8;
                    if (mu0Var.f7531b != j4) {
                        mu0Var.m7569i(j4);
                    }
                }
            }
            s2 = (short) (s2 + 1);
            hashSet2 = hashSet;
            s = s3;
            z2 = z2;
        }
        HashSet hashSet3 = hashSet2;
        boolean z3 = z2;
        int i11 = mu0Var.readInt();
        if (z3) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i11)));
        }
        long j7 = i11;
        if (j7 <= 0) {
            if (z3) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i11);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i11))) {
            if (z3) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i11);
                return;
            }
            return;
        }
        mu0Var.m7569i(j7);
        if (mapArr[4].isEmpty()) {
            m7861s(mu0Var, 4);
        } else if (mapArr[5].isEmpty()) {
            m7861s(mu0Var, 5);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m7862t(int i, String str, String str2) {
        HashMap[] mapArr = this.f11390c;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (ju0) map.get(str));
        mapArr[i].remove(str);
    }

    /* JADX INFO: renamed from: u */
    public final void m7863u(iu0 iu0Var) throws IOException {
        ju0 ju0Var;
        int iM6587e;
        HashMap map = this.f11390c[4];
        ju0 ju0Var2 = (ju0) map.get("Compression");
        if (ju0Var2 == null) {
            m7856m(iu0Var, map);
            return;
        }
        int iM6587e2 = ju0Var2.m6587e(this.f11392e);
        if (iM6587e2 != 1) {
            if (iM6587e2 == 6) {
                m7856m(iu0Var, map);
                return;
            } else if (iM6587e2 != 7) {
                return;
            }
        }
        ju0 ju0Var3 = (ju0) map.get("BitsPerSample");
        if (ju0Var3 != null) {
            int[] iArr = (int[]) ju0Var3.m6589g(this.f11392e);
            int[] iArr2 = f11376o;
            if (Arrays.equals(iArr2, iArr) || (this.f11389b == 3 && (ju0Var = (ju0) map.get("PhotometricInterpretation")) != null && (((iM6587e = ju0Var.m6587e(this.f11392e)) == 1 && Arrays.equals(iArr, f11377p)) || (iM6587e == 6 && Arrays.equals(iArr, iArr2))))) {
                ju0 ju0Var4 = (ju0) map.get("StripOffsets");
                ju0 ju0Var5 = (ju0) map.get("StripByteCounts");
                if (ju0Var4 == null || ju0Var5 == null) {
                    return;
                }
                long[] jArrM6404D = jd1.m6404D(ju0Var4.m6589g(this.f11392e));
                long[] jArrM6404D2 = jd1.m6404D(ju0Var5.m6589g(this.f11392e));
                if (jArrM6404D == null || jArrM6404D.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrM6404D2 == null || jArrM6404D2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrM6404D.length != jArrM6404D2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrM6404D2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f11393f = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrM6404D.length; i3++) {
                    int i4 = (int) jArrM6404D[i3];
                    int i5 = (int) jArrM6404D2[i3];
                    if (i3 < jArrM6404D.length - 1 && i4 + i5 != jArrM6404D[i3 + 1]) {
                        this.f11393f = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        iu0Var.m5750b(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            iu0Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.f11393f) {
                    long j3 = jArrM6404D[0];
                    return;
                }
                return;
            }
        }
        if (f11373l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m7864v(int i, int i2) {
        HashMap[] mapArr = this.f11390c;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z = f11373l;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        ju0 ju0Var = (ju0) mapArr[i].get("ImageLength");
        ju0 ju0Var2 = (ju0) mapArr[i].get("ImageWidth");
        ju0 ju0Var3 = (ju0) mapArr[i2].get("ImageLength");
        ju0 ju0Var4 = (ju0) mapArr[i2].get("ImageWidth");
        if (ju0Var == null || ju0Var2 == null) {
            if (z) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (ju0Var3 == null || ju0Var4 == null) {
            if (z) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM6587e = ju0Var.m6587e(this.f11392e);
        int iM6587e2 = ju0Var2.m6587e(this.f11392e);
        int iM6587e3 = ju0Var3.m6587e(this.f11392e);
        int iM6587e4 = ju0Var4.m6587e(this.f11392e);
        if (iM6587e >= iM6587e3 || iM6587e2 >= iM6587e4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    /* JADX INFO: renamed from: w */
    public final void m7865w(mu0 mu0Var, int i) throws IOException {
        ju0 ju0VarM6585c;
        ju0 ju0VarM6585c2;
        HashMap[] mapArr = this.f11390c;
        ju0 ju0Var = (ju0) mapArr[i].get("DefaultCropSize");
        ju0 ju0Var2 = (ju0) mapArr[i].get("SensorTopBorder");
        ju0 ju0Var3 = (ju0) mapArr[i].get("SensorLeftBorder");
        ju0 ju0Var4 = (ju0) mapArr[i].get("SensorBottomBorder");
        ju0 ju0Var5 = (ju0) mapArr[i].get("SensorRightBorder");
        if (ju0Var != null) {
            int i2 = ju0Var.f8704a;
            ByteOrder byteOrder = this.f11392e;
            if (i2 == 5) {
                lu0[] lu0VarArr = (lu0[]) ju0Var.m6589g(byteOrder);
                if (lu0VarArr == null || lu0VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(lu0VarArr));
                    return;
                }
                ju0VarM6585c = ju0.m6584b(lu0VarArr[0], this.f11392e);
                ju0VarM6585c2 = ju0.m6584b(lu0VarArr[1], this.f11392e);
            } else {
                int[] iArr = (int[]) ju0Var.m6589g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                ju0VarM6585c = ju0.m6585c(iArr[0], this.f11392e);
                ju0VarM6585c2 = ju0.m6585c(iArr[1], this.f11392e);
            }
            mapArr[i].put("ImageWidth", ju0VarM6585c);
            mapArr[i].put("ImageLength", ju0VarM6585c2);
            return;
        }
        if (ju0Var2 != null && ju0Var3 != null && ju0Var4 != null && ju0Var5 != null) {
            int iM6587e = ju0Var2.m6587e(this.f11392e);
            int iM6587e2 = ju0Var4.m6587e(this.f11392e);
            int iM6587e3 = ju0Var5.m6587e(this.f11392e);
            int iM6587e4 = ju0Var3.m6587e(this.f11392e);
            if (iM6587e2 <= iM6587e || iM6587e3 <= iM6587e4) {
                return;
            }
            ju0 ju0VarM6585c3 = ju0.m6585c(iM6587e2 - iM6587e, this.f11392e);
            ju0 ju0VarM6585c4 = ju0.m6585c(iM6587e3 - iM6587e4, this.f11392e);
            mapArr[i].put("ImageLength", ju0VarM6585c3);
            mapArr[i].put("ImageWidth", ju0VarM6585c4);
            return;
        }
        ju0 ju0Var6 = (ju0) mapArr[i].get("ImageLength");
        ju0 ju0Var7 = (ju0) mapArr[i].get("ImageWidth");
        if (ju0Var6 == null || ju0Var7 == null) {
            ju0 ju0Var8 = (ju0) mapArr[i].get("JPEGInterchangeFormat");
            ju0 ju0Var9 = (ju0) mapArr[i].get("JPEGInterchangeFormatLength");
            if (ju0Var8 == null || ju0Var9 == null) {
                return;
            }
            int iM6587e5 = ju0Var8.m6587e(this.f11392e);
            int iM6587e6 = ju0Var8.m6587e(this.f11392e);
            mu0Var.m7569i(iM6587e5);
            byte[] bArr = new byte[iM6587e6];
            mu0Var.readFully(bArr);
            m7848e(new iu0(bArr), iM6587e5, i);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m7866x() {
        m7864v(0, 5);
        m7864v(0, 4);
        m7864v(5, 4);
        HashMap[] mapArr = this.f11390c;
        ju0 ju0Var = (ju0) mapArr[1].get("PixelXDimension");
        ju0 ju0Var2 = (ju0) mapArr[1].get("PixelYDimension");
        if (ju0Var != null && ju0Var2 != null) {
            mapArr[0].put("ImageWidth", ju0Var);
            mapArr[0].put("ImageLength", ju0Var2);
        }
        if (mapArr[4].isEmpty() && m7857n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m7857n(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m7862t(0, "ThumbnailOrientation", "Orientation");
        m7862t(0, "ThumbnailImageLength", "ImageLength");
        m7862t(0, "ThumbnailImageWidth", "ImageWidth");
        m7862t(5, "ThumbnailOrientation", "Orientation");
        m7862t(5, "ThumbnailImageLength", "ImageLength");
        m7862t(5, "ThumbnailImageWidth", "ImageWidth");
        m7862t(4, "Orientation", "ThumbnailOrientation");
        m7862t(4, "ImageLength", "ThumbnailImageLength");
        m7862t(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
