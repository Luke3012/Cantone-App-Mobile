package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_showarticle{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(1d);
views.get("loading").vw.setLeft((int)(((views.get("immagine").vw.getWidth())/2d)-((views.get("loading").vw.getWidth())/2d)));
views.get("loading").vw.setTop((int)(((views.get("immagine").vw.getHeight())/2d)-((views.get("loading").vw.getHeight())/2d)));

}
}