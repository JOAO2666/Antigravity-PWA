package android.webkit;
public abstract class CookieManager {
    public static CookieManager getInstance() { return null; }
    public void setAcceptCookie(boolean accept) {}
    public void setAcceptThirdPartyCookies(WebView webview, boolean accept) {}
    public void flush() {}
}
