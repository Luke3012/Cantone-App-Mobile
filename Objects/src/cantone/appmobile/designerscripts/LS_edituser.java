package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_edituser{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("selectdocente").vw.setLeft((int)((views.get("typetext").vw.getLeft())));
views.get("selectdocente").vw.setWidth((int)(((views.get("typetext").vw.getWidth())/2d)));
views.get("selectstudente").vw.setLeft((int)((views.get("selectdocente").vw.getLeft() + views.get("selectdocente").vw.getWidth())));
views.get("selectstudente").vw.setWidth((int)((views.get("selectdocente").vw.getWidth())));
views.get("selectdocente2").vw.setLeft((int)((views.get("selectdocente").vw.getLeft())));
views.get("selectdocente2").vw.setWidth((int)((views.get("selectdocente").vw.getWidth())));
views.get("selectstudente2").vw.setWidth((int)((views.get("selectstudente").vw.getWidth())));
views.get("selectstudente2").vw.setLeft((int)((views.get("selectstudente").vw.getLeft())));

}
}