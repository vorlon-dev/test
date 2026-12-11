package p000;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.webkit.internal.AssetHelper;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qz0 {
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX INFO: renamed from: a */
    public static final void m9421a(Activity activity, Uri uri, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        jy0 jy0Var;
        Long l;
        uri.getClass();
        String strM9425e = m9425e(activity, uri);
        jy0 jy0Var2 = null;
        HashMap map = null;
        HashMap map2 = null;
        if (z3 || !nz1.m7903b(uri.getScheme(), "content")) {
            File cacheDir = activity.getCacheDir();
            cacheDir.getClass();
            File canonicalFile = new File(cacheDir, "file_picker").getCanonicalFile();
            File canonicalFile2 = new File(canonicalFile, UUID.randomUUID().toString()).getCanonicalFile();
            File canonicalFile3 = new File(canonicalFile2, strM9425e == null ? "unamed" : strM9425e).getCanonicalFile();
            if (nz1.m7903b(canonicalFile2.getParentFile(), canonicalFile)) {
                String path = canonicalFile3.getPath();
                path.getClass();
                if (!v74.m10604R0(path, canonicalFile2.getPath() + File.separator, false)) {
                    canonicalFile3 = null;
                }
            } else {
                canonicalFile3 = null;
            }
            if (canonicalFile3 == null) {
                throw new SecurityException("Path traversal detected. Escaping the intended cache directory is not allowed.");
            }
            String path2 = canonicalFile3.getPath();
            try {
                File parentFile = canonicalFile3.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                InputStream inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    throw new IOException("The selected document cannot be opened: " + uri);
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(canonicalFile3);
                    try {
                        w95.m10949j(inputStreamOpenInputStream, fileOutputStream, 65536);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.INSTANCE;
                        fileOutputStream.close();
                        inputStreamOpenInputStream.close();
                        Long lValueOf = Long.valueOf(canonicalFile3.length());
                        if (z) {
                            map2 = new HashMap();
                            map2.put("uri", uri.toString());
                            map2.put("access", z2 ? "readWrite" : "readOnly");
                        }
                        jy0Var = new jy0(path2, strM9425e, uri, lValueOf, map2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC3062yw.m11776e(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC3062yw.m11776e(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            } catch (Exception e) {
                canonicalFile3.delete();
                File parentFile2 = canonicalFile3.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.delete();
                }
                Log.e("FilePickerUtils", "Failed to retrieve and cache file: " + e.getMessage(), e);
            }
        } else {
            String string = uri.toString();
            try {
                Cursor cursorQuery = activity.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_size");
                            if (!cursorQuery.isNull(columnIndexOrThrow)) {
                                Long lValueOf2 = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                                cursorQuery.close();
                                l = lValueOf2;
                            }
                            if (z) {
                                map = new HashMap();
                                map.put("uri", uri.toString());
                                map.put("access", z2 ? "readWrite" : "readOnly");
                            }
                            jy0Var = new jy0(string, strM9425e, uri, l, map);
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            AbstractC3062yw.m11776e(cursorQuery, th5);
                            throw th6;
                        }
                    }
                }
                AbstractC3062yw.m11776e(cursorQuery, null);
            } catch (Exception e2) {
                Log.e("FilePickerUtils", "Failed to read file size: " + e2);
            }
            l = null;
            if (z) {
                map = new HashMap();
                map.put("uri", uri.toString());
                map.put("access", z2 ? "readWrite" : "readOnly");
            }
            jy0Var = new jy0(string, strM9425e, uri, l, map);
        }
        jy0Var2 = jy0Var;
        if (jy0Var2 != null) {
            arrayList.add(jy0Var2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ArrayList m9422b(Bundle bundle) {
        return Build.VERSION.SDK_INT >= 33 ? bundle.getParcelableArrayList("selectedItems", Parcelable.class) : bundle.getParcelableArrayList("selectedItems");
    }

    /* JADX INFO: renamed from: c */
    public static final Uri m9423c(Activity activity, Uri uri, int i) {
        String upperCase;
        Bitmap.CompressFormat compressFormat;
        if (i > 0) {
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(applicationContext.getContentResolver().getType(uri));
            if (extensionFromMimeType != null && (extensionFromMimeType.contentEquals("jpg") || extensionFromMimeType.contentEquals("jpeg") || extensionFromMimeType.contentEquals("png") || extensionFromMimeType.contentEquals("webp") || extensionFromMimeType.contentEquals("heic") || extensionFromMimeType.contentEquals("heif"))) {
                Context applicationContext2 = activity.getApplicationContext();
                applicationContext2.getClass();
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int i2 = 1;
                    options.inJustDecodeBounds = true;
                    InputStream inputStreamOpenInputStream = applicationContext2.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new IOException("Cannot open selected image: " + uri);
                    }
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        inputStreamOpenInputStream.close();
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        int i3 = options.outHeight;
                        int i4 = options.outWidth;
                        if (i3 > 4096 || i4 > 4096) {
                            int i5 = i3 / 2;
                            int i6 = i4 / 2;
                            while (i5 / i2 >= 4096 && i6 / i2 >= 4096) {
                                i2 *= 2;
                            }
                        }
                        options2.inSampleSize = i2;
                        InputStream inputStreamOpenInputStream2 = applicationContext2.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream2 == null) {
                            throw new IOException("Cannot reopen selected image: " + uri);
                        }
                        try {
                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                            if (bitmapDecodeStream == null) {
                                throw new IOException("Failed to decode image: " + uri);
                            }
                            try {
                                String extensionFromMimeType2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(applicationContext2.getContentResolver().getType(uri));
                                if (extensionFromMimeType2 != null) {
                                    Locale locale = Locale.ROOT;
                                    locale.getClass();
                                    upperCase = extensionFromMimeType2.toUpperCase(locale);
                                    upperCase.getClass();
                                } else {
                                    upperCase = null;
                                }
                                if (nz1.m7903b(upperCase, "PNG")) {
                                    compressFormat = Bitmap.CompressFormat.PNG;
                                } else {
                                    compressFormat = nz1.m7903b(upperCase, "WEBP") ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
                                }
                                File fileM9424d = m9424d(applicationContext2, compressFormat);
                                ym4.m11679L(fileM9424d, new nz0(bitmapDecodeStream, compressFormat, i));
                                Uri uriFromFile = Uri.fromFile(fileM9424d);
                                bitmapDecodeStream.recycle();
                                inputStreamOpenInputStream2.close();
                                uriFromFile.getClass();
                                return uriFromFile;
                            } catch (Throwable th) {
                                bitmapDecodeStream.recycle();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                AbstractC3062yw.m11776e(inputStreamOpenInputStream2, th2);
                                throw th3;
                            }
                        }
                        qg1.m9205m(e);
                        return null;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC3062yw.m11776e(inputStreamOpenInputStream, th4);
                            throw th5;
                        }
                    }
                } catch (IOException e) {
                    qg1.m9205m(e);
                    return null;
                }
            }
        }
        return uri;
    }

    /* JADX INFO: renamed from: d */
    public static File m9424d(Context context, Bitmap.CompressFormat compressFormat) throws IOException {
        String str;
        String strM7633i = n32.m7633i("IMAGE_", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ROOT).format(new Date()), "_");
        File file = new File(context.getCacheDir(), "file_picker");
        file.mkdirs();
        int i = oz0.f13033a[compressFormat.ordinal()];
        if (i != 1) {
            str = i != 2 ? "jpeg" : "webp";
        } else {
            str = "png";
        }
        File fileCreateTempFile = File.createTempFile(strM7633i, ".".concat(str), file);
        fileCreateTempFile.getClass();
        return fileCreateTempFile;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX INFO: renamed from: e */
    public static final String m9425e(Context context, Uri uri) {
        Exception exc;
        Uri uri2;
        String string;
        Throwable th;
        uri.getClass();
        String str = null;
        try {
            if (nz1.m7903b(uri.getScheme(), "content")) {
                uri2 = uri;
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                        } else {
                            string = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            AbstractC3062yw.m11776e(cursorQuery, th);
                            throw th3;
                        }
                    }
                } else {
                    string = null;
                }
                try {
                    Unit unit = Unit.INSTANCE;
                    try {
                        AbstractC3062yw.m11776e(cursorQuery, null);
                    } catch (Exception e) {
                        exc = e;
                        str = string;
                        Log.e("FilePickerUtils", "Failed to handle file name: " + exc);
                        return str;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = string;
                    th = th;
                    throw th;
                }
            } else {
                uri2 = uri;
                string = null;
            }
            if (string != null) {
                return string;
            }
            String path = uri2.getPath();
            if (path != null) {
                return o74.m7969B1('/', path, path);
            }
            return null;
        } catch (Exception e2) {
            exc = e2;
            Log.e("FilePickerUtils", "Failed to handle file name: " + exc);
            return str;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m9426f(Context context, Uri uri) {
        String strM1375n;
        List listM6413S;
        List listM6413S2;
        int i = Build.VERSION.SDK_INT;
        Collection collectionM4382X0 = mr0.f10746a;
        if (i < 30 && nz1.m7903b(uri.getAuthority(), "com.android.providers.downloads.documents")) {
            String documentId = DocumentsContract.getDocumentId(uri);
            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
            if (nz1.m7903b(documentId, "downloads")) {
                return path;
            }
            documentId.getClass();
            Pattern patternCompile = Pattern.compile("^ms[df]:.*");
            patternCompile.getClass();
            if (patternCompile.matcher(documentId).matches()) {
                return ba0.m1375n(path, "/", m9425e(context, uri));
            }
            if (!v74.m10604R0(documentId, "raw:", false)) {
                return null;
            }
            Pattern patternCompile2 = Pattern.compile(ServerSentEventKt.COLON);
            patternCompile2.getClass();
            o74.m7998s1(0);
            Matcher matcher = patternCompile2.matcher(documentId);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(documentId.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(documentId.subSequence(iEnd, documentId.length()).toString());
                listM6413S2 = arrayList;
            } else {
                listM6413S2 = jd1.m6413S(documentId.toString());
            }
            if (!listM6413S2.isEmpty()) {
                ListIterator listIterator = listM6413S2.listIterator(listM6413S2.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionM4382X0 = h10.m4382X0(listIterator.nextIndex() + 1, listM6413S2);
                        break;
                    }
                }
            }
            return ((String[]) collectionM4382X0.toArray(new String[0]))[1];
        }
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        treeDocumentId.getClass();
        String string = Environment.getExternalStorageDirectory().toString();
        string.getClass();
        List listM8001v1 = o74.m8001v1(treeDocumentId, new String[]{ServerSentEventKt.COLON}, 0, 6);
        if (listM8001v1.size() > 1) {
            String str = (String) listM8001v1.get(0);
            String str2 = (String) listM8001v1.get(1);
            strM1375n = "primary".equalsIgnoreCase(str) ? ba0.m1375n(string, "/", str2) : n32.m7634j("/storage/", str, "/", str2);
        } else {
            strM1375n = string + "/" + h10.m4368J0(listM8001v1);
        }
        String str3 = File.separator;
        str3.getClass();
        String strM7996q1 = o74.m7996q1(strM1375n, str3);
        Pattern patternCompile3 = Pattern.compile(ServerSentEventKt.COLON);
        patternCompile3.getClass();
        o74.m7998s1(0);
        Matcher matcher2 = patternCompile3.matcher(treeDocumentId);
        if (matcher2.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int iEnd2 = 0;
            do {
                arrayList2.add(treeDocumentId.subSequence(iEnd2, matcher2.start()).toString());
                iEnd2 = matcher2.end();
            } while (matcher2.find());
            arrayList2.add(treeDocumentId.subSequence(iEnd2, treeDocumentId.length()).toString());
            listM6413S = arrayList2;
        } else {
            listM6413S = jd1.m6413S(treeDocumentId.toString());
        }
        if (!listM6413S.isEmpty()) {
            ListIterator listIterator2 = listM6413S.listIterator(listM6413S.size());
            while (listIterator2.hasPrevious()) {
                if (((String) listIterator2.previous()).length() != 0) {
                    collectionM4382X0 = h10.m4382X0(listIterator2.nextIndex() + 1, listM6413S);
                    break;
                }
            }
        }
        String[] strArr = (String[]) collectionM4382X0.toArray(new String[0]);
        String str4 = strArr.length >= 2 ? strArr[1] : File.separator;
        str4.getClass();
        String str5 = File.separator;
        str5.getClass();
        String strM7996q2 = o74.m7996q1(str4, str5);
        if (strM7996q2.length() <= 0 || v74.m10598L0(strM7996q1, strM7996q2, false)) {
            return strM7996q1;
        }
        return v74.m10604R0(strM7996q2, str5, false) ? strM7996q1.concat(strM7996q2) : ba0.m1375n(strM7996q1, str5, strM7996q2);
    }

    /* JADX INFO: renamed from: g */
    public static String m9427g(String str, byte[] bArr) {
        String strGuessContentTypeFromStream;
        String strM7969B1 = o74.m7969B1('.', str, "");
        if (strM7969B1.length() != 0) {
            if (strM7969B1.equalsIgnoreCase("csv")) {
                return "text/csv";
            }
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Locale locale = Locale.ROOT;
            locale.getClass();
            String lowerCase = strM7969B1.toLowerCase(locale);
            lowerCase.getClass();
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
            return mimeTypeFromExtension != null ? mimeTypeFromExtension : "*/*";
        }
        if (bArr == null || bArr.length == 0) {
            strGuessContentTypeFromStream = null;
        } else {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(byteArrayInputStream);
                    byteArrayInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3062yw.m11776e(byteArrayInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                strGuessContentTypeFromStream = null;
            }
        }
        return (strGuessContentTypeFromStream == null || strGuessContentTypeFromStream.equals(AssetHelper.DEFAULT_MIME_TYPE)) ? "*/*" : strGuessContentTypeFromStream;
    }

    /* JADX INFO: renamed from: h */
    public static Uri m9428h(Context context, Uri uri, String str, String str2) {
        String strM9425e;
        c93 c93Var;
        int iIntValue;
        String strM1375n;
        if (str != null && !o74.m7986g1(str)) {
            String strM7969B1 = o74.m7969B1('.', str, "");
            if (!o74.m7986g1(strM7969B1) && (strM9425e = m9425e(context, uri)) != null) {
                rm3.Companion.getClass();
                String strQuote = Pattern.quote(strM7969B1);
                strQuote.getClass();
                Pattern patternCompile = Pattern.compile("^(.*)\\." + strQuote + " \\((\\d+)\\)$");
                patternCompile.getClass();
                Pattern patternCompile2 = Pattern.compile("^(.*) \\((\\d+)\\)\\." + strQuote + "$");
                patternCompile2.getClass();
                Pattern patternCompile3 = Pattern.compile("^(.*)\\." + strQuote + "$");
                patternCompile3.getClass();
                Pattern patternCompile4 = Pattern.compile("^(.*)\\." + strQuote + "\\.[^./\\\\]+$");
                patternCompile4.getClass();
                if (patternCompile.matcher(strM9425e).matches()) {
                    Matcher matcher = patternCompile.matcher(strM9425e);
                    matcher.getClass();
                    ph2 ph2Var = !matcher.matches() ? null : new ph2(matcher, strM9425e);
                    ph2Var.getClass();
                    c93Var = new c93(((nh2) ph2Var.m8897a()).get(1), Integer.valueOf(Integer.parseInt((String) ((nh2) ph2Var.m8897a()).get(2))));
                } else if (patternCompile2.matcher(strM9425e).matches()) {
                    Matcher matcher2 = patternCompile2.matcher(strM9425e);
                    matcher2.getClass();
                    ph2 ph2Var2 = !matcher2.matches() ? null : new ph2(matcher2, strM9425e);
                    ph2Var2.getClass();
                    c93Var = new c93(((nh2) ph2Var2.m8897a()).get(1), Integer.valueOf(Integer.parseInt((String) ((nh2) ph2Var2.m8897a()).get(2))));
                } else if (patternCompile3.matcher(strM9425e).matches()) {
                    Matcher matcher3 = patternCompile3.matcher(strM9425e);
                    matcher3.getClass();
                    ph2 ph2Var3 = !matcher3.matches() ? null : new ph2(matcher3, strM9425e);
                    ph2Var3.getClass();
                    c93Var = new c93(((nh2) ph2Var3.m8897a()).get(1), null);
                } else if (patternCompile4.matcher(strM9425e).matches()) {
                    Matcher matcher4 = patternCompile4.matcher(strM9425e);
                    matcher4.getClass();
                    ph2 ph2Var4 = !matcher4.matches() ? null : new ph2(matcher4, strM9425e);
                    ph2Var4.getClass();
                    c93Var = new c93(((nh2) ph2Var4.m8897a()).get(1), null);
                } else {
                    c93Var = new c93(strM9425e, null);
                }
                String str3 = (String) c93Var.f2126a;
                Integer numValueOf = (Integer) c93Var.f2127b;
                Pattern patternCompile5 = Pattern.compile("^(.*) \\((\\d+)\\)$");
                patternCompile5.getClass();
                while (true) {
                    str3.getClass();
                    Matcher matcher5 = patternCompile5.matcher(str3);
                    matcher5.getClass();
                    ph2 ph2Var5 = !matcher5.matches() ? null : new ph2(matcher5, str3);
                    iIntValue = 0;
                    if (ph2Var5 == null) {
                        break;
                    }
                    str3 = (String) ((nh2) ph2Var5.m8897a()).get(1);
                    int i = Integer.parseInt((String) ((nh2) ph2Var5.m8897a()).get(2));
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                    numValueOf = Integer.valueOf(iIntValue + i);
                }
                int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                Uri uri2 = uri;
                int i2 = 0;
                while (iIntValue == 0 && i2 < 20) {
                    if (iIntValue2 > 0) {
                        strM1375n = str3 + " (" + iIntValue2 + ")." + strM7969B1;
                    } else {
                        strM1375n = ba0.m1375n(str3, ".", strM7969B1);
                    }
                    if (!strM1375n.equals(strM9425e) || i2 != 0) {
                        try {
                            Uri uriRenameDocument = DocumentsContract.renameDocument(context.getContentResolver(), uri2, strM1375n);
                            if (uriRenameDocument != null) {
                                if (nz1.m7903b(m9425e(context, uriRenameDocument), strM1375n)) {
                                    iIntValue = 1;
                                } else {
                                    iIntValue2++;
                                    i2++;
                                }
                                uri2 = uriRenameDocument;
                            } else {
                                iIntValue2++;
                                i2++;
                            }
                        } catch (Exception e) {
                            iIntValue2++;
                            i2++;
                            if (i2 >= 20) {
                                StringBuilder sbM10666s = vc4.m10666s("Failed to normalize saved document name from '", strM9425e, "' to '", strM1375n, "' after 20 attempts. MIME=");
                                sbM10666s.append(str2);
                                sbM10666s.append(", error=");
                                sbM10666s.append(e);
                                Log.w("FilePickerUtils", sbM10666s.toString());
                            }
                        }
                    }
                }
                return uri2;
            }
        }
        return uri;
    }

    /* JADX INFO: renamed from: i */
    public static void m9429i(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.listFiles() != null && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                m9429i(file2);
            }
        }
        file.delete();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x016f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0187  */
    /* JADX INFO: renamed from: j */
    public static void m9430j(uy0 uy0Var, String str, Boolean bool, ArrayList arrayList, Integer num, HashMap map, wl2 wl2Var) {
        Intent intent;
        ArrayList arrayList2;
        if (uy0Var != null) {
            if (uy0Var.f17349b != null) {
                uy0.Companion.getClass();
                wl2Var.error("already_active", "File picker is already active", null);
                return;
            }
            uy0Var.f17349b = wl2Var;
        }
        if (uy0Var != null) {
            uy0Var.f17351d = str;
        }
        if (bool != null && uy0Var != null) {
            uy0Var.f17350c = bool.booleanValue();
        }
        if (uy0Var != null) {
            uy0Var.f17353f = arrayList;
        }
        if (num != null && uy0Var != null) {
            uy0Var.f17352e = num.intValue();
        }
        if (uy0Var != null) {
            uy0Var.f17358z = map;
        }
        if (uy0Var != null) {
            Context applicationContext = uy0Var.f17348a.getApplicationContext();
            if (str == null || str.equals("dir")) {
                applicationContext.getClass();
                applicationContext.getSharedPreferences("flutter_file_picker_lost_data", 0).edit().remove("pending_request").apply();
            } else {
                applicationContext.getClass();
                int i = uy0Var.f17352e;
                SharedPreferences.Editor editorEdit = applicationContext.getSharedPreferences("flutter_file_picker_lost_data", 0).edit();
                String string = new JSONObject().put("type", str).put("compressionQuality", i).put("androidSafOptions", map != null ? new JSONObject(map) : null).toString();
                string.getClass();
                editorEdit.putString("pending_request", string).apply();
            }
        }
        if (uy0Var != null) {
            String str2 = uy0Var.f17351d;
            if (str2 == null) {
                uy0Var.m10533b("invalid_type", "No file type was given for the pick.");
                return;
            }
            if (str2.equals("dir")) {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            } else {
                String str3 = uy0Var.f17351d;
                if (str3 != null) {
                    switch (str3) {
                        case "audio/*":
                            intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType(uy0Var.f17351d);
                            intent.addCategory("android.intent.category.OPENABLE");
                            if (Build.VERSION.SDK_INT >= 26) {
                                intent.putExtra("android.provider.extra.INITIAL_URI", DocumentsContract.buildRootUri("com.android.providers.media.documents", "audio_root"));
                            }
                            break;
                        case "media":
                            intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*", "audio/*"});
                            intent.addCategory("android.intent.category.OPENABLE");
                            break;
                        case "video/*":
                            intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType(uy0Var.f17351d);
                            intent.addCategory("android.intent.category.OPENABLE");
                            break;
                        case "image/*":
                            intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType(uy0Var.f17351d);
                            ArrayList arrayList3 = uy0Var.f17353f;
                            if (arrayList3 != null && !arrayList3.isEmpty()) {
                                ArrayList arrayList4 = uy0Var.f17353f;
                                arrayList4.getClass();
                                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList4.toArray(new String[0]));
                            }
                            break;
                        default:
                            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent.addCategory("android.intent.category.OPENABLE");
                            intent.setType(uy0Var.f17351d);
                            arrayList2 = uy0Var.f17353f;
                            if (arrayList2 == null && !arrayList2.isEmpty()) {
                                ArrayList arrayList5 = uy0Var.f17353f;
                                arrayList5.getClass();
                                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList5.toArray(new String[0]));
                            } else {
                                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{intent.getType()});
                            }
                            break;
                    }
                } else {
                    intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType(uy0Var.f17351d);
                    arrayList2 = uy0Var.f17353f;
                    if (arrayList2 == null) {
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{intent.getType()});
                    } else {
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{intent.getType()});
                    }
                }
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", uy0Var.f17350c);
                intent.putExtra("multi-pick", uy0Var.f17350c);
            }
            try {
                uy0Var.f17348a.startActivityForResult(intent, 20304);
            } catch (ActivityNotFoundException e) {
                Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.", e);
                uy0Var.m10533b("explorer_not_found", "Can't find a valid activity to handle the request. Make sure you have a file explorer installed.");
            }
        }
    }
}
