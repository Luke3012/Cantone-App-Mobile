package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_pulltorefresh{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
views.get("panel1").vw.setLeft((int)(((100d / 100 * width)/2d)-((views.get("panel1").vw.getWidth())/2d)));
views.get("lblpulltorefresh").vw.setWidth((int)((views.get("panel1").vw.getWidth())-((views.get("lblpulltorefresh").vw.getLeft())*2d)));
views.get("lblpulltorefresh").vw.setLeft((int)((views.get("panel1").vw.getWidth())-(views.get("lblpulltorefresh").vw.getLeft()) - (views.get("lblpulltorefresh").vw.getWidth())));
views.get("lblpulltorefresh").vw.setTop((int)(((views.get("panel1").vw.getHeight())/2d)-((views.get("lblpulltorefresh").vw.getHeight())/2d)));

}
}