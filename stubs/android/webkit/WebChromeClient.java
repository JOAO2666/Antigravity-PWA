package android.webkit;
import android.content.Intent;
import android.net.Uri;
public class WebChromeClient {
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
        return false;
    }
    public static abstract class FileChooserParams {
        public abstract Intent createIntent();
        public static Uri[] parseResult(int resultCode, Intent data) { return null; }
    }
}
