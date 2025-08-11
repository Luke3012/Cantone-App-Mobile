package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_loadingview{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("panel2").vw.setTop((int)(((views.get("panel1").vw.getHeight())/2d)-((views.get("panel2").vw.getHeight())/2d)));
views.get("loadinganimation").vw.setLeft((int)(((views.get("panel2").vw.getWidth())/2d)-((views.get("loadinganimation").vw.getWidth())/2d)));
views.get("loadingtext").vw.setLeft((int)(((views.get("panel2").vw.getWidth())/2d)-((views.get("loadingtext").vw.getWidth())/2d)));
views.get("loadinganimation").vw.setTop((int)(((views.get("panel2").vw.getHeight())/2d)-(((views.get("loadinganimation").vw.getHeight())/2d)+((views.get("loadingtext").vw.getHeight())/2d))));
views.get("loadingtext").vw.setTop((int)((views.get("loadinganimation").vw.getTop() + views.get("loadinganimation").vw.getHeight())));
views.get("immagineloading").vw.setLeft((int)(((views.get("panel2").vw.getWidth())/2d)-((views.get("immagineloading").vw.getWidth())/2d)));
views.get("immagineloading").vw.setTop((int)(((views.get("panel2").vw.getHeight())/2d)-(((views.get("immagineloading").vw.getHeight())/2d)+((views.get("loadingtext").vw.getHeight())/2d))));

}
}