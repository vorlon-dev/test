package io.ktor.http;

import androidx.webkit.ProxyConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p000.h10;
import p000.mr0;
import p000.nz1;
import p000.o74;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentType extends HeaderValueWithParameters {
    private final String contentSubtype;
    private final String contentType;
    public static final Companion Companion = new Companion(null);
    private static final ContentType Any = new ContentType(ProxyConfig.MATCH_ALL_SCHEMES, ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentType(String str, String str2, List<HeaderValueParam> list) {
        this(str, str2, str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
    }

    private final boolean hasParameter(String str, String str2) {
        int size = getParameters().size();
        if (size != 0) {
            if (size != 1) {
                List<HeaderValueParam> parameters = getParameters();
                if (parameters != null && parameters.isEmpty()) {
                    return false;
                }
                for (HeaderValueParam headerValueParam : parameters) {
                    if (v74.m10599M0(headerValueParam.getName(), str, true) && v74.m10599M0(headerValueParam.getValue(), str2, true)) {
                        return true;
                    }
                }
                return false;
            }
            HeaderValueParam headerValueParam2 = getParameters().get(0);
            if (v74.m10599M0(headerValueParam2.getName(), str, true) && v74.m10599M0(headerValueParam2.getValue(), str2, true)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ContentType)) {
            return false;
        }
        ContentType contentType = (ContentType) obj;
        return v74.m10599M0(this.contentType, contentType.contentType, true) && v74.m10599M0(this.contentSubtype, contentType.contentSubtype, true) && nz1.m7903b(getParameters(), contentType.getParameters());
    }

    public final String getContentSubtype() {
        return this.contentSubtype;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public int hashCode() {
        String str = this.contentType;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.contentSubtype.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (getParameters().hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    public final boolean match(ContentType contentType) {
        boolean zM10599M0;
        contentType.getClass();
        if (!nz1.m7903b(contentType.contentType, ProxyConfig.MATCH_ALL_SCHEMES) && !v74.m10599M0(contentType.contentType, this.contentType, true)) {
            return false;
        }
        if (!nz1.m7903b(contentType.contentSubtype, ProxyConfig.MATCH_ALL_SCHEMES) && !v74.m10599M0(contentType.contentSubtype, this.contentSubtype, true)) {
            return false;
        }
        for (HeaderValueParam headerValueParam : contentType.getParameters()) {
            String strComponent1 = headerValueParam.component1();
            String strComponent2 = headerValueParam.component2();
            if (!nz1.m7903b(strComponent1, ProxyConfig.MATCH_ALL_SCHEMES)) {
                String strParameter = parameter(strComponent1);
                zM10599M0 = nz1.m7903b(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES) ? strParameter != null : v74.m10599M0(strParameter, strComponent2, true);
            } else if (!nz1.m7903b(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES)) {
                List<HeaderValueParam> parameters = getParameters();
                if (parameters == null || !parameters.isEmpty()) {
                    Iterator<T> it = parameters.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (v74.m10599M0(((HeaderValueParam) it.next()).getValue(), strComponent2, true)) {
                            }
                        }
                    }
                }
            }
            if (!zM10599M0) {
                return false;
            }
        }
        return true;
    }

    public final ContentType withParameter(String str, String str2) {
        str.getClass();
        str2.getClass();
        return hasParameter(str, str2) ? this : new ContentType(this.contentType, this.contentSubtype, getContent(), h10.m4373O0(getParameters(), new HeaderValueParam(str, str2)));
    }

    public final ContentType withoutParameters() {
        if (getParameters().isEmpty()) {
            return this;
        }
        return new ContentType(this.contentType, this.contentSubtype, null, 4, null);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final ContentType getAny() {
            return ContentType.Any;
        }

        public final ContentType parse(String str) throws BadContentTypeFormatException {
            str.getClass();
            if (o74.m7986g1(str)) {
                return getAny();
            }
            HeaderValueWithParameters.Companion companion = HeaderValueWithParameters.Companion;
            HeaderValue headerValue = (HeaderValue) h10.m4368J0(HttpHeaderValueParserKt.parseHeaderValue(str));
            String value = headerValue.getValue();
            List<HeaderValueParam> params = headerValue.getParams();
            int iM7983d1 = o74.m7983d1(value, '/', 0, 6);
            if (iM7983d1 == -1) {
                if (nz1.m7903b(o74.m7974G1(value).toString(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                    return ContentType.Companion.getAny();
                }
                throw new BadContentTypeFormatException(str);
            }
            String string = o74.m7974G1(value.substring(0, iM7983d1)).toString();
            if (string.length() == 0) {
                throw new BadContentTypeFormatException(str);
            }
            String string2 = o74.m7974G1(value.substring(iM7983d1 + 1)).toString();
            if (o74.m7976W0(string, ' ') || o74.m7976W0(string2, ' ')) {
                throw new BadContentTypeFormatException(str);
            }
            if (string2.length() == 0 || o74.m7976W0(string2, '/')) {
                throw new BadContentTypeFormatException(str);
            }
            return new ContentType(string, string2, params);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Application {
        private static final ContentType JavaScript;
        private static final ContentType ProtoBuf;
        public static final String TYPE = "application";
        private static final ContentType Zip;
        public static final Application INSTANCE = new Application();
        private static final ContentType Any = new ContentType("application", ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType Atom = new ContentType("application", "atom+xml", null, 4, null);
        private static final ContentType Cbor = new ContentType("application", "cbor", null, 4, null);
        private static final ContentType Json = new ContentType("application", "json", null, 4, null);
        private static final ContentType HalJson = new ContentType("application", "hal+json", null, 4, null);
        private static final ContentType OctetStream = new ContentType("application", "octet-stream", null, 4, null);
        private static final ContentType Rss = new ContentType("application", "rss+xml", null, 4, null);
        private static final ContentType Soap = new ContentType("application", "soap+xml", null, 4, null);
        private static final ContentType Xml = new ContentType("application", "xml", null, 4, null);
        private static final ContentType Xml_Dtd = new ContentType("application", "xml-dtd", null, 4, 0 == true ? 1 : 0);
        private static final ContentType Yaml = new ContentType("application", "yaml", null, 4, null);
        private static final ContentType GZip = new ContentType("application", "gzip", null, 4, null);
        private static final ContentType FormUrlEncoded = new ContentType("application", "x-www-form-urlencoded", null, 4, null);
        private static final ContentType Pdf = new ContentType("application", "pdf", null, 4, null);
        private static final ContentType Xlsx = new ContentType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", null, 4, null);
        private static final ContentType Docx = new ContentType("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", null, 4, 0 == true ? 1 : 0);
        private static final ContentType Pptx = new ContentType("application", "vnd.openxmlformats-officedocument.presentationml.presentation", null, 4, null);
        private static final ContentType Wasm = new ContentType("application", "wasm", null, 4, null);
        private static final ContentType ProblemJson = new ContentType("application", "problem+json", null, 4, null);
        private static final ContentType ProblemXml = new ContentType("application", "problem+xml", null, 4, null);

        /* JADX WARN: Multi-variable type inference failed */
        static {
            si0 si0Var = null;
            JavaScript = new ContentType("application", "javascript", null, 4, si0Var);
            Zip = new ContentType("application", "zip", null, 4, si0Var);
            ProtoBuf = new ContentType("application", "protobuf", null, 4, si0Var);
        }

        private Application() {
        }

        public final boolean contains(CharSequence charSequence) {
            charSequence.getClass();
            return o74.m8003x1(charSequence, "application/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getAtom() {
            return Atom;
        }

        public final ContentType getCbor() {
            return Cbor;
        }

        public final ContentType getDocx() {
            return Docx;
        }

        public final ContentType getFormUrlEncoded() {
            return FormUrlEncoded;
        }

        public final ContentType getGZip() {
            return GZip;
        }

        public final ContentType getHalJson() {
            return HalJson;
        }

        public final ContentType getJavaScript() {
            return JavaScript;
        }

        public final ContentType getJson() {
            return Json;
        }

        public final ContentType getOctetStream() {
            return OctetStream;
        }

        public final ContentType getPdf() {
            return Pdf;
        }

        public final ContentType getPptx() {
            return Pptx;
        }

        public final ContentType getProblemJson() {
            return ProblemJson;
        }

        public final ContentType getProblemXml() {
            return ProblemXml;
        }

        public final ContentType getProtoBuf() {
            return ProtoBuf;
        }

        public final ContentType getRss() {
            return Rss;
        }

        public final ContentType getSoap() {
            return Soap;
        }

        public final ContentType getWasm() {
            return Wasm;
        }

        public final ContentType getXlsx() {
            return Xlsx;
        }

        public final ContentType getXml() {
            return Xml;
        }

        public final ContentType getXml_Dtd() {
            return Xml_Dtd;
        }

        public final ContentType getYaml() {
            return Yaml;
        }

        public final ContentType getZip() {
            return Zip;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Audio {
        public static final String TYPE = "audio";
        public static final Audio INSTANCE = new Audio();
        private static final ContentType Any = new ContentType("audio", ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType MP4 = new ContentType("audio", "mp4", null, 4, null);
        private static final ContentType MPEG = new ContentType("audio", "mpeg", null, 4, null);
        private static final ContentType OGG = new ContentType("audio", "ogg", null, 4, null);

        private Audio() {
        }

        public final boolean contains(CharSequence charSequence) {
            charSequence.getClass();
            return o74.m8003x1(charSequence, "audio/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getMP4() {
            return MP4;
        }

        public final ContentType getMPEG() {
            return MPEG;
        }

        public final ContentType getOGG() {
            return OGG;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Font {
        public static final Font INSTANCE = new Font();
        public static final String TYPE = "font";
        private static final ContentType Any = new ContentType(TYPE, ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType Collection = new ContentType(TYPE, "collection", null, 4, null);
        private static final ContentType Otf = new ContentType(TYPE, "otf", null, 4, null);
        private static final ContentType Sfnt = new ContentType(TYPE, "sfnt", null, 4, null);
        private static final ContentType Ttf = new ContentType(TYPE, "ttf", null, 4, null);
        private static final ContentType Woff = new ContentType(TYPE, "woff", null, 4, null);
        private static final ContentType Woff2 = new ContentType(TYPE, "woff2", null, 4, null);

        private Font() {
        }

        public final boolean contains(CharSequence charSequence) {
            charSequence.getClass();
            return o74.m8003x1(charSequence, "font/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getCollection() {
            return Collection;
        }

        public final ContentType getOtf() {
            return Otf;
        }

        public final ContentType getSfnt() {
            return Sfnt;
        }

        public final ContentType getTtf() {
            return Ttf;
        }

        public final ContentType getWoff() {
            return Woff;
        }

        public final ContentType getWoff2() {
            return Woff2;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Image {
        public static final String TYPE = "image";
        public static final Image INSTANCE = new Image();
        private static final ContentType Any = new ContentType("image", ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType GIF = new ContentType("image", "gif", null, 4, null);
        private static final ContentType JPEG = new ContentType("image", "jpeg", null, 4, null);
        private static final ContentType PNG = new ContentType("image", "png", null, 4, null);
        private static final ContentType SVG = new ContentType("image", "svg+xml", null, 4, null);
        private static final ContentType XIcon = new ContentType("image", "x-icon", null, 4, null);

        private Image() {
        }

        public final boolean contains(String str) {
            str.getClass();
            return v74.m10604R0(str, "image/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getGIF() {
            return GIF;
        }

        public final ContentType getJPEG() {
            return JPEG;
        }

        public final ContentType getPNG() {
            return PNG;
        }

        public final ContentType getSVG() {
            return SVG;
        }

        public final ContentType getXIcon() {
            return XIcon;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Message {
        public static final String TYPE = "message";
        public static final Message INSTANCE = new Message();
        private static final ContentType Any = new ContentType("message", ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType Http = new ContentType("message", ProxyConfig.MATCH_HTTP, null, 4, null);

        private Message() {
        }

        public final boolean contains(String str) {
            str.getClass();
            return v74.m10604R0(str, "message/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getHttp() {
            return Http;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class MultiPart {
        public static final MultiPart INSTANCE = new MultiPart();
        public static final String TYPE = "multipart";
        private static final ContentType Any = new ContentType(TYPE, ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType Mixed = new ContentType(TYPE, "mixed", null, 4, null);
        private static final ContentType Alternative = new ContentType(TYPE, "alternative", null, 4, null);
        private static final ContentType Related = new ContentType(TYPE, "related", null, 4, null);
        private static final ContentType FormData = new ContentType(TYPE, "form-data", null, 4, null);
        private static final ContentType Signed = new ContentType(TYPE, "signed", null, 4, null);
        private static final ContentType Encrypted = new ContentType(TYPE, "encrypted", null, 4, null);
        private static final ContentType ByteRanges = new ContentType(TYPE, "byteranges", null, 4, null);

        private MultiPart() {
        }

        public final boolean contains(CharSequence charSequence) {
            charSequence.getClass();
            return o74.m8003x1(charSequence, "multipart/", true);
        }

        public final ContentType getAlternative() {
            return Alternative;
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getByteRanges() {
            return ByteRanges;
        }

        public final ContentType getEncrypted() {
            return Encrypted;
        }

        public final ContentType getFormData() {
            return FormData;
        }

        public final ContentType getMixed() {
            return Mixed;
        }

        public final ContentType getRelated() {
            return Related;
        }

        public final ContentType getSigned() {
            return Signed;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Text {
        public static final String TYPE = "text";
        public static final Text INSTANCE = new Text();
        private static final ContentType Any = new ContentType("text", ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType Plain = new ContentType("text", "plain", null, 4, null);
        private static final ContentType CSS = new ContentType("text", "css", null, 4, null);
        private static final ContentType CSV = new ContentType("text", "csv", null, 4, null);
        private static final ContentType Html = new ContentType("text", "html", null, 4, null);
        private static final ContentType JavaScript = new ContentType("text", "javascript", null, 4, null);
        private static final ContentType VCard = new ContentType("text", "vcard", null, 4, null);
        private static final ContentType Xml = new ContentType("text", "xml", null, 4, null);
        private static final ContentType EventStream = new ContentType("text", "event-stream", null, 4, null);

        private Text() {
        }

        public final boolean contains(CharSequence charSequence) {
            charSequence.getClass();
            return o74.m8003x1(charSequence, "text/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getCSS() {
            return CSS;
        }

        public final ContentType getCSV() {
            return CSV;
        }

        public final ContentType getEventStream() {
            return EventStream;
        }

        public final ContentType getHtml() {
            return Html;
        }

        public final ContentType getJavaScript() {
            return JavaScript;
        }

        public final ContentType getPlain() {
            return Plain;
        }

        public final ContentType getVCard() {
            return VCard;
        }

        public final ContentType getXml() {
            return Xml;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Video {
        public static final String TYPE = "video";
        public static final Video INSTANCE = new Video();
        private static final ContentType Any = new ContentType("video", ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);
        private static final ContentType MPEG = new ContentType("video", "mpeg", null, 4, null);
        private static final ContentType MP4 = new ContentType("video", "mp4", null, 4, null);
        private static final ContentType OGG = new ContentType("video", "ogg", null, 4, null);
        private static final ContentType QuickTime = new ContentType("video", "quicktime", null, 4, null);

        private Video() {
        }

        public final boolean contains(CharSequence charSequence) {
            charSequence.getClass();
            return o74.m8003x1(charSequence, "video/", true);
        }

        public final ContentType getAny() {
            return Any;
        }

        public final ContentType getMP4() {
            return MP4;
        }

        public final ContentType getMPEG() {
            return MPEG;
        }

        public final ContentType getOGG() {
            return OGG;
        }

        public final ContentType getQuickTime() {
            return QuickTime;
        }

        public final boolean contains(ContentType contentType) {
            contentType.getClass();
            return contentType.match(Any);
        }
    }

    private ContentType(String str, String str2, String str3, List<HeaderValueParam> list) {
        super(str3, list);
        this.contentType = str;
        this.contentSubtype = str2;
    }

    public /* synthetic */ ContentType(String str, String str2, List list, int i, si0 si0Var) {
        this(str, str2, (i & 4) != 0 ? mr0.f10746a : list);
    }

    public /* synthetic */ ContentType(String str, String str2, String str3, List list, int i, si0 si0Var) {
        this(str, str2, str3, (i & 8) != 0 ? mr0.f10746a : list);
    }

    public final boolean match(String str) {
        str.getClass();
        return match(Companion.parse(str));
    }
}
