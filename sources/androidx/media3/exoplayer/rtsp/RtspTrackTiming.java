package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.C0104C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.util.Arrays;
import p000.ar1;
import p000.dc0;
import p000.ir1;
import p000.jd1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class RtspTrackTiming {
    public final long rtpTimestamp;
    public final int sequenceNumber;
    public final Uri uri;

    private RtspTrackTiming(long j, int i, Uri uri) {
        this.rtpTimestamp = j;
        this.sequenceNumber = i;
        this.uri = uri;
    }

    public static ir1 parseTrackTiming(String str, Uri uri) throws ParserException {
        dc0.m2970K(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String[] strArrSplit = Util.split(str, ",");
        int length = strArrSplit.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str2 = strArrSplit[i];
            String[] strArrSplit2 = Util.split(str2, ";");
            int length2 = strArrSplit2.length;
            int i3 = i;
            long j = C0104C.TIME_UNSET;
            int i4 = 0;
            Uri uriResolveUri = null;
            int i5 = -1;
            while (true) {
                if (i4 < length2) {
                    String str3 = strArrSplit2[i4];
                    try {
                        String[] strArrSplitAtFirst = Util.splitAtFirst(str3, "=");
                        String str4 = strArrSplitAtFirst[0];
                        String str5 = strArrSplitAtFirst[1];
                        int iHashCode = str4.hashCode();
                        String[] strArr = strArrSplit;
                        if (iHashCode != 113759) {
                            if (iHashCode != 116079) {
                                if (iHashCode != 1524180539 || !str4.equals("rtptime")) {
                                    throw ParserException.createForMalformedManifest(str4, null);
                                }
                                j = Long.parseLong(str5);
                                i4++;
                                strArrSplit = strArr;
                            } else {
                                if (!str4.equals(WebViewActivity.URL_EXTRA)) {
                                    throw ParserException.createForMalformedManifest(str4, null);
                                }
                                uriResolveUri = resolveUri(str5, uri);
                                i4++;
                                strArrSplit = strArr;
                            }
                        } else {
                            if (!str4.equals("seq")) {
                                throw ParserException.createForMalformedManifest(str4, null);
                            }
                            i5 = Integer.parseInt(str5);
                            i4++;
                            strArrSplit = strArr;
                        }
                    } catch (Exception e) {
                        throw ParserException.createForMalformedManifest(str3, e);
                    }
                } else {
                    String[] strArr2 = strArrSplit;
                    if (uriResolveUri == null || uriResolveUri.getScheme() == null || (i5 == -1 && j == C0104C.TIME_UNSET)) {
                        throw ParserException.createForMalformedManifest(str2, null);
                    }
                    RtspTrackTiming rtspTrackTiming = new RtspTrackTiming(j, i5, uriResolveUri);
                    int i6 = i2 + 1;
                    int iM1210b = ar1.m1210b(objArrCopyOf.length, i6);
                    if (iM1210b > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM1210b);
                    }
                    objArrCopyOf[i2] = rtspTrackTiming;
                    i2 = i6;
                    strArrSplit = strArr2;
                    i = i3 + 1;
                }
            }
        }
        return ir1.m5731h(i2, objArrCopyOf);
    }

    public static Uri resolveUri(String str, Uri uri) {
        String scheme = uri.getScheme();
        scheme.getClass();
        jd1.m6441n(scheme.equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        String host = uri3.getHost();
        host.getClass();
        if (host.equals(uri.getHost())) {
            return uri3;
        }
        return string.endsWith("/") ? UriUtil.resolveToUri(string, str) : UriUtil.resolveToUri(string.concat("/"), str);
    }
}
