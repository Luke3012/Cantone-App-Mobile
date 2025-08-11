package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_ricerca{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("panelchoosesearch").vw.setHeight((int)(((views.get("searchview1").vw.getHeight())/100d)*15d));
views.get("searchview1").vw.setHeight((int)(((views.get("searchview1").vw.getHeight())/100d)*85d));
views.get("searchview1").vw.setTop((int)((views.get("panelchoosesearch").vw.getTop() + views.get("panelchoosesearch").vw.getHeight())));
views.get("searchcircolari").vw.setHeight((int)((views.get("panelchoosesearch").vw.getHeight())));
views.get("searchnotizie").vw.setHeight((int)((views.get("searchcircolari").vw.getHeight())));
views.get("searchcircolari").vw.setWidth((int)((views.get("panelchoosesearch").vw.getWidth())/2d));
views.get("searchnotizie").vw.setLeft((int)((views.get("searchcircolari").vw.getLeft() + views.get("searchcircolari").vw.getWidth())));
views.get("searchnotizie").vw.setWidth((int)((views.get("searchcircolari").vw.getWidth())));

}
}