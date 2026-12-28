package android.webkit;
public abstract class WebSettings {
    public void setJavaScriptEnabled(boolean flag) {}
    public void setDomStorageEnabled(boolean flag) {}
    public void setDatabaseEnabled(boolean flag) {}
    public void setJavaScriptCanOpenWindowsAutomatically(boolean flag) {}
    public void setSupportMultipleWindows(boolean support) {}
    public void setLoadWithOverviewMode(boolean overview) {}
    public void setUseWideViewPort(boolean use) {}
    public void setAllowFileAccess(boolean allow) {}
    public void setAllowContentAccess(boolean allow) {}
    public void setMediaPlaybackRequiresUserGesture(boolean require) {}
    public String getUserAgentString() { return ""; }
    public void setUserAgentString(String ua) {}
}
