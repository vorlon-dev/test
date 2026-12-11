package p000;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.p003ts.TsExtractor;
import com.google.android.recaptcha.internal.zzln;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import com.ryanheise.audioservice.AudioService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class vc4 {
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ String m10645A(int i) {
        switch (i) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ String m10646B(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN_KEYMATERIAL";
            case 2:
                return "SYMMETRIC";
            case 3:
                return "ASYMMETRIC_PRIVATE";
            case 4:
                return "ASYMMETRIC_PUBLIC";
            case 5:
                return "REMOTE";
            case 6:
                return "UNRECOGNIZED";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ String m10647C(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN_PREFIX";
            case 2:
                return "TINK";
            case 3:
                return "LEGACY";
            case 4:
                return "RAW";
            case 5:
                return "CRUNCHY";
            case 6:
                return "WITH_ID_REQUIREMENT";
            case 7:
                return "UNRECOGNIZED";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m10648a(int i) {
        return i == 3 || i == 4 || i == 6;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m10649b(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        C0522cg.m1948h("invalid tag type: ".concat(String.valueOf(obj.getClass())));
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10650c(int i) {
        Boolean bool;
        if (!jv5.m6603a()) {
            return true;
        }
        try {
            bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            jv5.f8742a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final int m10651d(int i) {
        if (i == 5) {
            oh5.m8141c();
            throw null;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return -1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m10652e(int i) {
        return !jv5.m6603a();
    }

    /* JADX INFO: renamed from: f */
    public static final int m10653f(int i) {
        if (i == 7) {
            oh5.m8141c();
            throw null;
        }
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return -1;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m10654g(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i != 4) {
            return i != 5 ? 0 : 6;
        }
        return 5;
    }

    /* JADX INFO: renamed from: h */
    public static int m10655h(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                switch (i) {
                    case 20:
                        return 10;
                    case 21:
                        return 11;
                    case 22:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m10656i(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                return false;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return true;
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                return false;
            case 34:
            case 35:
                return true;
            case 36:
                return false;
            case 37:
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
            case 39:
                return true;
            case 40:
                return false;
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                return true;
            case 42:
            case 43:
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
            case 45:
            case 46:
            case 47:
            case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
            case 49:
            case 50:
            case 51:
                return false;
            case 52:
            case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
            case 54:
            case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
            case 56:
            case 57:
            case 58:
            case 59:
            case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
            case 68:
            case 69:
            case 70:
                return true;
            case TsExtractor.TS_SYNC_BYTE /* 71 */:
            case 72:
            case 73:
            case 74:
            case MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT /* 75 */:
            case 76:
            case 77:
            case MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64 /* 78 */:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
                return false;
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                return true;
            case 90:
            case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
                return false;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m10657j(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                return false;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                return true;
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                return false;
            case 34:
            case 35:
                return true;
            case 36:
            case 37:
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
            case 39:
            case 40:
                return false;
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                return true;
            case 42:
            case 43:
                return false;
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
            case 45:
            case 46:
            case 47:
            case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
            case 49:
            case 50:
            case 51:
            case 52:
            case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
            case 54:
            case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
            case 56:
            case 57:
            case 58:
            case 59:
            case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
            case 68:
            case 69:
            case 70:
            case TsExtractor.TS_SYNC_BYTE /* 71 */:
                return true;
            case 72:
            case 73:
            case 74:
            case MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT /* 75 */:
            case 76:
            case 77:
            case MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64 /* 78 */:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 90:
            case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
            case 92:
            case 93:
            case 94:
                return false;
            case 95:
                return true;
            case 96:
            case 97:
                return false;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m10658k(int i) {
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 20;
            case 11:
                return 21;
            case 12:
                return 22;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m10659l(int i, int i2, int i3) {
        return j95.m6370a(i) + i2 + i3;
    }

    /* JADX INFO: renamed from: m */
    public static int m10660m(int i, int i2, int i3, int i4) {
        return j95.m6370a(i) + i2 + i3 + i4;
    }

    /* JADX INFO: renamed from: n */
    public static int m10661n(int i, int i2, int i3, int i4, int i5) {
        return Math.max(((i * i2) / i3) + i4, i5);
    }

    /* JADX INFO: renamed from: o */
    public static String m10662o(int i, String str, String str2) {
        return str + i + str2;
    }

    /* JADX INFO: renamed from: p */
    public static String m10663p(int i, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: renamed from: q */
    public static String m10664q(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* JADX INFO: renamed from: r */
    public static String m10665r(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: s */
    public static StringBuilder m10666s(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* JADX INFO: renamed from: t */
    public static ma5 m10667t(ma5 ma5Var) {
        int size = ma5Var.size();
        return ma5Var.zzg(size + size);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m10668u(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                a73.m203n();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m10669v(String str, String str2, String str3) {
        Log.e(str3, str + str2);
    }

    /* JADX INFO: renamed from: w */
    public static int m10670w(int i, int i2, int i3) {
        return xj0.m11316H(i) + i2 + i3;
    }

    /* JADX INFO: renamed from: x */
    public static int m10671x(int i, int i2, int i3) {
        return zzln.zzA(i) + i2 + i3;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ String m10672y(int i) {
        switch (i) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case 2:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case 3:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case 4:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case 7:
                return "MISSING_JOB_SCHEDULER";
            case 8:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case 12:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ String m10673z(int i) {
        switch (i) {
            case 1:
                return "Doctype";
            case 2:
                return "StartTag";
            case 3:
                return "EndTag";
            case 4:
                return "Comment";
            case 5:
                return "Character";
            case 6:
                return "XmlDecl";
            case 7:
                return "EOF";
            default:
                return "null";
        }
    }
}
