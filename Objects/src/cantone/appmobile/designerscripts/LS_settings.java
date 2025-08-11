package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_settings{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("buttonacthome").vw.setWidth((int)(((views.get("label13").vw.getWidth())/3d)));
views.get("buttonacthome").vw.setLeft((int)((views.get("label13").vw.getLeft())));
views.get("buttonactnotizie").vw.setWidth((int)((views.get("buttonacthome").vw.getWidth())));
views.get("buttonactnotizie").vw.setLeft((int)((views.get("buttonacthome").vw.getLeft() + views.get("buttonacthome").vw.getWidth())));
views.get("buttonactorario").vw.setWidth((int)((views.get("buttonacthome").vw.getWidth())));
views.get("buttonactorario").vw.setLeft((int)((views.get("buttonactnotizie").vw.getLeft() + views.get("buttonactnotizie").vw.getWidth())));

}
}